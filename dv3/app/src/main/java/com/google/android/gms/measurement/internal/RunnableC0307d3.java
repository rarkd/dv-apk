package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0307d3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f2161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2162j;

    RunnableC0307d3(C0401w3 c0401w3, P2 p2) {
        this.f2162j = c0401w3;
        this.f2161i = p2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2162j;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Failed to send current screen to service");
            return;
        }
        try {
            P2 p2 = this.f2161i;
            if (p2 == null) {
                fVar.i(0L, null, null, c0401w3.f2160a.d().getPackageName());
            } else {
                fVar.i(p2.f1867c, p2.f1865a, p2.f1866b, c0401w3.f2160a.d().getPackageName());
            }
            this.f2162j.E();
        } catch (RemoteException e2) {
            this.f2162j.f2160a.f().r().b("Failed to send current screen to the service", e2);
        }
    }
}
