package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        boolean zJ = false;
        String strD = null;
        int iP = 0;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                zJ = G.b.j(parcel, iN);
            } else if (i2 == 2) {
                strD = G.b.d(parcel, iN);
            } else if (i2 == 3) {
                iP = G.b.p(parcel, iN);
            } else if (i2 != 4) {
                G.b.t(parcel, iN);
            } else {
                iP2 = G.b.p(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new G(zJ, strD, iP, iP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new G[i2];
    }
}
