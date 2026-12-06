package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class R2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f1272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f1273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f1274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f1275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f1276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f1277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f1278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f1279h;

    private R2(String str, Uri uri, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, Z2 z6) {
        this.f1272a = null;
        this.f1273b = uri;
        this.f1274c = "";
        this.f1275d = "";
        this.f1276e = z2;
        this.f1277f = false;
        this.f1278g = z4;
        this.f1279h = false;
    }

    public final R2 a() {
        return new R2(null, this.f1273b, this.f1274c, this.f1275d, this.f1276e, false, true, false, null);
    }

    public final R2 b() {
        if (this.f1274c.isEmpty()) {
            return new R2(null, this.f1273b, this.f1274c, this.f1275d, true, false, this.f1278g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final V2 c(String str, double d2) {
        return new P2(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final V2 d(String str, long j2) {
        return new N2(this, str, Long.valueOf(j2), true);
    }

    public final V2 e(String str, String str2) {
        return new Q2(this, str, str2, true);
    }

    public final V2 f(String str, boolean z2) {
        return new O2(this, str, Boolean.valueOf(z2), true);
    }

    public R2(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
