package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class Y1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ e4 f2053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f2054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2055k;

    Y1(BinderC0301c2 binderC0301c2, e4 e4Var, o4 o4Var) {
        this.f2055k = binderC0301c2;
        this.f2053i = e4Var;
        this.f2054j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2055k.f2136a.b();
        if (this.f2053i.d() == null) {
            this.f2055k.f2136a.u(this.f2053i, this.f2054j);
        } else {
            this.f2055k.f2136a.B(this.f2053i, this.f2054j);
        }
    }
}
