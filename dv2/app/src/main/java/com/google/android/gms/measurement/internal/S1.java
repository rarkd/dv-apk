package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class S1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1899j;

    S1(BinderC0301c2 binderC0301c2, o4 o4Var) {
        this.f1899j = binderC0301c2;
        this.f1898i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1899j.f2136a.b();
        this.f1899j.f2136a.v(this.f1898i);
    }
}
