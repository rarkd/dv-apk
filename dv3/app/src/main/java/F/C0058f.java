package F;

import C.C0040d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: renamed from: F.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0058f extends G.a {
    public static final Parcelable.Creator<C0058f> CREATOR = new d0();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Scope[] f289w = new Scope[0];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final C0040d[] f290x = new C0040d[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    IBinder f295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Scope[] f296n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Bundle f297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Account f298p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    C0040d[] f299q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    C0040d[] f300r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f301s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f302t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f303u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f304v;

    C0058f(int i2, int i3, int i4, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C0040d[] c0040dArr, C0040d[] c0040dArr2, boolean z2, int i5, boolean z3, String str2) {
        scopeArr = scopeArr == null ? f289w : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c0040dArr = c0040dArr == null ? f290x : c0040dArr;
        c0040dArr2 = c0040dArr2 == null ? f290x : c0040dArr2;
        this.f291i = i2;
        this.f292j = i3;
        this.f293k = i4;
        if ("com.google.android.gms".equals(str)) {
            this.f294l = "com.google.android.gms";
        } else {
            this.f294l = str;
        }
        if (i2 < 2) {
            this.f298p = iBinder != null ? AbstractBinderC0053a.f(InterfaceC0061i.a.e(iBinder)) : null;
        } else {
            this.f295m = iBinder;
            this.f298p = account;
        }
        this.f296n = scopeArr;
        this.f297o = bundle;
        this.f299q = c0040dArr;
        this.f300r = c0040dArr2;
        this.f301s = z2;
        this.f302t = i5;
        this.f303u = z3;
        this.f304v = str2;
    }

    public final String d() {
        return this.f304v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        d0.a(this, parcel, i2);
    }
}
