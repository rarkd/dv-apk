package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class G extends G.a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f89i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f91k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f92l;

    G(boolean z2, String str, int i2, int i3) {
        this.f89i = z2;
        this.f90j = str;
        this.f91k = O.a(i2) - 1;
        this.f92l = t.a(i3) - 1;
    }

    public final String d() {
        return this.f90j;
    }

    public final boolean g() {
        return this.f89i;
    }

    public final int h() {
        return t.a(this.f92l);
    }

    public final int j() {
        return O.a(this.f91k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.c(parcel, 1, this.f89i);
        G.c.n(parcel, 2, this.f90j, false);
        G.c.i(parcel, 3, this.f91k);
        G.c.i(parcel, 4, this.f92l);
        G.c.b(parcel, iA);
    }
}
