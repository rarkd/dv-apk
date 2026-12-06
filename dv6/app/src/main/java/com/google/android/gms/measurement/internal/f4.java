package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class f4 implements Parcelable.Creator {
    static void a(e4 e4Var, Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, e4Var.f2172i);
        G.c.n(parcel, 2, e4Var.f2173j, false);
        G.c.k(parcel, 3, e4Var.f2174k);
        G.c.l(parcel, 4, e4Var.f2175l, false);
        G.c.g(parcel, 5, null, false);
        G.c.n(parcel, 6, e4Var.f2176m, false);
        G.c.n(parcel, 7, e4Var.f2177n, false);
        G.c.f(parcel, 8, e4Var.f2178o, false);
        G.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        String strD = null;
        Long lR = null;
        Float fM = null;
        String strD2 = null;
        String strD3 = null;
        Double dL = null;
        long jQ = 0;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            switch (G.b.i(iN)) {
                case 1:
                    iP = G.b.p(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    strD = G.b.d(parcel, iN);
                    break;
                case 3:
                    jQ = G.b.q(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    lR = G.b.r(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    fM = G.b.m(parcel, iN);
                    break;
                case 6:
                    strD2 = G.b.d(parcel, iN);
                    break;
                case 7:
                    strD3 = G.b.d(parcel, iN);
                    break;
                case 8:
                    dL = G.b.l(parcel, iN);
                    break;
                default:
                    G.b.t(parcel, iN);
                    break;
            }
        }
        G.b.h(parcel, iU);
        return new e4(iP, strD, jQ, lR, fM, strD2, strD3, dL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new e4[i2];
    }
}
