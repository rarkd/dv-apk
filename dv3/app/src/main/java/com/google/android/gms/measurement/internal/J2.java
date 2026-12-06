package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;
import V.EnumC0078a;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0273x5;
import com.google.android.gms.internal.measurement.H5;
import com.google.android.gms.internal.measurement.g6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class J2 extends AbstractC0404x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected I2 f1761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private V.t f1762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f1763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f1765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f1766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0079b f1767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicLong f1769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f1770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final q4 f1772n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f1773o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i4 f1774p;

    protected J2(K1 k1) {
        super(k1);
        this.f1763e = new CopyOnWriteArraySet();
        this.f1766h = new Object();
        this.f1773o = true;
        this.f1774p = new C0410y2(this);
        this.f1765g = new AtomicReference();
        this.f1767i = new C0079b(null, null);
        this.f1768j = 100;
        this.f1770l = -1L;
        this.f1771m = 100;
        this.f1769k = new AtomicLong(0L);
        this.f1772n = new q4(k1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Boolean bool, boolean z2) {
        h();
        i();
        this.f2160a.f().q().b("Setting app measurement enabled (FE)", bool);
        this.f2160a.F().s(bool);
        if (z2) {
            C0384t1 c0384t1F = this.f2160a.F();
            K1 k1 = c0384t1F.f2160a;
            c0384t1F.h();
            SharedPreferences.Editor editorEdit = c0384t1F.o().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f2160a.p() || !(bool == null || bool.booleanValue())) {
            P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        h();
        String strA = this.f2160a.F().f2493m.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                M("app", "_npa", null, this.f2160a.a().a());
            } else {
                M("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), this.f2160a.a().a());
            }
        }
        if (!this.f2160a.o() || !this.f1773o) {
            this.f2160a.f().q().a("Updating Scion state (FE)");
            this.f2160a.L().w();
            return;
        }
        this.f2160a.f().q().a("Recording app launch after enabling measurement for the first time (FE)");
        f0();
        H5.c();
        if (this.f2160a.z().B(null, V0.f1963f0)) {
            this.f2160a.M().f1843d.a();
        }
        this.f2160a.c().z(new RunnableC0351m2(this));
    }

    static /* bridge */ /* synthetic */ void b0(J2 j2, C0079b c0079b, C0079b c0079b2) {
        boolean z2;
        EnumC0078a[] enumC0078aArr = {EnumC0078a.ANALYTICS_STORAGE, EnumC0078a.AD_STORAGE};
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                z2 = false;
                break;
            }
            EnumC0078a enumC0078a = enumC0078aArr[i2];
            if (!c0079b2.i(enumC0078a) && c0079b.i(enumC0078a)) {
                z2 = true;
                break;
            }
            i2++;
        }
        boolean zL = c0079b.l(c0079b2, EnumC0078a.ANALYTICS_STORAGE, EnumC0078a.AD_STORAGE);
        if (z2 || zL) {
            j2.f2160a.B().v();
        }
    }

    static /* synthetic */ void c0(J2 j2, C0079b c0079b, int i2, long j3, boolean z2, boolean z3) {
        j2.h();
        j2.i();
        if (j3 <= j2.f1770l && C0079b.j(j2.f1771m, i2)) {
            j2.f2160a.f().u().b("Dropped out-of-date consent setting, proposed settings", c0079b);
            return;
        }
        C0384t1 c0384t1F = j2.f2160a.F();
        K1 k1 = c0384t1F.f2160a;
        c0384t1F.h();
        if (!c0384t1F.w(i2)) {
            j2.f2160a.f().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i2));
            return;
        }
        SharedPreferences.Editor editorEdit = c0384t1F.o().edit();
        editorEdit.putString("consent_settings", c0079b.h());
        editorEdit.putInt("consent_source", i2);
        editorEdit.apply();
        j2.f1770l = j3;
        j2.f1771m = i2;
        j2.f2160a.L().t(z2);
        if (z3) {
            j2.f2160a.L().S(new AtomicReference());
        }
    }

    protected final void A(String str, String str2, long j2, Bundle bundle, boolean z2, boolean z3, boolean z4, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i2 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i2 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i2];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i2] = new Bundle((Bundle) parcelable);
                        }
                        i2++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i2 < list.size()) {
                        Object obj2 = list.get(i2);
                        if (obj2 instanceof Bundle) {
                            list.set(i2, new Bundle((Bundle) obj2));
                        }
                        i2++;
                    }
                }
            }
        }
        this.f2160a.c().z(new RunnableC0366p2(this, str, str2, j2, bundle2, z2, z3, z4, str3));
    }

    final void B(String str, String str2, long j2, Object obj) {
        this.f2160a.c().z(new RunnableC0371q2(this, str, str2, obj, j2));
    }

    final void C(String str) {
        this.f1765g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, this.f2160a.a().a());
    }

    public final void E(Bundle bundle, long j2) {
        AbstractC0066n.i(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f2160a.f().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        AbstractC0066n.i(bundle2);
        V.p.a(bundle2, "app_id", String.class, null);
        V.p.a(bundle2, "origin", String.class, null);
        V.p.a(bundle2, "name", String.class, null);
        V.p.a(bundle2, "value", Object.class, null);
        V.p.a(bundle2, "trigger_event_name", String.class, null);
        V.p.a(bundle2, "trigger_timeout", Long.class, 0L);
        V.p.a(bundle2, "timed_out_event_name", String.class, null);
        V.p.a(bundle2, "timed_out_event_params", Bundle.class, null);
        V.p.a(bundle2, "triggered_event_name", String.class, null);
        V.p.a(bundle2, "triggered_event_params", Bundle.class, null);
        V.p.a(bundle2, "time_to_live", Long.class, 0L);
        V.p.a(bundle2, "expired_event_name", String.class, null);
        V.p.a(bundle2, "expired_event_params", Bundle.class, null);
        AbstractC0066n.e(bundle2.getString("name"));
        AbstractC0066n.e(bundle2.getString("origin"));
        AbstractC0066n.i(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j2);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.f2160a.N().n0(string) != 0) {
            this.f2160a.f().r().b("Invalid conditional user property name", this.f2160a.D().f(string));
            return;
        }
        if (this.f2160a.N().j0(string, obj) != 0) {
            this.f2160a.f().r().c("Invalid conditional user property value", this.f2160a.D().f(string), obj);
            return;
        }
        Object objP = this.f2160a.N().p(string, obj);
        if (objP == null) {
            this.f2160a.f().r().c("Unable to normalize conditional user property value", this.f2160a.D().f(string), obj);
            return;
        }
        V.p.b(bundle2, objP);
        long j3 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.f2160a.z();
            if (j3 > 15552000000L || j3 < 1) {
                this.f2160a.f().r().c("Invalid conditional user property timeout", this.f2160a.D().f(string), Long.valueOf(j3));
                return;
            }
        }
        long j4 = bundle2.getLong("time_to_live");
        this.f2160a.z();
        if (j4 > 15552000000L || j4 < 1) {
            this.f2160a.f().r().c("Invalid conditional user property time to live", this.f2160a.D().f(string), Long.valueOf(j4));
        } else {
            this.f2160a.c().z(new RunnableC0380s2(this, bundle2));
        }
    }

    public final void F(Bundle bundle, int i2, long j2) {
        i();
        String strG = C0079b.g(bundle);
        if (strG != null) {
            this.f2160a.f().x().b("Ignoring invalid consent setting", strG);
            this.f2160a.f().x().a("Valid consent values are 'granted', 'denied'");
        }
        G(C0079b.a(bundle), i2, j2);
    }

    public final void G(C0079b c0079b, int i2, long j2) {
        C0079b c0079b2;
        boolean z2;
        boolean zK;
        boolean z3;
        C0079b c0079bD = c0079b;
        i();
        if (i2 != -10 && c0079b.e() == null && c0079b.f() == null) {
            this.f2160a.f().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.f1766h) {
            try {
                c0079b2 = this.f1767i;
                z2 = false;
                if (C0079b.j(i2, this.f1768j)) {
                    zK = c0079bD.k(this.f1767i);
                    EnumC0078a enumC0078a = EnumC0078a.ANALYTICS_STORAGE;
                    if (c0079bD.i(enumC0078a) && !this.f1767i.i(enumC0078a)) {
                        z2 = true;
                    }
                    c0079bD = c0079bD.d(this.f1767i);
                    this.f1767i = c0079bD;
                    this.f1768j = i2;
                    z3 = z2;
                    z2 = true;
                } else {
                    zK = false;
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            this.f2160a.f().u().b("Ignoring lower-priority consent settings, proposed settings", c0079bD);
            return;
        }
        long andIncrement = this.f1769k.getAndIncrement();
        if (zK) {
            this.f1765g.set(null);
            this.f2160a.c().A(new E2(this, c0079bD, j2, i2, andIncrement, z3, c0079b2));
            return;
        }
        F2 f2 = new F2(this, c0079bD, i2, andIncrement, z3, c0079b2);
        if (i2 == 30 || i2 == -10) {
            this.f2160a.c().A(f2);
        } else {
            this.f2160a.c().z(f2);
        }
    }

    public final void H(V.t tVar) {
        V.t tVar2;
        h();
        i();
        if (tVar != null && tVar != (tVar2 = this.f1762d)) {
            AbstractC0066n.m(tVar2 == null, "EventInterceptor already set.");
        }
        this.f1762d = tVar;
    }

    public final void I(Boolean bool) {
        i();
        this.f2160a.c().z(new D2(this, bool));
    }

    final void J(C0079b c0079b) {
        h();
        boolean z2 = (c0079b.i(EnumC0078a.ANALYTICS_STORAGE) && c0079b.i(EnumC0078a.AD_STORAGE)) || this.f2160a.L().A();
        if (z2 != this.f2160a.p()) {
            this.f2160a.l(z2);
            C0384t1 c0384t1F = this.f2160a.F();
            K1 k1 = c0384t1F.f2160a;
            c0384t1F.h();
            Boolean boolValueOf = c0384t1F.o().contains("measurement_enabled_from_api") ? Boolean.valueOf(c0384t1F.o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z2 || boolValueOf == null || boolValueOf.booleanValue()) {
                O(Boolean.valueOf(z2), false);
            }
        }
    }

    public final void K(String str, String str2, Object obj, boolean z2) {
        L("auto", "_ldl", obj, true, this.f2160a.a().a());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    public final void L(String str, String str2, Object obj, boolean z2, long j2) {
        int iN0;
        String str3 = str == null ? "app" : str;
        if (z2) {
            iN0 = this.f2160a.N().n0(str2);
        } else {
            j4 j4VarN = this.f2160a.N();
            if (!j4VarN.R("user property", str2)) {
                iN0 = 6;
            } else if (j4VarN.N("user property", V.s.f446a, null, str2)) {
                j4VarN.f2160a.z();
                if (j4VarN.M("user property", 24, str2)) {
                    iN0 = 0;
                } else {
                    iN0 = 6;
                }
            } else {
                iN0 = 15;
            }
        }
        if (iN0 != 0) {
            j4 j4VarN2 = this.f2160a.N();
            this.f2160a.z();
            this.f2160a.N().B(this.f1774p, null, iN0, "_ev", j4VarN2.r(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                B(str3, str2, j2, null);
                return;
            }
            int iJ0 = this.f2160a.N().j0(str2, obj);
            if (iJ0 != 0) {
                j4 j4VarN3 = this.f2160a.N();
                this.f2160a.z();
                this.f2160a.N().B(this.f1774p, null, iJ0, "_ev", j4VarN3.r(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
            } else {
                Object objP = this.f2160a.N().p(str2, obj);
                if (objP != null) {
                    B(str3, str2, j2, objP);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    final void M(String str, String str2, Object obj, long j2) {
        String str3;
        Object obj2;
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        h();
        i();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    long j3 = true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    Long lValueOf = Long.valueOf(j3);
                    this.f2160a.F().f2493m.b(j3 == 1 ? "true" : "false");
                    obj2 = lValueOf;
                } else if (obj == null) {
                    this.f2160a.F().f2493m.b("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                this.f2160a.F().f2493m.b("unset");
                obj2 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!this.f2160a.o()) {
            this.f2160a.f().v().a("User property not set since app measurement is disabled");
        } else if (this.f2160a.r()) {
            this.f2160a.L().y(new e4(str3, j2, obj2, str));
        }
    }

    public final void N(V.u uVar) {
        i();
        AbstractC0066n.i(uVar);
        if (this.f1763e.remove(uVar)) {
            return;
        }
        this.f2160a.f().w().a("OnEventListener had not been registered");
    }

    public final int Q(String str) {
        AbstractC0066n.e(str);
        this.f2160a.z();
        return 25;
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f2160a.c().r(atomicReference, 15000L, "boolean test flag value", new RunnableC0395v2(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f2160a.c().r(atomicReference, 15000L, "double test flag value", new C2(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f2160a.c().r(atomicReference, 15000L, "int test flag value", new B2(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f2160a.c().r(atomicReference, 15000L, "long test flag value", new A2(this, atomicReference));
    }

    public final String V() {
        return (String) this.f1765g.get();
    }

    public final String W() {
        P2 p2R = this.f2160a.K().r();
        if (p2R != null) {
            return p2R.f1866b;
        }
        return null;
    }

    public final String X() {
        P2 p2R = this.f2160a.K().r();
        if (p2R != null) {
            return p2R.f1865a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f2160a.c().r(atomicReference, 15000L, "String test flag value", new RunnableC0415z2(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        if (this.f2160a.c().C()) {
            this.f2160a.f().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.f2160a.e();
        if (C0298c.a()) {
            this.f2160a.f().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f2160a.c().r(atomicReference, 5000L, "get conditional user properties", new RunnableC0390u2(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return j4.v(list);
        }
        this.f2160a.f().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map a0(String str, String str2, boolean z2) {
        if (this.f2160a.c().C()) {
            this.f2160a.f().r().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        this.f2160a.e();
        if (C0298c.a()) {
            this.f2160a.f().r().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f2160a.c().r(atomicReference, 5000L, "get user properties", new RunnableC0400w2(this, atomicReference, null, str, str2, z2));
        List<e4> list = (List) atomicReference.get();
        if (list == null) {
            this.f2160a.f().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z2));
            return Collections.emptyMap();
        }
        p000a.a aVar = new p000a.a(list.size());
        for (e4 e4Var : list) {
            Object objD = e4Var.d();
            if (objD != null) {
                aVar.put(e4Var.f2173j, objD);
            }
        }
        return aVar;
    }

    public final void f0() {
        h();
        i();
        if (this.f2160a.r()) {
            if (this.f2160a.z().B(null, V0.f1951Z)) {
                C0323h c0323hZ = this.f2160a.z();
                c0323hZ.f2160a.e();
                Boolean boolT = c0323hZ.t("google_analytics_deferred_deep_link_enabled");
                if (boolT != null && boolT.booleanValue()) {
                    this.f2160a.f().q().a("Deferred Deep Link feature enabled.");
                    this.f2160a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.l2
                        @Override // java.lang.Runnable
                        public final void run() {
                            J2 j2 = this.f2287i;
                            j2.h();
                            if (j2.f2160a.F().f2499s.b()) {
                                j2.f2160a.f().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = j2.f2160a.F().f2500t.a();
                            j2.f2160a.F().f2500t.b(1 + jA);
                            j2.f2160a.z();
                            if (jA < 5) {
                                j2.f2160a.j();
                            } else {
                                j2.f2160a.f().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                j2.f2160a.F().f2499s.a(true);
                            }
                        }
                    });
                }
            }
            this.f2160a.L().O();
            this.f1773o = false;
            C0384t1 c0384t1F = this.f2160a.F();
            c0384t1F.h();
            String string = c0384t1F.o().getString("previous_os_version", null);
            c0384t1F.f2160a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c0384t1F.o().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f2160a.A().k();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            u("auto", "_ou", bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0404x1
    protected final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long jA = this.f2160a.a().a();
        AbstractC0066n.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.f2160a.c().z(new RunnableC0385t2(this, bundle2));
    }

    public final void p() {
        if (!(this.f2160a.d().getApplicationContext() instanceof Application) || this.f1761c == null) {
            return;
        }
        ((Application) this.f2160a.d().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f1761c);
    }

    final /* synthetic */ void q(Bundle bundle) {
        if (bundle == null) {
            this.f2160a.F().f2504x.b(new Bundle());
            return;
        }
        Bundle bundleA = this.f2160a.F().f2504x.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.f2160a.N().U(obj)) {
                    this.f2160a.N().B(this.f1774p, null, 27, null, null, 0);
                }
                this.f2160a.f().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (j4.W(str)) {
                this.f2160a.f().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                j4 j4VarN = this.f2160a.N();
                this.f2160a.z();
                if (j4VarN.P("param", str, 100, obj)) {
                    this.f2160a.N().C(bundleA, str, obj);
                }
            }
        }
        this.f2160a.N();
        int iM = this.f2160a.z().m();
        if (bundleA.size() > iM) {
            int i2 = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i2++;
                if (i2 > iM) {
                    bundleA.remove(str2);
                }
            }
            this.f2160a.N().B(this.f1774p, null, 26, null, null, 0);
            this.f2160a.f().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.f2160a.F().f2504x.b(bundleA);
        this.f2160a.L().v(bundleA);
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, this.f2160a.a().a());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z2, boolean z3, long j2) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            this.f2160a.K().E(bundle2, j2);
        } else {
            A(str3, str2, j2, bundle2, z3, !z3 || this.f1762d == null || j4.W(str2), z2, null);
        }
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        K1.t();
        A("auto", str2, this.f2160a.a().a(), bundle, false, true, true, str3);
    }

    final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, this.f2160a.a().a(), bundle);
    }

    final void v(String str, String str2, long j2, Bundle bundle) {
        h();
        w(str, str2, j2, bundle, true, this.f1762d == null || j4.W(str2), true, null);
    }

    protected final void w(String str, String str2, long j2, Bundle bundle, boolean z2, boolean z3, boolean z4, String str3) {
        boolean z5;
        long j3;
        Bundle[] bundleArr;
        AbstractC0066n.e(str);
        AbstractC0066n.i(bundle);
        h();
        i();
        if (!this.f2160a.o()) {
            this.f2160a.f().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List listU = this.f2160a.B().u();
        if (listU != null && !listU.contains(str2)) {
            this.f2160a.f().q().c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f1764f) {
            this.f1764f = true;
            try {
                try {
                    (!this.f2160a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f2160a.d().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f2160a.d());
                } catch (Exception e2) {
                    this.f2160a.f().w().b("Failed to invoke Tag Manager's initialize() method", e2);
                }
            } catch (ClassNotFoundException unused) {
                this.f2160a.f().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.f2160a.e();
            M("auto", "_lgclid", bundle.getString("gclid"), this.f2160a.a().a());
        }
        this.f2160a.e();
        if (z2 && j4.a0(str2)) {
            this.f2160a.N().z(bundle, this.f2160a.F().f2504x.a());
        }
        if (!z4) {
            this.f2160a.e();
            if (!"_iap".equals(str2)) {
                j4 j4VarN = this.f2160a.N();
                int i2 = 2;
                if (j4VarN.R("event", str2)) {
                    if (j4VarN.N("event", V.q.f438a, V.q.f439b, str2)) {
                        j4VarN.f2160a.z();
                        if (j4VarN.M("event", 40, str2)) {
                            i2 = 0;
                        }
                    } else {
                        i2 = 13;
                    }
                }
                if (i2 != 0) {
                    this.f2160a.f().s().b("Invalid public event name. Event will not be logged (FE)", this.f2160a.D().d(str2));
                    j4 j4VarN2 = this.f2160a.N();
                    this.f2160a.z();
                    this.f2160a.N().B(this.f1774p, null, i2, "_ev", j4VarN2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        this.f2160a.e();
        P2 p2S = this.f2160a.K().s(false);
        if (p2S != null && !bundle.containsKey("_sc")) {
            p2S.f1868d = true;
        }
        j4.y(p2S, bundle, z2 && !z4);
        boolean zEquals = "am".equals(str);
        boolean zW = j4.W(str2);
        if (!z2 || this.f1762d == null || zW) {
            z5 = zEquals;
        } else {
            if (!zEquals) {
                this.f2160a.f().q().c("Passing event to registered event handler (FE)", this.f2160a.D().d(str2), this.f2160a.D().b(bundle));
                AbstractC0066n.i(this.f1762d);
                this.f1762d.a(str, str2, bundle, j2);
                return;
            }
            z5 = true;
        }
        if (this.f2160a.r()) {
            int iK0 = this.f2160a.N().k0(str2);
            if (iK0 != 0) {
                this.f2160a.f().s().b("Invalid event name. Event will not be logged (FE)", this.f2160a.D().d(str2));
                j4 j4VarN3 = this.f2160a.N();
                this.f2160a.z();
                this.f2160a.N().B(this.f1774p, str3, iK0, "_ev", j4VarN3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleV0 = this.f2160a.N().v0(str3, str2, bundle, J.e.c("_o", "_sn", "_sc", "_si"), z4);
            AbstractC0066n.i(bundleV0);
            this.f2160a.e();
            if (this.f2160a.K().s(false) != null && "_ae".equals(str2)) {
                K3 k3 = this.f2160a.M().f1844e;
                long jB = k3.f1824d.f2160a.a().b();
                long j4 = jB - k3.f1822b;
                k3.f1822b = jB;
                if (j4 > 0) {
                    this.f2160a.N().w(bundleV0, j4);
                }
            }
            C0273x5.c();
            if (this.f2160a.z().B(null, V0.f1961e0)) {
                if (!"auto".equals(str) && "_ssr".equals(str2)) {
                    j4 j4VarN4 = this.f2160a.N();
                    String string = bundleV0.getString("_ffr");
                    if (J.m.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (V.C.a(string, j4VarN4.f2160a.F().f2501u.a())) {
                        j4VarN4.f2160a.f().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    j4VarN4.f2160a.F().f2501u.b(string);
                } else if ("_ae".equals(str2)) {
                    String strA = this.f2160a.N().f2160a.F().f2501u.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleV0.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleV0);
            if (this.f2160a.F().f2495o.a() > 0 && this.f2160a.F().v(j2) && this.f2160a.F().f2498r.b()) {
                this.f2160a.f().v().a("Current session is expired, remove the session number, ID, and engagement time");
                j3 = 0;
                M("auto", "_sid", null, this.f2160a.a().a());
                M("auto", "_sno", null, this.f2160a.a().a());
                M("auto", "_se", null, this.f2160a.a().a());
                this.f2160a.F().f2496p.b(0L);
            } else {
                j3 = 0;
            }
            if (bundleV0.getLong("extend_session", j3) == 1) {
                this.f2160a.f().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                this.f2160a.M().f1843d.b(j2, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleV0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                String str4 = (String) arrayList2.get(i3);
                if (str4 != null) {
                    this.f2160a.N();
                    Object obj = bundleV0.get(str4);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleV0.putParcelableArray(str4, bundleArr);
                    }
                }
            }
            int i4 = 0;
            while (i4 < arrayList.size()) {
                Bundle bundleU0 = (Bundle) arrayList.get(i4);
                String str5 = i4 != 0 ? "_ep" : str2;
                bundleU0.putString("_o", str);
                if (z3) {
                    bundleU0 = this.f2160a.N().u0(bundleU0);
                }
                Bundle bundle2 = bundleU0;
                this.f2160a.L().o(new C0392v(str5, new C0382t(bundle2), str, j2), str3);
                if (!z5) {
                    Iterator it = this.f1763e.iterator();
                    while (it.hasNext()) {
                        ((V.u) it.next()).a(str, str2, new Bundle(bundle2), j2);
                    }
                }
                i4++;
            }
            this.f2160a.e();
            if (this.f2160a.K().s(false) == null || !"_ae".equals(str2)) {
                return;
            }
            this.f2160a.M().f1844e.d(true, true, this.f2160a.a().b());
        }
    }

    public final void x(V.u uVar) {
        i();
        AbstractC0066n.i(uVar);
        if (this.f1763e.add(uVar)) {
            return;
        }
        this.f2160a.f().w().a("OnEventListener already registered");
    }

    public final void y(long j2) {
        this.f1765g.set(null);
        this.f2160a.c().z(new RunnableC0375r2(this, j2));
    }

    final void z(long j2, boolean z2) {
        h();
        i();
        this.f2160a.f().q().a("Resetting analytics data (FE)");
        M3 m3M = this.f2160a.M();
        m3M.h();
        m3M.f1844e.a();
        g6.c();
        if (this.f2160a.z().B(null, V0.f1981o0)) {
            this.f2160a.B().v();
        }
        boolean zO = this.f2160a.o();
        C0384t1 c0384t1F = this.f2160a.F();
        c0384t1F.f2485e.b(j2);
        if (!TextUtils.isEmpty(c0384t1F.f2160a.F().f2501u.a())) {
            c0384t1F.f2501u.b(null);
        }
        H5.c();
        C0323h c0323hZ = c0384t1F.f2160a.z();
        U0 u1 = V0.f1963f0;
        if (c0323hZ.B(null, u1)) {
            c0384t1F.f2495o.b(0L);
        }
        c0384t1F.f2496p.b(0L);
        if (!c0384t1F.f2160a.z().E()) {
            c0384t1F.t(!zO);
        }
        c0384t1F.f2502v.b(null);
        c0384t1F.f2503w.b(0L);
        c0384t1F.f2504x.b(null);
        if (z2) {
            this.f2160a.L().q();
        }
        H5.c();
        if (this.f2160a.z().B(null, u1)) {
            this.f2160a.M().f1843d.a();
        }
        this.f1773o = !zO;
    }
}
