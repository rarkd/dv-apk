package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0312e3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Bundle f2170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2171k;

    RunnableC0312e3(C0401w3 c0401w3, o4 o4Var, Bundle bundle) {
        this.f2171k = c0401w3;
        this.f2169i = o4Var;
        this.f2170j = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2171k;
        V.f fVar = c0401w3.f2547d;
        if (fVar == null) {
            c0401w3.f2160a.f().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            AbstractC0066n.i(this.f2169i);
            fVar.r(this.f2170j, this.f2169i);
        } catch (RemoteException e2) {
            this.f2171k.f2160a.f().r().b("Failed to send default event parameters to service", e2);
        }
    }
}
