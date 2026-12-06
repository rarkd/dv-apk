package C;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        int iP = 0;
        PendingIntent pendingIntent = null;
        String strD = null;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                iP = G.b.p(parcel, iN);
            } else if (i2 == 2) {
                iP2 = G.b.p(parcel, iN);
            } else if (i2 == 3) {
                pendingIntent = (PendingIntent) G.b.c(parcel, iN, PendingIntent.CREATOR);
            } else if (i2 != 4) {
                G.b.t(parcel, iN);
            } else {
                strD = G.b.d(parcel, iN);
            }
        }
        G.b.h(parcel, iU);
        return new C0038b(iP, iP2, pendingIntent, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0038b[i2];
    }
}
