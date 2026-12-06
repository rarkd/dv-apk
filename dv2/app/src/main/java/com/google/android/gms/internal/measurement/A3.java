package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class A3 extends C3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f980e;

    /* synthetic */ A3(byte[] bArr, int i2, int i3, boolean z2, AbstractC0285z3 abstractC0285z3) {
        super(null);
        this.f980e = Integer.MAX_VALUE;
        this.f977b = bArr;
        this.f978c = 0;
    }

    public final int c(int i2) {
        int i3 = this.f980e;
        this.f980e = 0;
        int i4 = this.f978c + this.f979d;
        this.f978c = i4;
        if (i4 > 0) {
            this.f979d = i4;
            this.f978c = 0;
        } else {
            this.f979d = 0;
        }
        return i3;
    }
}
