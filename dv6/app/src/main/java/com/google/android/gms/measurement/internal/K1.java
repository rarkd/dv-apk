package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;
import V.EnumC0078a;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C0220q0;
import com.google.android.gms.internal.measurement.C0273x5;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class K1 implements InterfaceC0316f2 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static volatile K1 f1782H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile Boolean f1783A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected Boolean f1784B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected Boolean f1785C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f1786D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f1787E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final long f1789G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0298c f1795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0323h f1796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0384t1 f1797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0320g1 f1798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final I1 f1799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final M3 f1800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j4 f1801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0295b1 f1802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final J.d f1803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final W2 f1804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final J2 f1805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final B0 f1806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final N2 f1807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f1808s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C0290a1 f1809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C0401w3 f1810u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C0363p f1811v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private X0 f1812w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f1814y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f1815z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1813x = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final AtomicInteger f1788F = new AtomicInteger(0);

    K1(C0326h2 c0326h2) {
        Bundle bundle;
        AbstractC0066n.i(c0326h2);
        Context context = c0326h2.f2214a;
        C0298c c0298c = new C0298c(context);
        this.f1795f = c0298c;
        T0.f1902a = c0298c;
        this.f1790a = context;
        this.f1791b = c0326h2.f2215b;
        this.f1792c = c0326h2.f2216c;
        this.f1793d = c0326h2.f2217d;
        this.f1794e = c0326h2.f2221h;
        this.f1783A = c0326h2.f2218e;
        this.f1808s = c0326h2.f2223j;
        this.f1786D = true;
        C0220q0 c0220q0 = c0326h2.f2220g;
        if (c0220q0 != null && (bundle = c0220q0.f1492o) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f1784B = (Boolean) obj;
            }
            Object obj2 = c0220q0.f1492o.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f1785C = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.V2.e(context);
        J.d dVarD = J.g.d();
        this.f1803n = dVarD;
        Long l2 = c0326h2.f2222i;
        this.f1789G = l2 != null ? l2.longValue() : dVarD.a();
        this.f1796g = new C0323h(this);
        C0384t1 c0384t1 = new C0384t1(this);
        c0384t1.l();
        this.f1797h = c0384t1;
        C0320g1 c0320g1 = new C0320g1(this);
        c0320g1.l();
        this.f1798i = c0320g1;
        j4 j4Var = new j4(this);
        j4Var.l();
        this.f1801l = j4Var;
        this.f1802m = new C0295b1(new C0321g2(c0326h2, this));
        this.f1806q = new B0(this);
        W2 w2 = new W2(this);
        w2.j();
        this.f1804o = w2;
        J2 j2 = new J2(this);
        j2.j();
        this.f1805p = j2;
        M3 m3 = new M3(this);
        m3.j();
        this.f1800k = m3;
        N2 n2 = new N2(this);
        n2.l();
        this.f1807r = n2;
        I1 i1 = new I1(this);
        i1.l();
        this.f1799j = i1;
        C0220q0 c0220q1 = c0326h2.f2220g;
        boolean z2 = c0220q1 == null || c0220q1.f1487j == 0;
        if (context.getApplicationContext() instanceof Application) {
            J2 j2I = I();
            if (j2I.f2160a.f1790a.getApplicationContext() instanceof Application) {
                Application application = (Application) j2I.f2160a.f1790a.getApplicationContext();
                if (j2I.f1761c == null) {
                    j2I.f1761c = new I2(j2I, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(j2I.f1761c);
                    application.registerActivityLifecycleCallbacks(j2I.f1761c);
                    j2I.f2160a.f().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            f().w().a("Application context is not an Application");
        }
        i1.z(new J1(this, c0326h2));
    }

    public static K1 H(Context context, C0220q0 c0220q0, Long l2) {
        Bundle bundle;
        if (c0220q0 != null && (c0220q0.f1490m == null || c0220q0.f1491n == null)) {
            c0220q0 = new C0220q0(c0220q0.f1486i, c0220q0.f1487j, c0220q0.f1488k, c0220q0.f1489l, null, null, c0220q0.f1492o, null);
        }
        AbstractC0066n.i(context);
        AbstractC0066n.i(context.getApplicationContext());
        if (f1782H == null) {
            synchronized (K1.class) {
                try {
                    if (f1782H == null) {
                        f1782H = new K1(new C0326h2(context, c0220q0, l2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (c0220q0 != null && (bundle = c0220q0.f1492o) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            AbstractC0066n.i(f1782H);
            f1782H.f1783A = Boolean.valueOf(c0220q0.f1492o.getBoolean("dataCollectionDefaultEnabled"));
        }
        AbstractC0066n.i(f1782H);
        return f1782H;
    }

    static /* bridge */ /* synthetic */ void b(K1 k1, C0326h2 c0326h2) {
        k1.c().h();
        k1.f1796g.w();
        C0363p c0363p = new C0363p(k1);
        c0363p.l();
        k1.f1811v = c0363p;
        X0 x1 = new X0(k1, c0326h2.f2219f);
        x1.j();
        k1.f1812w = x1;
        C0290a1 c0290a1 = new C0290a1(k1);
        c0290a1.j();
        k1.f1809t = c0290a1;
        C0401w3 c0401w3 = new C0401w3(k1);
        c0401w3.j();
        k1.f1810u = c0401w3;
        k1.f1801l.m();
        k1.f1797h.m();
        k1.f1812w.k();
        C0310e1 c0310e1U = k1.f().u();
        k1.f1796g.q();
        c0310e1U.b("App measurement initialized, version", 74029L);
        k1.f().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = x1.s();
        if (TextUtils.isEmpty(k1.f1791b)) {
            if (k1.N().T(strS)) {
                k1.f().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                k1.f().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        k1.f().q().a("Debug-level message logging enabled");
        if (k1.f1787E != k1.f1788F.get()) {
            k1.f().r().c("Not all components initialized", Integer.valueOf(k1.f1787E), Integer.valueOf(k1.f1788F.get()));
        }
        k1.f1813x = true;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(AbstractC0306d2 abstractC0306d2) {
        if (abstractC0306d2 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(AbstractC0404x1 abstractC0404x1) {
        if (abstractC0404x1 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC0404x1.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC0404x1.getClass())));
        }
    }

    private static final void w(AbstractC0311e2 abstractC0311e2) {
        if (abstractC0311e2 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC0311e2.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC0311e2.getClass())));
        }
    }

    public final C0363p A() {
        w(this.f1811v);
        return this.f1811v;
    }

    public final X0 B() {
        v(this.f1812w);
        return this.f1812w;
    }

    public final C0290a1 C() {
        v(this.f1809t);
        return this.f1809t;
    }

    public final C0295b1 D() {
        return this.f1802m;
    }

    public final C0320g1 E() {
        C0320g1 c0320g1 = this.f1798i;
        if (c0320g1 == null || !c0320g1.n()) {
            return null;
        }
        return c0320g1;
    }

    public final C0384t1 F() {
        u(this.f1797h);
        return this.f1797h;
    }

    final I1 G() {
        return this.f1799j;
    }

    public final J2 I() {
        v(this.f1805p);
        return this.f1805p;
    }

    public final N2 J() {
        w(this.f1807r);
        return this.f1807r;
    }

    public final W2 K() {
        v(this.f1804o);
        return this.f1804o;
    }

    public final C0401w3 L() {
        v(this.f1810u);
        return this.f1810u;
    }

    public final M3 M() {
        v(this.f1800k);
        return this.f1800k;
    }

    public final j4 N() {
        u(this.f1801l);
        return this.f1801l;
    }

    public final String O() {
        return this.f1791b;
    }

    public final String P() {
        return this.f1792c;
    }

    public final String Q() {
        return this.f1793d;
    }

    public final String R() {
        return this.f1808s;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final J.d a() {
        return this.f1803n;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final I1 c() {
        w(this.f1799j);
        return this.f1799j;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final Context d() {
        return this.f1790a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final C0298c e() {
        return this.f1795f;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final C0320g1 f() {
        w(this.f1798i);
        return this.f1798i;
    }

    final void g() {
        this.f1788F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    final /* synthetic */ void h(String str, int i2, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i2 == 200 || i2 == 204) {
            if (th == null) {
                F().f2499s.a(true);
                if (bArr != null || bArr.length == 0) {
                    f().q().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        f().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    j4 j4VarN = N();
                    K1 k1 = j4VarN.f2160a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = j4VarN.f2160a.f1790a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f1805p.u("auto", "_cmp", bundle);
                        j4 j4VarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = j4VarN2.f2160a.f1790a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                j4VarN2.f2160a.f1790a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e2) {
                            j4VarN2.f2160a.f().r().b("Failed to persist Deferred Deep Link. exception", e2);
                            return;
                        }
                    }
                    f().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e3) {
                    f().r().b("Failed to parse the Deferred Deep Link response. exception", e3);
                    return;
                }
            }
        } else if (i2 == 304) {
            i2 = 304;
            if (th == null) {
                F().f2499s.a(true);
                if (bArr != null) {
                }
                f().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        f().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
    }

    final void i() {
        this.f1787E++;
    }

    public final void j() {
        c().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (!this.f1796g.A() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            f().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        N2 n2J = J();
        n2J.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) n2J.f2160a.f1790a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            f().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        j4 j4VarN = N();
        B().f2160a.f1796g.q();
        URL urlS = j4VarN.s(74029L, strS, (String) pairP.first, (-1) + F().f2500t.a());
        if (urlS != null) {
            N2 n2J2 = J();
            V.n nVar = new V.n(this);
            n2J2.h();
            n2J2.k();
            AbstractC0066n.i(urlS);
            AbstractC0066n.i(nVar);
            n2J2.f2160a.c().y(new M2(n2J2, strS, urlS, null, null, nVar, null));
        }
    }

    final void k(boolean z2) {
        this.f1783A = Boolean.valueOf(z2);
    }

    public final void l(boolean z2) {
        c().h();
        this.f1786D = z2;
    }

    protected final void m(C0220q0 c0220q0) {
        C0079b c0079b;
        c().h();
        C0079b c0079bQ = F().q();
        C0384t1 c0384t1F = F();
        K1 k1 = c0384t1F.f2160a;
        c0384t1F.h();
        int i2 = 100;
        int i3 = c0384t1F.o().getInt("consent_source", 100);
        C0323h c0323h = this.f1796g;
        K1 k2 = c0323h.f2160a;
        Boolean boolT = c0323h.t("google_analytics_default_allow_ad_storage");
        C0323h c0323h2 = this.f1796g;
        K1 k3 = c0323h2.f2160a;
        Boolean boolT2 = c0323h2.t("google_analytics_default_allow_analytics_storage");
        if (!(boolT == null && boolT2 == null) && F().w(-10)) {
            c0079b = new C0079b(boolT, boolT2);
            i2 = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i3 == 0 || i3 == 30 || i3 == 10 || i3 == 30 || i3 == 30 || i3 == 40)) {
                I().G(C0079b.f431b, -10, this.f1789G);
            } else if (TextUtils.isEmpty(B().t()) && c0220q0 != null && c0220q0.f1492o != null && F().w(30)) {
                c0079b = C0079b.a(c0220q0.f1492o);
                if (!c0079b.equals(C0079b.f431b)) {
                    i2 = 30;
                }
            }
            c0079b = null;
        }
        if (c0079b != null) {
            I().G(c0079b, i2, this.f1789G);
            c0079bQ = c0079b;
        }
        I().J(c0079bQ);
        if (F().f2485e.a() == 0) {
            f().v().b("Persisting first open", Long.valueOf(this.f1789G));
            F().f2485e.b(this.f1789G);
        }
        I().f1772n.c();
        if (r()) {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                j4 j4VarN = N();
                String strT = B().t();
                C0384t1 c0384t1F2 = F();
                c0384t1F2.h();
                String string = c0384t1F2.o().getString("gmp_app_id", null);
                String strR = B().r();
                C0384t1 c0384t1F3 = F();
                c0384t1F3.h();
                if (j4VarN.b0(strT, string, strR, c0384t1F3.o().getString("admob_app_id", null))) {
                    f().u().a("Rechecking which service to use due to a GMP App Id change");
                    C0384t1 c0384t1F4 = F();
                    c0384t1F4.h();
                    Boolean boolR = c0384t1F4.r();
                    SharedPreferences.Editor editorEdit = c0384t1F4.o().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        c0384t1F4.s(boolR);
                    }
                    C().q();
                    this.f1810u.Q();
                    this.f1810u.P();
                    F().f2485e.b(this.f1789G);
                    F().f2487g.b(null);
                }
                C0384t1 c0384t1F5 = F();
                String strT2 = B().t();
                c0384t1F5.h();
                SharedPreferences.Editor editorEdit2 = c0384t1F5.o().edit();
                editorEdit2.putString("gmp_app_id", strT2);
                editorEdit2.apply();
                C0384t1 c0384t1F6 = F();
                String strR2 = B().r();
                c0384t1F6.h();
                SharedPreferences.Editor editorEdit3 = c0384t1F6.o().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            if (!F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                F().f2487g.b(null);
            }
            I().C(F().f2487g.a());
            C0273x5.c();
            if (this.f1796g.B(null, V0.f1961e0)) {
                try {
                    N().f2160a.f1790a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().f2501u.a())) {
                        f().w().a("Remote config removed with active feature rollouts");
                        F().f2501u.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.f1796g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().f0();
                }
                M().f1843d.a();
                L().S(new AtomicReference());
                L().v(F().f2504x.a());
            }
        } else if (o()) {
            if (!N().S("android.permission.INTERNET")) {
                f().r().a("App is missing INTERNET permission");
            }
            if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                f().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!L.e.a(this.f1790a).f() && !this.f1796g.G()) {
                if (!j4.Y(this.f1790a)) {
                    f().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!j4.Z(this.f1790a, false)) {
                    f().r().a("AppMeasurementService not registered/enabled");
                }
            }
            f().r().a("Uploading is not possible. App measurement disabled");
        }
        F().f2494n.a(true);
    }

    public final boolean n() {
        return this.f1783A != null && this.f1783A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        c().h();
        return this.f1786D;
    }

    public final boolean q() {
        return TextUtils.isEmpty(this.f1791b);
    }

    protected final boolean r() {
        if (!this.f1813x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        c().h();
        Boolean bool = this.f1814y;
        if (bool == null || this.f1815z == 0 || (!bool.booleanValue() && Math.abs(this.f1803n.b() - this.f1815z) > 1000)) {
            this.f1815z = this.f1803n.b();
            boolean z2 = true;
            Boolean boolValueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (L.e.a(this.f1790a).f() || this.f1796g.G() || (j4.Y(this.f1790a) && j4.Z(this.f1790a, false))));
            this.f1814y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z2 = false;
                }
                this.f1814y = Boolean.valueOf(z2);
            }
        }
        return this.f1814y.booleanValue();
    }

    public final boolean s() {
        return this.f1794e;
    }

    public final int x() {
        c().h();
        if (this.f1796g.E()) {
            return 1;
        }
        Boolean bool = this.f1785C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        c().h();
        if (!this.f1786D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        C0323h c0323h = this.f1796g;
        C0298c c0298c = c0323h.f2160a.f1795f;
        Boolean boolT = c0323h.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.f1784B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.f1783A == null || this.f1783A.booleanValue()) ? 0 : 7;
    }

    public final B0 y() {
        B0 b1 = this.f1806q;
        if (b1 != null) {
            return b1;
        }
        throw new IllegalStateException("Component not created");
    }

    public final C0323h z() {
        return this.f1796g;
    }
}
