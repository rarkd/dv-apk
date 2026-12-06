package com.google.android.gms.measurement.internal;

import V.C0079b;
import com.google.android.gms.internal.measurement.g6;

/* JADX INFO: loaded from: classes.dex */
final class F2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0079b f1712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ int f1713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ long f1714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f1715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0079b f1716m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ J2 f1717n;

    F2(J2 j2, C0079b c0079b, int i2, long j3, boolean z2, C0079b c0079b2) {
        this.f1717n = j2;
        this.f1712i = c0079b;
        this.f1713j = i2;
        this.f1714k = j3;
        this.f1715l = z2;
        this.f1716m = c0079b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1717n.J(this.f1712i);
        J2.c0(this.f1717n, this.f1712i, this.f1713j, this.f1714k, false, this.f1715l);
        g6.c();
        if (this.f1717n.f2160a.z().B(null, V0.f1981o0)) {
            J2.b0(this.f1717n, this.f1712i, this.f1716m);
        }
    }
}
