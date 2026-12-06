package F;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = G.b.u(parcel);
        int iP = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = G.b.n(parcel);
            int i2 = G.b.i(iN);
            if (i2 == 1) {
                iP = G.b.p(parcel, iN);
            } else if (i2 == 2) {
                account = (Account) G.b.c(parcel, iN, Account.CREATOR);
            } else if (i2 == 3) {
                iP2 = G.b.p(parcel, iN);
            } else if (i2 != 4) {
                G.b.t(parcel, iN);
            } else {
                googleSignInAccount = (GoogleSignInAccount) G.b.c(parcel, iN, GoogleSignInAccount.CREATOR);
            }
        }
        G.b.h(parcel, iU);
        return new G(iP, account, iP2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new G[i2];
    }
}
