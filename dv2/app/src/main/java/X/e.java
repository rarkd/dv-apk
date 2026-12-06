package X;

import android.os.Parcel;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends P.b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // P.b
    protected final boolean L(int i2, Parcel parcel, Parcel parcel2, int i3) {
        switch (i2) {
            case 3:
                P.c.b(parcel);
                break;
            case Platform.INFO /* 4 */:
                P.c.b(parcel);
                break;
            case Platform.WARN /* 5 */:
            default:
                return false;
            case 6:
                P.c.b(parcel);
                break;
            case 7:
                P.c.b(parcel);
                break;
            case 8:
                l lVar = (l) P.c.a(parcel, l.CREATOR);
                P.c.b(parcel);
                D(lVar);
                break;
            case 9:
                P.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
