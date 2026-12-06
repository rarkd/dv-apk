package X;

import F.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j extends G.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final G f477j;

    j(int i2, G g2) {
        this.f476i = i2;
        this.f477j = g2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f476i);
        G.c.m(parcel, 2, this.f477j, i2, false);
        G.c.b(parcel, iA);
    }
}
