package F;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: F.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0057e extends G.a {
    public static final Parcelable.Creator<C0057e> CREATOR = new c0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0068p f277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f281m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int[] f282n;

    public C0057e(C0068p c0068p, boolean z2, boolean z3, int[] iArr, int i2, int[] iArr2) {
        this.f277i = c0068p;
        this.f278j = z2;
        this.f279k = z3;
        this.f280l = iArr;
        this.f281m = i2;
        this.f282n = iArr2;
    }

    public int d() {
        return this.f281m;
    }

    public int[] g() {
        return this.f280l;
    }

    public int[] h() {
        return this.f282n;
    }

    public boolean j() {
        return this.f278j;
    }

    public boolean k() {
        return this.f279k;
    }

    public final C0068p l() {
        return this.f277i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.m(parcel, 1, this.f277i, i2, false);
        G.c.c(parcel, 2, j());
        G.c.c(parcel, 3, k());
        G.c.j(parcel, 4, g(), false);
        G.c.i(parcel, 5, d());
        G.c.j(parcel, 6, h(), false);
        G.c.b(parcel, iA);
    }
}
