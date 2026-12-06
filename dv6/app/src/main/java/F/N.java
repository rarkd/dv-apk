package F;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class N extends R.a implements P {
    N(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // F.P
    public final C.G F(C.E e2) {
        Parcel parcelE = e();
        R.c.d(parcelE, e2);
        Parcel parcelA = a(8, parcelE);
        C.G g2 = (C.G) R.c.a(parcelA, C.G.CREATOR);
        parcelA.recycle();
        return g2;
    }

    @Override // F.P
    public final boolean J(C.I i2, M.a aVar) {
        Parcel parcelE = e();
        R.c.d(parcelE, i2);
        R.c.e(parcelE, aVar);
        Parcel parcelA = a(5, parcelE);
        boolean zF = R.c.f(parcelA);
        parcelA.recycle();
        return zF;
    }

    @Override // F.P
    public final boolean g() {
        Parcel parcelA = a(7, e());
        boolean zF = R.c.f(parcelA);
        parcelA.recycle();
        return zF;
    }

    @Override // F.P
    public final C.G t(C.E e2) {
        Parcel parcelE = e();
        R.c.d(parcelE, e2);
        Parcel parcelA = a(6, parcelE);
        C.G g2 = (C.G) R.c.a(parcelA, C.G.CREATOR);
        parcelA.recycle();
        return g2;
    }
}
