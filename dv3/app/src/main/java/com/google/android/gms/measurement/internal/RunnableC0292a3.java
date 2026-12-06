package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.EnumC0078a;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0292a3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f2081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2082k;

    RunnableC0292a3(C0401w3 c0401w3, AtomicReference atomicReference, o4 o4Var) {
        this.f2082k = c0401w3;
        this.f2080i = atomicReference;
        this.f2081j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f2080i) {
            try {
                try {
                    if (!this.f2082k.f2160a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                        this.f2082k.f2160a.f().x().a("Analytics storage consent denied; will not get app instance id");
                        this.f2082k.f2160a.I().C(null);
                        this.f2082k.f2160a.F().f2487g.b(null);
                        this.f2080i.set(null);
                        this.f2080i.notify();
                        return;
                    }
                    C0401w3 c0401w3 = this.f2082k;
                    V.f fVar = c0401w3.f2547d;
                    if (fVar == null) {
                        c0401w3.f2160a.f().r().a("Failed to get app instance id");
                        this.f2080i.notify();
                        return;
                    }
                    AbstractC0066n.i(this.f2081j);
                    this.f2080i.set(fVar.B(this.f2081j));
                    String str = (String) this.f2080i.get();
                    if (str != null) {
                        this.f2082k.f2160a.I().C(str);
                        this.f2082k.f2160a.F().f2487g.b(str);
                    }
                    this.f2082k.E();
                    atomicReference = this.f2080i;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f2082k.f2160a.f().r().b("Failed to get app instance id", e2);
                    atomicReference = this.f2080i;
                }
            } catch (Throwable th) {
                this.f2080i.notify();
                throw th;
            }
        }
    }
}
