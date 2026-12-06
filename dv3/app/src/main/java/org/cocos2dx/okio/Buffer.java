package org.cocos2dx.okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    private static final byte[] DIGITS = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    static final int REPLACEMENT_CHARACTER = 65533;

    @Nullable
    f head;
    long size;

    public static final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        private f segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            this.segment = null;
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final long expandBuffer(int i2) {
            if (i2 <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i2);
            }
            if (i2 > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i2);
            }
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j2 = buffer.size;
            f fVarWritableSegment = buffer.writableSegment(i2);
            int i3 = 8192 - fVarWritableSegment.f3768c;
            fVarWritableSegment.f3768c = 8192;
            long j3 = i3;
            this.buffer.size = j2 + j3;
            this.segment = fVarWritableSegment;
            this.offset = j2;
            this.data = fVarWritableSegment.f3766a;
            this.start = 8192 - i3;
            this.end = 8192;
            return j3;
        }

        public final int next() {
            long j2 = this.offset;
            if (j2 != this.buffer.size) {
                return j2 == -1 ? seek(0L) : seek(j2 + ((long) (this.end - this.start)));
            }
            throw new IllegalStateException();
        }

        public final long resizeBuffer(long j2) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j3 = buffer.size;
            if (j2 <= j3) {
                if (j2 < 0) {
                    throw new IllegalArgumentException("newSize < 0: " + j2);
                }
                long j4 = j3 - j2;
                while (j4 > 0) {
                    Buffer buffer2 = this.buffer;
                    f fVar = buffer2.head.f3772g;
                    int i2 = fVar.f3768c;
                    long j5 = i2 - fVar.f3767b;
                    if (j5 > j4) {
                        fVar.f3768c = (int) (((long) i2) - j4);
                        break;
                    }
                    buffer2.head = fVar.b();
                    g.a(fVar);
                    j4 -= j5;
                }
                this.segment = null;
                this.offset = j2;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j2 > j3) {
                long j6 = j2 - j3;
                boolean z2 = true;
                while (j6 > 0) {
                    f fVarWritableSegment = this.buffer.writableSegment(1);
                    int iMin = (int) Math.min(j6, 8192 - fVarWritableSegment.f3768c);
                    int i3 = fVarWritableSegment.f3768c + iMin;
                    fVarWritableSegment.f3768c = i3;
                    j6 -= (long) iMin;
                    if (z2) {
                        this.segment = fVarWritableSegment;
                        this.offset = j3;
                        this.data = fVarWritableSegment.f3766a;
                        this.start = i3 - iMin;
                        this.end = i3;
                        z2 = false;
                    }
                }
            }
            this.buffer.size = j2;
            return j3;
        }

        public final int seek(long j2) {
            if (j2 >= -1) {
                Buffer buffer = this.buffer;
                long j3 = buffer.size;
                if (j2 <= j3) {
                    if (j2 == -1 || j2 == j3) {
                        this.segment = null;
                        this.offset = j2;
                        this.data = null;
                        this.start = -1;
                        this.end = -1;
                        return -1;
                    }
                    f fVar = buffer.head;
                    f fVarC = this.segment;
                    long j4 = 0;
                    if (fVarC != null) {
                        long j5 = this.offset - ((long) (this.start - fVarC.f3767b));
                        if (j5 > j2) {
                            j3 = j5;
                            fVarC = fVar;
                            fVar = fVarC;
                        } else {
                            j4 = j5;
                        }
                    } else {
                        fVarC = fVar;
                    }
                    if (j3 - j2 > j2 - j4) {
                        while (true) {
                            int i2 = fVarC.f3768c;
                            int i3 = fVarC.f3767b;
                            if (j2 < ((long) (i2 - i3)) + j4) {
                                break;
                            }
                            j4 += (long) (i2 - i3);
                            fVarC = fVarC.f3771f;
                        }
                    } else {
                        while (j3 > j2) {
                            fVar = fVar.f3772g;
                            j3 -= (long) (fVar.f3768c - fVar.f3767b);
                        }
                        fVarC = fVar;
                        j4 = j3;
                    }
                    if (this.readWrite && fVarC.f3769d) {
                        f fVarF = fVarC.f();
                        Buffer buffer2 = this.buffer;
                        if (buffer2.head == fVarC) {
                            buffer2.head = fVarF;
                        }
                        fVarC = fVarC.c(fVarF);
                        fVarC.f3772g.b();
                    }
                    this.segment = fVarC;
                    this.offset = j2;
                    this.data = fVarC.f3766a;
                    int i4 = fVarC.f3767b + ((int) (j2 - j4));
                    this.start = i4;
                    int i5 = fVarC.f3768c;
                    this.end = i5;
                    return i5 - i4;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j2), Long.valueOf(this.buffer.size)));
        }
    }

    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return Buffer.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i2) {
            Buffer.this.writeByte((int) ((byte) i2));
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
            Buffer.this.write(bArr, i2, i3);
        }
    }

    class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(Buffer.this.size, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            Buffer buffer = Buffer.this;
            if (buffer.size > 0) {
                return buffer.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return Buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            return Buffer.this.read(bArr, i2, i3);
        }
    }

    private ByteString digest(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            f fVar = this.head;
            if (fVar != null) {
                byte[] bArr = fVar.f3766a;
                int i2 = fVar.f3767b;
                messageDigest.update(bArr, i2, fVar.f3768c - i2);
                f fVar2 = this.head;
                while (true) {
                    fVar2 = fVar2.f3771f;
                    if (fVar2 == this.head) {
                        break;
                    }
                    byte[] bArr2 = fVar2.f3766a;
                    int i3 = fVar2.f3767b;
                    messageDigest.update(bArr2, i3, fVar2.f3768c - i3);
                }
            }
            return ByteString.of(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private ByteString hmac(String str, ByteString byteString) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            f fVar = this.head;
            if (fVar != null) {
                byte[] bArr = fVar.f3766a;
                int i2 = fVar.f3767b;
                mac.update(bArr, i2, fVar.f3768c - i2);
                f fVar2 = this.head;
                while (true) {
                    fVar2 = fVar2.f3771f;
                    if (fVar2 == this.head) {
                        break;
                    }
                    byte[] bArr2 = fVar2.f3766a;
                    int i3 = fVar2.f3767b;
                    mac.update(bArr2, i3, fVar2.f3768c - i3);
                }
            }
            return ByteString.of(mac.doFinal());
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource, org.cocos2dx.okio.BufferedSink
    public Buffer buffer() {
        return this;
    }

    public final void clear() {
        try {
            skip(this.size);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long j2 = this.size;
        if (j2 == 0) {
            return 0L;
        }
        f fVar = this.head.f3772g;
        int i2 = fVar.f3768c;
        return (i2 >= 8192 || !fVar.f3770e) ? j2 : j2 - ((long) (i2 - fVar.f3767b));
    }

    public final Buffer copyTo(OutputStream outputStream) {
        return copyTo(outputStream, 0L, this.size);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink emit() {
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer emitCompleteSegments() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        long j2 = this.size;
        if (j2 != buffer.size) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        f fVar = this.head;
        f fVar2 = buffer.head;
        int i2 = fVar.f3767b;
        int i3 = fVar2.f3767b;
        while (j3 < this.size) {
            long jMin = Math.min(fVar.f3768c - i2, fVar2.f3768c - i3);
            int i4 = 0;
            while (i4 < jMin) {
                int i5 = i2 + 1;
                int i6 = i3 + 1;
                if (fVar.f3766a[i2] != fVar2.f3766a[i3]) {
                    return false;
                }
                i4++;
                i2 = i5;
                i3 = i6;
            }
            if (i2 == fVar.f3768c) {
                fVar = fVar.f3771f;
                i2 = fVar.f3767b;
            }
            if (i3 == fVar2.f3768c) {
                fVar2 = fVar2.f3771f;
                i3 = fVar2.f3767b;
            }
            j3 += jMin;
        }
        return true;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean exhausted() {
        return this.size == 0;
    }

    @Override // org.cocos2dx.okio.BufferedSink, org.cocos2dx.okio.Sink, java.io.Flushable
    public void flush() {
    }

    public final byte getByte(long j2) {
        int i2;
        i.b(this.size, j2, 1L);
        long j3 = this.size;
        if (j3 - j2 <= j2) {
            long j4 = j2 - j3;
            f fVar = this.head;
            do {
                fVar = fVar.f3772g;
                int i3 = fVar.f3768c;
                i2 = fVar.f3767b;
                j4 += (long) (i3 - i2);
            } while (j4 < 0);
            return fVar.f3766a[i2 + ((int) j4)];
        }
        f fVar2 = this.head;
        while (true) {
            int i4 = fVar2.f3768c;
            int i5 = fVar2.f3767b;
            long j5 = i4 - i5;
            if (j2 < j5) {
                return fVar2.f3766a[i5 + ((int) j2)];
            }
            j2 -= j5;
            fVar2 = fVar2.f3771f;
        }
    }

    public int hashCode() {
        f fVar = this.head;
        if (fVar == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = fVar.f3768c;
            for (int i4 = fVar.f3767b; i4 < i3; i4++) {
                i2 = (i2 * 31) + fVar.f3766a[i4];
            }
            fVar = fVar.f3771f;
        } while (fVar != this.head);
        return i2;
    }

    public final ByteString hmacSha1(ByteString byteString) {
        return hmac("HmacSHA1", byteString);
    }

    public final ByteString hmacSha256(ByteString byteString) {
        return hmac("HmacSHA256", byteString);
    }

    public final ByteString hmacSha512(ByteString byteString) {
        return hmac("HmacSHA512", byteString);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(byte b2) {
        return indexOf(b2, 0L, Long.MAX_VALUE);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOfElement(ByteString byteString) {
        return indexOfElement(byteString, 0L);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public InputStream inputStream() {
        return new b();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final ByteString md5() {
        return digest("MD5");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public OutputStream outputStream() {
        return new a();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean rangeEquals(long j2, ByteString byteString) {
        return rangeEquals(j2, byteString, 0, byteString.size());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readAll(Sink sink) {
        long j2 = this.size;
        if (j2 > 0) {
            sink.write(this, j2);
        }
        return j2;
    }

    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe(new UnsafeCursor());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public byte readByte() {
        long j2 = this.size;
        if (j2 == 0) {
            throw new IllegalStateException("size == 0");
        }
        f fVar = this.head;
        int i2 = fVar.f3767b;
        int i3 = fVar.f3768c;
        int i4 = i2 + 1;
        byte b2 = fVar.f3766a[i2];
        this.size = j2 - 1;
        if (i4 == i3) {
            this.head = fVar.b();
            g.a(fVar);
        } else {
            fVar.f3767b = i4;
        }
        return b2;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public byte[] readByteArray() {
        try {
            return readByteArray(this.size);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public ByteString readByteString() {
        return new ByteString(readByteArray());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readDecimalLong() {
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i2 = 0;
        long j2 = -7;
        boolean z2 = false;
        long j3 = 0;
        boolean z3 = false;
        do {
            f fVar = this.head;
            byte[] bArr = fVar.f3766a;
            int i3 = fVar.f3767b;
            int i4 = fVar.f3768c;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                if (b2 >= 48 && b2 <= 57) {
                    int i5 = 48 - b2;
                    if (j3 < -922337203685477580L || (j3 == -922337203685477580L && i5 < j2)) {
                        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j3).writeByte((int) b2);
                        if (!z2) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j3 = (j3 * 10) + ((long) i5);
                } else {
                    if (b2 != 45 || i2 != 0) {
                        if (i2 != 0) {
                            z3 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b2));
                    }
                    j2--;
                    z2 = true;
                }
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.head = fVar.b();
                g.a(fVar);
            } else {
                fVar.f3767b = i3;
            }
            if (z3) {
                break;
            }
        } while (this.head != null);
        this.size -= (long) i2;
        return z2 ? j3 : -j3;
    }

    public final Buffer readFrom(InputStream inputStream) throws IOException {
        readFrom(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void readFully(Buffer buffer, long j2) throws EOFException {
        long j3 = this.size;
        if (j3 >= j2) {
            buffer.write(this, j2);
        } else {
            buffer.write(this, j3);
            throw new EOFException();
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readHexadecimalUnsignedLong() {
        int i2;
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        long j2 = 0;
        boolean z2 = false;
        do {
            f fVar = this.head;
            byte[] bArr = fVar.f3766a;
            int i4 = fVar.f3767b;
            int i5 = fVar.f3768c;
            while (i4 < i5) {
                byte b2 = bArr[i4];
                if (b2 >= 48 && b2 <= 57) {
                    i2 = b2 - 48;
                } else if (b2 >= 97 && b2 <= 102) {
                    i2 = b2 - 87;
                } else {
                    if (b2 < 65 || b2 > 70) {
                        if (i3 != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                    }
                    i2 = b2 - 55;
                }
                if (((-1152921504606846976L) & j2) != 0) {
                    throw new NumberFormatException("Number too large: " + new Buffer().writeHexadecimalUnsignedLong(j2).writeByte((int) b2).readUtf8());
                }
                j2 = (j2 << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.head = fVar.b();
                g.a(fVar);
            } else {
                fVar.f3767b = i4;
            }
            if (z2) {
                break;
            }
        } while (this.head != null);
        this.size -= (long) i3;
        return j2;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int readInt() {
        long j2 = this.size;
        if (j2 < 4) {
            throw new IllegalStateException("size < 4: " + this.size);
        }
        f fVar = this.head;
        int i2 = fVar.f3767b;
        int i3 = fVar.f3768c;
        if (i3 - i2 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = fVar.f3766a;
        int i4 = i2 + 3;
        int i5 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        int i6 = i2 + 4;
        int i7 = (bArr[i4] & 255) | i5;
        this.size = j2 - 4;
        if (i6 == i3) {
            this.head = fVar.b();
            g.a(fVar);
        } else {
            fVar.f3767b = i6;
        }
        return i7;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int readIntLe() {
        return i.c(readInt());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readLong() {
        long j2 = this.size;
        if (j2 < 8) {
            throw new IllegalStateException("size < 8: " + this.size);
        }
        f fVar = this.head;
        int i2 = fVar.f3767b;
        int i3 = fVar.f3768c;
        if (i3 - i2 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = fVar.f3766a;
        int i4 = i2 + 7;
        long j3 = ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8);
        int i5 = i2 + 8;
        long j4 = j3 | (((long) bArr[i4]) & 255);
        this.size = j2 - 8;
        if (i5 == i3) {
            this.head = fVar.b();
            g.a(fVar);
        } else {
            fVar.f3767b = i5;
        }
        return j4;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readLongLe() {
        return i.d(readLong());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public short readShort() {
        long j2 = this.size;
        if (j2 < 2) {
            throw new IllegalStateException("size < 2: " + this.size);
        }
        f fVar = this.head;
        int i2 = fVar.f3767b;
        int i3 = fVar.f3768c;
        if (i3 - i2 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = fVar.f3766a;
        int i4 = i2 + 1;
        int i5 = (bArr[i2] & 255) << 8;
        int i6 = i2 + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.size = j2 - 2;
        if (i6 == i3) {
            this.head = fVar.b();
            g.a(fVar);
        } else {
            fVar.f3767b = i6;
        }
        return (short) i7;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public short readShortLe() {
        return i.e(readShort());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readString(Charset charset) {
        try {
            return readString(this.size, charset);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public final UnsafeCursor readUnsafe() {
        return readUnsafe(new UnsafeCursor());
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8() {
        try {
            return readString(this.size, i.f3777a);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        int i2;
        int i3;
        int i4;
        if (this.size == 0) {
            throw new EOFException();
        }
        byte b2 = getByte(0L);
        if ((b2 & 128) == 0) {
            i2 = b2 & 127;
            i3 = 1;
            i4 = 0;
        } else if ((b2 & 224) == 192) {
            i2 = b2 & 31;
            i3 = 2;
            i4 = 128;
        } else if ((b2 & 240) == 224) {
            i2 = b2 & 15;
            i3 = 3;
            i4 = 2048;
        } else {
            if ((b2 & 248) != 240) {
                skip(1L);
                return REPLACEMENT_CHARACTER;
            }
            i2 = b2 & 7;
            i3 = 4;
            i4 = 65536;
        }
        long j2 = i3;
        if (this.size < j2) {
            throw new EOFException("size < " + i3 + ": " + this.size + " (to read code point prefixed 0x" + Integer.toHexString(b2) + ")");
        }
        for (int i5 = 1; i5 < i3; i5++) {
            long j3 = i5;
            byte b3 = getByte(j3);
            if ((b3 & 192) != 128) {
                skip(j3);
                return REPLACEMENT_CHARACTER;
            }
            i2 = (i2 << 6) | (b3 & 63);
        }
        skip(j2);
        if (i2 > 1114111) {
            return REPLACEMENT_CHARACTER;
        }
        return ((i2 < 55296 || i2 > 57343) && i2 >= i4) ? i2 : REPLACEMENT_CHARACTER;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    @Nullable
    public String readUtf8Line() {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(jIndexOf);
        }
        long j2 = this.size;
        if (j2 != 0) {
            return readUtf8(j2);
        }
        return null;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean request(long j2) {
        return this.size >= j2;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void require(long j2) throws EOFException {
        if (this.size < j2) {
            throw new EOFException();
        }
    }

    List<Integer> segmentSizes() {
        if (this.head == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        f fVar = this.head;
        arrayList.add(Integer.valueOf(fVar.f3768c - fVar.f3767b));
        f fVar2 = this.head;
        while (true) {
            fVar2 = fVar2.f3771f;
            if (fVar2 == this.head) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(fVar2.f3768c - fVar2.f3767b));
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int select(Options options) {
        int iSelectPrefix = selectPrefix(options, false);
        if (iSelectPrefix == -1) {
            return -1;
        }
        try {
            skip(options.byteStrings[iSelectPrefix].size());
            return iSelectPrefix;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    int selectPrefix(Options options, boolean z2) {
        int i2;
        int i3;
        f fVar;
        int i4;
        int i5;
        f fVar2 = this.head;
        int i6 = -2;
        if (fVar2 == null) {
            if (z2) {
                return -2;
            }
            return options.indexOf(ByteString.EMPTY);
        }
        byte[] bArr = fVar2.f3766a;
        int i7 = fVar2.f3767b;
        int i8 = fVar2.f3768c;
        int[] iArr = options.trie;
        f fVar3 = fVar2;
        int i9 = 0;
        int i10 = -1;
        loop0: while (true) {
            int i11 = i9 + 1;
            int i12 = iArr[i9];
            int i13 = i9 + 2;
            int i14 = iArr[i11];
            if (i14 != -1) {
                i10 = i14;
            }
            if (fVar3 == null) {
                break;
            }
            if (i12 >= 0) {
                int i15 = i7 + 1;
                int i16 = bArr[i7] & 255;
                int i17 = i13 + i12;
                while (i13 != i17) {
                    if (i16 == iArr[i13]) {
                        i2 = iArr[i13 + i12];
                        if (i15 == i8) {
                            fVar3 = fVar3.f3771f;
                            i3 = fVar3.f3767b;
                            bArr = fVar3.f3766a;
                            i8 = fVar3.f3768c;
                            if (fVar3 == fVar2) {
                                fVar3 = null;
                            }
                        } else {
                            i3 = i15;
                        }
                    } else {
                        i13++;
                    }
                }
                return i10;
            }
            int i18 = i13 + (i12 * (-1));
            while (true) {
                int i19 = i7 + 1;
                int i20 = i13 + 1;
                if ((bArr[i7] & 255) != iArr[i13]) {
                    return i10;
                }
                boolean z3 = i20 == i18;
                if (i19 == i8) {
                    f fVar4 = fVar3.f3771f;
                    i5 = fVar4.f3767b;
                    byte[] bArr2 = fVar4.f3766a;
                    i4 = fVar4.f3768c;
                    if (fVar4 != fVar2) {
                        fVar = fVar4;
                        bArr = bArr2;
                    } else {
                        if (!z3) {
                            break loop0;
                        }
                        bArr = bArr2;
                        fVar = null;
                    }
                } else {
                    fVar = fVar3;
                    i4 = i8;
                    i5 = i19;
                }
                if (z3) {
                    i2 = iArr[i20];
                    i3 = i5;
                    i8 = i4;
                    fVar3 = fVar;
                    break;
                }
                i7 = i5;
                i8 = i4;
                fVar3 = fVar;
                i13 = i20;
            }
            if (i2 >= 0) {
                return i2;
            }
            i9 = -i2;
            i7 = i3;
            i6 = -2;
        }
        return z2 ? i6 : i10;
    }

    public final ByteString sha1() {
        return digest("SHA-1");
    }

    public final ByteString sha256() {
        return digest("SHA-256");
    }

    public final ByteString sha512() {
        return digest("SHA-512");
    }

    public final long size() {
        return this.size;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void skip(long j2) throws EOFException {
        while (j2 > 0) {
            f fVar = this.head;
            if (fVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j2, fVar.f3768c - fVar.f3767b);
            long j3 = iMin;
            this.size -= j3;
            j2 -= j3;
            f fVar2 = this.head;
            int i2 = fVar2.f3767b + iMin;
            fVar2.f3767b = i2;
            if (i2 == fVar2.f3768c) {
                this.head = fVar2.b();
                g.a(fVar2);
            }
        }
    }

    public final ByteString snapshot() {
        long j2 = this.size;
        if (j2 <= 2147483647L) {
            return snapshot((int) j2);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.size);
    }

    @Override // org.cocos2dx.okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }

    public String toString() {
        return snapshot().toString();
    }

    f writableSegment(int i2) {
        if (i2 < 1 || i2 > 8192) {
            throw new IllegalArgumentException();
        }
        f fVar = this.head;
        if (fVar != null) {
            f fVar2 = fVar.f3772g;
            return (fVar2.f3768c + i2 > 8192 || !fVar2.f3770e) ? fVar2.c(g.b()) : fVar2;
        }
        f fVarB = g.b();
        this.head = fVarB;
        fVarB.f3772g = fVarB;
        fVarB.f3771f = fVarB;
        return fVarB;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public long writeAll(Source source) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = 0;
        while (true) {
            long j3 = source.read(this, 8192L);
            if (j3 == -1) {
                return j2;
            }
            j2 += j3;
        }
    }

    public final Buffer writeTo(OutputStream outputStream) {
        return writeTo(outputStream, this.size);
    }

    public Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.size == 0) {
            return buffer;
        }
        f fVarD = this.head.d();
        buffer.head = fVarD;
        fVarD.f3772g = fVarD;
        fVarD.f3771f = fVarD;
        f fVar = this.head;
        while (true) {
            fVar = fVar.f3771f;
            if (fVar == this.head) {
                buffer.size = this.size;
                return buffer;
            }
            buffer.head.f3772g.c(fVar.d());
        }
    }

    public final Buffer copyTo(OutputStream outputStream, long j2, long j3) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        i.b(this.size, j2, j3);
        if (j3 == 0) {
            return this;
        }
        f fVar = this.head;
        while (true) {
            int i2 = fVar.f3768c;
            int i3 = fVar.f3767b;
            if (j2 < i2 - i3) {
                break;
            }
            j2 -= (long) (i2 - i3);
            fVar = fVar.f3771f;
        }
        while (j3 > 0) {
            int i4 = (int) (((long) fVar.f3767b) + j2);
            int iMin = (int) Math.min(fVar.f3768c - i4, j3);
            outputStream.write(fVar.f3766a, i4, iMin);
            j3 -= (long) iMin;
            fVar = fVar.f3771f;
            j2 = 0;
        }
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(byte b2, long j2) {
        return indexOf(b2, j2, Long.MAX_VALUE);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOfElement(ByteString byteString, long j2) {
        int i2;
        int i3;
        long j3 = 0;
        if (j2 < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        f fVar = this.head;
        if (fVar == null) {
            return -1L;
        }
        long j4 = this.size;
        if (j4 - j2 < j2) {
            while (j4 > j2) {
                fVar = fVar.f3772g;
                j4 -= (long) (fVar.f3768c - fVar.f3767b);
            }
        } else {
            while (true) {
                long j5 = ((long) (fVar.f3768c - fVar.f3767b)) + j3;
                if (j5 >= j2) {
                    break;
                }
                fVar = fVar.f3771f;
                j3 = j5;
            }
            j4 = j3;
        }
        if (byteString.size() == 2) {
            byte b2 = byteString.getByte(0);
            byte b3 = byteString.getByte(1);
            while (j4 < this.size) {
                byte[] bArr = fVar.f3766a;
                i2 = (int) ((((long) fVar.f3767b) + j2) - j4);
                int i4 = fVar.f3768c;
                while (i2 < i4) {
                    byte b4 = bArr[i2];
                    if (b4 == b2 || b4 == b3) {
                        i3 = fVar.f3767b;
                        return ((long) (i2 - i3)) + j4;
                    }
                    i2++;
                }
                j4 += (long) (fVar.f3768c - fVar.f3767b);
                fVar = fVar.f3771f;
                j2 = j4;
            }
            return -1L;
        }
        byte[] bArrInternalArray = byteString.internalArray();
        while (j4 < this.size) {
            byte[] bArr2 = fVar.f3766a;
            i2 = (int) ((((long) fVar.f3767b) + j2) - j4);
            int i5 = fVar.f3768c;
            while (i2 < i5) {
                byte b5 = bArr2[i2];
                for (byte b6 : bArrInternalArray) {
                    if (b5 == b6) {
                        i3 = fVar.f3767b;
                        return ((long) (i2 - i3)) + j4;
                    }
                }
                i2++;
            }
            j4 += (long) (fVar.f3768c - fVar.f3767b);
            fVar = fVar.f3771f;
            j2 = j4;
        }
        return -1L;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean rangeEquals(long j2, ByteString byteString, int i2, int i3) {
        if (j2 < 0 || i2 < 0 || i3 < 0 || this.size - j2 < i3 || byteString.size() - i2 < i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (getByte(((long) i4) + j2) != byteString.getByte(i2 + i4)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int read(byte[] bArr, int i2, int i3) {
        i.b(bArr.length, i2, i3);
        f fVar = this.head;
        if (fVar == null) {
            return -1;
        }
        int iMin = Math.min(i3, fVar.f3768c - fVar.f3767b);
        System.arraycopy(fVar.f3766a, fVar.f3767b, bArr, i2, iMin);
        int i4 = fVar.f3767b + iMin;
        fVar.f3767b = i4;
        this.size -= (long) iMin;
        if (i4 == fVar.f3768c) {
            this.head = fVar.b();
            g.a(fVar);
        }
        return iMin;
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = true;
        return unsafeCursor;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public ByteString readByteString(long j2) {
        return new ByteString(readByteArray(j2));
    }

    public final Buffer readFrom(InputStream inputStream, long j2) throws IOException {
        if (j2 >= 0) {
            readFrom(inputStream, j2, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    public final UnsafeCursor readUnsafe(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = false;
        return unsafeCursor;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8LineStrict(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j2);
        }
        long j3 = j2 != Long.MAX_VALUE ? j2 + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j3);
        if (jIndexOf != -1) {
            return readUtf8Line(jIndexOf);
        }
        if (j3 < size() && getByte(j3 - 1) == 13 && getByte(j3) == 10) {
            return readUtf8Line(j3);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j2) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeByte(int i2) {
        f fVarWritableSegment = writableSegment(1);
        byte[] bArr = fVarWritableSegment.f3766a;
        int i3 = fVarWritableSegment.f3768c;
        fVarWritableSegment.f3768c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.size++;
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeDecimalLong(long j2) {
        boolean z2;
        if (j2 == 0) {
            return writeByte(48);
        }
        int i2 = 1;
        if (j2 < 0) {
            j2 = -j2;
            if (j2 < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (j2 < 100000000) {
            if (j2 < 10000) {
                if (j2 >= 100) {
                    i2 = j2 < 1000 ? 3 : 4;
                } else if (j2 >= 10) {
                    i2 = 2;
                }
            } else if (j2 < 1000000) {
                i2 = j2 < 100000 ? 5 : 6;
            } else {
                i2 = j2 < 10000000 ? 7 : 8;
            }
        } else if (j2 < 1000000000000L) {
            if (j2 < 10000000000L) {
                i2 = j2 < 1000000000 ? 9 : 10;
            } else {
                i2 = j2 < 100000000000L ? 11 : 12;
            }
        } else if (j2 < 1000000000000000L) {
            if (j2 < 10000000000000L) {
                i2 = 13;
            } else {
                i2 = j2 < 100000000000000L ? 14 : 15;
            }
        } else if (j2 < 100000000000000000L) {
            i2 = j2 < 10000000000000000L ? 16 : 17;
        } else {
            i2 = j2 < 1000000000000000000L ? 18 : 19;
        }
        if (z2) {
            i2++;
        }
        f fVarWritableSegment = writableSegment(i2);
        byte[] bArr = fVarWritableSegment.f3766a;
        int i3 = fVarWritableSegment.f3768c + i2;
        while (j2 != 0) {
            i3--;
            bArr[i3] = DIGITS[(int) (j2 % 10)];
            j2 /= 10;
        }
        if (z2) {
            bArr[i3 - 1] = 45;
        }
        fVarWritableSegment.f3768c += i2;
        this.size += (long) i2;
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeHexadecimalUnsignedLong(long j2) {
        if (j2 == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        f fVarWritableSegment = writableSegment(iNumberOfTrailingZeros);
        byte[] bArr = fVarWritableSegment.f3766a;
        int i2 = fVarWritableSegment.f3768c;
        for (int i3 = (i2 + iNumberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = DIGITS[(int) (15 & j2)];
            j2 >>>= 4;
        }
        fVarWritableSegment.f3768c += iNumberOfTrailingZeros;
        this.size += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeInt(int i2) {
        f fVarWritableSegment = writableSegment(4);
        byte[] bArr = fVarWritableSegment.f3766a;
        int i3 = fVarWritableSegment.f3768c;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        fVarWritableSegment.f3768c = i3 + 4;
        this.size += 4;
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeIntLe(int i2) {
        return writeInt(i.c(i2));
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeLong(long j2) {
        f fVarWritableSegment = writableSegment(8);
        byte[] bArr = fVarWritableSegment.f3766a;
        int i2 = fVarWritableSegment.f3768c;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        bArr[i2 + 1] = (byte) ((j2 >>> 48) & 255);
        bArr[i2 + 2] = (byte) ((j2 >>> 40) & 255);
        bArr[i2 + 3] = (byte) ((j2 >>> 32) & 255);
        bArr[i2 + 4] = (byte) ((j2 >>> 24) & 255);
        bArr[i2 + 5] = (byte) ((j2 >>> 16) & 255);
        bArr[i2 + 6] = (byte) ((j2 >>> 8) & 255);
        bArr[i2 + 7] = (byte) (j2 & 255);
        fVarWritableSegment.f3768c = i2 + 8;
        this.size += 8;
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeLongLe(long j2) {
        return writeLong(i.d(j2));
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeShort(int i2) {
        f fVarWritableSegment = writableSegment(2);
        byte[] bArr = fVarWritableSegment.f3766a;
        int i3 = fVarWritableSegment.f3768c;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i2 & 255);
        fVarWritableSegment.f3768c = i3 + 2;
        this.size += 2;
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeShortLe(int i2) {
        return writeShort((int) i.e((short) i2));
    }

    public final Buffer writeTo(OutputStream outputStream, long j2) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        i.b(this.size, 0L, j2);
        f fVar = this.head;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, fVar.f3768c - fVar.f3767b);
            outputStream.write(fVar.f3766a, fVar.f3767b, iMin);
            int i2 = fVar.f3767b + iMin;
            fVar.f3767b = i2;
            long j3 = iMin;
            this.size -= j3;
            j2 -= j3;
            if (i2 == fVar.f3768c) {
                f fVarB = fVar.b();
                this.head = fVarB;
                g.a(fVar);
                fVar = fVarB;
            }
        }
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeUtf8CodePoint(int i2) {
        if (i2 < 128) {
            writeByte(i2);
        } else if (i2 < 2048) {
            writeByte((i2 >> 6) | 192);
            writeByte((i2 & 63) | 128);
        } else if (i2 < 65536) {
            if (i2 < 55296 || i2 > 57343) {
                writeByte((i2 >> 12) | 224);
                writeByte(((i2 >> 6) & 63) | 128);
                writeByte((i2 & 63) | 128);
            } else {
                writeByte(63);
            }
        } else {
            if (i2 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i2));
            }
            writeByte((i2 >> 18) | 240);
            writeByte(((i2 >> 12) & 63) | 128);
            writeByte(((i2 >> 6) & 63) | 128);
            writeByte((i2 & 63) | 128);
        }
        return this;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(byte b2, long j2, long j3) {
        f fVar;
        long j4 = 0;
        if (j2 >= 0 && j3 >= j2) {
            long j5 = this.size;
            long j6 = j3 > j5 ? j5 : j3;
            if (j2 == j6 || (fVar = this.head) == null) {
                return -1L;
            }
            if (j5 - j2 < j2) {
                while (j5 > j2) {
                    fVar = fVar.f3772g;
                    j5 -= (long) (fVar.f3768c - fVar.f3767b);
                }
            } else {
                while (true) {
                    long j7 = ((long) (fVar.f3768c - fVar.f3767b)) + j4;
                    if (j7 >= j2) {
                        break;
                    }
                    fVar = fVar.f3771f;
                    j4 = j7;
                }
                j5 = j4;
            }
            long j8 = j2;
            while (j5 < j6) {
                byte[] bArr = fVar.f3766a;
                int iMin = (int) Math.min(fVar.f3768c, (((long) fVar.f3767b) + j6) - j5);
                for (int i2 = (int) ((((long) fVar.f3767b) + j8) - j5); i2 < iMin; i2++) {
                    if (bArr[i2] == b2) {
                        return ((long) (i2 - fVar.f3767b)) + j5;
                    }
                }
                j5 += (long) (fVar.f3768c - fVar.f3767b);
                fVar = fVar.f3771f;
                j8 = j5;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.size), Long.valueOf(j2), Long.valueOf(j3)));
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public byte[] readByteArray(long j2) throws EOFException {
        i.b(this.size, 0L, j2);
        if (j2 <= 2147483647L) {
            byte[] bArr = new byte[(int) j2];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readString(long j2, Charset charset) {
        i.b(this.size, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        if (j2 == 0) {
            return "";
        }
        f fVar = this.head;
        int i2 = fVar.f3767b;
        if (((long) i2) + j2 > fVar.f3768c) {
            return new String(readByteArray(j2), charset);
        }
        String str = new String(fVar.f3766a, i2, (int) j2, charset);
        int i3 = (int) (((long) fVar.f3767b) + j2);
        fVar.f3767b = i3;
        this.size -= j2;
        if (i3 == fVar.f3768c) {
            this.head = fVar.b();
            g.a(fVar);
        }
        return str;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8(long j2) {
        return readString(j2, i.f3777a);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeString(String str, Charset charset) {
        return writeString(str, 0, str.length(), charset);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeUtf8(String str) {
        return writeUtf8(str, 0, str.length());
    }

    private void readFrom(InputStream inputStream, long j2, boolean z2) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j2 <= 0 && !z2) {
                return;
            }
            f fVarWritableSegment = writableSegment(1);
            int i2 = inputStream.read(fVarWritableSegment.f3766a, fVarWritableSegment.f3768c, (int) Math.min(j2, 8192 - fVarWritableSegment.f3768c));
            if (i2 == -1) {
                if (!z2) {
                    throw new EOFException();
                }
                return;
            } else {
                fVarWritableSegment.f3768c += i2;
                long j3 = i2;
                this.size += j3;
                j2 -= j3;
            }
        }
    }

    String readUtf8Line(long j2) throws EOFException {
        if (j2 > 0) {
            long j3 = j2 - 1;
            if (getByte(j3) == 13) {
                String utf8 = readUtf8(j3);
                skip(2L);
                return utf8;
            }
        }
        String utf9 = readUtf8(j2);
        skip(1L);
        return utf9;
    }

    public final ByteString snapshot(int i2) {
        if (i2 == 0) {
            return ByteString.EMPTY;
        }
        return new h(this, i2);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer write(ByteString byteString) {
        if (byteString != null) {
            byteString.write(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeString(String str, int i2, int i3, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i2 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i2);
        }
        if (i3 >= i2) {
            if (i3 <= str.length()) {
                if (charset != null) {
                    if (charset.equals(i.f3777a)) {
                        return writeUtf8(str, i2, i3);
                    }
                    byte[] bytes = str.substring(i2, i3).getBytes(charset);
                    return write(bytes, 0, bytes.length);
                }
                throw new IllegalArgumentException("charset == null");
            }
            throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer writeUtf8(String str, int i2, int i3) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i2);
        }
        if (i3 >= i2) {
            if (i3 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
            }
            while (i2 < i3) {
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    f fVarWritableSegment = writableSegment(1);
                    byte[] bArr = fVarWritableSegment.f3766a;
                    int i4 = fVarWritableSegment.f3768c - i2;
                    int iMin = Math.min(i3, 8192 - i4);
                    int i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) cCharAt;
                    while (i5 < iMin) {
                        char cCharAt2 = str.charAt(i5);
                        if (cCharAt2 >= 128) {
                            break;
                        }
                        bArr[i5 + i4] = (byte) cCharAt2;
                        i5++;
                    }
                    int i6 = fVarWritableSegment.f3768c;
                    int i7 = (i4 + i5) - i6;
                    fVarWritableSegment.f3768c = i6 + i7;
                    this.size += (long) i7;
                    i2 = i5;
                } else {
                    if (cCharAt < 2048) {
                        writeByte((cCharAt >> 6) | 192);
                        writeByte((cCharAt & '?') | 128);
                    } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                        int i8 = i2 + 1;
                        char cCharAt3 = i8 < i3 ? str.charAt(i8) : (char) 0;
                        if (cCharAt <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i9 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            writeByte((i9 >> 18) | 240);
                            writeByte(((i9 >> 12) & 63) | 128);
                            writeByte(((i9 >> 6) & 63) | 128);
                            writeByte((i9 & 63) | 128);
                            i2 += 2;
                        } else {
                            writeByte(63);
                            i2 = i8;
                        }
                    } else {
                        writeByte((cCharAt >> '\f') | 224);
                        writeByte(((cCharAt >> 6) & 63) | 128);
                        writeByte((cCharAt & '?') | 128);
                    }
                    i2++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
    }

    private boolean rangeEquals(f fVar, int i2, ByteString byteString, int i3, int i4) {
        int i5 = fVar.f3768c;
        byte[] bArr = fVar.f3766a;
        while (i3 < i4) {
            if (i2 == i5) {
                fVar = fVar.f3771f;
                byte[] bArr2 = fVar.f3766a;
                bArr = bArr2;
                i2 = fVar.f3767b;
                i5 = fVar.f3768c;
            }
            if (bArr[i2] != byteString.getByte(i3)) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int i3 = read(bArr, i2, bArr.length - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public Buffer write(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            long j2 = i3;
            i.b(bArr.length, i2, j2);
            int i4 = i3 + i2;
            while (i2 < i4) {
                f fVarWritableSegment = writableSegment(1);
                int iMin = Math.min(i4 - i2, 8192 - fVarWritableSegment.f3768c);
                System.arraycopy(bArr, i2, fVarWritableSegment.f3766a, fVarWritableSegment.f3768c, iMin);
                i2 += iMin;
                fVarWritableSegment.f3768c += iMin;
            }
            this.size += j2;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final Buffer copyTo(Buffer buffer, long j2, long j3) {
        if (buffer != null) {
            i.b(this.size, j2, j3);
            if (j3 == 0) {
                return this;
            }
            buffer.size += j3;
            f fVar = this.head;
            while (true) {
                int i2 = fVar.f3768c;
                int i3 = fVar.f3767b;
                if (j2 < i2 - i3) {
                    break;
                }
                j2 -= (long) (i2 - i3);
                fVar = fVar.f3771f;
            }
            while (j3 > 0) {
                f fVarD = fVar.d();
                int i4 = (int) (((long) fVarD.f3767b) + j2);
                fVarD.f3767b = i4;
                fVarD.f3768c = Math.min(i4 + ((int) j3), fVarD.f3768c);
                f fVar2 = buffer.head;
                if (fVar2 == null) {
                    fVarD.f3772g = fVarD;
                    fVarD.f3771f = fVarD;
                    buffer.head = fVarD;
                } else {
                    fVar2.f3772g.c(fVarD);
                }
                j3 -= (long) (fVarD.f3768c - fVarD.f3767b);
                fVar = fVar.f3771f;
                j2 = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        f fVar = this.head;
        if (fVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), fVar.f3768c - fVar.f3767b);
        byteBuffer.put(fVar.f3766a, fVar.f3767b, iMin);
        int i2 = fVar.f3767b + iMin;
        fVar.f3767b = i2;
        this.size -= (long) iMin;
        if (i2 == fVar.f3768c) {
            this.head = fVar.b();
            g.a(fVar);
        }
        return iMin;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i2 = iRemaining;
            while (i2 > 0) {
                f fVarWritableSegment = writableSegment(1);
                int iMin = Math.min(i2, 8192 - fVarWritableSegment.f3768c);
                byteBuffer.get(fVarWritableSegment.f3766a, fVarWritableSegment.f3768c, iMin);
                i2 -= iMin;
                fVarWritableSegment.f3768c += iMin;
            }
            this.size += (long) iRemaining;
            return iRemaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(ByteString byteString) {
        return indexOf(byteString, 0L);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(ByteString byteString, long j2) {
        if (byteString.size() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j3 = 0;
        if (j2 >= 0) {
            f fVar = this.head;
            long j4 = -1;
            if (fVar == null) {
                return -1L;
            }
            long j5 = this.size;
            if (j5 - j2 < j2) {
                while (j5 > j2) {
                    fVar = fVar.f3772g;
                    j5 -= (long) (fVar.f3768c - fVar.f3767b);
                }
            } else {
                while (true) {
                    long j6 = ((long) (fVar.f3768c - fVar.f3767b)) + j3;
                    if (j6 >= j2) {
                        break;
                    }
                    fVar = fVar.f3771f;
                    j3 = j6;
                }
                j5 = j3;
            }
            byte b2 = byteString.getByte(0);
            int size = byteString.size();
            long j7 = 1 + (this.size - ((long) size));
            long j8 = j2;
            f fVar2 = fVar;
            long j9 = j5;
            while (j9 < j7) {
                byte[] bArr = fVar2.f3766a;
                int iMin = (int) Math.min(fVar2.f3768c, (((long) fVar2.f3767b) + j7) - j9);
                int i2 = (int) ((((long) fVar2.f3767b) + j8) - j9);
                while (i2 < iMin) {
                    if (bArr[i2] == b2) {
                        if (rangeEquals(fVar2, i2 + 1, byteString, 1, size)) {
                            return ((long) (i2 - fVar2.f3767b)) + j9;
                        }
                    }
                    i2++;
                    bArr = bArr;
                }
                j9 += (long) (fVar2.f3768c - fVar2.f3767b);
                fVar2 = fVar2.f3771f;
                j8 = j9;
                j4 = -1;
            }
            return j4;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    @Override // org.cocos2dx.okio.Source
    public long read(Buffer buffer, long j2) {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 >= 0) {
            long j3 = this.size;
            if (j3 == 0) {
                return -1L;
            }
            if (j2 > j3) {
                j2 = j3;
            }
            buffer.write(this, j2);
            return j2;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    @Override // org.cocos2dx.okio.BufferedSink
    public BufferedSink write(Source source, long j2) throws EOFException {
        while (j2 > 0) {
            long j3 = source.read(this, j2);
            if (j3 == -1) {
                throw new EOFException();
            }
            j2 -= j3;
        }
        return this;
    }

    @Override // org.cocos2dx.okio.Sink
    public void write(Buffer buffer, long j2) {
        if (buffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (buffer != this) {
            i.b(buffer.size, 0L, j2);
            while (j2 > 0) {
                f fVar = buffer.head;
                if (j2 < fVar.f3768c - fVar.f3767b) {
                    f fVar2 = this.head;
                    f fVar3 = fVar2 != null ? fVar2.f3772g : null;
                    if (fVar3 != null && fVar3.f3770e) {
                        if ((((long) fVar3.f3768c) + j2) - ((long) (fVar3.f3769d ? 0 : fVar3.f3767b)) <= 8192) {
                            fVar.g(fVar3, (int) j2);
                            buffer.size -= j2;
                            this.size += j2;
                            return;
                        }
                    }
                    buffer.head = fVar.e((int) j2);
                }
                f fVar4 = buffer.head;
                long j3 = fVar4.f3768c - fVar4.f3767b;
                buffer.head = fVar4.b();
                f fVar5 = this.head;
                if (fVar5 == null) {
                    this.head = fVar4;
                    fVar4.f3772g = fVar4;
                    fVar4.f3771f = fVar4;
                } else {
                    fVar5.f3772g.c(fVar4).a();
                }
                buffer.size -= j3;
                this.size += j3;
                j2 -= j3;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
