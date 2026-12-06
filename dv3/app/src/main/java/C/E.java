package C;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class E extends G.a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f84i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f85j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f86k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Context f87l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f88m;

    E(String str, boolean z2, boolean z3, IBinder iBinder, boolean z4) {
        this.f84i = str;
        this.f85j = z2;
        this.f86k = z3;
        this.f87l = (Context) M.b.f(M.a.AbstractBinderC0003a.e(iBinder));
        this.f88m = z4;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [M.a, android.os.IBinder] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.n(parcel, 1, this.f84i, false);
        G.c.c(parcel, 2, this.f85j);
        G.c.c(parcel, 3, this.f86k);
        G.c.h(parcel, 4, M.b.L(this.f87l), false);
        G.c.c(parcel, 5, this.f88m);
        G.c.b(parcel, iA);
    }
}
