package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class J4 implements InterfaceC0265w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0286z4 f1083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f1085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1086d;

    J4(InterfaceC0286z4 interfaceC0286z4, String str, Object[] objArr) {
        this.f1083a = interfaceC0286z4;
        this.f1084b = str;
        this.f1085c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f1086d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        int i4 = 1;
        while (true) {
            int i5 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f1086d = i2 | (cCharAt2 << i3);
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i4 = i5;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0265w4
    public final InterfaceC0286z4 a() {
        return this.f1083a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0265w4
    public final boolean b() {
        return (this.f1086d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0265w4
    public final int c() {
        return (this.f1086d & 1) == 1 ? 1 : 2;
    }

    final String d() {
        return this.f1084b;
    }

    final Object[] e() {
        return this.f1085c;
    }
}
