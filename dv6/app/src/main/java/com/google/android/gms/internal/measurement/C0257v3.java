package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C0257v3 extends AbstractC0250u3 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final byte[] f1602m;

    C0257v3(byte[] bArr) {
        bArr.getClass();
        this.f1602m = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    public byte d(int i2) {
        return this.f1602m[i2];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0278y3) || h() != ((AbstractC0278y3) obj).h()) {
            return false;
        }
        if (h() == 0) {
            return true;
        }
        if (!(obj instanceof C0257v3)) {
            return obj.equals(this);
        }
        C0257v3 c0257v3 = (C0257v3) obj;
        int iT = t();
        int iT2 = c0257v3.t();
        if (iT != 0 && iT2 != 0 && iT != iT2) {
            return false;
        }
        int iH = h();
        if (iH > c0257v3.h()) {
            throw new IllegalArgumentException("Length too large: " + iH + h());
        }
        if (iH > c0257v3.h()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iH + ", " + c0257v3.h());
        }
        byte[] bArr = this.f1602m;
        byte[] bArr2 = c0257v3.f1602m;
        c0257v3.x();
        int i2 = 0;
        int i3 = 0;
        while (i2 < iH) {
            if (bArr[i2] != bArr2[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    byte g(int i2) {
        return this.f1602m[i2];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    public int h() {
        return this.f1602m.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    protected final int j(int i2, int i3, int i4) {
        return AbstractC0123c4.d(i2, this.f1602m, 0, i4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    public final AbstractC0278y3 k(int i2, int i3) {
        int iS = AbstractC0278y3.s(0, i3, h());
        return iS == 0 ? AbstractC0278y3.f1634j : new C0229r3(this.f1602m, 0, iS);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    protected final String l(Charset charset) {
        return new String(this.f1602m, 0, h(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    final void p(AbstractC0202n3 abstractC0202n3) {
        ((D3) abstractC0202n3).D(this.f1602m, 0, h());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0278y3
    public final boolean r() {
        return AbstractC0155g5.f(this.f1602m, 0, h());
    }

    protected int x() {
        return 0;
    }
}
