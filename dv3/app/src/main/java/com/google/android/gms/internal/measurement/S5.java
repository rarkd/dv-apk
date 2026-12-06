package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class S5 implements R5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1295d;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1292a = r2A.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        f1293b = r2A.f("measurement.lifecycle.app_backgrounded_tracking", true);
        f1294c = r2A.f("measurement.lifecycle.app_in_background_parameter", false);
        f1295d = r2A.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.R5
    public final boolean a() {
        return ((Boolean) f1294c.b()).booleanValue();
    }
}
