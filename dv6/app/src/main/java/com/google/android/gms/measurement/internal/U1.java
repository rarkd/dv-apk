package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;

/* JADX INFO: loaded from: classes.dex */
final class U1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1919j;

    U1(BinderC0301c2 binderC0301c2, o4 o4Var) {
        this.f1919j = binderC0301c2;
        this.f1918i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1919j.f2136a.b();
        b4 b4Var = this.f1919j.f2136a;
        o4 o4Var = this.f1918i;
        b4Var.c().h();
        b4Var.g();
        AbstractC0066n.e(o4Var.f2373i);
        C0079b c0079bB = C0079b.b(o4Var.f2370D);
        C0079b c0079bV = b4Var.V(o4Var.f2373i);
        b4Var.f().v().c("Setting consent, package, consent", o4Var.f2373i, c0079bB);
        b4Var.A(o4Var.f2373i, c0079bB);
        if (c0079bB.k(c0079bV)) {
            b4Var.v(o4Var);
        }
    }
}
