package F;

import C.C0040d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Parcelable.Creator {
    static void a(C0058f c0058f, Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, c0058f.f291i);
        G.c.i(parcel, 2, c0058f.f292j);
        G.c.i(parcel, 3, c0058f.f293k);
        G.c.n(parcel, 4, c0058f.f294l, false);
        G.c.h(parcel, 5, c0058f.f295m, false);
        G.c.p(parcel, 6, c0058f.f296n, i2, false);
        G.c.e(parcel, 7, c0058f.f297o, false);
        G.c.m(parcel, 8, c0058f.f298p, i2, false);
        G.c.p(parcel, 10, c0058f.f299q, i2, false);
        G.c.p(parcel, 11, c0058f.f300r, i2, false);
        G.c.c(parcel, 12, c0058f.f301s);
        G.c.i(parcel, 13, c0058f.f302t);
        G.c.c(parcel, 14, c0058f.f303u);
        G.c.n(parcel, 15, c0058f.d(), false);
        G.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        Scope[] scopeArr = C0058f.f289w;
        Bundle bundle = new Bundle();
        C0040d[] c0040dArr = C0058f.f290x;
        C0040d[] c0040dArr2 = c0040dArr;
        String strD = null;
        IBinder iBinderO = null;
        Account account = null;
        String strD2 = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        boolean zJ = false;
        int iP4 = 0;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            switch (G.b.i(iN)) {
                case 1:
                    iP = G.b.p(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    iP2 = G.b.p(parcel, iN);
                    break;
                case 3:
                    iP3 = G.b.p(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    strD = G.b.d(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    iBinderO = G.b.o(parcel, iN);
                    break;
                case 6:
                    scopeArr = (Scope[]) G.b.f(parcel, iN, Scope.CREATOR);
                    break;
                case 7:
                    bundle = G.b.a(parcel, iN);
                    break;
                case 8:
                    account = (Account) G.b.c(parcel, iN, Account.CREATOR);
                    break;
                case 9:
                default:
                    G.b.t(parcel, iN);
                    break;
                case 10:
                    c0040dArr = (C0040d[]) G.b.f(parcel, iN, C0040d.CREATOR);
                    break;
                case 11:
                    c0040dArr2 = (C0040d[]) G.b.f(parcel, iN, C0040d.CREATOR);
                    break;
                case 12:
                    zJ = G.b.j(parcel, iN);
                    break;
                case 13:
                    iP4 = G.b.p(parcel, iN);
                    break;
                case 14:
                    zJ2 = G.b.j(parcel, iN);
                    break;
                case 15:
                    strD2 = G.b.d(parcel, iN);
                    break;
            }
        }
        G.b.h(parcel, iU);
        return new C0058f(iP, iP2, iP3, strD, iBinderO, scopeArr, bundle, account, c0040dArr, c0040dArr2, zJ, iP4, zJ2, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0058f[i2];
    }
}
