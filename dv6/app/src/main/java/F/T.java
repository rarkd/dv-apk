package F;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class T implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        int iP = 0;
        boolean zJ = false;
        boolean zJ2 = false;
        int iP2 = 0;
        int iP3 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                iP = G.b.p(parcel, iN);
            } else if (i2 == 2) {
                zJ = G.b.j(parcel, iN);
            } else if (i2 == 3) {
                zJ2 = G.b.j(parcel, iN);
            } else if (i2 == 4) {
                iP2 = G.b.p(parcel, iN);
            } else if (i2 != 5) {
                G.b.t(parcel, iN);
            } else {
                iP3 = G.b.p(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new C0068p(iP, zJ, zJ2, iP2, iP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0068p[i2];
    }
}
