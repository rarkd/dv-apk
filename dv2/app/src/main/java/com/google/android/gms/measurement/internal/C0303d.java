package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0303d extends G.a {
    public static final Parcelable.Creator<C0303d> CREATOR = new C0308e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e4 f2144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f2147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0392v f2148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0392v f2150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f2151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0392v f2152s;

    C0303d(C0303d c0303d) {
        AbstractC0066n.i(c0303d);
        this.f2142i = c0303d.f2142i;
        this.f2143j = c0303d.f2143j;
        this.f2144k = c0303d.f2144k;
        this.f2145l = c0303d.f2145l;
        this.f2146m = c0303d.f2146m;
        this.f2147n = c0303d.f2147n;
        this.f2148o = c0303d.f2148o;
        this.f2149p = c0303d.f2149p;
        this.f2150q = c0303d.f2150q;
        this.f2151r = c0303d.f2151r;
        this.f2152s = c0303d.f2152s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.n(parcel, 2, this.f2142i, false);
        G.c.n(parcel, 3, this.f2143j, false);
        G.c.m(parcel, 4, this.f2144k, i2, false);
        G.c.k(parcel, 5, this.f2145l);
        G.c.c(parcel, 6, this.f2146m);
        G.c.n(parcel, 7, this.f2147n, false);
        G.c.m(parcel, 8, this.f2148o, i2, false);
        G.c.k(parcel, 9, this.f2149p);
        G.c.m(parcel, 10, this.f2150q, i2, false);
        G.c.k(parcel, 11, this.f2151r);
        G.c.m(parcel, 12, this.f2152s, i2, false);
        G.c.b(parcel, iA);
    }

    C0303d(String str, String str2, e4 e4Var, long j2, boolean z2, String str3, C0392v c0392v, long j3, C0392v c0392v2, long j4, C0392v c0392v3) {
        this.f2142i = str;
        this.f2143j = str2;
        this.f2144k = e4Var;
        this.f2145l = j2;
        this.f2146m = z2;
        this.f2147n = str3;
        this.f2148o = c0392v;
        this.f2149p = j3;
        this.f2150q = c0392v2;
        this.f2151r = j4;
        this.f2152s = c0392v3;
    }
}
