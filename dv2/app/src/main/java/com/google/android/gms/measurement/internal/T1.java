package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class T1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1904j;

    T1(BinderC0301c2 binderC0301c2, o4 o4Var) {
        this.f1904j = binderC0301c2;
        this.f1903i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1904j.f2136a.b();
        b4 b4Var = this.f1904j.f2136a;
        o4 o4Var = this.f1903i;
        b4Var.c().h();
        b4Var.g();
        AbstractC0066n.e(o4Var.f2373i);
        b4Var.S(o4Var);
    }
}
