package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class P5 implements O5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1259d;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1256a = r2A.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        f1257b = r2A.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        f1258c = r2A.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f1259d = r2A.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.O5
    public final boolean a() {
        return ((Boolean) f1258c.b()).booleanValue();
    }
}
