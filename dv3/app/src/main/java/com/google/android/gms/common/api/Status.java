package com.google.android.gms.common.api;

import C.C0038b;
import D.c;
import F.AbstractC0065m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends G.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PendingIntent f855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0038b f856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Status f844n = new Status(-1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Status f845o = new Status(0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f846p = new Status(14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Status f847q = new Status(8);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Status f848r = new Status(15);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Status f849s = new Status(16);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Status f851u = new Status(17);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Status f850t = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i2, int i3, String str, PendingIntent pendingIntent, C0038b c0038b) {
        this.f852i = i2;
        this.f853j = i3;
        this.f854k = str;
        this.f855l = pendingIntent;
        this.f856m = c0038b;
    }

    public C0038b d() {
        return this.f856m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f852i == status.f852i && this.f853j == status.f853j && AbstractC0065m.a(this.f854k, status.f854k) && AbstractC0065m.a(this.f855l, status.f855l) && AbstractC0065m.a(this.f856m, status.f856m);
    }

    public int g() {
        return this.f853j;
    }

    public String h() {
        return this.f854k;
    }

    public int hashCode() {
        return AbstractC0065m.b(Integer.valueOf(this.f852i), Integer.valueOf(this.f853j), this.f854k, this.f855l, this.f856m);
    }

    public boolean j() {
        return this.f855l != null;
    }

    public final String k() {
        String str = this.f854k;
        return str != null ? str : c.a(this.f853j);
    }

    public String toString() {
        AbstractC0065m.a aVarC = AbstractC0065m.c(this);
        aVarC.a("statusCode", k());
        aVarC.a("resolution", this.f855l);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, g());
        G.c.n(parcel, 2, h(), false);
        G.c.m(parcel, 3, this.f855l, i2, false);
        G.c.m(parcel, 4, d(), i2, false);
        G.c.i(parcel, 1000, this.f852i);
        G.c.b(parcel, iA);
    }

    public Status(int i2) {
        this(i2, (String) null);
    }

    public Status(int i2, String str) {
        this(1, i2, str, null, null);
    }

    public Status(C0038b c0038b, String str) {
        this(c0038b, str, 17);
    }

    public Status(C0038b c0038b, String str, int i2) {
        this(1, i2, str, c0038b.h(), c0038b);
    }
}
