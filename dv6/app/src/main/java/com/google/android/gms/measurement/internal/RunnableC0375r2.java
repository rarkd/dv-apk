package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0375r2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f2453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2454j;

    RunnableC0375r2(J2 j2, long j3) {
        this.f2454j = j2;
        this.f2453i = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2454j.z(this.f2453i, true);
        this.f2454j.f2160a.L().S(new AtomicReference());
    }
}
