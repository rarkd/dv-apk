package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0220q0 extends G.a {
    public static final Parcelable.Creator<C0220q0> CREATOR = new C0226r0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1488k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f1489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f1490m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f1491n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Bundle f1492o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f1493p;

    public C0220q0(long j2, long j3, boolean z2, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f1486i = j2;
        this.f1487j = j3;
        this.f1488k = z2;
        this.f1489l = str;
        this.f1490m = str2;
        this.f1491n = str3;
        this.f1492o = bundle;
        this.f1493p = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.k(parcel, 1, this.f1486i);
        G.c.k(parcel, 2, this.f1487j);
        G.c.c(parcel, 3, this.f1488k);
        G.c.n(parcel, 4, this.f1489l, false);
        G.c.n(parcel, 5, this.f1490m, false);
        G.c.n(parcel, 6, this.f1491n, false);
        G.c.e(parcel, 7, this.f1492o, false);
        G.c.n(parcel, 8, this.f1493p, false);
        G.c.b(parcel, iA);
    }
}
