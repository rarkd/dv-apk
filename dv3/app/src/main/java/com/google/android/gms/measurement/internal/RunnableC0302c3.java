package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0302c3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2140j;

    RunnableC0302c3(C0401w3 c0401w3, o4 o4Var) {
        this.f2140j = c0401w3;
        this.f2139i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2140j;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            AbstractC0066n.i(this.f2139i);
            fVar.G(this.f2139i);
            this.f2140j.f2160a.C().t();
            this.f2140j.r(fVar, null, this.f2139i);
            this.f2140j.E();
        } catch (RemoteException e2) {
            this.f2140j.f2160a.f().r().b("Failed to send app launch to the service", e2);
        }
    }
}
