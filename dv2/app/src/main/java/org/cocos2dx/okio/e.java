package org.cocos2dx.okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
final class e implements BufferedSource {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Buffer f3762i = new Buffer();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Source f3763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f3764k;

    e(Source source) {
        if (source == null) {
            throw new NullPointerException("source == null");
        }
        this.f3763j = source;
    }

    @Override // org.cocos2dx.okio.BufferedSource, org.cocos2dx.okio.BufferedSink
    public Buffer buffer() {
        return this.f3762i;
    }

    @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f3764k) {
            return;
        }
        this.f3764k = true;
        this.f3763j.close();
        this.f3762i.clear();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean exhausted() {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        return this.f3762i.exhausted() && this.f3763j.read(this.f3762i, 8192L) == -1;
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
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f3764k;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean rangeEquals(long j2, ByteString byteString) {
        return rangeEquals(j2, byteString, 0, byteString.size());
    }

    @Override // org.cocos2dx.okio.Source
    public long read(Buffer buffer, long j2) {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        Buffer buffer2 = this.f3762i;
        if (buffer2.size == 0 && this.f3763j.read(buffer2, 8192L) == -1) {
            return -1L;
        }
        return this.f3762i.read(buffer, Math.min(j2, this.f3762i.size));
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readAll(Sink sink) {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j2 = 0;
        while (this.f3763j.read(this.f3762i, 8192L) != -1) {
            long jCompleteSegmentByteCount = this.f3762i.completeSegmentByteCount();
            if (jCompleteSegmentByteCount > 0) {
                j2 += jCompleteSegmentByteCount;
                sink.write(this.f3762i, jCompleteSegmentByteCount);
            }
        }
        if (this.f3762i.size() <= 0) {
            return j2;
        }
        long size = j2 + this.f3762i.size();
        Buffer buffer = this.f3762i;
        sink.write(buffer, buffer.size());
        return size;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public byte readByte() throws EOFException {
        require(1L);
        return this.f3762i.readByte();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public byte[] readByteArray() {
        this.f3762i.writeAll(this.f3763j);
        return this.f3762i.readByteArray();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public ByteString readByteString() {
        this.f3762i.writeAll(this.f3763j);
        return this.f3762i.readByteString();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readDecimalLong() throws EOFException {
        require(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (!request(i3)) {
                break;
            }
            byte b2 = this.f3762i.getByte(i2);
            if ((b2 < 48 || b2 > 57) && !(i2 == 0 && b2 == 45)) {
                if (i2 != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(b2)));
            }
            i2 = i3;
        }
        return this.f3762i.readDecimalLong();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        try {
            require(bArr.length);
            this.f3762i.readFully(bArr);
        } catch (EOFException e2) {
            int i2 = 0;
            while (true) {
                Buffer buffer = this.f3762i;
                long j2 = buffer.size;
                if (j2 <= 0) {
                    throw e2;
                }
                int i3 = buffer.read(bArr, i2, (int) j2);
                if (i3 == -1) {
                    throw new AssertionError();
                }
                i2 += i3;
            }
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readHexadecimalUnsignedLong() throws EOFException {
        require(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (!request(i3)) {
                break;
            }
            byte b2 = this.f3762i.getByte(i2);
            if ((b2 < 48 || b2 > 57) && ((b2 < 97 || b2 > 102) && (b2 < 65 || b2 > 70))) {
                if (i2 != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(b2)));
            }
            i2 = i3;
        }
        return this.f3762i.readHexadecimalUnsignedLong();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int readInt() throws EOFException {
        require(4L);
        return this.f3762i.readInt();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int readIntLe() throws EOFException {
        require(4L);
        return this.f3762i.readIntLe();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readLong() throws EOFException {
        require(8L);
        return this.f3762i.readLong();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long readLongLe() throws EOFException {
        require(8L);
        return this.f3762i.readLongLe();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public short readShort() throws EOFException {
        require(2L);
        return this.f3762i.readShort();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public short readShortLe() throws EOFException {
        require(2L);
        return this.f3762i.readShortLe();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readString(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.f3762i.writeAll(this.f3763j);
        return this.f3762i.readString(charset);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8() {
        this.f3762i.writeAll(this.f3763j);
        return this.f3762i.readUtf8();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        require(1L);
        byte b2 = this.f3762i.getByte(0L);
        if ((b2 & 224) == 192) {
            require(2L);
        } else if ((b2 & 240) == 224) {
            require(3L);
        } else if ((b2 & 248) == 240) {
            require(4L);
        }
        return this.f3762i.readUtf8CodePoint();
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8Line() {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return this.f3762i.readUtf8Line(jIndexOf);
        }
        long j2 = this.f3762i.size;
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
        Buffer buffer;
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        do {
            buffer = this.f3762i;
            if (buffer.size >= j2) {
                return true;
            }
        } while (this.f3763j.read(buffer, 8192L) != -1);
        return false;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void require(long j2) throws EOFException {
        if (!request(j2)) {
            throw new EOFException();
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int select(Options options) throws EOFException {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        do {
            int iSelectPrefix = this.f3762i.selectPrefix(options, true);
            if (iSelectPrefix == -1) {
                return -1;
            }
            if (iSelectPrefix != -2) {
                this.f3762i.skip(options.byteStrings[iSelectPrefix].size());
                return iSelectPrefix;
            }
        } while (this.f3763j.read(this.f3762i, 8192L) != -1);
        return -1;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void skip(long j2) throws EOFException {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        while (j2 > 0) {
            Buffer buffer = this.f3762i;
            if (buffer.size == 0 && this.f3763j.read(buffer, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j2, this.f3762i.size());
            this.f3762i.skip(jMin);
            j2 -= jMin;
        }
    }

    @Override // org.cocos2dx.okio.Source
    public Timeout timeout() {
        return this.f3763j.timeout();
    }

    public String toString() {
        return "buffer(" + this.f3763j + ")";
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(byte b2, long j2) {
        return indexOf(b2, j2, Long.MAX_VALUE);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOfElement(ByteString byteString, long j2) {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jIndexOfElement = this.f3762i.indexOfElement(byteString, j2);
            if (jIndexOfElement != -1) {
                return jIndexOfElement;
            }
            Buffer buffer = this.f3762i;
            long j3 = buffer.size;
            if (this.f3763j.read(buffer, 8192L) == -1) {
                return -1L;
            }
            j2 = Math.max(j2, j3);
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public boolean rangeEquals(long j2, ByteString byteString, int i2, int i3) {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        if (j2 < 0 || i2 < 0 || i3 < 0 || byteString.size() - i2 < i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            long j3 = ((long) i4) + j2;
            if (!request(1 + j3) || this.f3762i.getByte(j3) != byteString.getByte(i2 + i4)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8LineStrict(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j2);
        }
        long j3 = j2 == Long.MAX_VALUE ? Long.MAX_VALUE : j2 + 1;
        long jIndexOf = indexOf((byte) 10, 0L, j3);
        if (jIndexOf != -1) {
            return this.f3762i.readUtf8Line(jIndexOf);
        }
        if (j3 < Long.MAX_VALUE && request(j3) && this.f3762i.getByte(j3 - 1) == 13 && request(1 + j3) && this.f3762i.getByte(j3) == 10) {
            return this.f3762i.readUtf8Line(j3);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = this.f3762i;
        buffer2.copyTo(buffer, 0L, Math.min(32L, buffer2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f3762i.size(), j2) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(byte b2, long j2, long j3) {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        if (j2 < 0 || j3 < j2) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j2), Long.valueOf(j3)));
        }
        while (j2 < j3) {
            long jIndexOf = this.f3762i.indexOf(b2, j2, j3);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            Buffer buffer = this.f3762i;
            long j4 = buffer.size;
            if (j4 >= j3 || this.f3763j.read(buffer, 8192L) == -1) {
                break;
            }
            j2 = Math.max(j2, j4);
        }
        return -1L;
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public byte[] readByteArray(long j2) throws EOFException {
        require(j2);
        return this.f3762i.readByteArray(j2);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public ByteString readByteString(long j2) throws EOFException {
        require(j2);
        return this.f3762i.readByteString(j2);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readUtf8(long j2) throws EOFException {
        require(j2);
        return this.f3762i.readUtf8(j2);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public String readString(long j2, Charset charset) throws EOFException {
        require(j2);
        if (charset != null) {
            return this.f3762i.readString(j2, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            e eVar = e.this;
            if (eVar.f3764k) {
                throw new IOException("closed");
            }
            return (int) Math.min(eVar.f3762i.size, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            e.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            e eVar = e.this;
            if (eVar.f3764k) {
                throw new IOException("closed");
            }
            Buffer buffer = eVar.f3762i;
            if (buffer.size == 0 && eVar.f3763j.read(buffer, 8192L) == -1) {
                return -1;
            }
            return e.this.f3762i.readByte() & 255;
        }

        public String toString() {
            return e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) throws IOException {
            if (!e.this.f3764k) {
                i.b(bArr.length, i2, i3);
                e eVar = e.this;
                Buffer buffer = eVar.f3762i;
                if (buffer.size == 0 && eVar.f3763j.read(buffer, 8192L) == -1) {
                    return -1;
                }
                return e.this.f3762i.read(bArr, i2, i3);
            }
            throw new IOException("closed");
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public void readFully(Buffer buffer, long j2) throws EOFException {
        try {
            require(j2);
            this.f3762i.readFully(buffer, j2);
        } catch (EOFException e2) {
            buffer.writeAll(this.f3762i);
            throw e2;
        }
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public int read(byte[] bArr, int i2, int i3) {
        long j2 = i3;
        i.b(bArr.length, i2, j2);
        Buffer buffer = this.f3762i;
        if (buffer.size == 0 && this.f3763j.read(buffer, 8192L) == -1) {
            return -1;
        }
        return this.f3762i.read(bArr, i2, (int) Math.min(j2, this.f3762i.size));
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(ByteString byteString) {
        return indexOf(byteString, 0L);
    }

    @Override // org.cocos2dx.okio.BufferedSource
    public long indexOf(ByteString byteString, long j2) {
        if (this.f3764k) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jIndexOf = this.f3762i.indexOf(byteString, j2);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            Buffer buffer = this.f3762i;
            long j3 = buffer.size;
            if (this.f3763j.read(buffer, 8192L) == -1) {
                return -1L;
            }
            j2 = Math.max(j2, (j3 - ((long) byteString.size())) + 1);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        Buffer buffer = this.f3762i;
        if (buffer.size == 0 && this.f3763j.read(buffer, 8192L) == -1) {
            return -1;
        }
        return this.f3762i.read(byteBuffer);
    }
}
