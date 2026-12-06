package F;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class r extends G.a {
    public static final Parcelable.Creator<r> CREATOR = new C0073v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f356j;

    public r(int i2, List list) {
        this.f355i = i2;
        this.f356j = list;
    }

    public final int d() {
        return this.f355i;
    }

    public final List g() {
        return this.f356j;
    }

    public final void h(C0064l c0064l) {
        if (this.f356j == null) {
            this.f356j = new ArrayList();
        }
        this.f356j.add(c0064l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f355i);
        G.c.q(parcel, 2, this.f356j, false);
        G.c.b(parcel, iA);
    }
}
