package C;

import F.AbstractC0066n;
import F.p0;
import F.q0;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
abstract class z extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f138a;

    protected z(byte[] bArr) {
        AbstractC0066n.a(bArr.length == 25);
        this.f138a = Arrays.hashCode(bArr);
    }

    protected static byte[] f(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    abstract byte[] L();

    @Override // F.q0
    public final int c() {
        return this.f138a;
    }

    @Override // F.q0
    public final M.a d() {
        return M.b.L(L());
    }

    public final boolean equals(Object obj) {
        M.a aVarD;
        if (obj != null && (obj instanceof q0)) {
            try {
                q0 q0Var = (q0) obj;
                if (q0Var.c() == this.f138a && (aVarD = q0Var.d()) != null) {
                    return Arrays.equals(L(), (byte[]) M.b.f(aVarD));
                }
                return false;
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f138a;
    }
}
