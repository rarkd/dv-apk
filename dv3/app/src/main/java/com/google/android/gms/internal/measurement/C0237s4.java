package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0237s4 implements L4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC0272x4 f1554b = new C0224q4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0272x4 f1555a;

    public C0237s4() {
        InterfaceC0272x4 interfaceC0272x4;
        S3 s3C = S3.c();
        try {
            interfaceC0272x4 = (InterfaceC0272x4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC0272x4 = f1554b;
        }
        C0230r4 c0230r4 = new C0230r4(s3C, interfaceC0272x4);
        AbstractC0123c4.f(c0230r4, "messageInfoFactory");
        this.f1555a = c0230r4;
    }

    private static boolean b(InterfaceC0265w4 interfaceC0265w4) {
        return interfaceC0265w4.c() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final K4 a(Class cls) {
        M4.g(cls);
        InterfaceC0265w4 interfaceC0265w4A = this.f1555a.a(cls);
        if (interfaceC0265w4A.b()) {
            return V3.class.isAssignableFrom(cls) ? D4.j(M4.b(), N3.b(), interfaceC0265w4A.a()) : D4.j(M4.b0(), N3.a(), interfaceC0265w4A.a());
        }
        if (V3.class.isAssignableFrom(cls)) {
            return b(interfaceC0265w4A) ? C4.L(cls, interfaceC0265w4A, F4.b(), AbstractC0210o4.d(), M4.b(), N3.b(), AbstractC0258v4.b()) : C4.L(cls, interfaceC0265w4A, F4.b(), AbstractC0210o4.d(), M4.b(), null, AbstractC0258v4.b());
        }
        return b(interfaceC0265w4A) ? C4.L(cls, interfaceC0265w4A, F4.a(), AbstractC0210o4.c(), M4.b0(), N3.a(), AbstractC0258v4.a()) : C4.L(cls, interfaceC0265w4A, F4.a(), AbstractC0210o4.c(), M4.a(), null, AbstractC0258v4.a());
    }
}
