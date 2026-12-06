package F;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: F.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0064l extends G.a {
    public static final Parcelable.Creator<C0064l> CREATOR = new F();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f336q;

    public C0064l(int i2, int i3, int i4, long j2, long j3, String str, String str2, int i5, int i6) {
        this.f328i = i2;
        this.f329j = i3;
        this.f330k = i4;
        this.f331l = j2;
        this.f332m = j3;
        this.f333n = str;
        this.f334o = str2;
        this.f335p = i5;
        this.f336q = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f328i);
        G.c.i(parcel, 2, this.f329j);
        G.c.i(parcel, 3, this.f330k);
        G.c.k(parcel, 4, this.f331l);
        G.c.k(parcel, 5, this.f332m);
        G.c.n(parcel, 6, this.f333n, false);
        G.c.n(parcel, 7, this.f334o, false);
        G.c.i(parcel, 8, this.f335p);
        G.c.i(parcel, 9, this.f336q);
        G.c.b(parcel, iA);
    }
}
