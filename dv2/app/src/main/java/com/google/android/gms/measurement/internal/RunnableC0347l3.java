package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0347l3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f2289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0392v f2290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ String f2291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2292m;

    RunnableC0347l3(C0401w3 c0401w3, boolean z2, o4 o4Var, boolean z3, C0392v c0392v, String str) {
        this.f2292m = c0401w3;
        this.f2288i = o4Var;
        this.f2289j = z3;
        this.f2290k = c0392v;
        this.f2291l = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2292m;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Discarding data. Failed to send event to service");
            return;
        }
        AbstractC0066n.i(this.f2288i);
        this.f2292m.r(fVar, this.f2289j ? null : this.f2290k, this.f2288i);
        this.f2292m.E();
    }
}
