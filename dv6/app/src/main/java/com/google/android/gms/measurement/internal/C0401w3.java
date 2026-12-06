package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.internal.measurement.InterfaceC0185l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0401w3 extends AbstractC0404x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ServiceConnectionC0396v3 f2546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private V.f f2547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f2548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC0358o f2549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N3 f2550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f2551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC0358o f2552i;

    protected C0401w3(K1 k1) {
        super(k1);
        this.f2551h = new ArrayList();
        this.f2550g = new N3(k1.a());
        this.f2546c = new ServiceConnectionC0396v3(this);
        this.f2549f = new C0317f3(this, k1);
        this.f2552i = new C0327h3(this, k1);
    }

    private final o4 C(boolean z2) {
        Pair pairA;
        this.f2160a.e();
        X0 x0B = this.f2160a.B();
        String str = null;
        if (z2) {
            C0320g1 c0320g1F = this.f2160a.f();
            if (c0320g1F.f2160a.F().f2484d != null && (pairA = c0320g1F.f2160a.F().f2484d.a()) != null && pairA != C0384t1.f2482y) {
                str = String.valueOf(pairA.second) + ":" + ((String) pairA.first);
            }
        }
        return x0B.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.f2160a.f().v().b("Processing queued up service tasks", Integer.valueOf(this.f2551h.size()));
        Iterator it = this.f2551h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e2) {
                this.f2160a.f().r().b("Task exception while flushing queue", e2);
            }
        }
        this.f2551h.clear();
        this.f2552i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.f2550g.b();
        AbstractC0358o abstractC0358o = this.f2549f;
        this.f2160a.z();
        abstractC0358o.d(((Long) V0.f1936K.a(null)).longValue());
    }

    private final void F(Runnable runnable) {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.f2551h.size();
        this.f2160a.z();
        if (size >= 1000) {
            this.f2160a.f().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.f2551h.add(runnable);
        this.f2552i.d(60000L);
        P();
    }

    private final boolean G() {
        this.f2160a.e();
        return true;
    }

    static /* bridge */ /* synthetic */ void M(C0401w3 c0401w3, ComponentName componentName) {
        c0401w3.h();
        if (c0401w3.f2547d != null) {
            c0401w3.f2547d = null;
            c0401w3.f2160a.f().v().b("Disconnected from device MeasurementService", componentName);
            c0401w3.h();
            c0401w3.P();
        }
    }

    final boolean A() {
        h();
        i();
        return !B() || this.f2160a.N().o0() >= ((Integer) V0.f1967h0.a(null)).intValue();
    }

    final boolean B() {
        h();
        i();
        if (this.f2548e == null) {
            h();
            i();
            C0384t1 c0384t1F = this.f2160a.F();
            c0384t1F.h();
            boolean z2 = false;
            Boolean boolValueOf = !c0384t1F.o().contains("use_service") ? null : Boolean.valueOf(c0384t1F.o().getBoolean("use_service", false));
            boolean z3 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.f2160a.e();
                if (this.f2160a.B().o() == 1) {
                    z2 = true;
                } else {
                    this.f2160a.f().v().a("Checking service availability");
                    int iP0 = this.f2160a.N().p0(12451000);
                    if (iP0 == 0) {
                        this.f2160a.f().v().a("Service available");
                    } else if (iP0 != 1) {
                        if (iP0 == 2) {
                            this.f2160a.f().q().a("Service container out of date");
                            if (this.f2160a.N().o0() >= 17443) {
                                z2 = boolValueOf == null;
                            }
                        } else if (iP0 == 3) {
                            this.f2160a.f().w().a("Service disabled");
                        } else if (iP0 == 9) {
                            this.f2160a.f().w().a("Service invalid");
                        } else if (iP0 != 18) {
                            this.f2160a.f().w().b("Unexpected service status", Integer.valueOf(iP0));
                        } else {
                            this.f2160a.f().w().a("Service updating");
                        }
                        z3 = false;
                    } else {
                        this.f2160a.f().v().a("Service missing");
                    }
                    z2 = true;
                }
                if (!z2 && this.f2160a.z().G()) {
                    this.f2160a.f().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z3) {
                    C0384t1 c0384t1F2 = this.f2160a.F();
                    c0384t1F2.h();
                    SharedPreferences.Editor editorEdit = c0384t1F2.o().edit();
                    editorEdit.putBoolean("use_service", z2);
                    editorEdit.apply();
                }
                z3 = z2;
            }
            this.f2548e = Boolean.valueOf(z3);
        }
        return this.f2548e.booleanValue();
    }

    final Boolean J() {
        return this.f2548e;
    }

    protected final void O() {
        h();
        i();
        o4 o4VarC = C(true);
        this.f2160a.C().r();
        F(new RunnableC0302c3(this, o4VarC));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.f2546c.d();
            return;
        }
        if (this.f2160a.z().G()) {
            return;
        }
        this.f2160a.e();
        List<ResolveInfo> listQueryIntentServices = this.f2160a.d().getPackageManager().queryIntentServices(new Intent().setClassName(this.f2160a.d(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.f2160a.f().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextD = this.f2160a.d();
        this.f2160a.e();
        intent.setComponent(new ComponentName(contextD, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f2546c.c(intent);
    }

    public final void Q() {
        h();
        i();
        this.f2546c.g();
        try {
            I.b.b().c(this.f2160a.d(), this.f2546c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f2547d = null;
    }

    public final void R(InterfaceC0185l0 interfaceC0185l0) {
        h();
        i();
        F(new RunnableC0297b3(this, C(false), interfaceC0185l0));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new RunnableC0292a3(this, atomicReference, C(false)));
    }

    protected final void T(InterfaceC0185l0 interfaceC0185l0, String str, String str2) {
        h();
        i();
        F(new RunnableC0362o3(this, str, str2, C(false), interfaceC0185l0));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new RunnableC0357n3(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(InterfaceC0185l0 interfaceC0185l0, String str, String str2, boolean z2) {
        h();
        i();
        F(new X2(this, str, str2, C(false), z2, interfaceC0185l0));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z2) {
        h();
        i();
        F(new RunnableC0367p3(this, atomicReference, null, str2, str3, C(false), z2));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0404x1
    protected final boolean n() {
        return false;
    }

    protected final void o(C0392v c0392v, String str) {
        AbstractC0066n.i(c0392v);
        h();
        i();
        G();
        F(new RunnableC0347l3(this, true, C(true), this.f2160a.C().v(c0392v), c0392v, str));
    }

    public final void p(InterfaceC0185l0 interfaceC0185l0, C0392v c0392v, String str) {
        h();
        i();
        if (this.f2160a.N().p0(12451000) == 0) {
            F(new RunnableC0322g3(this, c0392v, str, interfaceC0185l0));
        } else {
            this.f2160a.f().w().a("Not bundling data. Service unavailable or out of date");
            this.f2160a.N().G(interfaceC0185l0, new byte[0]);
        }
    }

    protected final void q() {
        h();
        i();
        o4 o4VarC = C(false);
        G();
        this.f2160a.C().q();
        F(new Z2(this, o4VarC));
    }

    final void r(V.f fVar, G.a aVar, o4 o4Var) {
        int size;
        h();
        i();
        G();
        this.f2160a.z();
        int i2 = 0;
        int i3 = 100;
        while (i2 < 1001 && i3 == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = this.f2160a.C().p(100);
            if (listP != null) {
                arrayList.addAll(listP);
                size = listP.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList.add(aVar);
            }
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                G.a aVar2 = (G.a) arrayList.get(i4);
                if (aVar2 instanceof C0392v) {
                    try {
                        fVar.C((C0392v) aVar2, o4Var);
                    } catch (RemoteException e2) {
                        this.f2160a.f().r().b("Failed to send event to the service", e2);
                    }
                } else if (aVar2 instanceof e4) {
                    try {
                        fVar.n((e4) aVar2, o4Var);
                    } catch (RemoteException e3) {
                        this.f2160a.f().r().b("Failed to send user property to the service", e3);
                    }
                } else if (aVar2 instanceof C0303d) {
                    try {
                        fVar.p((C0303d) aVar2, o4Var);
                    } catch (RemoteException e4) {
                        this.f2160a.f().r().b("Failed to send conditional user property to the service", e4);
                    }
                } else {
                    this.f2160a.f().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i3 = size;
        }
    }

    protected final void s(C0303d c0303d) {
        AbstractC0066n.i(c0303d);
        h();
        i();
        this.f2160a.e();
        F(new RunnableC0352m3(this, true, C(true), this.f2160a.C().u(c0303d), new C0303d(c0303d), c0303d));
    }

    protected final void t(boolean z2) {
        h();
        i();
        if (z2) {
            G();
            this.f2160a.C().q();
        }
        if (A()) {
            F(new RunnableC0342k3(this, C(false)));
        }
    }

    protected final void u(P2 p2) {
        h();
        i();
        F(new RunnableC0307d3(this, p2));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new RunnableC0312e3(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new RunnableC0332i3(this, C(true)));
    }

    protected final void x(V.f fVar) {
        h();
        AbstractC0066n.i(fVar);
        this.f2547d = fVar;
        E();
        D();
    }

    protected final void y(e4 e4Var) {
        h();
        i();
        G();
        F(new Y2(this, C(true), this.f2160a.C().w(e4Var), e4Var));
    }

    public final boolean z() {
        h();
        i();
        return this.f2547d != null;
    }
}
