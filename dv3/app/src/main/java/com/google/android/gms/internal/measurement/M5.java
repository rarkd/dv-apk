package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class M5 implements L5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1118e;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1114a = r2A.f("measurement.client.global_params", true);
        f1115b = r2A.f("measurement.service.global_params_in_payload", true);
        f1116c = r2A.f("measurement.service.clear_global_params_on_uninstall", true);
        f1117d = r2A.f("measurement.service.global_params", true);
        f1118e = r2A.d("measurement.id.service.global_params", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.L5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.L5
    public final boolean b() {
        return ((Boolean) f1116c.b()).booleanValue();
    }
}
