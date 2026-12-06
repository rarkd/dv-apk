package org.cocos2dx.okhttp3.internal.ws;

import java.io.IOException;
import java.util.Random;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Sink;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f3726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Random f3727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final BufferedSink f3728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Buffer f3729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f3730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Buffer f3731f = new Buffer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C0025a f3732g = new C0025a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f3733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f3734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Buffer.UnsafeCursor f3735j;

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.internal.ws.a$a, reason: collision with other inner class name */
    final class C0025a implements Sink {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3736i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f3737j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f3738k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f3739l;

        C0025a() {
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f3739l) {
                throw new IOException("closed");
            }
            a aVar = a.this;
            aVar.d(this.f3736i, aVar.f3731f.size(), this.f3738k, true);
            this.f3739l = true;
            a.this.f3733h = false;
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (this.f3739l) {
                throw new IOException("closed");
            }
            a aVar = a.this;
            aVar.d(this.f3736i, aVar.f3731f.size(), this.f3738k, false);
            this.f3738k = false;
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return a.this.f3728c.timeout();
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) throws IOException {
            if (this.f3739l) {
                throw new IOException("closed");
            }
            a.this.f3731f.write(buffer, j2);
            boolean z2 = this.f3738k && this.f3737j != -1 && a.this.f3731f.size() > this.f3737j - 8192;
            long jCompleteSegmentByteCount = a.this.f3731f.completeSegmentByteCount();
            if (jCompleteSegmentByteCount <= 0 || z2) {
                return;
            }
            a.this.d(this.f3736i, jCompleteSegmentByteCount, this.f3738k, false);
            this.f3738k = false;
        }
    }

    a(boolean z2, BufferedSink bufferedSink, Random random) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.f3726a = z2;
        this.f3728c = bufferedSink;
        this.f3729d = bufferedSink.buffer();
        this.f3727b = random;
        this.f3734i = z2 ? new byte[4] : null;
        this.f3735j = z2 ? new Buffer.UnsafeCursor() : null;
    }

    private void c(int i2, ByteString byteString) throws IOException {
        if (this.f3730e) {
            throw new IOException("closed");
        }
        int size = byteString.size();
        if (size > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f3729d.writeByte(i2 | 128);
        if (this.f3726a) {
            this.f3729d.writeByte(size | 128);
            this.f3727b.nextBytes(this.f3734i);
            this.f3729d.write(this.f3734i);
            if (size > 0) {
                long size2 = this.f3729d.size();
                this.f3729d.write(byteString);
                this.f3729d.readAndWriteUnsafe(this.f3735j);
                this.f3735j.seek(size2);
                WebSocketProtocol.toggleMask(this.f3735j, this.f3734i);
                this.f3735j.close();
            }
        } else {
            this.f3729d.writeByte(size);
            this.f3729d.write(byteString);
        }
        this.f3728c.flush();
    }

    Sink a(int i2, long j2) {
        if (this.f3733h) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.f3733h = true;
        C0025a c0025a = this.f3732g;
        c0025a.f3736i = i2;
        c0025a.f3737j = j2;
        c0025a.f3738k = true;
        c0025a.f3739l = false;
        return c0025a;
    }

    void b(int i2, ByteString byteString) {
        ByteString byteString2 = ByteString.EMPTY;
        if (i2 != 0 || byteString != null) {
            if (i2 != 0) {
                WebSocketProtocol.validateCloseCode(i2);
            }
            Buffer buffer = new Buffer();
            buffer.writeShort(i2);
            if (byteString != null) {
                buffer.write(byteString);
            }
            byteString2 = buffer.readByteString();
        }
        try {
            c(8, byteString2);
        } finally {
            this.f3730e = true;
        }
    }

    void d(int i2, long j2, boolean z2, boolean z3) throws IOException {
        if (this.f3730e) {
            throw new IOException("closed");
        }
        if (!z2) {
            i2 = 0;
        }
        if (z3) {
            i2 |= 128;
        }
        this.f3729d.writeByte(i2);
        int i3 = this.f3726a ? 128 : 0;
        if (j2 <= 125) {
            this.f3729d.writeByte(((int) j2) | i3);
        } else if (j2 <= 65535) {
            this.f3729d.writeByte(i3 | 126);
            this.f3729d.writeShort((int) j2);
        } else {
            this.f3729d.writeByte(i3 | 127);
            this.f3729d.writeLong(j2);
        }
        if (this.f3726a) {
            this.f3727b.nextBytes(this.f3734i);
            this.f3729d.write(this.f3734i);
            if (j2 > 0) {
                long size = this.f3729d.size();
                this.f3729d.write(this.f3731f, j2);
                this.f3729d.readAndWriteUnsafe(this.f3735j);
                this.f3735j.seek(size);
                WebSocketProtocol.toggleMask(this.f3735j, this.f3734i);
                this.f3735j.close();
            }
        } else {
            this.f3729d.write(this.f3731f, j2);
        }
        this.f3728c.emit();
    }

    void e(ByteString byteString) throws IOException {
        c(9, byteString);
    }

    void f(ByteString byteString) throws IOException {
        c(10, byteString);
    }
}
