package com.google.android.gms.common.api.internal;

import C.C0038b;
import C.C0040d;
import F.AbstractC0065m;
import F.AbstractC0066n;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l implements D.e.a, D.e.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D.a.f f908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E.b f909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f910d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final E.v f914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f915i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ b f919m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f907a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f911e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f912f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f916j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0038b f917k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f918l = 0;

    public l(b bVar, D.d dVar) {
        this.f919m = bVar;
        D.a.f fVarG = dVar.g(bVar.f886p.getLooper(), this);
        this.f908b = fVarG;
        this.f909c = dVar.d();
        this.f910d = new e();
        this.f913g = dVar.f();
        if (fVarG.m()) {
            this.f914h = dVar.h(bVar.f877g, bVar.f886p);
        } else {
            this.f914h = null;
        }
    }

    static /* bridge */ /* synthetic */ void A(l lVar, m mVar) {
        if (lVar.f916j.contains(mVar) && !lVar.f915i) {
            if (lVar.f908b.c()) {
                lVar.i();
            } else {
                lVar.D();
            }
        }
    }

    static /* bridge */ /* synthetic */ void B(l lVar, m mVar) {
        C0040d[] c0040dArrG;
        if (lVar.f916j.remove(mVar)) {
            lVar.f919m.f886p.removeMessages(15, mVar);
            lVar.f919m.f886p.removeMessages(16, mVar);
            C0040d c0040d = mVar.f921b;
            ArrayList arrayList = new ArrayList(lVar.f907a.size());
            for (w wVar : lVar.f907a) {
                if ((wVar instanceof E.q) && (c0040dArrG = ((E.q) wVar).g(lVar)) != null && J.b.c(c0040dArrG, c0040d)) {
                    arrayList.add(wVar);
                }
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                w wVar2 = (w) arrayList.get(i2);
                lVar.f907a.remove(wVar2);
                wVar2.b(new D.g(c0040d));
            }
        }
    }

    private final C0040d c(C0040d[] c0040dArr) {
        if (c0040dArr != null && c0040dArr.length != 0) {
            C0040d[] c0040dArrB = this.f908b.b();
            if (c0040dArrB == null) {
                c0040dArrB = new C0040d[0];
            }
            p000a.a aVar = new p000a.a(c0040dArrB.length);
            for (C0040d c0040d : c0040dArrB) {
                aVar.put(c0040d.d(), Long.valueOf(c0040d.g()));
            }
            for (C0040d c0040d2 : c0040dArr) {
                Long l2 = (Long) aVar.get(c0040d2.d());
                if (l2 == null || l2.longValue() < c0040d2.g()) {
                    return c0040d2;
                }
            }
        }
        return null;
    }

    private final void d(C0038b c0038b) {
        Iterator it = this.f911e.iterator();
        if (!it.hasNext()) {
            this.f911e.clear();
            return;
        }
        p012m.b.a(it.next());
        if (AbstractC0065m.a(c0038b, C0038b.f105m)) {
            this.f908b.d();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Status status) {
        AbstractC0066n.c(this.f919m.f886p);
        h(status, null, false);
    }

    private final void h(Status status, Exception exc, boolean z2) {
        AbstractC0066n.c(this.f919m.f886p);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f907a.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (!z2 || wVar.f945a == 2) {
                if (status != null) {
                    wVar.a(status);
                } else {
                    wVar.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void i() {
        ArrayList arrayList = new ArrayList(this.f907a);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            w wVar = (w) arrayList.get(i2);
            if (!this.f908b.c()) {
                return;
            }
            if (o(wVar)) {
                this.f907a.remove(wVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        C();
        d(C0038b.f105m);
        n();
        Iterator it = this.f912f.values().iterator();
        if (it.hasNext()) {
            p012m.b.a(it.next());
            throw null;
        }
        i();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(int i2) {
        C();
        this.f915i = true;
        this.f910d.c(i2, this.f908b.g());
        b bVar = this.f919m;
        bVar.f886p.sendMessageDelayed(Message.obtain(bVar.f886p, 9, this.f909c), this.f919m.f871a);
        b bVar2 = this.f919m;
        bVar2.f886p.sendMessageDelayed(Message.obtain(bVar2.f886p, 11, this.f909c), this.f919m.f872b);
        this.f919m.f879i.c();
        Iterator it = this.f912f.values().iterator();
        if (it.hasNext()) {
            p012m.b.a(it.next());
            throw null;
        }
    }

    private final void l() {
        this.f919m.f886p.removeMessages(12, this.f909c);
        b bVar = this.f919m;
        bVar.f886p.sendMessageDelayed(bVar.f886p.obtainMessage(12, this.f909c), this.f919m.f873c);
    }

    private final void m(w wVar) {
        wVar.d(this.f910d, L());
        try {
            wVar.c(this);
        } catch (DeadObjectException unused) {
            a(1);
            this.f908b.k("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void n() {
        if (this.f915i) {
            this.f919m.f886p.removeMessages(11, this.f909c);
            this.f919m.f886p.removeMessages(9, this.f909c);
            this.f915i = false;
        }
    }

    private final boolean o(w wVar) {
        if (!(wVar instanceof E.q)) {
            m(wVar);
            return true;
        }
        E.q qVar = (E.q) wVar;
        C0040d c0040dC = c(qVar.g(this));
        if (c0040dC == null) {
            m(wVar);
            return true;
        }
        Log.w("GoogleApiManager", this.f908b.getClass().getName() + " could not execute call because it requires feature (" + c0040dC.d() + ", " + c0040dC.g() + ").");
        if (!this.f919m.f887q || !qVar.f(this)) {
            qVar.b(new D.g(c0040dC));
            return true;
        }
        m mVar = new m(this.f909c, c0040dC, null);
        int iIndexOf = this.f916j.indexOf(mVar);
        if (iIndexOf >= 0) {
            m mVar2 = (m) this.f916j.get(iIndexOf);
            this.f919m.f886p.removeMessages(15, mVar2);
            b bVar = this.f919m;
            bVar.f886p.sendMessageDelayed(Message.obtain(bVar.f886p, 15, mVar2), this.f919m.f871a);
            return false;
        }
        this.f916j.add(mVar);
        b bVar2 = this.f919m;
        bVar2.f886p.sendMessageDelayed(Message.obtain(bVar2.f886p, 15, mVar), this.f919m.f871a);
        b bVar3 = this.f919m;
        bVar3.f886p.sendMessageDelayed(Message.obtain(bVar3.f886p, 16, mVar), this.f919m.f872b);
        C0038b c0038b = new C0038b(2, null);
        if (p(c0038b)) {
            return false;
        }
        this.f919m.g(c0038b, this.f913g);
        return false;
    }

    private final boolean p(C0038b c0038b) {
        synchronized (b.f869t) {
            try {
                b bVar = this.f919m;
                if (bVar.f883m == null || !bVar.f884n.contains(this.f909c)) {
                    return false;
                }
                this.f919m.f883m.s(c0038b, this.f913g);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean q(boolean z2) {
        AbstractC0066n.c(this.f919m.f886p);
        if (!this.f908b.c() || this.f912f.size() != 0) {
            return false;
        }
        if (!this.f910d.e()) {
            this.f908b.k("Timing out service connection.");
            return true;
        }
        if (z2) {
            l();
        }
        return false;
    }

    public final void C() {
        AbstractC0066n.c(this.f919m.f886p);
        this.f917k = null;
    }

    public final void D() {
        AbstractC0066n.c(this.f919m.f886p);
        if (this.f908b.c() || this.f908b.a()) {
            return;
        }
        try {
            b bVar = this.f919m;
            int iB = bVar.f879i.b(bVar.f877g, this.f908b);
            if (iB == 0) {
                b bVar2 = this.f919m;
                D.a.f fVar = this.f908b;
                o oVar = new o(bVar2, fVar, this.f909c);
                if (fVar.m()) {
                    ((E.v) AbstractC0066n.i(this.f914h)).O(oVar);
                }
                try {
                    this.f908b.h(oVar);
                    return;
                } catch (SecurityException e2) {
                    G(new C0038b(10), e2);
                    return;
                }
            }
            C0038b c0038b = new C0038b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f908b.getClass().getName() + " is not available: " + c0038b.toString());
            G(c0038b, null);
        } catch (IllegalStateException e3) {
            G(new C0038b(10), e3);
        }
    }

    public final void E(w wVar) {
        AbstractC0066n.c(this.f919m.f886p);
        if (this.f908b.c()) {
            if (o(wVar)) {
                l();
                return;
            } else {
                this.f907a.add(wVar);
                return;
            }
        }
        this.f907a.add(wVar);
        C0038b c0038b = this.f917k;
        if (c0038b == null || !c0038b.j()) {
            D();
        } else {
            G(this.f917k, null);
        }
    }

    final void F() {
        this.f918l++;
    }

    public final void G(C0038b c0038b, Exception exc) {
        AbstractC0066n.c(this.f919m.f886p);
        E.v vVar = this.f914h;
        if (vVar != null) {
            vVar.P();
        }
        C();
        this.f919m.f879i.c();
        d(c0038b);
        if ((this.f908b instanceof H.e) && c0038b.d() != 24) {
            this.f919m.f874d = true;
            b bVar = this.f919m;
            bVar.f886p.sendMessageDelayed(bVar.f886p.obtainMessage(19), 300000L);
        }
        if (c0038b.d() == 4) {
            g(b.f868s);
            return;
        }
        if (this.f907a.isEmpty()) {
            this.f917k = c0038b;
            return;
        }
        if (exc != null) {
            AbstractC0066n.c(this.f919m.f886p);
            h(null, exc, false);
            return;
        }
        if (!this.f919m.f887q) {
            g(b.h(this.f909c, c0038b));
            return;
        }
        h(b.h(this.f909c, c0038b), null, true);
        if (this.f907a.isEmpty() || p(c0038b) || this.f919m.g(c0038b, this.f913g)) {
            return;
        }
        if (c0038b.d() == 18) {
            this.f915i = true;
        }
        if (!this.f915i) {
            g(b.h(this.f909c, c0038b));
        } else {
            b bVar2 = this.f919m;
            bVar2.f886p.sendMessageDelayed(Message.obtain(bVar2.f886p, 9, this.f909c), this.f919m.f871a);
        }
    }

    public final void H(C0038b c0038b) {
        AbstractC0066n.c(this.f919m.f886p);
        D.a.f fVar = this.f908b;
        fVar.k("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c0038b));
        G(c0038b, null);
    }

    public final void I() {
        AbstractC0066n.c(this.f919m.f886p);
        if (this.f915i) {
            D();
        }
    }

    public final void J() {
        AbstractC0066n.c(this.f919m.f886p);
        g(b.f867r);
        this.f910d.d();
        for (E.f fVar : (E.f[]) this.f912f.keySet().toArray(new E.f[0])) {
            E(new v(null, new Z.j()));
        }
        d(new C0038b(4));
        if (this.f908b.c()) {
            this.f908b.f(new k(this));
        }
    }

    public final void K() {
        AbstractC0066n.c(this.f919m.f886p);
        if (this.f915i) {
            n();
            b bVar = this.f919m;
            g(bVar.f878h.g(bVar.f877g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f908b.k("Timing out connection while resuming.");
        }
    }

    public final boolean L() {
        return this.f908b.m();
    }

    @Override // E.c
    public final void a(int i2) {
        if (Looper.myLooper() == this.f919m.f886p.getLooper()) {
            k(i2);
        } else {
            this.f919m.f886p.post(new i(this, i2));
        }
    }

    public final boolean b() {
        return q(true);
    }

    @Override // E.h
    public final void e(C0038b c0038b) {
        G(c0038b, null);
    }

    @Override // E.c
    public final void f(Bundle bundle) {
        if (Looper.myLooper() == this.f919m.f886p.getLooper()) {
            j();
        } else {
            this.f919m.f886p.post(new h(this));
        }
    }

    public final int r() {
        return this.f913g;
    }

    final int s() {
        return this.f918l;
    }

    public final D.a.f u() {
        return this.f908b;
    }

    public final Map w() {
        return this.f912f;
    }
}
