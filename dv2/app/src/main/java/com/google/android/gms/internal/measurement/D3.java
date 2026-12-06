package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class D3 extends G3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f1017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1019f;

    D3(byte[] bArr, int i2, int i3) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i3)));
        }
        this.f1017d = bArr;
        this.f1019f = 0;
        this.f1018e = i3;
    }

    public final void D(byte[] bArr, int i2, int i3) {
        try {
            System.arraycopy(bArr, 0, this.f1017d, this.f1019f, i3);
            this.f1019f += i3;
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f1019f), Integer.valueOf(this.f1018e), Integer.valueOf(i3)), e2);
        }
    }

    public final void E(String str) throws E3 {
        int i2 = this.f1019f;
        try {
            int iA = G3.a(str.length() * 3);
            int iA2 = G3.a(str.length());
            if (iA2 != iA) {
                u(AbstractC0155g5.c(str));
                byte[] bArr = this.f1017d;
                int i3 = this.f1019f;
                this.f1019f = AbstractC0155g5.b(str, bArr, i3, this.f1018e - i3);
                return;
            }
            int i4 = i2 + iA2;
            this.f1019f = i4;
            int iB = AbstractC0155g5.b(str, this.f1017d, i4, this.f1018e - i4);
            this.f1019f = i2;
            u((iB - i2) - iA2);
            this.f1019f = iB;
        } catch (C0148f5 e2) {
            this.f1019f = i2;
            e(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new E3(e3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final int g() {
        return this.f1018e - this.f1019f;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void h(byte b2) throws E3 {
        try {
            byte[] bArr = this.f1017d;
            int i2 = this.f1019f;
            this.f1019f = i2 + 1;
            bArr[i2] = b2;
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f1019f), Integer.valueOf(this.f1018e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void i(int i2, boolean z2) throws E3 {
        u(i2 << 3);
        h(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void j(int i2, AbstractC0278y3 abstractC0278y3) throws E3 {
        u((i2 << 3) | 2);
        u(abstractC0278y3.h());
        abstractC0278y3.p(this);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void k(int i2, int i3) throws E3 {
        u((i2 << 3) | 5);
        l(i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void l(int i2) throws E3 {
        try {
            byte[] bArr = this.f1017d;
            int i3 = this.f1019f;
            int i4 = i3 + 1;
            this.f1019f = i4;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i3 + 2;
            this.f1019f = i5;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i3 + 3;
            this.f1019f = i6;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.f1019f = i3 + 4;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f1019f), Integer.valueOf(this.f1018e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void m(int i2, long j2) throws E3 {
        u((i2 << 3) | 1);
        n(j2);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void n(long j2) throws E3 {
        try {
            byte[] bArr = this.f1017d;
            int i2 = this.f1019f;
            int i3 = i2 + 1;
            this.f1019f = i3;
            bArr[i2] = (byte) (((int) j2) & 255);
            int i4 = i2 + 2;
            this.f1019f = i4;
            bArr[i3] = (byte) (((int) (j2 >> 8)) & 255);
            int i5 = i2 + 3;
            this.f1019f = i5;
            bArr[i4] = (byte) (((int) (j2 >> 16)) & 255);
            int i6 = i2 + 4;
            this.f1019f = i6;
            bArr[i5] = (byte) (((int) (j2 >> 24)) & 255);
            int i7 = i2 + 5;
            this.f1019f = i7;
            bArr[i6] = (byte) (((int) (j2 >> 32)) & 255);
            int i8 = i2 + 6;
            this.f1019f = i8;
            bArr[i7] = (byte) (((int) (j2 >> 40)) & 255);
            int i9 = i2 + 7;
            this.f1019f = i9;
            bArr[i8] = (byte) (((int) (j2 >> 48)) & 255);
            this.f1019f = i2 + 8;
            bArr[i9] = (byte) (((int) (j2 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f1019f), Integer.valueOf(this.f1018e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void o(int i2, int i3) throws E3 {
        u(i2 << 3);
        p(i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void p(int i2) throws E3 {
        if (i2 >= 0) {
            u(i2);
        } else {
            w(i2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void q(byte[] bArr, int i2, int i3) {
        D(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void r(int i2, String str) throws E3 {
        u((i2 << 3) | 2);
        E(str);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void s(int i2, int i3) throws E3 {
        u((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void t(int i2, int i3) throws E3 {
        u(i2 << 3);
        u(i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void u(int i2) throws E3 {
        while ((i2 & (-128)) != 0) {
            try {
                byte[] bArr = this.f1017d;
                int i3 = this.f1019f;
                this.f1019f = i3 + 1;
                bArr[i3] = (byte) ((i2 & 127) | 128);
                i2 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f1019f), Integer.valueOf(this.f1018e), 1), e2);
            }
        }
        byte[] bArr2 = this.f1017d;
        int i4 = this.f1019f;
        this.f1019f = i4 + 1;
        bArr2[i4] = (byte) i2;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void v(int i2, long j2) throws E3 {
        u(i2 << 3);
        w(j2);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void w(long j2) throws E3 {
        if (G3.f1050c && this.f1018e - this.f1019f >= 10) {
            while ((j2 & (-128)) != 0) {
                byte[] bArr = this.f1017d;
                int i2 = this.f1019f;
                this.f1019f = i2 + 1;
                AbstractC0108a5.s(bArr, i2, (byte) ((((int) j2) & 127) | 128));
                j2 >>>= 7;
            }
            byte[] bArr2 = this.f1017d;
            int i3 = this.f1019f;
            this.f1019f = 1 + i3;
            AbstractC0108a5.s(bArr2, i3, (byte) j2);
            return;
        }
        while ((j2 & (-128)) != 0) {
            try {
                byte[] bArr3 = this.f1017d;
                int i4 = this.f1019f;
                this.f1019f = i4 + 1;
                bArr3[i4] = (byte) ((((int) j2) & 127) | 128);
                j2 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f1019f), Integer.valueOf(this.f1018e), 1), e2);
            }
        }
        byte[] bArr4 = this.f1017d;
        int i5 = this.f1019f;
        this.f1019f = i5 + 1;
        bArr4[i5] = (byte) j2;
    }
}
