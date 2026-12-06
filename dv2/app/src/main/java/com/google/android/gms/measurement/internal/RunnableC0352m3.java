package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0352m3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f2300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0303d f2301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ C0303d f2302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2303m;

    RunnableC0352m3(C0401w3 c0401w3, boolean z2, o4 o4Var, boolean z3, C0303d c0303d, C0303d c0303d2) {
        this.f2303m = c0401w3;
        this.f2299i = o4Var;
        this.f2300j = z3;
        this.f2301k = c0303d;
        this.f2302l = c0303d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2303m;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        AbstractC0066n.i(this.f2299i);
        this.f2303m.r(fVar, this.f2300j ? null : this.f2301k, this.f2299i);
        this.f2303m.E();
    }
}
