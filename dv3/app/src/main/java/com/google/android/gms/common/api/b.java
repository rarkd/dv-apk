package com.google.android.gms.common.api;

import C.C0038b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        String strD = null;
        PendingIntent pendingIntent = null;
        C0038b c0038b = null;
        int iP = 0;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                iP2 = G.b.p(parcel, iN);
            } else if (i2 == 2) {
                strD = G.b.d(parcel, iN);
            } else if (i2 == 3) {
                pendingIntent = (PendingIntent) G.b.c(parcel, iN, PendingIntent.CREATOR);
            } else if (i2 == 4) {
                c0038b = (C0038b) G.b.c(parcel, iN, C0038b.CREATOR);
            } else if (i2 != 1000) {
                G.b.t(parcel, iN);
            } else {
                iP = G.b.p(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new Status(iP, iP2, strD, pendingIntent, c0038b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new Status[i2];
    }
}
