package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0229r3 extends C0257v3 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f1545n;

    C0229r3(byte[] bArr, int i2, int i3) {
        super(bArr);
        AbstractC0278y3.s(0, i3, bArr.length);
        this.f1545n = i3;
    }

    @Override // com.google.android.gms.internal.measurement.C0257v3, com.google.android.gms.internal.measurement.AbstractC0278y3
    public final byte d(int i2) {
        int i3 = this.f1545n;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.f1602m[i2];
        }
        if (i2 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
    }

    @Override // com.google.android.gms.internal.measurement.C0257v3, com.google.android.gms.internal.measurement.AbstractC0278y3
    final byte g(int i2) {
        return this.f1602m[i2];
    }

    @Override // com.google.android.gms.internal.measurement.C0257v3, com.google.android.gms.internal.measurement.AbstractC0278y3
    public final int h() {
        return this.f1545n;
    }

    @Override // com.google.android.gms.internal.measurement.C0257v3
    protected final int x() {
        return 0;
    }
}
