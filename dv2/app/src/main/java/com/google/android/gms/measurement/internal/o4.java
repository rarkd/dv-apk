package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o4 extends G.a {
    public static final Parcelable.Creator<o4> CREATOR = new p4();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final long f2367A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final List f2368B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f2369C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final String f2370D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f2371E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f2372F;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f2377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f2378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f2379o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2380p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2381q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f2382r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f2383s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f2384t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f2385u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2386v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f2387w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f2388x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f2389y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Boolean f2390z;

    o4(String str, String str2, String str3, long j2, String str4, long j3, long j4, String str5, boolean z2, boolean z3, String str6, long j5, long j6, int i2, boolean z4, boolean z5, String str7, Boolean bool, long j7, List list, String str8, String str9, String str10, String str11) {
        AbstractC0066n.e(str);
        this.f2373i = str;
        this.f2374j = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.f2375k = str3;
        this.f2382r = j2;
        this.f2376l = str4;
        this.f2377m = j3;
        this.f2378n = j4;
        this.f2379o = str5;
        this.f2380p = z2;
        this.f2381q = z3;
        this.f2383s = str6;
        this.f2384t = 0L;
        this.f2385u = j6;
        this.f2386v = i2;
        this.f2387w = z4;
        this.f2388x = z5;
        this.f2389y = str7;
        this.f2390z = bool;
        this.f2367A = j7;
        this.f2368B = list;
        this.f2369C = null;
        this.f2370D = str9;
        this.f2371E = str10;
        this.f2372F = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.n(parcel, 2, this.f2373i, false);
        G.c.n(parcel, 3, this.f2374j, false);
        G.c.n(parcel, 4, this.f2375k, false);
        G.c.n(parcel, 5, this.f2376l, false);
        G.c.k(parcel, 6, this.f2377m);
        G.c.k(parcel, 7, this.f2378n);
        G.c.n(parcel, 8, this.f2379o, false);
        G.c.c(parcel, 9, this.f2380p);
        G.c.c(parcel, 10, this.f2381q);
        G.c.k(parcel, 11, this.f2382r);
        G.c.n(parcel, 12, this.f2383s, false);
        G.c.k(parcel, 13, this.f2384t);
        G.c.k(parcel, 14, this.f2385u);
        G.c.i(parcel, 15, this.f2386v);
        G.c.c(parcel, 16, this.f2387w);
        G.c.c(parcel, 18, this.f2388x);
        G.c.n(parcel, 19, this.f2389y, false);
        G.c.d(parcel, 21, this.f2390z, false);
        G.c.k(parcel, 22, this.f2367A);
        G.c.o(parcel, 23, this.f2368B, false);
        G.c.n(parcel, 24, this.f2369C, false);
        G.c.n(parcel, 25, this.f2370D, false);
        G.c.n(parcel, 26, this.f2371E, false);
        G.c.n(parcel, 27, this.f2372F, false);
        G.c.b(parcel, iA);
    }

    o4(String str, String str2, String str3, String str4, long j2, long j3, String str5, boolean z2, boolean z3, long j4, String str6, long j5, long j6, int i2, boolean z4, boolean z5, String str7, Boolean bool, long j7, List list, String str8, String str9, String str10, String str11) {
        this.f2373i = str;
        this.f2374j = str2;
        this.f2375k = str3;
        this.f2382r = j4;
        this.f2376l = str4;
        this.f2377m = j2;
        this.f2378n = j3;
        this.f2379o = str5;
        this.f2380p = z2;
        this.f2381q = z3;
        this.f2383s = str6;
        this.f2384t = j5;
        this.f2385u = j6;
        this.f2386v = i2;
        this.f2387w = z4;
        this.f2388x = z5;
        this.f2389y = str7;
        this.f2390z = bool;
        this.f2367A = j7;
        this.f2368B = list;
        this.f2369C = str8;
        this.f2370D = str9;
        this.f2371E = str10;
        this.f2372F = str11;
    }
}
