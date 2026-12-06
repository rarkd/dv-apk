package F;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: F.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0068p extends G.a {
    public static final Parcelable.Creator<C0068p> CREATOR = new T();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f352m;

    public C0068p(int i2, boolean z2, boolean z3, int i3, int i4) {
        this.f348i = i2;
        this.f349j = z2;
        this.f350k = z3;
        this.f351l = i3;
        this.f352m = i4;
    }

    public int d() {
        return this.f351l;
    }

    public int g() {
        return this.f352m;
    }

    public boolean h() {
        return this.f349j;
    }

    public boolean j() {
        return this.f350k;
    }

    public int k() {
        return this.f348i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, k());
        G.c.c(parcel, 2, h());
        G.c.c(parcel, 3, j());
        G.c.i(parcel, 4, d());
        G.c.i(parcel, 5, g());
        G.c.b(parcel, iA);
    }
}
