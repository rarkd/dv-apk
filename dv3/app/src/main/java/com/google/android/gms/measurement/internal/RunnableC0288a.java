package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0288a implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f2072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ B0 f2073k;

    RunnableC0288a(B0 b1, String str, long j2) {
        this.f2073k = b1;
        this.f2071i = str;
        this.f2072j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B0.i(this.f2073k, this.f2071i, this.f2072j);
    }
}
