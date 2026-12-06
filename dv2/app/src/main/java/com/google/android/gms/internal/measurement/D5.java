package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class D5 implements C5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1027d;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1024a = r2A.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f1025b = r2A.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        f1026c = r2A.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f1027d = r2A.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean b() {
        return ((Boolean) f1025b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean c() {
        return ((Boolean) f1026c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean d() {
        return ((Boolean) f1027d.b()).booleanValue();
    }
}
