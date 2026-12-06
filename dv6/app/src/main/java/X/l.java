package X;

import C.C0038b;
import F.I;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l extends G.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0038b f479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final I f480k;

    l(int i2, C0038b c0038b, I i3) {
        this.f478i = i2;
        this.f479j = c0038b;
        this.f480k = i3;
    }

    public final C0038b d() {
        return this.f479j;
    }

    public final I g() {
        return this.f480k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f478i);
        G.c.m(parcel, 2, this.f479j, i2, false);
        G.c.m(parcel, 3, this.f480k, i2, false);
        G.c.b(parcel, iA);
    }
}
