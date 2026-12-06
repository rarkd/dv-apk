package X;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends G.a {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f475j;

    public h(List list, String str) {
        this.f474i = list;
        this.f475j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.o(parcel, 1, this.f474i, false);
        G.c.n(parcel, 2, this.f475j, false);
        G.c.b(parcel, iA);
    }
}
