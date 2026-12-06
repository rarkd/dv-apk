package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class Y2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f2057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ e4 f2058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2059l;

    Y2(C0401w3 c0401w3, o4 o4Var, boolean z2, e4 e4Var) {
        this.f2059l = c0401w3;
        this.f2056i = o4Var;
        this.f2057j = z2;
        this.f2058k = e4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2059l;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Discarding data. Failed to set user property");
            return;
        }
        AbstractC0066n.i(this.f2056i);
        this.f2059l.r(fVar, this.f2057j ? null : this.f2058k, this.f2056i);
        this.f2059l.E();
    }
}
