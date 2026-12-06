package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class D4 implements K4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0286z4 f1020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q4 f1021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L3 f1023d;

    private D4(Q4 q4, L3 l3, InterfaceC0286z4 interfaceC0286z4) {
        this.f1021b = q4;
        this.f1022c = l3.c(interfaceC0286z4);
        this.f1023d = l3;
        this.f1020a = interfaceC0286z4;
    }

    static D4 j(Q4 q4, L3 l3, InterfaceC0286z4 interfaceC0286z4) {
        return new D4(q4, l3, interfaceC0286z4);
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void a(Object obj) {
        this.f1021b.g(obj);
        this.f1023d.b(obj);
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final int b(Object obj) {
        Q4 q4 = this.f1021b;
        int iB = q4.b(q4.d(obj));
        if (!this.f1022c) {
            return iB;
        }
        this.f1023d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void c(Object obj, Object obj2) {
        M4.f(this.f1021b, obj, obj2);
        if (this.f1022c) {
            M4.e(this.f1023d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final boolean d(Object obj, Object obj2) {
        if (!this.f1021b.d(obj).equals(this.f1021b.d(obj2))) {
            return false;
        }
        if (!this.f1022c) {
            return true;
        }
        this.f1023d.a(obj);
        this.f1023d.a(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final Object e() {
        InterfaceC0286z4 interfaceC0286z4 = this.f1020a;
        return interfaceC0286z4 instanceof V3 ? ((V3) interfaceC0286z4).l() : interfaceC0286z4.d().f();
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void f(Object obj, InterfaceC0162h5 interfaceC0162h5) {
        this.f1023d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final boolean g(Object obj) {
        this.f1023d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void h(Object obj, byte[] bArr, int i2, int i3, C0188l3 c0188l3) {
        V3 v3 = (V3) obj;
        if (v3.zzc == R4.c()) {
            v3.zzc = R4.f();
        }
        p012m.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final int i(Object obj) {
        int iHashCode = this.f1021b.d(obj).hashCode();
        if (!this.f1022c) {
            return iHashCode;
        }
        this.f1023d.a(obj);
        throw null;
    }
}
