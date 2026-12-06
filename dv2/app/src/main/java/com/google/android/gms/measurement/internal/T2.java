package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class T2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f1905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ W2 f1906j;

    T2(W2 w2, long j2) {
        this.f1906j = w2;
        this.f1905i = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1906j.f2160a.y().n(this.f1905i);
        this.f1906j.f2012e = null;
    }
}
