package F;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class G extends G.a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Account f199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final GoogleSignInAccount f201l;

    G(int i2, Account account, int i3, GoogleSignInAccount googleSignInAccount) {
        this.f198i = i2;
        this.f199j = account;
        this.f200k = i3;
        this.f201l = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.i(parcel, 1, this.f198i);
        G.c.m(parcel, 2, this.f199j, i2, false);
        G.c.i(parcel, 3, this.f200k);
        G.c.m(parcel, 4, this.f201l, i2, false);
        G.c.b(parcel, iA);
    }

    public G(Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i2, googleSignInAccount);
    }
}
