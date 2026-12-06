package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class B3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ b4 f1670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Runnable f1671j;

    B3(C3 c3, b4 b4Var, Runnable runnable) {
        this.f1670i = b4Var;
        this.f1671j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1670i.b();
        this.f1670i.l0(this.f1671j);
        this.f1670i.C();
    }
}
