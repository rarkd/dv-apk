package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class A2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f1655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1656j;

    A2(J2 j2, AtomicReference atomicReference) {
        this.f1656j = j2;
        this.f1655i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1655i) {
            try {
                try {
                    this.f1655i.set(Long.valueOf(this.f1656j.f2160a.z().r(this.f1656j.f2160a.B().s(), V0.f1939N)));
                    this.f1655i.notify();
                } catch (Throwable th) {
                    this.f1655i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
