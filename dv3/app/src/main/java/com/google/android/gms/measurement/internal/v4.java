package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0120c1;
import com.google.android.gms.internal.measurement.C0137e2;
import com.google.android.gms.internal.measurement.C0172j1;

/* JADX INFO: loaded from: classes.dex */
final class v4 extends u4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0172j1 f2537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ C0293b f2538h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v4(C0293b c0293b, String str, int i2, C0172j1 c0172j1) {
        super(str, i2);
        this.f2538h = c0293b;
        this.f2537g = c0172j1;
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final int a() {
        return this.f2537g.D();
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final boolean c() {
        return true;
    }

    final boolean k(Long l2, Long l3, C0137e2 c0137e2, boolean z2) {
        A5.c();
        boolean zB = this.f2538h.f2160a.z().B(this.f2519a, V0.f1948W);
        boolean zJ = this.f2537g.J();
        boolean zK = this.f2537g.K();
        boolean zL = this.f2537g.L();
        boolean z3 = zJ || zK || zL;
        Boolean boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        if (z2 && !z3) {
            this.f2538h.f2160a.f().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f2520b), this.f2537g.M() ? Integer.valueOf(this.f2537g.D()) : null);
            return true;
        }
        C0120c1 c0120c1E = this.f2537g.E();
        boolean zJ2 = c0120c1E.J();
        if (c0137e2.T()) {
            if (c0120c1E.L()) {
                boolJ = u4.j(u4.h(c0137e2.E(), c0120c1E.F()), zJ2);
            } else {
                this.f2538h.f2160a.f().w().b("No number filter for long property. property", this.f2538h.f2160a.D().f(c0137e2.I()));
            }
        } else if (c0137e2.S()) {
            if (c0120c1E.L()) {
                boolJ = u4.j(u4.g(c0137e2.D(), c0120c1E.F()), zJ2);
            } else {
                this.f2538h.f2160a.f().w().b("No number filter for double property. property", this.f2538h.f2160a.D().f(c0137e2.I()));
            }
        } else if (!c0137e2.V()) {
            this.f2538h.f2160a.f().w().b("User property has no value, property", this.f2538h.f2160a.D().f(c0137e2.I()));
        } else if (c0120c1E.N()) {
            boolJ = u4.j(u4.f(c0137e2.J(), c0120c1E.G(), this.f2538h.f2160a.f()), zJ2);
        } else if (!c0120c1E.L()) {
            this.f2538h.f2160a.f().w().b("No string or number filter defined. property", this.f2538h.f2160a.D().f(c0137e2.I()));
        } else if (d4.N(c0137e2.J())) {
            boolJ = u4.j(u4.i(c0137e2.J(), c0120c1E.F()), zJ2);
        } else {
            this.f2538h.f2160a.f().w().c("Invalid user property value for Numeric number filter. property, value", this.f2538h.f2160a.D().f(c0137e2.I()), c0137e2.J());
        }
        this.f2538h.f2160a.f().v().b("Property filter result", boolJ == null ? "null" : boolJ);
        if (boolJ == null) {
            return false;
        }
        this.f2521c = Boolean.TRUE;
        if (zL && !boolJ.booleanValue()) {
            return true;
        }
        if (!z2 || this.f2537g.J()) {
            this.f2522d = boolJ;
        }
        if (boolJ.booleanValue() && z3 && c0137e2.U()) {
            long jF = c0137e2.F();
            if (l2 != null) {
                jF = l2.longValue();
            }
            if (zB && this.f2537g.J() && !this.f2537g.K() && l3 != null) {
                jF = l3.longValue();
            }
            if (this.f2537g.K()) {
                this.f2524f = Long.valueOf(jF);
            } else {
                this.f2523e = Long.valueOf(jF);
            }
        }
        return true;
    }
}
