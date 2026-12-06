package org.cocos2dx.okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
final class d implements BufferedSink {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Buffer f3758i = new Buffer();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Sink f3759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f3760k;

    d(Sink sink) {
        if (sink == null) {
            throw new NullPointerException("sink == null");
        }
        this.f3759j = sink;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer buffer() {
        return this.f3758i;
    }

    @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f3760k) {
            return;
        }
        Buffer buffer = this.f3758i;
        long j2 = buffer.size;
        if (j2 > 0) {
            this.f3759j.write(buffer, j2);
        }
        th = null;
        try {
            this.f3759j.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f3760k = true;
        if (th != null) {
            i.f(th);
        }
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink emit() {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        long size = this.f3758i.size();
        if (size > 0) {
            this.f3759j.write(this.f3758i, size);
        }
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink emitCompleteSegments() {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        long jCompleteSegmentByteCount = this.f3758i.completeSegmentByteCount();
        if (jCompleteSegmentByteCount > 0) {
            this.f3759j.write(this.f3758i, jCompleteSegmentByteCount);
        }
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink, org.cocos2dx.okio.Sink, java.io.Flushable
    public void flush() {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        Buffer buffer = this.f3758i;
        long j2 = buffer.size;
        if (j2 > 0) {
            this.f3759j.write(buffer, j2);
        }
        this.f3759j.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f3760k;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public OutputStream outputStream() {
        return new a();
    }

    @Override // org.cocos2dx.okio.Sink
    public Timeout timeout() {
        return this.f3759j.timeout();
    }

    public String toString() {
        return "buffer(" + this.f3759j + ")";
    }

    @Override // org.cocos2dx.okio.Sink
    public void write(Buffer buffer, long j2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.write(buffer, j2);
        emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public long writeAll(Source source) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = 0;
        while (true) {
            long j3 = source.read(this.f3758i, 8192L);
            if (j3 == -1) {
                return j2;
            }
            j2 += j3;
            emitCompleteSegments();
        }
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeByte(int i2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeByte(i2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeDecimalLong(long j2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeDecimalLong(j2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeHexadecimalUnsignedLong(long j2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeHexadecimalUnsignedLong(j2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeInt(int i2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeInt(i2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeIntLe(int i2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeIntLe(i2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeLong(long j2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeLong(j2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeLongLe(long j2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeLongLe(j2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeShort(int i2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeShort(i2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeShortLe(int i2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeShortLe(i2);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeString(String str, Charset charset) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeString(str, charset);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeUtf8(String str) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeUtf8(str);
        return emitCompleteSegments();
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeUtf8CodePoint(int i2) {
        if (this.f3760k) {
            throw new IllegalStateException("closed");
        }
        this.f3758i.writeUtf8CodePoint(i2);
        return emitCompleteSegments();
    }

    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            d.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            d dVar = d.this;
            if (dVar.f3760k) {
                return;
            }
            dVar.flush();
        }

        public String toString() {
            return d.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i2) throws IOException {
            d dVar = d.this;
            if (dVar.f3760k) {
                throw new IOException("closed");
            }
            dVar.f3758i.writeByte((int) ((byte) i2));
            d.this.emitCompleteSegments();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) throws IOException {
            d dVar = d.this;
            if (!dVar.f3760k) {
                dVar.f3758i.write(bArr, i2, i3);
                d.this.emitCompleteSegments();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink write(ByteString byteString) {
        if (!this.f3760k) {
            this.f3758i.write(byteString);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeString(String str, int i2, int i3, Charset charset) {
        if (!this.f3760k) {
            this.f3758i.writeString(str, i2, i3, charset);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink writeUtf8(String str, int i2, int i3) {
        if (!this.f3760k) {
            this.f3758i.writeUtf8(str, i2, i3);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink write(byte[] bArr) {
        if (!this.f3760k) {
            this.f3758i.write(bArr);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink write(byte[] bArr, int i2, int i3) {
        if (!this.f3760k) {
            this.f3758i.write(bArr, i2, i3);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (!this.f3760k) {
            int iWrite = this.f3758i.write(byteBuffer);
            emitCompleteSegments();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink write(Source source, long j2) throws EOFException {
        while (j2 > 0) {
            long j3 = source.read(this.f3758i, j2);
            if (j3 != -1) {
                j2 -= j3;
                emitCompleteSegments();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }
}
