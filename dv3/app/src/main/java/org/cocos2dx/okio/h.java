package org.cocos2dx.okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class h extends ByteString {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final transient byte[][] f3775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final transient int[] f3776j;

    h(Buffer buffer, int i2) {
        super(null);
        i.b(buffer.size, 0L, i2);
        f fVar = buffer.head;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = fVar.f3768c;
            int i7 = fVar.f3767b;
            if (i6 == i7) {
                throw new AssertionError("s.limit == s.pos");
            }
            i4 += i6 - i7;
            i5++;
            fVar = fVar.f3771f;
        }
        this.f3775i = new byte[i5][];
        this.f3776j = new int[i5 * 2];
        f fVar2 = buffer.head;
        int i8 = 0;
        while (i3 < i2) {
            byte[][] bArr = this.f3775i;
            bArr[i8] = fVar2.f3766a;
            int i9 = fVar2.f3768c;
            int i10 = fVar2.f3767b;
            i3 += i9 - i10;
            if (i3 > i2) {
                i3 = i2;
            }
            int[] iArr = this.f3776j;
            iArr[i8] = i3;
            iArr[bArr.length + i8] = i10;
            fVar2.f3769d = true;
            i8++;
            fVar2 = fVar2.f3771f;
        }
    }

    private int a(int i2) {
        int iBinarySearch = Arrays.binarySearch(this.f3776j, 0, this.f3775i.length, i2 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private ByteString b() {
        return new ByteString(toByteArray());
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // org.cocos2dx.okio.ByteString
    public String base64() {
        return b().base64();
    }

    @Override // org.cocos2dx.okio.ByteString
    public String base64Url() {
        return b().base64Url();
    }

    @Override // org.cocos2dx.okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.cocos2dx.okio.ByteString
    public byte getByte(int i2) {
        i.b(this.f3776j[this.f3775i.length - 1], i2, 1L);
        int iA = a(i2);
        int i3 = iA == 0 ? 0 : this.f3776j[iA - 1];
        int[] iArr = this.f3776j;
        byte[][] bArr = this.f3775i;
        return bArr[iA][(i2 - i3) + iArr[bArr.length + iA]];
    }

    @Override // org.cocos2dx.okio.ByteString
    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int length = this.f3775i.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < length) {
            byte[] bArr = this.f3775i[i3];
            int[] iArr = this.f3776j;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = (i7 - i4) + i6;
            while (i6 < i8) {
                i5 = (i5 * 31) + bArr[i6];
                i6++;
            }
            i3++;
            i4 = i7;
        }
        this.hashCode = i5;
        return i5;
    }

    @Override // org.cocos2dx.okio.ByteString
    public String hex() {
        return b().hex();
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString hmacSha1(ByteString byteString) {
        return b().hmacSha1(byteString);
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString hmacSha256(ByteString byteString) {
        return b().hmacSha256(byteString);
    }

    @Override // org.cocos2dx.okio.ByteString
    public int indexOf(byte[] bArr, int i2) {
        return b().indexOf(bArr, i2);
    }

    @Override // org.cocos2dx.okio.ByteString
    byte[] internalArray() {
        return toByteArray();
    }

    @Override // org.cocos2dx.okio.ByteString
    public int lastIndexOf(byte[] bArr, int i2) {
        return b().lastIndexOf(bArr, i2);
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString md5() {
        return b().md5();
    }

    @Override // org.cocos2dx.okio.ByteString
    public boolean rangeEquals(int i2, ByteString byteString, int i3, int i4) {
        if (i2 < 0 || i2 > size() - i4) {
            return false;
        }
        int iA = a(i2);
        while (i4 > 0) {
            int i5 = iA == 0 ? 0 : this.f3776j[iA - 1];
            int iMin = Math.min(i4, ((this.f3776j[iA] - i5) + i5) - i2);
            int[] iArr = this.f3776j;
            byte[][] bArr = this.f3775i;
            if (!byteString.rangeEquals(i3, bArr[iA], (i2 - i5) + iArr[bArr.length + iA], iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i4 -= iMin;
            iA++;
        }
        return true;
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString sha1() {
        return b().sha1();
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString sha256() {
        return b().sha256();
    }

    @Override // org.cocos2dx.okio.ByteString
    public int size() {
        return this.f3776j[this.f3775i.length - 1];
    }

    @Override // org.cocos2dx.okio.ByteString
    public String string(Charset charset) {
        return b().string(charset);
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString substring(int i2) {
        return b().substring(i2);
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString toAsciiLowercase() {
        return b().toAsciiLowercase();
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString toAsciiUppercase() {
        return b().toAsciiUppercase();
    }

    @Override // org.cocos2dx.okio.ByteString
    public byte[] toByteArray() {
        int[] iArr = this.f3776j;
        byte[][] bArr = this.f3775i;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr2 = this.f3776j;
            int i4 = iArr2[length + i2];
            int i5 = iArr2[i2];
            System.arraycopy(this.f3775i[i2], i4, bArr2, i3, i5 - i3);
            i2++;
            i3 = i5;
        }
        return bArr2;
    }

    @Override // org.cocos2dx.okio.ByteString
    public String toString() {
        return b().toString();
    }

    @Override // org.cocos2dx.okio.ByteString
    public String utf8() {
        return b().utf8();
    }

    @Override // org.cocos2dx.okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        int length = this.f3775i.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr = this.f3776j;
            int i4 = iArr[length + i2];
            int i5 = iArr[i2];
            outputStream.write(this.f3775i[i2], i4, i5 - i3);
            i2++;
            i3 = i5;
        }
    }

    @Override // org.cocos2dx.okio.ByteString
    public ByteString substring(int i2, int i3) {
        return b().substring(i2, i3);
    }

    @Override // org.cocos2dx.okio.ByteString
    void write(Buffer buffer) {
        int length = this.f3775i.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr = this.f3776j;
            int i4 = iArr[length + i2];
            int i5 = iArr[i2];
            f fVar = new f(this.f3775i[i2], i4, (i4 + i5) - i3, true, false);
            f fVar2 = buffer.head;
            if (fVar2 == null) {
                fVar.f3772g = fVar;
                fVar.f3771f = fVar;
                buffer.head = fVar;
            } else {
                fVar2.f3772g.c(fVar);
            }
            i2++;
            i3 = i5;
        }
        buffer.size += (long) i3;
    }

    @Override // org.cocos2dx.okio.ByteString
    public boolean rangeEquals(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0 || i2 > size() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int iA = a(i2);
        while (i4 > 0) {
            int i5 = iA == 0 ? 0 : this.f3776j[iA - 1];
            int iMin = Math.min(i4, ((this.f3776j[iA] - i5) + i5) - i2);
            int[] iArr = this.f3776j;
            byte[][] bArr2 = this.f3775i;
            if (!i.a(bArr2[iA], (i2 - i5) + iArr[bArr2.length + iA], bArr, i3, iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i4 -= iMin;
            iA++;
        }
        return true;
    }
}
