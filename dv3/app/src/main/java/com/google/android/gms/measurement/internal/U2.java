package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class U2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f1920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f1921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ W2 f1922k;

    U2(W2 w2, P2 p2, long j2) {
        this.f1922k = w2;
        this.f1920i = p2;
        this.f1921j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1922k.p(this.f1920i, false, this.f1921j);
        W2 w2 = this.f1922k;
        w2.f2012e = null;
        w2.f2160a.L().u(null);
    }
}
