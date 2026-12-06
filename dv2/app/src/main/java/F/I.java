package F;

import C.C0038b;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class I extends G.a {
    public static final Parcelable.Creator<I> CREATOR = new J();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final IBinder f203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0038b f204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f206m;

    I(int i2, IBinder iBinder, C0038b c0038b, boolean z2, boolean z3) {
        this.f202i = i2;
        this.f203j = iBinder;
        this.f204k = c0038b;
        this.f205l = z2;
        this.f206m = z3;
    }

    public final C0038b d() {
        return this.f204k;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i2 = (I) obj;
        return this.f204k.equals(i2.f204k) && AbstractC0065m.a(g(), i2.g());
    }

    public final InterfaceC0061i g() {
        IBinder iBinder = this.f203j;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC0061i.a.e(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f202i);
        G.c.h(parcel, 2, this.f203j, false);
        G.c.m(parcel, 3, this.f204k, i2, false);
        G.c.c(parcel, 4, this.f205l);
        G.c.c(parcel, 5, this.f206m);
        G.c.b(parcel, iA);
    }
}
