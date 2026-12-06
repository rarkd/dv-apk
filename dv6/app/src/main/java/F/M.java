package F;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
final class M implements InterfaceC0063k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f210a;

    M(IBinder iBinder) {
        this.f210a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f210a;
    }

    @Override // F.InterfaceC0063k
    public final void q(InterfaceC0062j interfaceC0062j, C0058f c0058f) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC0062j != null ? interfaceC0062j.asBinder() : null);
            if (c0058f != null) {
                parcelObtain.writeInt(1);
                d0.a(c0058f, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f210a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
