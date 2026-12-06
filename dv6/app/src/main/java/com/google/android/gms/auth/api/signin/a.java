package com.google.android.gms.auth.api.signin;

import G.b;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = b.u(parcel);
        String strD = null;
        String strD2 = null;
        String strD3 = null;
        String strD4 = null;
        Uri uri = null;
        String strD5 = null;
        String strD6 = null;
        ArrayList arrayListG = null;
        String strD7 = null;
        String strD8 = null;
        long jQ = 0;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = b.n(parcel);
            switch (b.i(iN)) {
                case 1:
                    iP = b.p(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    strD = b.d(parcel, iN);
                    break;
                case 3:
                    strD2 = b.d(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    strD3 = b.d(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    strD4 = b.d(parcel, iN);
                    break;
                case 6:
                    uri = (Uri) b.c(parcel, iN, Uri.CREATOR);
                    break;
                case 7:
                    strD5 = b.d(parcel, iN);
                    break;
                case 8:
                    jQ = b.q(parcel, iN);
                    break;
                case 9:
                    strD6 = b.d(parcel, iN);
                    break;
                case 10:
                    arrayListG = b.g(parcel, iN, Scope.CREATOR);
                    break;
                case 11:
                    strD7 = b.d(parcel, iN);
                    break;
                case 12:
                    strD8 = b.d(parcel, iN);
                    break;
                default:
                    b.t(parcel, iN);
                    break;
            }
        }
        b.h(parcel, iU);
        return new GoogleSignInAccount(iP, strD, strD2, strD3, strD4, uri, strD5, jQ, strD6, arrayListG, strD7, strD8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new GoogleSignInAccount[i2];
    }
}
