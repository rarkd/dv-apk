package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class C2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f1675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1676j;

    C2(J2 j2, AtomicReference atomicReference) {
        this.f1676j = j2;
        this.f1675i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1675i) {
            try {
                try {
                    this.f1675i.set(Double.valueOf(this.f1676j.f2160a.z().k(this.f1676j.f2160a.B().s(), V0.f1941P)));
                    this.f1675i.notify();
                } catch (Throwable th) {
                    this.f1675i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
