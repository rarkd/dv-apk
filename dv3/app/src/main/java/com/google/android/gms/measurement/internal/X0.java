package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.EnumC0078a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.g6;
import com.google.android.gms.internal.measurement.m6;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class X0 extends AbstractC0404x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f2029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f2030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f2031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f2033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f2034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f2035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f2036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f2037q;

    X0(K1 k1, long j2) {
        super(k1);
        this.f2036p = 0L;
        this.f2037q = null;
        this.f2029i = j2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:37:0x0101  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0131  */
    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    /* JADX WARN: Code duplicated, block: B:42:0x0151  */
    /* JADX WARN: Code duplicated, block: B:45:0x016b  */
    /* JADX WARN: Code duplicated, block: B:48:0x018b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0194 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ae A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01d5 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d8 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0208  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e  */
    /* JADX WARN: Code duplicated, block: B:72:0x021e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0228  */
    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0241  */
    /* JADX WARN: Code duplicated, block: B:82:0x024e  */
    /* JADX WARN: Code duplicated, block: B:92:0x023d A[SYNTHETIC] */
    @Override // com.google.android.gms.measurement.internal.AbstractC0404x1
    protected final void l() {
        String str;
        String string;
        boolean z2;
        int iX;
        List listY;
        Iterator it;
        String strB;
        String str2;
        Context contextD;
        String strR;
        String packageName = this.f2160a.d().getPackageName();
        PackageManager packageManager = this.f2160a.d().getPackageManager();
        int i2 = Integer.MIN_VALUE;
        String installerPackageName = "unknown";
        String str3 = "Unknown";
        try {
            if (packageManager != null) {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    this.f2160a.f().r().b("Error retrieving app installer package name. appId", C0320g1.z(packageName));
                }
                if (installerPackageName == null) {
                    installerPackageName = "manual_install";
                } else if ("com.android.vending".equals(installerPackageName)) {
                    installerPackageName = "";
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(this.f2160a.d().getPackageName(), 0);
                    if (packageInfo != null) {
                        CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                        try {
                            str3 = packageInfo.versionName;
                            i2 = packageInfo.versionCode;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            str = str3;
                            str3 = string;
                            this.f2160a.f().r().c("Error retrieving package info. appId, appName", C0320g1.z(packageName), str3);
                            string = str3;
                            str3 = str;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = "Unknown";
                }
                this.f2023c = packageName;
                this.f2026f = installerPackageName;
                this.f2024d = str3;
                this.f2025e = i2;
                this.f2027g = string;
                this.f2028h = 0L;
                if (TextUtils.isEmpty(this.f2160a.O()) && "am".equals(this.f2160a.P())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iX = this.f2160a.x();
                switch (iX) {
                    case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                        this.f2160a.f().v().a("App measurement collection enabled");
                        break;
                    case 1:
                        this.f2160a.f().u().a("App measurement deactivated via the manifest");
                        break;
                    case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                        this.f2160a.f().v().a("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        this.f2160a.f().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case Platform.INFO /* 4 */:
                        this.f2160a.f().u().a("App measurement disabled via the manifest");
                        break;
                    case Platform.WARN /* 5 */:
                        this.f2160a.f().v().a("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        this.f2160a.f().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        this.f2160a.f().u().a("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        this.f2160a.f().u().a("App measurement disabled due to denied storage consent");
                        break;
                }
                this.f2033m = "";
                this.f2034n = "";
                this.f2160a.e();
                if (z2) {
                    this.f2034n = this.f2160a.O();
                }
                strB = V.x.b(this.f2160a.d(), "google_app_id", this.f2160a.R());
                this.f2033m = true != TextUtils.isEmpty(strB) ? strB : "";
                if (!TextUtils.isEmpty(strB)) {
                    contextD = this.f2160a.d();
                    strR = this.f2160a.R();
                    AbstractC0066n.i(contextD);
                    Resources resources = contextD.getResources();
                    if (!TextUtils.isEmpty(strR)) {
                        strR = V.m.a(contextD);
                    }
                    this.f2034n = V.m.b("admob_app_id", resources, strR);
                }
                if (iX == 0) {
                    C0310e1 c0310e1V = this.f2160a.f().v();
                    String str4 = this.f2023c;
                    if (TextUtils.isEmpty(this.f2033m)) {
                        str2 = this.f2034n;
                    } else {
                        str2 = this.f2033m;
                    }
                    c0310e1V.c("App measurement enabled for app package, google app id", str4, str2);
                }
                this.f2030j = null;
                this.f2160a.e();
                listY = this.f2160a.z().y("analytics.safelisted_events");
                if (listY != null) {
                    this.f2030j = listY;
                } else if (listY.isEmpty()) {
                    this.f2160a.f().x().a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listY.iterator();
                    do {
                        if (it.hasNext()) {
                            this.f2030j = listY;
                        }
                    } while (this.f2160a.N().Q("safelisted event", (String) it.next()));
                }
                if (packageManager != null) {
                    this.f2032l = L.b.a(this.f2160a.d()) ? 1 : 0;
                } else {
                    this.f2032l = 0;
                }
            }
            this.f2160a.f().r().b("PackageManager is null, app identity information might be inaccurate. appId", C0320g1.z(packageName));
            strB = V.x.b(this.f2160a.d(), "google_app_id", this.f2160a.R());
            this.f2033m = true != TextUtils.isEmpty(strB) ? strB : "";
            if (!TextUtils.isEmpty(strB)) {
                contextD = this.f2160a.d();
                strR = this.f2160a.R();
                AbstractC0066n.i(contextD);
                Resources resources2 = contextD.getResources();
                if (!TextUtils.isEmpty(strR)) {
                    strR = V.m.a(contextD);
                }
                this.f2034n = V.m.b("admob_app_id", resources2, strR);
            }
            if (iX == 0) {
                C0310e1 c0310e1V2 = this.f2160a.f().v();
                String str5 = this.f2023c;
                if (TextUtils.isEmpty(this.f2033m)) {
                    str2 = this.f2034n;
                } else {
                    str2 = this.f2033m;
                }
                c0310e1V2.c("App measurement enabled for app package, google app id", str5, str2);
            }
        } catch (IllegalStateException e2) {
            this.f2160a.f().r().c("Fetching Google App Id failed with exception. appId", C0320g1.z(packageName), e2);
        }
        string = "Unknown";
        this.f2023c = packageName;
        this.f2026f = installerPackageName;
        this.f2024d = str3;
        this.f2025e = i2;
        this.f2027g = string;
        this.f2028h = 0L;
        if (TextUtils.isEmpty(this.f2160a.O())) {
            z2 = false;
        } else {
            z2 = false;
        }
        iX = this.f2160a.x();
        switch (iX) {
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                this.f2160a.f().v().a("App measurement collection enabled");
                break;
            case 1:
                this.f2160a.f().u().a("App measurement deactivated via the manifest");
                break;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                this.f2160a.f().v().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                this.f2160a.f().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case Platform.INFO /* 4 */:
                this.f2160a.f().u().a("App measurement disabled via the manifest");
                break;
            case Platform.WARN /* 5 */:
                this.f2160a.f().v().a("App measurement disabled via the init parameters");
                break;
            case 6:
                this.f2160a.f().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                this.f2160a.f().u().a("App measurement disabled via the global data collection setting");
                break;
            default:
                this.f2160a.f().u().a("App measurement disabled due to denied storage consent");
                break;
        }
        this.f2033m = "";
        this.f2034n = "";
        this.f2160a.e();
        if (z2) {
            this.f2034n = this.f2160a.O();
        }
        this.f2030j = null;
        this.f2160a.e();
        listY = this.f2160a.z().y("analytics.safelisted_events");
        if (listY != null) {
            this.f2030j = listY;
        } else if (listY.isEmpty()) {
            this.f2160a.f().x().a("Safelisted event list is empty. Ignoring");
        } else {
            it = listY.iterator();
            do {
                if (it.hasNext()) {
                    this.f2030j = listY;
                }
            } while (this.f2160a.N().Q("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.f2032l = L.b.a(this.f2160a.d()) ? 1 : 0;
        } else {
            this.f2032l = 0;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0404x1
    protected final boolean n() {
        return true;
    }

    final int o() {
        i();
        return this.f2032l;
    }

    final int p() {
        i();
        return this.f2025e;
    }

    final o4 q(String str) {
        String str2;
        long j2;
        String str3;
        List list;
        h();
        String strS = s();
        String strT = t();
        i();
        String str4 = this.f2024d;
        i();
        long j3 = this.f2025e;
        i();
        AbstractC0066n.i(this.f2026f);
        String str5 = this.f2026f;
        this.f2160a.z().q();
        i();
        h();
        long j4 = this.f2028h;
        if (j4 == 0) {
            j4 j4VarN = this.f2160a.N();
            Context contextD = this.f2160a.d();
            String packageName = this.f2160a.d().getPackageName();
            j4VarN.h();
            AbstractC0066n.i(contextD);
            AbstractC0066n.e(packageName);
            PackageManager packageManager = contextD.getPackageManager();
            MessageDigest messageDigestT = j4.t();
            long jQ0 = -1;
            if (messageDigestT == null) {
                j4VarN.f2160a.f().r().a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (j4VarN.V(contextD, packageName)) {
                            jQ0 = 0;
                        } else {
                            Signature[] signatureArr = L.e.a(contextD).e(j4VarN.f2160a.d().getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                j4VarN.f2160a.f().w().a("Could not get signatures");
                            } else {
                                jQ0 = j4.q0(messageDigestT.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        j4VarN.f2160a.f().r().b("Package name not found", e2);
                        j4 = 0;
                    }
                }
                j4 = 0;
                this.f2028h = j4;
            }
            j4 = jQ0;
            this.f2028h = j4;
        }
        long j5 = j4;
        boolean zO = this.f2160a.o();
        boolean z2 = !this.f2160a.F().f2497q;
        h();
        if (this.f2160a.o()) {
            m6.c();
            if (this.f2160a.z().B(null, V0.f1957c0)) {
                this.f2160a.f().v().a("Disabled IID for tests.");
            } else {
                try {
                    Class<?> clsLoadClass = this.f2160a.d().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.f2160a.d());
                            if (objInvoke == null) {
                                str2 = null;
                            } else {
                                try {
                                    str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                } catch (Exception unused) {
                                    this.f2160a.f().x().a("Failed to retrieve Firebase Instance Id");
                                    str2 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            this.f2160a.f().y().a("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        K1 k1 = this.f2160a;
        long jA = k1.F().f2485e.a();
        long jMin = jA == 0 ? k1.f1789G : Math.min(k1.f1789G, jA);
        i();
        int i2 = this.f2032l;
        boolean zA = this.f2160a.z().A();
        C0384t1 c0384t1F = this.f2160a.F();
        c0384t1F.h();
        boolean z3 = c0384t1F.o().getBoolean("deferred_analytics_collection", false);
        i();
        String str6 = this.f2034n;
        Boolean boolT = this.f2160a.z().t("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolT == null ? null : Boolean.valueOf(!boolT.booleanValue());
        long j6 = this.f2029i;
        List list2 = this.f2030j;
        String strH = this.f2160a.F().q().h();
        if (this.f2031k == null) {
            j2 = j6;
            if (this.f2160a.z().B(null, V0.f1987r0)) {
                this.f2031k = this.f2160a.N().q();
            } else {
                this.f2031k = "";
            }
        } else {
            j2 = j6;
        }
        String str7 = this.f2031k;
        g6.c();
        String str8 = null;
        if (this.f2160a.z().B(null, V0.f1981o0)) {
            h();
            if (this.f2036p == 0) {
                str3 = str6;
                list = list2;
            } else {
                str3 = str6;
                list = list2;
                long jA2 = this.f2160a.a().a() - this.f2036p;
                if (this.f2035o != null && jA2 > 86400000 && this.f2037q == null) {
                    v();
                }
            }
            if (this.f2035o == null) {
                v();
            }
            str8 = this.f2035o;
        } else {
            str3 = str6;
            list = list2;
        }
        return new o4(strS, strT, str4, j3, str5, 74029L, j5, str, zO, z2, str2, 0L, jMin, i2, zA, z3, str3, boolValueOf, j2, list, (String) null, strH, str7, str8);
    }

    final String r() {
        i();
        return this.f2034n;
    }

    final String s() {
        i();
        AbstractC0066n.i(this.f2023c);
        return this.f2023c;
    }

    final String t() {
        h();
        i();
        AbstractC0066n.i(this.f2033m);
        return this.f2033m;
    }

    final List u() {
        return this.f2030j;
    }

    final void v() {
        String str;
        h();
        if (this.f2160a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            this.f2160a.N().u().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            this.f2160a.f().q().a("Analytics Storage consent is not granted");
            str = null;
        }
        this.f2160a.f().q().a(String.format("Resetting session stitching token to %s", str == null ? "null" : "not null"));
        this.f2035o = str;
        this.f2036p = this.f2160a.a().a();
    }

    final boolean w(String str) {
        String str2 = this.f2037q;
        boolean z2 = false;
        if (str2 != null && !str2.equals(str)) {
            z2 = true;
        }
        this.f2037q = str;
        return z2;
    }
}
