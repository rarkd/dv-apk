package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0390u2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ J2 f2517l;

    RunnableC0390u2(J2 j2, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f2517l = j2;
        this.f2514i = atomicReference;
        this.f2515j = str2;
        this.f2516k = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2517l.f2160a.L().U(this.f2514i, null, this.f2515j, this.f2516k);
    }
}
