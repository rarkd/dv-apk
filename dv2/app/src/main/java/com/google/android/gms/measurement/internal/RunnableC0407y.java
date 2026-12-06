package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0407y implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f2562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ B0 f2563k;

    RunnableC0407y(B0 b1, String str, long j2) {
        this.f2563k = b1;
        this.f2561i = str;
        this.f2562j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B0.j(this.f2563k, this.f2561i, this.f2562j);
    }
}
