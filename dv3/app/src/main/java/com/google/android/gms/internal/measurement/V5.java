package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class V5 implements U5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1335e;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1331a = r2A.f("measurement.test.boolean_flag", false);
        f1332b = r2A.c("measurement.test.double_flag", -3.0d);
        f1333c = r2A.d("measurement.test.int_flag", -2L);
        f1334d = r2A.d("measurement.test.long_flag", -1L);
        f1335e = r2A.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final double a() {
        return ((Double) f1332b.b()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final long b() {
        return ((Long) f1333c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final long c() {
        return ((Long) f1334d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final String d() {
        return (String) f1335e.b();
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final boolean e() {
        return ((Boolean) f1331a.b()).booleanValue();
    }
}
