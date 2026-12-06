package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0397w implements Parcelable.Creator {
    static void a(C0392v c0392v, Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.n(parcel, 2, c0392v.f2525i, false);
        G.c.m(parcel, 3, c0392v.f2526j, i2, false);
        G.c.n(parcel, 4, c0392v.f2527k, false);
        G.c.k(parcel, 5, c0392v.f2528l);
        G.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        String strD = null;
        C0382t c0382t = null;
        String strD2 = null;
        long jQ = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 2) {
                strD = G.b.d(parcel, iN);
            } else if (i2 == 3) {
                c0382t = (C0382t) G.b.c(parcel, iN, C0382t.CREATOR);
            } else if (i2 == 4) {
                strD2 = G.b.d(parcel, iN);
            } else if (i2 != 5) {
                G.b.t(parcel, iN);
            } else {
                jQ = G.b.q(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new C0392v(strD, c0382t, strD2, jQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0392v[i2];
    }
}
