package com.google.android.gms.measurement.internal;

import C.AbstractC0050n;
import C.C0051o;
import F.AbstractC0066n;
import V.AbstractBinderC0082e;
import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0110b;
import com.google.android.gms.internal.measurement.C0143f0;
import com.google.android.gms.internal.measurement.C0282z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0301c2 extends AbstractBinderC0082e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b4 f2136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f2137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2138c;

    public BinderC0301c2(b4 b4Var, String str) {
        AbstractC0066n.i(b4Var);
        this.f2136a = b4Var;
        this.f2138c = null;
    }

    private final void P(o4 o4Var, boolean z2) {
        AbstractC0066n.i(o4Var);
        AbstractC0066n.e(o4Var.f2373i);
        Q(o4Var.f2373i, false);
        this.f2136a.h0().L(o4Var.f2374j, o4Var.f2389y);
    }

    private final void Q(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            this.f2136a.f().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z2) {
            try {
                if (this.f2137b == null) {
                    this.f2137b = Boolean.valueOf("com.google.android.gms".equals(this.f2138c) || J.n.a(this.f2136a.d(), Binder.getCallingUid()) || C0051o.a(this.f2136a.d()).c(Binder.getCallingUid()));
                }
                if (this.f2137b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e2) {
                this.f2136a.f().r().b("Measurement Service called with invalid calling package. appId", C0320g1.z(str));
                throw e2;
            }
        }
        if (this.f2138c == null && AbstractC0050n.i(this.f2136a.d(), Binder.getCallingUid(), str)) {
            this.f2138c = str;
        }
        if (str.equals(this.f2138c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void e(C0392v c0392v, o4 o4Var) {
        this.f2136a.b();
        this.f2136a.j(c0392v, o4Var);
    }

    @Override // V.f
    public final List A(String str, String str2, boolean z2, o4 o4Var) {
        P(o4Var, false);
        String str3 = o4Var.f2373i;
        AbstractC0066n.i(str3);
        try {
            List<g4> list = (List) this.f2136a.c().s(new O1(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (g4 g4Var : list) {
                if (z2 || !j4.W(g4Var.f2203c)) {
                    arrayList.add(new e4(g4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2136a.f().r().c("Failed to query user properties. appId", C0320g1.z(o4Var.f2373i), e);
            return Collections.emptyList();
        } catch (ExecutionException e3) {
            e = e3;
            this.f2136a.f().r().c("Failed to query user properties. appId", C0320g1.z(o4Var.f2373i), e);
            return Collections.emptyList();
        }
    }

    @Override // V.f
    public final String B(o4 o4Var) {
        P(o4Var, false);
        return this.f2136a.j0(o4Var);
    }

    @Override // V.f
    public final void C(C0392v c0392v, o4 o4Var) {
        AbstractC0066n.i(c0392v);
        P(o4Var, false);
        O(new V1(this, c0392v, o4Var));
    }

    @Override // V.f
    public final void G(o4 o4Var) {
        P(o4Var, false);
        O(new RunnableC0291a2(this, o4Var));
    }

    @Override // V.f
    public final List H(String str, String str2, o4 o4Var) {
        P(o4Var, false);
        String str3 = o4Var.f2373i;
        AbstractC0066n.i(str3);
        try {
            return (List) this.f2136a.c().s(new Q1(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.f2136a.f().r().b("Failed to get conditional user properties", e2);
            return Collections.emptyList();
        }
    }

    @Override // V.f
    public final List K(String str, String str2, String str3) {
        Q(str, true);
        try {
            return (List) this.f2136a.c().s(new R1(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.f2136a.f().r().b("Failed to get conditional user properties as", e2);
            return Collections.emptyList();
        }
    }

    final void M(C0392v c0392v, o4 o4Var) {
        if (!this.f2136a.a0().C(o4Var.f2373i)) {
            e(c0392v, o4Var);
            return;
        }
        this.f2136a.f().v().b("EES config found for", o4Var.f2373i);
        E1 e1A0 = this.f2136a.a0();
        String str = o4Var.f2373i;
        C0143f0 c0143f0 = TextUtils.isEmpty(str) ? null : (C0143f0) e1A0.f1694j.c(str);
        if (c0143f0 == null) {
            this.f2136a.f().v().b("EES not loaded for", o4Var.f2373i);
            e(c0392v, o4Var);
            return;
        }
        try {
            Map mapI = this.f2136a.g0().I(c0392v.f2526j.h(), true);
            String strA = V.q.a(c0392v.f2525i);
            if (strA == null) {
                strA = c0392v.f2525i;
            }
            if (c0143f0.e(new C0110b(strA, c0392v.f2528l, mapI))) {
                if (c0143f0.g()) {
                    this.f2136a.f().v().b("EES edited event", c0392v.f2525i);
                    e(this.f2136a.g0().A(c0143f0.a().b()), o4Var);
                } else {
                    e(c0392v, o4Var);
                }
                if (c0143f0.f()) {
                    for (C0110b c0110b : c0143f0.a().c()) {
                        this.f2136a.f().v().b("EES logging created event", c0110b.d());
                        e(this.f2136a.g0().A(c0110b), o4Var);
                    }
                    return;
                }
                return;
            }
        } catch (C0282z0 unused) {
            this.f2136a.f().r().c("EES error. appId, eventName", o4Var.f2374j, c0392v.f2525i);
        }
        this.f2136a.f().v().b("EES was not applied to event", c0392v.f2525i);
        e(c0392v, o4Var);
    }

    final /* synthetic */ void N(String str, Bundle bundle) {
        C0343l c0343lW = this.f2136a.W();
        c0343lW.h();
        c0343lW.i();
        byte[] bArrJ = c0343lW.f1885b.g0().B(new C0368q(c0343lW.f2160a, "", str, "dep", 0L, 0L, bundle)).j();
        c0343lW.f2160a.f().v().c("Saving default event parameters, appId, data size", c0343lW.f2160a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrJ);
        try {
            if (c0343lW.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c0343lW.f2160a.f().r().b("Failed to insert default event parameters (got -1). appId", C0320g1.z(str));
            }
        } catch (SQLiteException e2) {
            c0343lW.f2160a.f().r().c("Error storing default event parameters. appId", C0320g1.z(str), e2);
        }
    }

    final void O(Runnable runnable) {
        AbstractC0066n.i(runnable);
        if (this.f2136a.c().C()) {
            runnable.run();
        } else {
            this.f2136a.c().z(runnable);
        }
    }

    final C0392v f(C0392v c0392v, o4 o4Var) {
        C0382t c0382t;
        if ("_cmp".equals(c0392v.f2525i) && (c0382t = c0392v.f2526j) != null && c0382t.d() != 0) {
            String strP = c0392v.f2526j.p("_cis");
            if ("referrer broadcast".equals(strP) || "referrer API".equals(strP)) {
                this.f2136a.f().u().b("Event has been filtered ", c0392v.toString());
                return new C0392v("_cmpx", c0392v.f2526j, c0392v.f2527k, c0392v.f2528l);
            }
        }
        return c0392v;
    }

    @Override // V.f
    public final void h(o4 o4Var) {
        AbstractC0066n.e(o4Var.f2373i);
        Q(o4Var.f2373i, false);
        O(new S1(this, o4Var));
    }

    @Override // V.f
    public final void i(long j2, String str, String str2, String str3) {
        O(new RunnableC0296b2(this, str2, str3, str, j2));
    }

    @Override // V.f
    public final void l(C0392v c0392v, String str, String str2) {
        AbstractC0066n.i(c0392v);
        AbstractC0066n.e(str);
        Q(str, true);
        O(new W1(this, c0392v, str));
    }

    @Override // V.f
    public final void m(o4 o4Var) {
        P(o4Var, false);
        O(new T1(this, o4Var));
    }

    @Override // V.f
    public final void n(e4 e4Var, o4 o4Var) {
        AbstractC0066n.i(e4Var);
        P(o4Var, false);
        O(new Y1(this, e4Var, o4Var));
    }

    @Override // V.f
    public final void p(C0303d c0303d, o4 o4Var) {
        AbstractC0066n.i(c0303d);
        AbstractC0066n.i(c0303d.f2144k);
        P(o4Var, false);
        C0303d c0303d2 = new C0303d(c0303d);
        c0303d2.f2142i = o4Var.f2373i;
        O(new M1(this, c0303d2, o4Var));
    }

    @Override // V.f
    public final void r(final Bundle bundle, o4 o4Var) {
        P(o4Var, false);
        final String str = o4Var.f2373i;
        AbstractC0066n.i(str);
        O(new Runnable() { // from class: com.google.android.gms.measurement.internal.L1
            @Override // java.lang.Runnable
            public final void run() {
                this.f1827i.N(str, bundle);
            }
        });
    }

    @Override // V.f
    public final List s(String str, String str2, String str3, boolean z2) {
        Q(str, true);
        try {
            List<g4> list = (List) this.f2136a.c().s(new P1(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (g4 g4Var : list) {
                if (z2 || !j4.W(g4Var.f2203c)) {
                    arrayList.add(new e4(g4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2136a.f().r().c("Failed to get user properties as. appId", C0320g1.z(str), e);
            return Collections.emptyList();
        } catch (ExecutionException e3) {
            e = e3;
            this.f2136a.f().r().c("Failed to get user properties as. appId", C0320g1.z(str), e);
            return Collections.emptyList();
        }
    }

    @Override // V.f
    public final void u(C0303d c0303d) {
        AbstractC0066n.i(c0303d);
        AbstractC0066n.i(c0303d.f2144k);
        AbstractC0066n.e(c0303d.f2142i);
        Q(c0303d.f2142i, true);
        O(new N1(this, new C0303d(c0303d)));
    }

    @Override // V.f
    public final List w(o4 o4Var, boolean z2) {
        P(o4Var, false);
        String str = o4Var.f2373i;
        AbstractC0066n.i(str);
        try {
            List<g4> list = (List) this.f2136a.c().s(new Z1(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (g4 g4Var : list) {
                if (z2 || !j4.W(g4Var.f2203c)) {
                    arrayList.add(new e4(g4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2136a.f().r().c("Failed to get user properties. appId", C0320g1.z(o4Var.f2373i), e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            this.f2136a.f().r().c("Failed to get user properties. appId", C0320g1.z(o4Var.f2373i), e);
            return null;
        }
    }

    @Override // V.f
    public final byte[] x(C0392v c0392v, String str) {
        AbstractC0066n.e(str);
        AbstractC0066n.i(c0392v);
        Q(str, true);
        this.f2136a.f().q().b("Log and bundle. event", this.f2136a.X().d(c0392v.f2525i));
        long jC = this.f2136a.a().c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f2136a.c().t(new X1(this, c0392v, str)).get();
            if (bArr == null) {
                this.f2136a.f().r().b("Log and bundle returned null. appId", C0320g1.z(str));
                bArr = new byte[0];
            }
            this.f2136a.f().q().d("Log and bundle processed. event, size, time_ms", this.f2136a.X().d(c0392v.f2525i), Integer.valueOf(bArr.length), Long.valueOf((this.f2136a.a().c() / 1000000) - jC));
            return bArr;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2136a.f().r().d("Failed to log and bundle. appId, event, error", C0320g1.z(str), this.f2136a.X().d(c0392v.f2525i), e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            this.f2136a.f().r().d("Failed to log and bundle. appId, event, error", C0320g1.z(str), this.f2136a.X().d(c0392v.f2525i), e);
            return null;
        }
    }

    @Override // V.f
    public final void y(o4 o4Var) {
        AbstractC0066n.e(o4Var.f2373i);
        AbstractC0066n.i(o4Var.f2370D);
        U1 u1 = new U1(this, o4Var);
        AbstractC0066n.i(u1);
        if (this.f2136a.c().C()) {
            u1.run();
        } else {
            this.f2136a.c().A(u1);
        }
    }
}
