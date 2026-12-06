package F;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class L extends R.b implements InterfaceC0062j {
    public L() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // R.b
    protected final boolean a(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 == 1) {
            int i4 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) R.c.a(parcel, Bundle.CREATOR);
            R.c.b(parcel);
            I(i4, strongBinder, bundle);
        } else if (i2 == 2) {
            int i5 = parcel.readInt();
            Bundle bundle2 = (Bundle) R.c.a(parcel, Bundle.CREATOR);
            R.c.b(parcel);
            k(i5, bundle2);
        } else {
            if (i2 != 3) {
                return false;
            }
            int i6 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            a0 a0Var = (a0) R.c.a(parcel, a0.CREATOR);
            R.c.b(parcel);
            E(i6, strongBinder2, a0Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
