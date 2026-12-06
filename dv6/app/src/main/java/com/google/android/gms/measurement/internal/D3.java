package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class D3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f1684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ M3 f1685j;

    D3(M3 m3, long j2) {
        this.f1685j = m3;
        this.f1684i = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M3.r(this.f1685j, this.f1684i);
    }
}
