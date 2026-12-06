package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class V1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0392v f2001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f2002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2003k;

    V1(BinderC0301c2 binderC0301c2, C0392v c0392v, o4 o4Var) {
        this.f2003k = binderC0301c2;
        this.f2001i = c0392v;
        this.f2002j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2003k.M(this.f2003k.f(this.f2001i, this.f2002j), this.f2002j);
    }
}
