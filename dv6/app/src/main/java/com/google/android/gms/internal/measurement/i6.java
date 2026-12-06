package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class i6 implements h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1443e;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1439a = r2A.f("measurement.collection.enable_session_stitching_token.client.dev", true);
        f1440b = r2A.f("measurement.session_stitching_token_enabled", false);
        f1441c = r2A.f("measurement.collection.enable_session_stitching_token.service", false);
        f1442d = r2A.f("measurement.collection.enable_session_stitching_token.service_new", true);
        f1443e = r2A.d("measurement.id.collection.enable_session_stitching_token.client.dev", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean b() {
        return ((Boolean) f1439a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean c() {
        return ((Boolean) f1440b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean d() {
        return ((Boolean) f1441c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean e() {
        return ((Boolean) f1442d.b()).booleanValue();
    }
}
