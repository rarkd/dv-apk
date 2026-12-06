package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0332i3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2235j;

    RunnableC0332i3(C0401w3 c0401w3, o4 o4Var) {
        this.f2235j = c0401w3;
        this.f2234i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2235j;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            AbstractC0066n.i(this.f2234i);
            fVar.m(this.f2234i);
            this.f2235j.E();
        } catch (RemoteException e2) {
            this.f2235j.f2160a.f().r().b("Failed to send measurementEnabled to the service", e2);
        }
    }
}
