package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class T3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ c4 f1907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ b4 f1908j;

    T3(b4 b4Var, c4 c4Var) {
        this.f1908j = b4Var;
        this.f1907i = c4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b4.k0(this.f1908j, this.f1907i);
        this.f1908j.x();
    }
}
