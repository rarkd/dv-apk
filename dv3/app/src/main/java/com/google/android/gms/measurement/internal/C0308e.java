package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0308e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        String strD = null;
        String strD2 = null;
        e4 e4Var = null;
        String strD3 = null;
        C0392v c0392v = null;
        C0392v c0392v2 = null;
        C0392v c0392v3 = null;
        long jQ = 0;
        long jQ2 = 0;
        long jQ3 = 0;
        boolean zJ = false;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            switch (G.b.i(iN)) {
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    strD = G.b.d(parcel, iN);
                    break;
                case 3:
                    strD2 = G.b.d(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    e4Var = (e4) G.b.c(parcel, iN, e4.CREATOR);
                    break;
                case Platform.WARN /* 5 */:
                    jQ = G.b.q(parcel, iN);
                    break;
                case 6:
                    zJ = G.b.j(parcel, iN);
                    break;
                case 7:
                    strD3 = G.b.d(parcel, iN);
                    break;
                case 8:
                    c0392v = (C0392v) G.b.c(parcel, iN, C0392v.CREATOR);
                    break;
                case 9:
                    jQ2 = G.b.q(parcel, iN);
                    break;
                case 10:
                    c0392v2 = (C0392v) G.b.c(parcel, iN, C0392v.CREATOR);
                    break;
                case 11:
                    jQ3 = G.b.q(parcel, iN);
                    break;
                case 12:
                    c0392v3 = (C0392v) G.b.c(parcel, iN, C0392v.CREATOR);
                    break;
                default:
                    G.b.t(parcel, iN);
                    break;
            }
        }
        G.b.h(parcel, iU);
        return new C0303d(strD, strD2, e4Var, jQ, zJ, strD3, c0392v, jQ2, c0392v2, jQ3, c0392v3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0303d[i2];
    }
}
