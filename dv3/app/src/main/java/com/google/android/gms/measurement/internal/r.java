package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f2437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f2438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f2439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f2440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f2441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f2442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Long f2443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f2444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Long f2445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Boolean f2446k;

    r(String str, String str2, long j2, long j3, long j4, long j5, long j6, Long l2, Long l3, Long l4, Boolean bool) {
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        AbstractC0066n.a(j2 >= 0);
        AbstractC0066n.a(j3 >= 0);
        AbstractC0066n.a(j4 >= 0);
        AbstractC0066n.a(j6 >= 0);
        this.f2436a = str;
        this.f2437b = str2;
        this.f2438c = j2;
        this.f2439d = j3;
        this.f2440e = j4;
        this.f2441f = j5;
        this.f2442g = j6;
        this.f2443h = l2;
        this.f2444i = l3;
        this.f2445j = l4;
        this.f2446k = bool;
    }

    final r a(Long l2, Long l3, Boolean bool) {
        return new r(this.f2436a, this.f2437b, this.f2438c, this.f2439d, this.f2440e, this.f2441f, this.f2442g, this.f2443h, l2, l3, (bool == null || bool.booleanValue()) ? bool : null);
    }

    final r b(long j2, long j3) {
        return new r(this.f2436a, this.f2437b, this.f2438c, this.f2439d, this.f2440e, this.f2441f, j2, Long.valueOf(j3), this.f2444i, this.f2445j, this.f2446k);
    }

    final r c(long j2) {
        return new r(this.f2436a, this.f2437b, this.f2438c, this.f2439d, this.f2440e, j2, this.f2442g, this.f2443h, this.f2444i, this.f2445j, this.f2446k);
    }
}
