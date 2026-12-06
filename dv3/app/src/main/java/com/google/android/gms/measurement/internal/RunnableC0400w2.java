package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0400w2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f2544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ J2 f2545m;

    RunnableC0400w2(J2 j2, AtomicReference atomicReference, String str, String str2, String str3, boolean z2) {
        this.f2545m = j2;
        this.f2541i = atomicReference;
        this.f2542j = str2;
        this.f2543k = str3;
        this.f2544l = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2545m.f2160a.L().W(this.f2541i, null, this.f2542j, this.f2543k, this.f2544l);
    }
}
