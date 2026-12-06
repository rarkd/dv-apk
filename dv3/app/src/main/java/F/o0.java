package F;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends R.a implements q0 {
    o0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // F.q0
    public final int c() {
        Parcel parcelA = a(2, e());
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }

    @Override // F.q0
    public final M.a d() {
        Parcel parcelA = a(1, e());
        M.a aVarE = M.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }
}
