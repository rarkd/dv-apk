package C;

import F.AbstractC0066n;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;

/* JADX INFO: renamed from: C.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0051o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0051o f129c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f131b;

    public C0051o(Context context) {
        this.f130a = context.getApplicationContext();
    }

    public static C0051o a(Context context) {
        AbstractC0066n.i(context);
        synchronized (C0051o.class) {
            try {
                if (f129c == null) {
                    D.d(context);
                    f129c = new C0051o(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f129c;
    }

    static final z d(PackageInfo packageInfo, z... zVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        A a2 = new A(packageInfo.signatures[0].toByteArray());
        for (int i2 = 0; i2 < zVarArr.length; i2++) {
            if (zVarArr[i2].equals(a2)) {
                return zVarArr[i2];
            }
        }
        return null;
    }

    public static final boolean e(PackageInfo packageInfo, boolean z2) {
        if (z2 && packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z2 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z2 ? d(packageInfo, C.f76a) : d(packageInfo, C.f76a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    private final N f(String str, boolean z2, boolean z3) {
        N nC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return N.c("null pkg");
        }
        if (str.equals(this.f131b)) {
            return N.b();
        }
        if (D.e()) {
            nC = D.b(str, AbstractC0050n.d(this.f130a), false, false);
        } else {
            try {
                PackageInfo packageInfo = this.f130a.getPackageManager().getPackageInfo(str, 64);
                boolean zD = AbstractC0050n.d(this.f130a);
                if (packageInfo == null) {
                    nC = N.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        nC = N.c("single cert required");
                    } else {
                        A a2 = new A(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        N nA = D.a(str2, a2, zD, false);
                        nC = (!nA.f99a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !D.a(str2, a2, false, true).f99a) ? nA : N.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                return N.d("no pkg ".concat(str), e2);
            }
        }
        if (nC.f99a) {
            this.f131b = str;
        }
        return nC;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (AbstractC0050n.d(this.f130a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i2) {
        N nC;
        String[] packagesForUid = this.f130a.getPackageManager().getPackagesForUid(i2);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            nC = N.c("no pkgs");
        } else {
            nC = null;
            for (String str : packagesForUid) {
                nC = f(str, false, false);
                if (!nC.f99a) {
                }
            }
            AbstractC0066n.i(nC);
        }
        nC.e();
        return nC.f99a;
    }
}
