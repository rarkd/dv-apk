package F;

import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        long jQ = 0;
        long jQ2 = 0;
        String strD = null;
        String strD2 = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        int iP4 = 0;
        int iP5 = -1;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            switch (G.b.i(iN)) {
                case 1:
                    iP = G.b.p(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    iP2 = G.b.p(parcel, iN);
                    break;
                case 3:
                    iP3 = G.b.p(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    jQ = G.b.q(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    jQ2 = G.b.q(parcel, iN);
                    break;
                case 6:
                    strD = G.b.d(parcel, iN);
                    break;
                case 7:
                    strD2 = G.b.d(parcel, iN);
                    break;
                case 8:
                    iP4 = G.b.p(parcel, iN);
                    break;
                case 9:
                    iP5 = G.b.p(parcel, iN);
                    break;
                default:
                    G.b.t(parcel, iN);
                    break;
            }
        }
        G.b.h(parcel, iU);
        return new C0064l(iP, iP2, iP3, jQ, jQ2, strD, strD2, iP4, iP5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0064l[i2];
    }
}
