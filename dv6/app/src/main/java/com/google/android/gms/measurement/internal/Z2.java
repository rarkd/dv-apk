package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class Z2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2065j;

    Z2(C0401w3 c0401w3, o4 o4Var) {
        this.f2065j = c0401w3;
        this.f2064i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2065j;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            AbstractC0066n.i(this.f2064i);
            fVar.h(this.f2064i);
        } catch (RemoteException e2) {
            this.f2065j.f2160a.f().r().b("Failed to reset data on the service: remote exception", e2);
        }
        this.f2065j.E();
    }
}
