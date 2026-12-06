package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0415z2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2579j;

    RunnableC0415z2(J2 j2, AtomicReference atomicReference) {
        this.f2579j = j2;
        this.f2578i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2578i) {
            try {
                try {
                    this.f2578i.set(this.f2579j.f2160a.z().x(this.f2579j.f2160a.B().s(), V0.f1938M));
                    this.f2578i.notify();
                } catch (Throwable th) {
                    this.f2578i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
