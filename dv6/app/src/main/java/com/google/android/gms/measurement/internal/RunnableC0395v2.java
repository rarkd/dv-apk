package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0395v2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2533j;

    RunnableC0395v2(J2 j2, AtomicReference atomicReference) {
        this.f2533j = j2;
        this.f2532i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2532i) {
            try {
                try {
                    this.f2532i.set(Boolean.valueOf(this.f2533j.f2160a.z().B(this.f2533j.f2160a.B().s(), V0.f1937L)));
                    this.f2532i.notify();
                } catch (Throwable th) {
                    this.f2532i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
