package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class R2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f1891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ P2 f1892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ long f1893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f1894l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ W2 f1895m;

    R2(W2 w2, P2 p2, P2 p3, long j2, boolean z2) {
        this.f1895m = w2;
        this.f1891i = p2;
        this.f1892j = p3;
        this.f1893k = j2;
        this.f1894l = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1895m.o(this.f1891i, this.f1892j, this.f1893k, this.f1894l, null);
    }
}
