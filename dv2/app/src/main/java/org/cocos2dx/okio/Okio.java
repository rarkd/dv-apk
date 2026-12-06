package org.cocos2dx.okio;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
public final class Okio {
    static final Logger logger = Logger.getLogger(Okio.class.getName());

    final class a implements Sink {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Timeout f3747i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ OutputStream f3748j;

        a(Timeout timeout, OutputStream outputStream) {
            this.f3747i = timeout;
            this.f3748j = outputStream;
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3748j.close();
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            this.f3748j.flush();
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return this.f3747i;
        }

        public String toString() {
            return "sink(" + this.f3748j + ")";
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) throws IOException {
            i.b(buffer.size, 0L, j2);
            while (j2 > 0) {
                this.f3747i.throwIfReached();
                f fVar = buffer.head;
                int iMin = (int) Math.min(j2, fVar.f3768c - fVar.f3767b);
                this.f3748j.write(fVar.f3766a, fVar.f3767b, iMin);
                int i2 = fVar.f3767b + iMin;
                fVar.f3767b = i2;
                long j3 = iMin;
                j2 -= j3;
                buffer.size -= j3;
                if (i2 == fVar.f3768c) {
                    buffer.head = fVar.b();
                    g.a(fVar);
                }
            }
        }
    }

    final class b implements Source {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Timeout f3749i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InputStream f3750j;

        b(Timeout timeout, InputStream inputStream) {
            this.f3749i = timeout;
            this.f3750j = inputStream;
        }

        @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3750j.close();
        }

        @Override // org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            }
            if (j2 == 0) {
                return 0L;
            }
            try {
                this.f3749i.throwIfReached();
                f fVarWritableSegment = buffer.writableSegment(1);
                int i2 = this.f3750j.read(fVarWritableSegment.f3766a, fVarWritableSegment.f3768c, (int) Math.min(j2, 8192 - fVarWritableSegment.f3768c));
                if (i2 == -1) {
                    return -1L;
                }
                fVarWritableSegment.f3768c += i2;
                long j3 = i2;
                buffer.size += j3;
                return j3;
            } catch (AssertionError e2) {
                if (Okio.isAndroidGetsocknameError(e2)) {
                    throw new IOException(e2);
                }
                throw e2;
            }
        }

        @Override // org.cocos2dx.okio.Source
        public Timeout timeout() {
            return this.f3749i;
        }

        public String toString() {
            return "source(" + this.f3750j + ")";
        }
    }

    final class c implements Sink {
        c() {
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public void flush() {
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) throws EOFException {
            buffer.skip(j2);
        }
    }

    final class d extends AsyncTimeout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Socket f3751a;

        d(Socket socket) {
            this.f3751a = socket;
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
            try {
                this.f3751a.close();
            } catch (AssertionError e2) {
                if (!Okio.isAndroidGetsocknameError(e2)) {
                    throw e2;
                }
                Okio.logger.log(Level.WARNING, "Failed to close timed out socket " + this.f3751a, (Throwable) e2);
            } catch (Exception e3) {
                Okio.logger.log(Level.WARNING, "Failed to close timed out socket " + this.f3751a, (Throwable) e3);
            }
        }
    }

    private Okio() {
    }

    public static Sink appendingSink(File file) {
        if (file != null) {
            return sink(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static Sink blackhole() {
        return new c();
    }

    public static BufferedSource buffer(Source source) {
        return new e(source);
    }

    static boolean isAndroidGetsocknameError(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static Sink sink(OutputStream outputStream) {
        return sink(outputStream, new Timeout());
    }

    public static Source source(InputStream inputStream) {
        return source(inputStream, new Timeout());
    }

    private static AsyncTimeout timeout(Socket socket) {
        return new d(socket);
    }

    public static BufferedSink buffer(Sink sink) {
        return new org.cocos2dx.okio.d(sink);
    }

    private static Sink sink(OutputStream outputStream, Timeout timeout) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (timeout != null) {
            return new a(timeout, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    private static Source source(InputStream inputStream, Timeout timeout) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (timeout != null) {
            return new b(timeout, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static Sink sink(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                AsyncTimeout asyncTimeoutTimeout = timeout(socket);
                return asyncTimeoutTimeout.sink(sink(socket.getOutputStream(), asyncTimeoutTimeout));
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static Source source(File file) {
        if (file != null) {
            return source(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    public static Source source(Path path, OpenOption... openOptionArr) {
        if (path != null) {
            return source(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static Source source(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                AsyncTimeout asyncTimeoutTimeout = timeout(socket);
                return asyncTimeoutTimeout.source(source(socket.getInputStream(), asyncTimeoutTimeout));
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static Sink sink(File file) {
        if (file != null) {
            return sink(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    public static Sink sink(Path path, OpenOption... openOptionArr) {
        if (path != null) {
            return sink(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }
}
