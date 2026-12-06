package org.cocos2dx.okhttp3.internal.http1;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import org.cocos2dx.okhttp3.Headers;
import org.cocos2dx.okhttp3.HttpUrl;
import org.cocos2dx.okhttp3.OkHttpClient;
import org.cocos2dx.okhttp3.Request;
import org.cocos2dx.okhttp3.Response;
import org.cocos2dx.okhttp3.ResponseBody;
import org.cocos2dx.okhttp3.internal.Internal;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.connection.RealConnection;
import org.cocos2dx.okhttp3.internal.connection.StreamAllocation;
import org.cocos2dx.okhttp3.internal.http.HttpCodec;
import org.cocos2dx.okhttp3.internal.http.HttpHeaders;
import org.cocos2dx.okhttp3.internal.http.RealResponseBody;
import org.cocos2dx.okhttp3.internal.http.RequestLine;
import org.cocos2dx.okhttp3.internal.http.StatusLine;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ForwardingTimeout;
import org.cocos2dx.okio.Okio;
import org.cocos2dx.okio.Sink;
import org.cocos2dx.okio.Source;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Http1Codec implements HttpCodec {
    private static final int HEADER_LIMIT = 262144;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    final OkHttpClient client;
    final BufferedSink sink;
    final BufferedSource source;
    final StreamAllocation streamAllocation;
    int state = 0;
    private long headerLimit = 262144;

    private abstract class b implements Source {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected final ForwardingTimeout f3567i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected boolean f3568j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected long f3569k;

        private b() {
            this.f3567i = new ForwardingTimeout(Http1Codec.this.source.timeout());
            this.f3569k = 0L;
        }

        protected final void a(boolean z2, IOException iOException) {
            Http1Codec http1Codec = Http1Codec.this;
            int i2 = http1Codec.state;
            if (i2 == Http1Codec.STATE_CLOSED) {
                return;
            }
            if (i2 != 5) {
                throw new IllegalStateException("state: " + Http1Codec.this.state);
            }
            http1Codec.detachTimeout(this.f3567i);
            Http1Codec http1Codec2 = Http1Codec.this;
            http1Codec2.state = Http1Codec.STATE_CLOSED;
            StreamAllocation streamAllocation = http1Codec2.streamAllocation;
            if (streamAllocation != null) {
                streamAllocation.streamFinished(!z2, http1Codec2, this.f3569k, iOException);
            }
        }

        @Override // org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws IOException {
            try {
                long j3 = Http1Codec.this.source.read(buffer, j2);
                if (j3 > 0) {
                    this.f3569k += j3;
                }
                return j3;
            } catch (IOException e2) {
                a(false, e2);
                throw e2;
            }
        }

        @Override // org.cocos2dx.okio.Source
        public Timeout timeout() {
            return this.f3567i;
        }
    }

    private final class c implements Sink {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ForwardingTimeout f3571i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f3572j;

        c() {
            this.f3571i = new ForwardingTimeout(Http1Codec.this.sink.timeout());
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f3572j) {
                return;
            }
            this.f3572j = true;
            Http1Codec.this.sink.writeUtf8("0\r\n\r\n");
            Http1Codec.this.detachTimeout(this.f3571i);
            Http1Codec.this.state = Http1Codec.STATE_READ_RESPONSE_HEADERS;
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public synchronized void flush() {
            if (this.f3572j) {
                return;
            }
            Http1Codec.this.sink.flush();
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return this.f3571i;
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) {
            if (this.f3572j) {
                throw new IllegalStateException("closed");
            }
            if (j2 == 0) {
                return;
            }
            Http1Codec.this.sink.writeHexadecimalUnsignedLong(j2);
            Http1Codec.this.sink.writeUtf8("\r\n");
            Http1Codec.this.sink.write(buffer, j2);
            Http1Codec.this.sink.writeUtf8("\r\n");
        }
    }

    private class d extends b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final HttpUrl f3574m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f3575n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f3576o;

        d(HttpUrl httpUrl) {
            super();
            this.f3575n = -1L;
            this.f3576o = true;
            this.f3574m = httpUrl;
        }

        private void e() throws ProtocolException {
            if (this.f3575n != -1) {
                Http1Codec.this.source.readUtf8LineStrict();
            }
            try {
                this.f3575n = Http1Codec.this.source.readHexadecimalUnsignedLong();
                String strTrim = Http1Codec.this.source.readUtf8LineStrict().trim();
                if (this.f3575n < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f3575n + strTrim + "\"");
                }
                if (this.f3575n == 0) {
                    this.f3576o = false;
                    HttpHeaders.receiveHeaders(Http1Codec.this.client.cookieJar(), this.f3574m, Http1Codec.this.readHeaders());
                    a(true, null);
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3568j) {
                return;
            }
            if (this.f3576o && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f3568j = true;
        }

        @Override // org.cocos2dx.okhttp3.internal.http1.Http1Codec.b, org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            }
            if (this.f3568j) {
                throw new IllegalStateException("closed");
            }
            if (!this.f3576o) {
                return -1L;
            }
            long j3 = this.f3575n;
            if (j3 == 0 || j3 == -1) {
                e();
                if (!this.f3576o) {
                    return -1L;
                }
            }
            long j4 = super.read(buffer, Math.min(j2, this.f3575n));
            if (j4 != -1) {
                this.f3575n -= j4;
                return j4;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }
    }

    private final class e implements Sink {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ForwardingTimeout f3578i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f3579j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f3580k;

        e(long j2) {
            this.f3578i = new ForwardingTimeout(Http1Codec.this.sink.timeout());
            this.f3580k = j2;
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws ProtocolException {
            if (this.f3579j) {
                return;
            }
            this.f3579j = true;
            if (this.f3580k > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            Http1Codec.this.detachTimeout(this.f3578i);
            Http1Codec.this.state = Http1Codec.STATE_READ_RESPONSE_HEADERS;
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public void flush() {
            if (this.f3579j) {
                return;
            }
            Http1Codec.this.sink.flush();
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return this.f3578i;
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) throws ProtocolException {
            if (this.f3579j) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(buffer.size(), 0L, j2);
            if (j2 <= this.f3580k) {
                Http1Codec.this.sink.write(buffer, j2);
                this.f3580k -= j2;
                return;
            }
            throw new ProtocolException("expected " + this.f3580k + " bytes but received " + j2);
        }
    }

    private class f extends b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f3582m;

        f(long j2) {
            super();
            this.f3582m = j2;
            if (j2 == 0) {
                a(true, null);
            }
        }

        @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3568j) {
                return;
            }
            if (this.f3582m != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f3568j = true;
        }

        @Override // org.cocos2dx.okhttp3.internal.http1.Http1Codec.b, org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            }
            if (this.f3568j) {
                throw new IllegalStateException("closed");
            }
            long j3 = this.f3582m;
            if (j3 == 0) {
                return -1L;
            }
            long j4 = super.read(buffer, Math.min(j3, j2));
            if (j4 == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j5 = this.f3582m - j4;
            this.f3582m = j5;
            if (j5 == 0) {
                a(true, null);
            }
            return j4;
        }
    }

    private class g extends b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f3584m;

        g() {
            super();
        }

        @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3568j) {
                return;
            }
            if (!this.f3584m) {
                a(false, null);
            }
            this.f3568j = true;
        }

        @Override // org.cocos2dx.okhttp3.internal.http1.Http1Codec.b, org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            }
            if (this.f3568j) {
                throw new IllegalStateException("closed");
            }
            if (this.f3584m) {
                return -1L;
            }
            long j3 = super.read(buffer, j2);
            if (j3 != -1) {
                return j3;
            }
            this.f3584m = true;
            a(true, null);
            return -1L;
        }
    }

    public Http1Codec(OkHttpClient okHttpClient, StreamAllocation streamAllocation, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        this.client = okHttpClient;
        this.streamAllocation = streamAllocation;
        this.source = bufferedSource;
        this.sink = bufferedSink;
    }

    private String readHeaderLine() {
        String utf8LineStrict = this.source.readUtf8LineStrict(this.headerLimit);
        this.headerLimit -= (long) utf8LineStrict.length();
        return utf8LineStrict;
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public void cancel() {
        RealConnection realConnectionConnection = this.streamAllocation.connection();
        if (realConnectionConnection != null) {
            realConnectionConnection.cancel();
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request, long j2) {
        if ("chunked".equalsIgnoreCase(request.header("Transfer-Encoding"))) {
            return newChunkedSink();
        }
        if (j2 != -1) {
            return newFixedLengthSink(j2);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    void detachTimeout(ForwardingTimeout forwardingTimeout) {
        Timeout timeoutDelegate = forwardingTimeout.delegate();
        forwardingTimeout.setDelegate(Timeout.NONE);
        timeoutDelegate.clearDeadline();
        timeoutDelegate.clearTimeout();
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public void finishRequest() {
        this.sink.flush();
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public void flushRequest() {
        this.sink.flush();
    }

    public boolean isClosed() {
        return this.state == STATE_CLOSED;
    }

    public Sink newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public Source newChunkedSource(HttpUrl httpUrl) {
        if (this.state == 4) {
            this.state = 5;
            return new d(httpUrl);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public Sink newFixedLengthSink(long j2) {
        if (this.state == 1) {
            this.state = 2;
            return new e(j2);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public Source newFixedLengthSource(long j2) {
        if (this.state == 4) {
            this.state = 5;
            return new f(j2);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public Source newUnknownLengthSource() {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        StreamAllocation streamAllocation = this.streamAllocation;
        if (streamAllocation == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.state = 5;
        streamAllocation.noNewStreams();
        return new g();
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response) {
        StreamAllocation streamAllocation = this.streamAllocation;
        streamAllocation.eventListener.responseBodyStart(streamAllocation.call);
        String strHeader = response.header("Content-Type");
        if (!HttpHeaders.hasBody(response)) {
            return new RealResponseBody(strHeader, 0L, Okio.buffer(newFixedLengthSource(0L)));
        }
        if ("chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) {
            return new RealResponseBody(strHeader, -1L, Okio.buffer(newChunkedSource(response.request().url())));
        }
        long jContentLength = HttpHeaders.contentLength(response);
        return jContentLength != -1 ? new RealResponseBody(strHeader, jContentLength, Okio.buffer(newFixedLengthSource(jContentLength))) : new RealResponseBody(strHeader, -1L, Okio.buffer(newUnknownLengthSource()));
    }

    public Headers readHeaders() {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String headerLine = readHeaderLine();
            if (headerLine.length() == 0) {
                return builder.build();
            }
            Internal.instance.addLenient(builder, headerLine);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public Response.Builder readResponseHeaders(boolean z2) throws IOException {
        int i2 = this.state;
        if (i2 != 1 && i2 != STATE_READ_RESPONSE_HEADERS) {
            throw new IllegalStateException("state: " + this.state);
        }
        try {
            StatusLine statusLine = StatusLine.parse(readHeaderLine());
            Response.Builder builderHeaders = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message).headers(readHeaders());
            if (z2 && statusLine.code == 100) {
                return null;
            }
            if (statusLine.code == 100) {
                this.state = STATE_READ_RESPONSE_HEADERS;
                return builderHeaders;
            }
            this.state = 4;
            return builderHeaders;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.streamAllocation);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public void writeRequest(Headers headers, String str) {
        if (this.state != 0) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.sink.writeUtf8(str).writeUtf8("\r\n");
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.sink.writeUtf8(headers.name(i2)).writeUtf8(": ").writeUtf8(headers.value(i2)).writeUtf8("\r\n");
        }
        this.sink.writeUtf8("\r\n");
        this.state = 1;
    }

    @Override // org.cocos2dx.okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request) {
        writeRequest(request.headers(), RequestLine.get(request, this.streamAllocation.connection().route().proxy().type()));
    }
}
