package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.EnumC0078a;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0297b3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2102k;

    RunnableC0297b3(C0401w3 c0401w3, o4 o4Var, InterfaceC0185l0 interfaceC0185l0) {
        this.f2102k = c0401w3;
        this.f2100i = o4Var;
        this.f2101j = interfaceC0185l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k1;
        String strB = null;
        try {
            if (this.f2102k.f2160a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                C0401w3 c0401w3 = this.f2102k;
                V.f fVar = c0401w3.f2547d;
                if (fVar == null) {
                    c0401w3.f2160a.f().r().a("Failed to get app instance id");
                    k1 = this.f2102k.f2160a;
                } else {
                    AbstractC0066n.i(this.f2100i);
                    strB = fVar.B(this.f2100i);
                    if (strB != null) {
                        this.f2102k.f2160a.I().C(strB);
                        this.f2102k.f2160a.F().f2487g.b(strB);
                    }
                    this.f2102k.E();
                    k1 = this.f2102k.f2160a;
                }
            } else {
                this.f2102k.f2160a.f().x().a("Analytics storage consent denied; will not get app instance id");
                this.f2102k.f2160a.I().C(null);
                this.f2102k.f2160a.F().f2487g.b(null);
                k1 = this.f2102k.f2160a;
            }
        } catch (RemoteException e2) {
            this.f2102k.f2160a.f().r().b("Failed to get app instance id", e2);
            k1 = this.f2102k.f2160a;
        } finally {
            this.f2102k.f2160a.N().J(this.f2101j, null);
        }
        j4 j4VarN = k1.N();
    }
}
