package org.cocos2dx.okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nullable;
import org.cocos2dx.okhttp3.Headers;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okio.AsyncTimeout;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.Sink;
import org.cocos2dx.okio.Source;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Stream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    long bytesLeftInWriteWindow;
    final Http2Connection connection;
    ErrorCode errorCode;
    private boolean hasResponseHeaders;
    private Header.a headersListener;
    private final Deque<Headers> headersQueue;
    final int id;
    final c readTimeout;
    final a sink;
    private final b source;
    long unacknowledgedBytesRead = 0;
    final c writeTimeout;

    final class a implements Sink {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Buffer f3622i = new Buffer();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f3623j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f3624k;

        a() {
        }

        private void a(boolean z2) throws IOException {
            Http2Stream http2Stream;
            long jMin;
            Http2Stream http2Stream2;
            synchronized (Http2Stream.this) {
                Http2Stream.this.writeTimeout.enter();
                while (true) {
                    try {
                        http2Stream = Http2Stream.this;
                        if (http2Stream.bytesLeftInWriteWindow > 0 || this.f3624k || this.f3623j || http2Stream.errorCode != null) {
                            break;
                        } else {
                            http2Stream.waitForIo();
                        }
                    } catch (Throwable th) {
                        Http2Stream.this.writeTimeout.a();
                        throw th;
                    }
                }
                http2Stream.writeTimeout.a();
                Http2Stream.this.checkOutNotClosed();
                jMin = Math.min(Http2Stream.this.bytesLeftInWriteWindow, this.f3622i.size());
                http2Stream2 = Http2Stream.this;
                http2Stream2.bytesLeftInWriteWindow -= jMin;
            }
            http2Stream2.writeTimeout.enter();
            try {
                Http2Stream http2Stream3 = Http2Stream.this;
                http2Stream3.connection.writeData(http2Stream3.id, z2 && jMin == this.f3622i.size(), this.f3622i, jMin);
            } finally {
                Http2Stream.this.writeTimeout.a();
            }
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Http2Stream.this) {
                try {
                    if (this.f3623j) {
                        return;
                    }
                    if (!Http2Stream.this.sink.f3624k) {
                        if (this.f3622i.size() > 0) {
                            while (this.f3622i.size() > 0) {
                                a(true);
                            }
                        } else {
                            Http2Stream http2Stream = Http2Stream.this;
                            http2Stream.connection.writeData(http2Stream.id, true, null, 0L);
                        }
                    }
                    synchronized (Http2Stream.this) {
                        this.f3623j = true;
                    }
                    Http2Stream.this.connection.flush();
                    Http2Stream.this.cancelStreamIfNecessary();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            synchronized (Http2Stream.this) {
                Http2Stream.this.checkOutNotClosed();
            }
            while (this.f3622i.size() > 0) {
                a(false);
                Http2Stream.this.connection.flush();
            }
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return Http2Stream.this.writeTimeout;
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) throws IOException {
            this.f3622i.write(buffer, j2);
            while (this.f3622i.size() >= 16384) {
                a(false);
            }
        }
    }

    private final class b implements Source {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Buffer f3626i = new Buffer();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Buffer f3627j = new Buffer();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f3628k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f3629l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f3630m;

        b(long j2) {
            this.f3628k = j2;
        }

        private void e(long j2) {
            Http2Stream.this.connection.updateConnectionFlowControl(j2);
        }

        void a(BufferedSource bufferedSource, long j2) throws EOFException {
            boolean z2;
            boolean z3;
            long size;
            while (j2 > 0) {
                synchronized (Http2Stream.this) {
                    z2 = this.f3630m;
                    z3 = this.f3627j.size() + j2 > this.f3628k;
                }
                if (z3) {
                    bufferedSource.skip(j2);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z2) {
                    bufferedSource.skip(j2);
                    return;
                }
                long j3 = bufferedSource.read(this.f3626i, j2);
                if (j3 == -1) {
                    throw new EOFException();
                }
                j2 -= j3;
                synchronized (Http2Stream.this) {
                    try {
                        if (this.f3629l) {
                            size = this.f3626i.size();
                            this.f3626i.clear();
                        } else {
                            boolean z4 = this.f3627j.size() == 0;
                            this.f3627j.writeAll(this.f3626i);
                            if (z4) {
                                Http2Stream.this.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    e(size);
                }
            }
        }

        @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            synchronized (Http2Stream.this) {
                try {
                    this.f3629l = true;
                    size = this.f3627j.size();
                    this.f3627j.clear();
                    if (!Http2Stream.this.headersQueue.isEmpty()) {
                        Http2Stream.access$100(Http2Stream.this);
                    }
                    Http2Stream.this.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (size > 0) {
                e(size);
            }
            Http2Stream.this.cancelStreamIfNecessary();
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0094  */
        /* JADX WARN: Code duplicated, block: B:41:0x0098 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x009a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x009b  */
        @Override // org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws StreamResetException {
            ErrorCode errorCode;
            long j3;
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            }
            while (true) {
                synchronized (Http2Stream.this) {
                    try {
                        Http2Stream.this.readTimeout.enter();
                        try {
                            Http2Stream http2Stream = Http2Stream.this;
                            errorCode = http2Stream.errorCode;
                            if (errorCode == null) {
                                errorCode = null;
                            }
                            if (this.f3629l) {
                                throw new IOException("stream closed");
                            }
                            if (!http2Stream.headersQueue.isEmpty()) {
                                Http2Stream.access$100(Http2Stream.this);
                            }
                            if (this.f3627j.size() > 0) {
                                Buffer buffer2 = this.f3627j;
                                j3 = buffer2.read(buffer, Math.min(j2, buffer2.size()));
                                Http2Stream http2Stream2 = Http2Stream.this;
                                long j4 = http2Stream2.unacknowledgedBytesRead + j3;
                                http2Stream2.unacknowledgedBytesRead = j4;
                                if (errorCode != null || j4 < http2Stream2.connection.okHttpSettings.getInitialWindowSize() / 2) {
                                    break;
                                    break;
                                }
                                Http2Stream http2Stream3 = Http2Stream.this;
                                http2Stream3.connection.writeWindowUpdateLater(http2Stream3.id, http2Stream3.unacknowledgedBytesRead);
                                Http2Stream.this.unacknowledgedBytesRead = 0L;
                                break;
                            }
                            if (this.f3630m || errorCode != null) {
                                j3 = -1;
                                break;
                            }
                            Http2Stream.this.waitForIo();
                            Http2Stream.this.readTimeout.a();
                        } catch (Throwable th) {
                            Http2Stream.this.readTimeout.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (j3 != -1) {
                    e(j3);
                    return j3;
                }
                if (errorCode == null) {
                    return -1L;
                }
                throw new StreamResetException(errorCode);
            }
            Http2Stream.this.readTimeout.a();
            if (j3 != -1) {
                e(j3);
                return j3;
            }
            if (errorCode == null) {
                return -1L;
            }
            throw new StreamResetException(errorCode);
        }

        @Override // org.cocos2dx.okio.Source
        public Timeout timeout() {
            return Http2Stream.this.readTimeout;
        }
    }

    class c extends AsyncTimeout {
        c() {
        }

        public void a() throws IOException {
            if (exit()) {
                throw newTimeoutException(null);
            }
        }

        @Override // org.cocos2dx.okio.AsyncTimeout
        protected IOException newTimeoutException(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // org.cocos2dx.okio.AsyncTimeout
        protected void timedOut() {
            Http2Stream.this.closeLater(ErrorCode.CANCEL);
        }
    }

    Http2Stream(int i2, Http2Connection http2Connection, boolean z2, boolean z3, @Nullable Headers headers) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.headersQueue = arrayDeque;
        this.readTimeout = new c();
        this.writeTimeout = new c();
        this.errorCode = null;
        if (http2Connection == null) {
            throw new NullPointerException("connection == null");
        }
        this.id = i2;
        this.connection = http2Connection;
        this.bytesLeftInWriteWindow = http2Connection.peerSettings.getInitialWindowSize();
        b bVar = new b(http2Connection.okHttpSettings.getInitialWindowSize());
        this.source = bVar;
        a aVar = new a();
        this.sink = aVar;
        bVar.f3630m = z3;
        aVar.f3624k = z2;
        if (headers != null) {
            arrayDeque.add(headers);
        }
        if (isLocallyInitiated() && headers != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!isLocallyInitiated() && headers == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    static /* synthetic */ Header.a access$100(Http2Stream http2Stream) {
        http2Stream.getClass();
        return null;
    }

    private boolean closeInternal(ErrorCode errorCode) {
        synchronized (this) {
            try {
                if (this.errorCode != null) {
                    return false;
                }
                if (this.source.f3630m && this.sink.f3624k) {
                    return false;
                }
                this.errorCode = errorCode;
                notifyAll();
                this.connection.removeStream(this.id);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void addBytesToWriteWindow(long j2) {
        this.bytesLeftInWriteWindow += j2;
        if (j2 > 0) {
            notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001a  */
    void cancelStreamIfNecessary() {
        boolean z2;
        boolean zIsOpen;
        synchronized (this) {
            try {
                b bVar = this.source;
                if (bVar.f3630m || !bVar.f3629l) {
                    z2 = false;
                } else {
                    a aVar = this.sink;
                    if (aVar.f3624k || aVar.f3623j) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                zIsOpen = isOpen();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            close(ErrorCode.CANCEL);
        } else {
            if (zIsOpen) {
                return;
            }
            this.connection.removeStream(this.id);
        }
    }

    void checkOutNotClosed() throws IOException {
        a aVar = this.sink;
        if (aVar.f3623j) {
            throw new IOException("stream closed");
        }
        if (aVar.f3624k) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            throw new StreamResetException(this.errorCode);
        }
    }

    public void close(ErrorCode errorCode) {
        if (closeInternal(errorCode)) {
            this.connection.writeSynReset(this.id, errorCode);
        }
    }

    public void closeLater(ErrorCode errorCode) {
        if (closeInternal(errorCode)) {
            this.connection.writeSynResetLater(this.id, errorCode);
        }
    }

    public Http2Connection getConnection() {
        return this.connection;
    }

    public synchronized ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public int getId() {
        return this.id;
    }

    public Sink getSink() {
        synchronized (this) {
            try {
                if (!this.hasResponseHeaders && !isLocallyInitiated()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.sink;
    }

    public Source getSource() {
        return this.source;
    }

    public boolean isLocallyInitiated() {
        return this.connection.client == ((this.id & 1) == 1);
    }

    public synchronized boolean isOpen() {
        try {
            if (this.errorCode != null) {
                return false;
            }
            b bVar = this.source;
            if (bVar.f3630m || bVar.f3629l) {
                a aVar = this.sink;
                if ((aVar.f3624k || aVar.f3623j) && this.hasResponseHeaders) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Timeout readTimeout() {
        return this.readTimeout;
    }

    void receiveData(BufferedSource bufferedSource, int i2) throws EOFException {
        this.source.a(bufferedSource, i2);
    }

    void receiveFin() {
        boolean zIsOpen;
        synchronized (this) {
            this.source.f3630m = true;
            zIsOpen = isOpen();
            notifyAll();
        }
        if (zIsOpen) {
            return;
        }
        this.connection.removeStream(this.id);
    }

    void receiveHeaders(List<Header> list) {
        boolean zIsOpen;
        synchronized (this) {
            this.hasResponseHeaders = true;
            this.headersQueue.add(Util.toHeaders(list));
            zIsOpen = isOpen();
            notifyAll();
        }
        if (zIsOpen) {
            return;
        }
        this.connection.removeStream(this.id);
    }

    synchronized void receiveRstStream(ErrorCode errorCode) {
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            notifyAll();
        }
    }

    public synchronized void setHeadersListener(Header.a aVar) {
        if (!this.headersQueue.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    public synchronized Headers takeHeaders() {
        this.readTimeout.enter();
        while (this.headersQueue.isEmpty() && this.errorCode == null) {
            try {
                waitForIo();
            } catch (Throwable th) {
                this.readTimeout.a();
                throw th;
            }
        }
        this.readTimeout.a();
        if (this.headersQueue.isEmpty()) {
            throw new StreamResetException(this.errorCode);
        }
        return this.headersQueue.removeFirst();
    }

    void waitForIo() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public void writeHeaders(List<Header> list, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (list == null) {
            throw new NullPointerException("headers == null");
        }
        synchronized (this) {
            z3 = true;
            try {
                this.hasResponseHeaders = true;
                if (z2) {
                    z4 = false;
                    z5 = false;
                } else {
                    this.sink.f3624k = true;
                    z4 = true;
                    z5 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z4) {
            synchronized (this.connection) {
                if (this.connection.bytesLeftInWriteWindow != 0) {
                    z3 = false;
                }
            }
            z4 = z3;
        }
        this.connection.writeSynReply(this.id, z5, list);
        if (z4) {
            this.connection.flush();
        }
    }

    public Timeout writeTimeout() {
        return this.writeTimeout;
    }
}
