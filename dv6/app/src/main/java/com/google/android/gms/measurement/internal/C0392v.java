package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0392v extends G.a {
    public static final Parcelable.Creator<C0392v> CREATOR = new C0397w();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0382t f2526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2528l;

    C0392v(C0392v c0392v, long j2) {
        AbstractC0066n.i(c0392v);
        this.f2525i = c0392v.f2525i;
        this.f2526j = c0392v.f2526j;
        this.f2527k = c0392v.f2527k;
        this.f2528l = j2;
    }

    public final String toString() {
        return "origin=" + this.f2527k + ",name=" + this.f2525i + ",params=" + String.valueOf(this.f2526j);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        C0397w.a(this, parcel, i2);
    }

    public C0392v(String str, C0382t c0382t, String str2, long j2) {
        this.f2525i = str;
        this.f2526j = c0382t;
        this.f2527k = str2;
        this.f2528l = j2;
    }
}
