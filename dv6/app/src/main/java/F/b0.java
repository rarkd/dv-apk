package F;

import C.C0040d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        Bundle bundleA = null;
        C0040d[] c0040dArr = null;
        C0057e c0057e = null;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                bundleA = G.b.a(parcel, iN);
            } else if (i2 == 2) {
                c0040dArr = (C0040d[]) G.b.f(parcel, iN, C0040d.CREATOR);
            } else if (i2 == 3) {
                iP = G.b.p(parcel, iN);
            } else if (i2 != 4) {
                G.b.t(parcel, iN);
            } else {
                c0057e = (C0057e) G.b.c(parcel, iN, C0057e.CREATOR);
            }
        }
        G.b.h(parcel, iU);
        return new a0(bundleA, c0040dArr, iP, c0057e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new a0[i2];
    }
}
