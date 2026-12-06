package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0350m1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f2296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0355n1 f2297j;

    RunnableC0350m1(C0355n1 c0355n1, boolean z2) {
        this.f2297j = c0355n1;
        this.f2296i = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2297j.f2309a.o(this.f2296i);
    }
}
