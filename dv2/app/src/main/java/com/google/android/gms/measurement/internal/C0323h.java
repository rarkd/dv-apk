package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0323h extends AbstractC0306d2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f2206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0318g f2207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f2208d;

    C0323h(K1 k1) {
        super(k1);
        this.f2207c = new InterfaceC0318g() { // from class: com.google.android.gms.measurement.internal.f
            @Override // com.google.android.gms.measurement.internal.InterfaceC0318g
            public final String b(String str, String str2) {
                return null;
            }
        };
    }

    public static final long I() {
        return ((Long) V0.f1960e.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) V0.f1930E.a(null)).longValue();
    }

    private final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            AbstractC0066n.i(str3);
            return str3;
        } catch (ClassNotFoundException e2) {
            this.f2160a.f().r().b("Could not find SystemProperties class", e2);
            return "";
        } catch (IllegalAccessException e3) {
            this.f2160a.f().r().b("Could not access SystemProperties.get()", e3);
            return "";
        } catch (NoSuchMethodException e4) {
            this.f2160a.f().r().b("Could not find SystemProperties.get() method", e4);
            return "";
        } catch (InvocationTargetException e5) {
            this.f2160a.f().r().b("SystemProperties.get() threw an exception", e5);
            return "";
        }
    }

    public final boolean A() {
        Boolean boolT = t("google_analytics_adid_collection_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean B(String str, U0 u1) {
        if (str == null) {
            return ((Boolean) u1.a(null)).booleanValue();
        }
        String strB = this.f2207c.b(str, u1.b());
        return TextUtils.isEmpty(strB) ? ((Boolean) u1.a(null)).booleanValue() : ((Boolean) u1.a(Boolean.valueOf("1".equals(strB)))).booleanValue();
    }

    public final boolean C(String str) {
        return "1".equals(this.f2207c.b(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean boolT = t("google_analytics_automatic_screen_reporting_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean E() {
        this.f2160a.e();
        Boolean boolT = t("firebase_analytics_collection_deactivated");
        return boolT != null && boolT.booleanValue();
    }

    public final boolean F(String str) {
        return "1".equals(this.f2207c.b(str, "measurement.event_sampling_enabled"));
    }

    final boolean G() {
        if (this.f2206b == null) {
            Boolean boolT = t("app_measurement_lite");
            this.f2206b = boolT;
            if (boolT == null) {
                this.f2206b = Boolean.FALSE;
            }
        }
        return this.f2206b.booleanValue() || !this.f2160a.s();
    }

    public final boolean H() {
        if (this.f2208d == null) {
            synchronized (this) {
                try {
                    if (this.f2208d == null) {
                        ApplicationInfo applicationInfo = this.f2160a.d().getApplicationInfo();
                        String strA = J.l.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z2 = false;
                            if (str != null && str.equals(strA)) {
                                z2 = true;
                            }
                            this.f2208d = Boolean.valueOf(z2);
                        }
                        if (this.f2208d == null) {
                            this.f2208d = Boolean.TRUE;
                            this.f2160a.f().r().a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f2208d.booleanValue();
    }

    public final double k(String str, U0 u1) {
        if (str == null) {
            return ((Double) u1.a(null)).doubleValue();
        }
        String strB = this.f2207c.b(str, u1.b());
        if (TextUtils.isEmpty(strB)) {
            return ((Double) u1.a(null)).doubleValue();
        }
        try {
            return ((Double) u1.a(Double.valueOf(Double.parseDouble(strB)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) u1.a(null)).doubleValue();
        }
    }

    final int l(String str) {
        return p(str, V0.f1934I, 500, 2000);
    }

    public final int m() {
        j4 j4VarN = this.f2160a.N();
        Boolean boolJ = j4VarN.f2160a.L().J();
        if (j4VarN.o0() < 201500) {
            return (boolJ == null || boolJ.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int n(String str) {
        return p(str, V0.f1935J, 25, 100);
    }

    public final int o(String str, U0 u1) {
        if (str == null) {
            return ((Integer) u1.a(null)).intValue();
        }
        String strB = this.f2207c.b(str, u1.b());
        if (TextUtils.isEmpty(strB)) {
            return ((Integer) u1.a(null)).intValue();
        }
        try {
            return ((Integer) u1.a(Integer.valueOf(Integer.parseInt(strB)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) u1.a(null)).intValue();
        }
    }

    public final int p(String str, U0 u1, int i2, int i3) {
        return Math.max(Math.min(o(str, u1), i3), i2);
    }

    public final long q() {
        this.f2160a.e();
        return 74029L;
    }

    public final long r(String str, U0 u1) {
        if (str == null) {
            return ((Long) u1.a(null)).longValue();
        }
        String strB = this.f2207c.b(str, u1.b());
        if (TextUtils.isEmpty(strB)) {
            return ((Long) u1.a(null)).longValue();
        }
        try {
            return ((Long) u1.a(Long.valueOf(Long.parseLong(strB)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) u1.a(null)).longValue();
        }
    }

    final Bundle s() {
        try {
            if (this.f2160a.d().getPackageManager() == null) {
                this.f2160a.f().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = L.e.a(this.f2160a.d()).c(this.f2160a.d().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            this.f2160a.f().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            this.f2160a.f().r().b("Failed to load metadata: Package name not found", e2);
            return null;
        }
    }

    final Boolean t(String str) {
        AbstractC0066n.e(str);
        Bundle bundleS = s();
        if (bundleS == null) {
            this.f2160a.f().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleS.containsKey(str)) {
            return Boolean.valueOf(bundleS.getBoolean(str));
        }
        return null;
    }

    public final String u() {
        return j("debug.firebase.analytics.app", "");
    }

    public final String v() {
        return j("debug.deferred.deeplink", "");
    }

    final String w() {
        this.f2160a.e();
        return "FA";
    }

    public final String x(String str, U0 u1) {
        return str == null ? (String) u1.a(null) : (String) u1.a(this.f2207c.b(str, u1.b()));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    final List y(String str) {
        Integer numValueOf;
        String[] stringArray;
        AbstractC0066n.e("analytics.safelisted_events");
        Bundle bundleS = s();
        if (bundleS != null) {
            if (bundleS.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleS.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.f2160a.d().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e2) {
                    this.f2160a.f().r().b("Failed to load string array from metadata: resource not found", e2);
                }
            }
            return null;
        }
        this.f2160a.f().r().a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.f2160a.d().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    final void z(InterfaceC0318g interfaceC0318g) {
        this.f2207c = interfaceC0318g;
    }
}
