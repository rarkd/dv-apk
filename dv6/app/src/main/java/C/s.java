package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        String strD = null;
        int iP = 0;
        long jQ = -1;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                strD = G.b.d(parcel, iN);
            } else if (i2 == 2) {
                iP = G.b.p(parcel, iN);
            } else if (i2 != 3) {
                G.b.t(parcel, iN);
            } else {
                jQ = G.b.q(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new C0040d(strD, iP, jQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0040d[i2];
    }
}
