package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0117b6 implements InterfaceC0109a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V2 f1369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V2 f1370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V2 f1371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V2 f1372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V2 f1373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V2 f1374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final V2 f1375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final V2 f1376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final V2 f1377n;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1364a = r2A.f("measurement.redaction.app_instance_id", true);
        f1365b = r2A.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        f1366c = r2A.f("measurement.redaction.config_redacted_fields", true);
        f1367d = r2A.f("measurement.redaction.device_info", true);
        f1368e = r2A.f("measurement.redaction.e_tag", true);
        f1369f = r2A.f("measurement.redaction.enhanced_uid", true);
        f1370g = r2A.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        f1371h = r2A.f("measurement.redaction.google_signals", true);
        f1372i = r2A.f("measurement.redaction.no_aiid_in_config_request", true);
        f1373j = r2A.f("measurement.redaction.retain_major_os_version", true);
        f1374k = r2A.f("measurement.redaction.scion_payload_generator", true);
        f1375l = r2A.f("measurement.redaction.upload_redacted_fields", true);
        f1376m = r2A.f("measurement.redaction.upload_subdomain_override", true);
        f1377n = r2A.f("measurement.redaction.user_id", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0109a6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0109a6
    public final boolean b() {
        return ((Boolean) f1365b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0109a6
    public final boolean c() {
        return ((Boolean) f1368e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0109a6
    public final boolean d() {
        return ((Boolean) f1373j.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0109a6
    public final boolean e() {
        return ((Boolean) f1374k.b()).booleanValue();
    }
}
