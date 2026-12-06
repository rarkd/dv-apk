package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R1 f1268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C0281z f1269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f1270c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f1271d = new HashMap();

    public R1(R1 r1, C0281z c0281z) {
        this.f1268a = r1;
        this.f1269b = c0281z;
    }

    public final R1 a() {
        return new R1(this, this.f1269b);
    }

    public final r b(r rVar) {
        return this.f1269b.a(this, rVar);
    }

    public final r c(C0142f c0142f) {
        r rVarA = r.f1537a;
        Iterator itW = c0142f.w();
        while (itW.hasNext()) {
            rVarA = this.f1269b.a(this, c0142f.u(((Integer) itW.next()).intValue()));
            if (rVarA instanceof C0156h) {
                break;
            }
        }
        return rVarA;
    }

    public final r d(String str) {
        if (this.f1270c.containsKey(str)) {
            return (r) this.f1270c.get(str);
        }
        R1 r1 = this.f1268a;
        if (r1 != null) {
            return r1.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, r rVar) {
        if (this.f1271d.containsKey(str)) {
            return;
        }
        if (rVar == null) {
            this.f1270c.remove(str);
        } else {
            this.f1270c.put(str, rVar);
        }
    }

    public final void f(String str, r rVar) {
        e(str, rVar);
        this.f1271d.put(str, Boolean.TRUE);
    }

    public final void g(String str, r rVar) {
        R1 r1;
        if (!this.f1270c.containsKey(str) && (r1 = this.f1268a) != null && r1.h(str)) {
            this.f1268a.g(str, rVar);
        } else {
            if (this.f1271d.containsKey(str)) {
                return;
            }
            if (rVar == null) {
                this.f1270c.remove(str);
            } else {
                this.f1270c.put(str, rVar);
            }
        }
    }

    public final boolean h(String str) {
        if (this.f1270c.containsKey(str)) {
            return true;
        }
        R1 r1 = this.f1268a;
        if (r1 != null) {
            return r1.h(str);
        }
        return false;
    }
}
