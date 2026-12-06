package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class S implements Parcelable.Creator {
    static void c(Q q2, Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.e(parcel, 2, q2.f2675i, false);
        G.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Q createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            if (G.b.i(iN) != 2) {
                G.b.t(parcel, iN);
            } else {
                bundleA = G.b.a(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new Q(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Q[] newArray(int i2) {
        return new Q[i2];
    }
}
