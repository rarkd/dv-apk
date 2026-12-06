package C;

import F.AbstractC0066n;
import F.P;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
abstract class D {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile P f81e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Context f83g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final B f77a = new v(z.f("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final B f78b = new w(z.f("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final B f79c = new x(z.f("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final B f80d = new y(z.f("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f82f = new Object();

    static N a(String str, z zVar, boolean z2, boolean z3) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, zVar, z2, z3);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static N b(String str, boolean z2, boolean z3, boolean z4) {
        return g(str, z2, false, false, true);
    }

    static /* synthetic */ String c(boolean z2, String str, z zVar) {
        String str2 = (z2 || !f(str, zVar, true, false).f99a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = J.a.b("SHA-256");
        AbstractC0066n.i(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, J.i.a(messageDigestB.digest(zVar.L())), Boolean.valueOf(z2), "12451000.false");
    }

    static synchronized void d(Context context) {
        if (f83g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f83g = context.getApplicationContext();
        }
    }

    static boolean e() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                return f81e.g();
            } catch (RemoteException | DynamiteModule.a e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return false;
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static N f(final String str, final z zVar, final boolean z2, boolean z3) {
        try {
            h();
            AbstractC0066n.i(f83g);
            try {
                return f81e.J(new I(str, zVar, z2, z3), M.b.L(f83g.getPackageManager())) ? N.b() : new L(new Callable() { // from class: C.u
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return D.c(z2, str, zVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return N.d("module call", e2);
            }
        } catch (DynamiteModule.a e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return N.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [M.a, android.os.IBinder] */
    private static N g(String str, boolean z2, boolean z3, boolean z4, boolean z5) {
        N nD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            AbstractC0066n.i(f83g);
            try {
                h();
                E e2 = new E(str, z2, false, M.b.L(f83g), false);
                try {
                    G gT = z5 ? f81e.t(e2) : f81e.F(e2);
                    if (gT.g()) {
                        nD = N.f(gT.h());
                    } else {
                        String strD = gT.d();
                        PackageManager.NameNotFoundException nameNotFoundException = gT.j() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strD == null) {
                            strD = "error checking package certificate";
                        }
                        nD = N.g(gT.h(), gT.j(), strD, nameNotFoundException);
                    }
                } catch (RemoteException e3) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                    nD = N.d("module call", e3);
                }
            } catch (DynamiteModule.a e4) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                nD = N.d("module init: ".concat(String.valueOf(e4.getMessage())), e4);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return nD;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    private static void h() {
        if (f81e != null) {
            return;
        }
        AbstractC0066n.i(f83g);
        synchronized (f82f) {
            try {
                if (f81e == null) {
                    f81e = F.O.e(DynamiteModule.d(f83g, DynamiteModule.f956f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
