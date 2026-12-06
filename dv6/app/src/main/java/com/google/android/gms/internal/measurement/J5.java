package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class J5 implements I5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1089c;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1087a = r2A.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        f1088b = r2A.f("measurement.client.sessions.check_on_startup", true);
        f1089c = r2A.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean b() {
        return ((Boolean) f1087a.b()).booleanValue();
    }
}
