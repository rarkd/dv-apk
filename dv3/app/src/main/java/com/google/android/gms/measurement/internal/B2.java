package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class B2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f1668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1669j;

    B2(J2 j2, AtomicReference atomicReference) {
        this.f1669j = j2;
        this.f1668i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1668i) {
            try {
                try {
                    this.f1668i.set(Integer.valueOf(this.f1669j.f2160a.z().o(this.f1669j.f2160a.B().s(), V0.f1940O)));
                    this.f1668i.notify();
                } catch (Throwable th) {
                    this.f1668i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
