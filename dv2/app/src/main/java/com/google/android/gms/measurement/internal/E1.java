package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0124c5;
import com.google.android.gms.internal.measurement.C0139e4;
import com.google.android.gms.internal.measurement.C0143f0;
import com.google.android.gms.internal.measurement.C0173j2;
import com.google.android.gms.internal.measurement.C0187l2;
import com.google.android.gms.internal.measurement.C0234s1;
import com.google.android.gms.internal.measurement.C0241t1;
import com.google.android.gms.internal.measurement.C0255v1;
import com.google.android.gms.internal.measurement.C0262w1;
import com.google.android.gms.internal.measurement.C0282z0;
import com.google.android.gms.internal.measurement.w6;
import com.google.android.gms.internal.measurement.y6;
import com.google.android.gms.internal.measurement.z6;
import com.google.android.gms.measurement.internal.E1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class E1 extends R3 implements InterfaceC0318g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f1688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f1689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f1690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f1691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f1692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f1693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final p000a.d f1694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final w6 f1695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f1696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f1697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f1698n;

    E1(b4 b4Var) {
        super(b4Var);
        this.f1688d = new p000a.a();
        this.f1689e = new p000a.a();
        this.f1690f = new p000a.a();
        this.f1691g = new p000a.a();
        this.f1692h = new p000a.a();
        this.f1696l = new p000a.a();
        this.f1697m = new p000a.a();
        this.f1698n = new p000a.a();
        this.f1693i = new p000a.a();
        this.f1694j = new B1(this, 20);
        this.f1695k = new C1(this);
    }

    private final C0262w1 m(String str, byte[] bArr) {
        if (bArr == null) {
            return C0262w1.J();
        }
        try {
            C0262w1 c0262w1 = (C0262w1) ((C0255v1) d4.C(C0262w1.H(), bArr)).m();
            this.f2160a.f().v().c("Parsed config. version, gmp_app_id", c0262w1.U() ? Long.valueOf(c0262w1.F()) : null, c0262w1.T() ? c0262w1.K() : null);
            return c0262w1;
        } catch (C0139e4 e2) {
            this.f2160a.f().w().c("Unable to merge remote config. appId", C0320g1.z(str), e2);
            return C0262w1.J();
        } catch (RuntimeException e3) {
            this.f2160a.f().w().c("Unable to merge remote config. appId", C0320g1.z(str), e3);
            return C0262w1.J();
        }
    }

    private final void n(String str, C0255v1 c0255v1) {
        HashSet hashSet = new HashSet();
        p000a.a aVar = new p000a.a();
        p000a.a aVar2 = new p000a.a();
        p000a.a aVar3 = new p000a.a();
        Iterator it = c0255v1.x().iterator();
        while (it.hasNext()) {
            hashSet.add(((C0234s1) it.next()).E());
        }
        for (int i2 = 0; i2 < c0255v1.r(); i2++) {
            C0241t1 c0241t1 = (C0241t1) c0255v1.s(i2).A();
            if (c0241t1.t().isEmpty()) {
                this.f2160a.f().w().a("EventConfig contained null event name");
            } else {
                String strT = c0241t1.t();
                String strB = V.q.b(c0241t1.t());
                if (!TextUtils.isEmpty(strB)) {
                    c0241t1.s(strB);
                    c0255v1.u(i2, c0241t1);
                }
                if (c0241t1.w() && c0241t1.u()) {
                    aVar.put(strT, Boolean.TRUE);
                }
                if (c0241t1.x() && c0241t1.v()) {
                    aVar2.put(c0241t1.t(), Boolean.TRUE);
                }
                if (c0241t1.y()) {
                    if (c0241t1.r() < 2 || c0241t1.r() > 65535) {
                        this.f2160a.f().w().c("Invalid sampling rate. Event name, sample rate", c0241t1.t(), Integer.valueOf(c0241t1.r()));
                    } else {
                        aVar3.put(c0241t1.t(), Integer.valueOf(c0241t1.r()));
                    }
                }
            }
        }
        this.f1689e.put(str, hashSet);
        this.f1690f.put(str, aVar);
        this.f1691g.put(str, aVar2);
        this.f1693i.put(str, aVar3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:40:0x012d  */
    private final void o(String str) throws Throwable {
        SQLiteException e2;
        Cursor cursorQuery;
        C0328i c0328i;
        i();
        h();
        AbstractC0066n.e(str);
        if (this.f1692h.get(str) == null) {
            C0343l c0343lW = this.f1885b.W();
            AbstractC0066n.e(str);
            c0343lW.h();
            c0343lW.i();
            Cursor cursor = null;
            try {
                cursorQuery = c0343lW.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = c0343lW.f2160a.z().B(null, V0.f1985q0) ? cursorQuery.getString(2) : null;
                            if (cursorQuery.moveToNext()) {
                                c0343lW.f2160a.f().r().b("Got multiple records for app config, expected one. appId", C0320g1.z(str));
                            }
                            if (blob != null) {
                                c0328i = new C0328i(blob, string, string2);
                                cursorQuery.close();
                            }
                            if (c0328i != null) {
                                C0255v1 c0255v1 = (C0255v1) m(str, c0328i.f2227a).A();
                                n(str, c0255v1);
                                this.f1688d.put(str, q((C0262w1) c0255v1.m()));
                                this.f1692h.put(str, (C0262w1) c0255v1.m());
                                p(str, (C0262w1) c0255v1.m());
                                this.f1696l.put(str, c0255v1.v());
                                this.f1697m.put(str, c0328i.f2228b);
                                this.f1698n.put(str, c0328i.f2229c);
                                return;
                            }
                            this.f1688d.put(str, null);
                            this.f1690f.put(str, null);
                            this.f1689e.put(str, null);
                            this.f1691g.put(str, null);
                            this.f1692h.put(str, null);
                            this.f1696l.put(str, null);
                            this.f1697m.put(str, null);
                            this.f1698n.put(str, null);
                            this.f1693i.put(str, null);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e2 = e3;
                    c0343lW.f2160a.f().r().c("Error querying remote config. appId", C0320g1.z(str), e2);
                    if (cursorQuery != null) {
                    }
                    c0328i = null;
                    if (c0328i != null) {
                        C0255v1 c0255v2 = (C0255v1) m(str, c0328i.f2227a).A();
                        n(str, c0255v2);
                        this.f1688d.put(str, q((C0262w1) c0255v2.m()));
                        this.f1692h.put(str, (C0262w1) c0255v2.m());
                        p(str, (C0262w1) c0255v2.m());
                        this.f1696l.put(str, c0255v2.v());
                        this.f1697m.put(str, c0328i.f2228b);
                        this.f1698n.put(str, c0328i.f2229c);
                        return;
                    }
                    this.f1688d.put(str, null);
                    this.f1690f.put(str, null);
                    this.f1689e.put(str, null);
                    this.f1691g.put(str, null);
                    this.f1692h.put(str, null);
                    this.f1696l.put(str, null);
                    this.f1697m.put(str, null);
                    this.f1698n.put(str, null);
                    this.f1693i.put(str, null);
                }
            } catch (SQLiteException e4) {
                e2 = e4;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            cursorQuery.close();
            c0328i = null;
            if (c0328i != null) {
                C0255v1 c0255v3 = (C0255v1) m(str, c0328i.f2227a).A();
                n(str, c0255v3);
                this.f1688d.put(str, q((C0262w1) c0255v3.m()));
                this.f1692h.put(str, (C0262w1) c0255v3.m());
                p(str, (C0262w1) c0255v3.m());
                this.f1696l.put(str, c0255v3.v());
                this.f1697m.put(str, c0328i.f2228b);
                this.f1698n.put(str, c0328i.f2229c);
                return;
            }
            this.f1688d.put(str, null);
            this.f1690f.put(str, null);
            this.f1689e.put(str, null);
            this.f1691g.put(str, null);
            this.f1692h.put(str, null);
            this.f1696l.put(str, null);
            this.f1697m.put(str, null);
            this.f1698n.put(str, null);
            this.f1693i.put(str, null);
        }
    }

    private final void p(final String str, C0262w1 c0262w1) {
        if (c0262w1.D() == 0) {
            this.f1694j.e(str);
            return;
        }
        this.f2160a.f().v().b("EES programs found", Integer.valueOf(c0262w1.D()));
        C0187l2 c0187l2 = (C0187l2) c0262w1.O().get(0);
        try {
            C0143f0 c0143f0 = new C0143f0();
            c0143f0.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.z1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new C0124c5("internal.remoteConfig", new D1(this.f2576a, str));
                }
            });
            c0143f0.d("internal.appMetadata", new Callable() { // from class: V.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final E1 e1 = this.f435a;
                    final String str2 = str;
                    return new z6("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.y1
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            E1 e2 = e1;
                            String str3 = str2;
                            C0356n2 c0356n2R = e2.f1885b.W().R(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            e2.f2160a.z().q();
                            map.put("gmp_version", 74029L);
                            if (c0356n2R != null) {
                                String strG0 = c0356n2R.g0();
                                if (strG0 != null) {
                                    map.put("app_version", strG0);
                                }
                                map.put("app_version_int", Long.valueOf(c0356n2R.L()));
                                map.put("dynamite_version", Long.valueOf(c0356n2R.U()));
                            }
                            return map;
                        }
                    });
                }
            });
            c0143f0.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.A1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new y6(this.f1654a.f1695k);
                }
            });
            c0143f0.c(c0187l2);
            this.f1694j.d(str, c0143f0);
            this.f2160a.f().v().c("EES program loaded for appId, activities", str, Integer.valueOf(c0187l2.D().D()));
            Iterator it = c0187l2.D().G().iterator();
            while (it.hasNext()) {
                this.f2160a.f().v().b("EES program activity", ((C0173j2) it.next()).E());
            }
        } catch (C0282z0 unused) {
            this.f2160a.f().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(C0262w1 c0262w1) {
        p000a.a aVar = new p000a.a();
        if (c0262w1 != null) {
            for (com.google.android.gms.internal.measurement.A1 a1 : c0262w1.P()) {
                aVar.put(a1.E(), a1.F());
            }
        }
        return aVar;
    }

    static /* bridge */ /* synthetic */ C0143f0 s(E1 e1, String str) throws Throwable {
        e1.i();
        AbstractC0066n.e(str);
        if (!e1.C(str)) {
            return null;
        }
        if (!e1.f1692h.containsKey(str) || e1.f1692h.get(str) == null) {
            e1.o(str);
        } else {
            e1.p(str, (C0262w1) e1.f1692h.get(str));
        }
        return (C0143f0) e1.f1694j.h().get(str);
    }

    final void A(String str) {
        h();
        this.f1692h.remove(str);
    }

    final boolean B(String str) throws Throwable {
        h();
        C0262w1 c0262w1T = t(str);
        if (c0262w1T == null) {
            return false;
        }
        return c0262w1T.S();
    }

    public final boolean C(String str) {
        C0262w1 c0262w1;
        return (TextUtils.isEmpty(str) || (c0262w1 = (C0262w1) this.f1692h.get(str)) == null || c0262w1.D() == 0) ? false : true;
    }

    final boolean D(String str) {
        return "1".equals(b(str, "measurement.upload.blacklist_internal"));
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f1691g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean F(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if (D(str) && j4.W(str2)) {
            return true;
        }
        if (G(str) && j4.X(str2)) {
            return true;
        }
        Map map = (Map) this.f1690f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean G(String str) {
        return "1".equals(b(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean H(String str, byte[] bArr, String str2, String str3) {
        i();
        h();
        AbstractC0066n.e(str);
        C0255v1 c0255v1 = (C0255v1) m(str, bArr).A();
        n(str, c0255v1);
        p(str, (C0262w1) c0255v1.m());
        this.f1692h.put(str, (C0262w1) c0255v1.m());
        this.f1696l.put(str, c0255v1.v());
        this.f1697m.put(str, str2);
        this.f1698n.put(str, str3);
        this.f1688d.put(str, q((C0262w1) c0255v1.m()));
        this.f1885b.W().n(str, new ArrayList(c0255v1.w()));
        try {
            c0255v1.t();
            bArr = ((C0262w1) c0255v1.m()).j();
        } catch (RuntimeException e2) {
            this.f2160a.f().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", C0320g1.z(str), e2);
        }
        C0343l c0343lW = this.f1885b.W();
        AbstractC0066n.e(str);
        c0343lW.h();
        c0343lW.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (c0343lW.f2160a.z().B(null, V0.f1985q0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (c0343lW.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c0343lW.f2160a.f().r().b("Failed to update remote config (got 0). appId", C0320g1.z(str));
            }
        } catch (SQLiteException e3) {
            c0343lW.f2160a.f().r().c("Error storing remote config. appId", C0320g1.z(str), e3);
        }
        this.f1692h.put(str, (C0262w1) c0255v1.m());
        return true;
    }

    final boolean I(String str) throws Throwable {
        h();
        o(str);
        return this.f1689e.get(str) != null && ((Set) this.f1689e.get(str)).contains("app_instance_id");
    }

    final boolean J(String str) throws Throwable {
        h();
        o(str);
        if (this.f1689e.get(str) != null) {
            return ((Set) this.f1689e.get(str)).contains("device_model") || ((Set) this.f1689e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) throws Throwable {
        h();
        o(str);
        return this.f1689e.get(str) != null && ((Set) this.f1689e.get(str)).contains("enhanced_user_id");
    }

    final boolean L(String str) throws Throwable {
        h();
        o(str);
        return this.f1689e.get(str) != null && ((Set) this.f1689e.get(str)).contains("google_signals");
    }

    final boolean M(String str) throws Throwable {
        h();
        o(str);
        if (this.f1689e.get(str) != null) {
            return ((Set) this.f1689e.get(str)).contains("os_version") || ((Set) this.f1689e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean N(String str) throws Throwable {
        h();
        o(str);
        return this.f1689e.get(str) != null && ((Set) this.f1689e.get(str)).contains("user_id");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0318g
    public final String b(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.f1688d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.f1693i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final C0262w1 t(String str) throws Throwable {
        i();
        h();
        AbstractC0066n.e(str);
        o(str);
        return (C0262w1) this.f1692h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.f1698n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.f1697m.get(str);
    }

    final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.f1696l.get(str);
    }

    final Set y(String str) throws Throwable {
        h();
        o(str);
        return (Set) this.f1689e.get(str);
    }

    protected final void z(String str) {
        h();
        this.f1697m.put(str, null);
    }
}
