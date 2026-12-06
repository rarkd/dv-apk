package C;

import F.p0;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class I extends G.a {
    public static final Parcelable.Creator<I> CREATOR = new J();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f93i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z f94j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f95k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f96l;

    I(String str, z zVar, boolean z2, boolean z3) {
        this.f93i = str;
        this.f94j = zVar;
        this.f95k = z2;
        this.f96l = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = G.c.a(parcel);
        G.c.n(parcel, 1, this.f93i, false);
        z zVar = this.f94j;
        if (zVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            zVar = null;
        }
        G.c.h(parcel, 2, zVar, false);
        G.c.c(parcel, 3, this.f95k);
        G.c.c(parcel, 4, this.f96l);
        G.c.b(parcel, iA);
    }

    I(String str, IBinder iBinder, boolean z2, boolean z3) {
        this.f93i = str;
        A a2 = null;
        if (iBinder != null) {
            try {
                M.a aVarD = p0.e(iBinder).d();
                byte[] bArr = aVarD == null ? null : (byte[]) M.b.f(aVarD);
                if (bArr != null) {
                    a2 = new A(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e2) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e2);
            }
        }
        this.f94j = a2;
        this.f95k = z2;
        this.f96l = z3;
    }
}
