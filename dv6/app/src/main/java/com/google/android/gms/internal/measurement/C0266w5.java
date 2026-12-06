package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0266w5 implements InterfaceC0259v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1613c;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1611a = r2A.f("measurement.collection.event_safelist", true);
        f1612b = r2A.f("measurement.service.store_null_safelist", true);
        f1613c = r2A.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0259v5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0259v5
    public final boolean b() {
        return ((Boolean) f1612b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0259v5
    public final boolean c() {
        return ((Boolean) f1613c.b()).booleanValue();
    }
}
