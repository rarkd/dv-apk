package C;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        String strD = null;
        IBinder iBinderO = null;
        boolean zJ = false;
        boolean zJ2 = false;
        boolean zJ3 = false;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                strD = G.b.d(parcel, iN);
            } else if (i2 == 2) {
                zJ = G.b.j(parcel, iN);
            } else if (i2 == 3) {
                zJ2 = G.b.j(parcel, iN);
            } else if (i2 == 4) {
                iBinderO = G.b.o(parcel, iN);
            } else if (i2 != 5) {
                G.b.t(parcel, iN);
            } else {
                zJ3 = G.b.j(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new E(strD, zJ, zJ2, iBinderO, zJ3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new E[i2];
    }
}
