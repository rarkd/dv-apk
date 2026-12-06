package com.google.android.gms.measurement.internal;

import V.C0079b;
import com.google.android.gms.internal.measurement.g6;

/* JADX INFO: loaded from: classes.dex */
final class E2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0079b f1699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f1700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ int f1701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f1702l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f1703m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0079b f1704n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ J2 f1705o;

    E2(J2 j2, C0079b c0079b, long j3, int i2, long j4, boolean z2, C0079b c0079b2) {
        this.f1705o = j2;
        this.f1699i = c0079b;
        this.f1700j = j3;
        this.f1701k = i2;
        this.f1702l = j4;
        this.f1703m = z2;
        this.f1704n = c0079b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1705o.J(this.f1699i);
        this.f1705o.z(this.f1700j, false);
        J2.c0(this.f1705o, this.f1699i, this.f1701k, this.f1702l, true, this.f1703m);
        g6.c();
        if (this.f1705o.f2160a.z().B(null, V0.f1981o0)) {
            J2.b0(this.f1705o, this.f1699i, this.f1704n);
        }
    }
}
