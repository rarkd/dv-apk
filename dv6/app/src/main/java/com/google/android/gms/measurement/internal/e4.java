package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e4 extends G.a {
    public static final Parcelable.Creator<e4> CREATOR = new f4();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f2174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f2175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f2176m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f2177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Double f2178o;

    e4(int i2, String str, long j2, Long l2, Float f2, String str2, String str3, Double d2) {
        this.f2172i = i2;
        this.f2173j = str;
        this.f2174k = j2;
        this.f2175l = l2;
        if (i2 == 1) {
            this.f2178o = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
        } else {
            this.f2178o = d2;
        }
        this.f2176m = str2;
        this.f2177n = str3;
    }

    public final Object d() {
        Long l2 = this.f2175l;
        if (l2 != null) {
            return l2;
        }
        Double d2 = this.f2178o;
        if (d2 != null) {
            return d2;
        }
        String str = this.f2176m;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        f4.a(this, parcel, i2);
    }

    e4(g4 g4Var) {
        this(g4Var.f2203c, g4Var.f2204d, g4Var.f2205e, g4Var.f2202b);
    }

    e4(String str, long j2, Object obj, String str2) {
        AbstractC0066n.e(str);
        this.f2172i = 2;
        this.f2173j = str;
        this.f2174k = j2;
        this.f2177n = str2;
        if (obj == null) {
            this.f2175l = null;
            this.f2178o = null;
            this.f2176m = null;
            return;
        }
        if (obj instanceof Long) {
            this.f2175l = (Long) obj;
            this.f2178o = null;
            this.f2176m = null;
        } else if (obj instanceof String) {
            this.f2175l = null;
            this.f2178o = null;
            this.f2176m = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f2175l = null;
                this.f2178o = (Double) obj;
                this.f2176m = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
