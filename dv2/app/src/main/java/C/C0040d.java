package C;

import F.AbstractC0065m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0040d extends G.a {
    public static final Parcelable.Creator<C0040d> CREATOR = new s();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f115k;

    public C0040d(String str, int i2, long j2) {
        this.f113i = str;
        this.f114j = i2;
        this.f115k = j2;
    }

    public String d() {
        return this.f113i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0040d) {
            C0040d c0040d = (C0040d) obj;
            if (((d() != null && d().equals(c0040d.d())) || (d() == null && c0040d.d() == null)) && g() == c0040d.g()) {
                return true;
            }
        }
        return false;
    }

    public long g() {
        long j2 = this.f115k;
        return j2 == -1 ? this.f114j : j2;
    }

    public final int hashCode() {
        return AbstractC0065m.b(d(), Long.valueOf(g()));
    }

    public final String toString() {
        AbstractC0065m.a aVarC = AbstractC0065m.c(this);
        aVarC.a("name", d());
        aVarC.a("version", Long.valueOf(g()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.n(parcel, 1, d(), false);
        G.c.i(parcel, 2, this.f114j);
        G.c.k(parcel, 3, g());
        G.c.b(parcel, iA);
    }

    public C0040d(String str, long j2) {
        this.f113i = str;
        this.f115k = j2;
        this.f114j = -1;
    }
}
