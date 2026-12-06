package org.cocos2dx.okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResponseBody implements Closeable {

    @Nullable
    private Reader reader;

    class a extends ResponseBody {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ MediaType f3524i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ long f3525j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ BufferedSource f3526k;

        a(MediaType mediaType, long j2, BufferedSource bufferedSource) {
            this.f3524i = mediaType;
            this.f3525j = j2;
            this.f3526k = bufferedSource;
        }

        @Override // org.cocos2dx.okhttp3.ResponseBody
        public long contentLength() {
            return this.f3525j;
        }

        @Override // org.cocos2dx.okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f3524i;
        }

        @Override // org.cocos2dx.okhttp3.ResponseBody
        public BufferedSource source() {
            return this.f3526k;
        }
    }

    static final class b extends Reader {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final BufferedSource f3527i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Charset f3528j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f3529k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Reader f3530l;

        b(BufferedSource bufferedSource, Charset charset) {
            this.f3527i = bufferedSource;
            this.f3528j = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3529k = true;
            Reader reader = this.f3530l;
            if (reader != null) {
                reader.close();
            } else {
                this.f3527i.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i2, int i3) throws IOException {
            if (this.f3529k) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.f3530l;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.f3527i.inputStream(), Util.bomAwareCharset(this.f3527i, this.f3528j));
                this.f3530l = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i2, i3);
        }
    }

    private Charset charset() {
        MediaType mediaTypeContentType = contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(Util.UTF_8) : Util.UTF_8;
    }

    public static ResponseBody create(@Nullable MediaType mediaType, String str) {
        Charset charset = Util.UTF_8;
        if (mediaType != null) {
            Charset charset2 = mediaType.charset();
            if (charset2 == null) {
                mediaType = MediaType.parse(mediaType + "; charset=utf-8");
            } else {
                charset = charset2;
            }
        }
        Buffer bufferWriteString = new Buffer().writeString(str, charset);
        return create(mediaType, bufferWriteString.size(), bufferWriteString);
    }

    public final InputStream byteStream() {
        return source().inputStream();
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        BufferedSource bufferedSourceSource = source();
        try {
            byte[] byteArray = bufferedSourceSource.readByteArray();
            Util.closeQuietly(bufferedSourceSource);
            if (jContentLength == -1 || jContentLength == byteArray.length) {
                return byteArray;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + byteArray.length + ") disagree");
        } catch (Throwable th) {
            Util.closeQuietly(bufferedSourceSource);
            throw th;
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(source(), charset());
        this.reader = bVar;
        return bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public abstract long contentLength();

    @Nullable
    public abstract MediaType contentType();

    public abstract BufferedSource source();

    public final String string() {
        BufferedSource bufferedSourceSource = source();
        try {
            return bufferedSourceSource.readString(Util.bomAwareCharset(bufferedSourceSource, charset()));
        } finally {
            Util.closeQuietly(bufferedSourceSource);
        }
    }

    public static ResponseBody create(@Nullable MediaType mediaType, byte[] bArr) {
        return create(mediaType, bArr.length, new Buffer().write(bArr));
    }

    public static ResponseBody create(@Nullable MediaType mediaType, ByteString byteString) {
        return create(mediaType, byteString.size(), new Buffer().write(byteString));
    }

    public static ResponseBody create(@Nullable MediaType mediaType, long j2, BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            return new a(mediaType, j2, bufferedSource);
        }
        throw new NullPointerException("source == null");
    }
}
