package F;

import C.C0040d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends G.a {
    public static final Parcelable.Creator<a0> CREATOR = new b0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Bundle f226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    C0040d[] f227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    C0057e f229l;

    a0(Bundle bundle, C0040d[] c0040dArr, int i2, C0057e c0057e) {
        this.f226i = bundle;
        this.f227j = c0040dArr;
        this.f228k = i2;
        this.f229l = c0057e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.e(parcel, 1, this.f226i, false);
        G.c.p(parcel, 2, this.f227j, i2, false);
        G.c.i(parcel, 3, this.f228k);
        G.c.m(parcel, 4, this.f229l, i2, false);
        G.c.b(parcel, iA);
    }
}
