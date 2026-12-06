package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0322g3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0392v f2197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2200l;

    RunnableC0322g3(C0401w3 c0401w3, C0392v c0392v, String str, InterfaceC0185l0 interfaceC0185l0) {
        this.f2200l = c0401w3;
        this.f2197i = c0392v;
        this.f2198j = str;
        this.f2199k = interfaceC0185l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k1;
        byte[] bArrX = null;
        try {
            try {
                C0401w3 c0401w3 = this.f2200l;
                V.f fVar = c0401w3.f2547d;
                if (fVar == null) {
                    c0401w3.f2160a.f().r().a("Discarding data. Failed to send event to service to bundle");
                    k1 = this.f2200l.f2160a;
                } else {
                    bArrX = fVar.x(this.f2197i, this.f2198j);
                    this.f2200l.E();
                    k1 = this.f2200l.f2160a;
                }
            } catch (RemoteException e2) {
                this.f2200l.f2160a.f().r().b("Failed to send event to the service to bundle", e2);
                k1 = this.f2200l.f2160a;
            }
            j4 j4VarN = k1.N();
        } finally {
            this.f2200l.f2160a.N().G(this.f2199k, bArrX);
        }
    }
}
