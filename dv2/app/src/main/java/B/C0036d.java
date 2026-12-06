package B;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: B.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0036d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            if (G.b.i(iN) != 1) {
                G.b.t(parcel, iN);
            } else {
                intent = (Intent) G.b.c(parcel, iN, Intent.CREATOR);
            }
        }
        G.b.h(parcel, iU);
        return new C0033a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i2) {
        return new C0033a[i2];
    }
}
