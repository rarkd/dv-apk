package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0367p3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2411j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ o4 f2413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f2414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2415n;

    RunnableC0367p3(C0401w3 c0401w3, AtomicReference atomicReference, String str, String str2, String str3, o4 o4Var, boolean z2) {
        this.f2415n = c0401w3;
        this.f2410i = atomicReference;
        this.f2411j = str2;
        this.f2412k = str3;
        this.f2413l = o4Var;
        this.f2414m = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f2410i) {
            try {
                try {
                    C0401w3 c0401w3 = this.f2415n;
                    V.f fVar = c0401w3.f2547d;
                    if (fVar == null) {
                        c0401w3.f2160a.f().r().d("(legacy) Failed to get user properties; not connected to service", null, this.f2411j, this.f2412k);
                        this.f2410i.set(Collections.emptyList());
                        this.f2410i.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        AbstractC0066n.i(this.f2413l);
                        this.f2410i.set(fVar.A(this.f2411j, this.f2412k, this.f2414m, this.f2413l));
                    } else {
                        this.f2410i.set(fVar.s(null, this.f2411j, this.f2412k, this.f2414m));
                    }
                    this.f2415n.E();
                    atomicReference = this.f2410i;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f2415n.f2160a.f().r().d("(legacy) Failed to get user properties; remote exception", null, this.f2411j, e2);
                    this.f2410i.set(Collections.emptyList());
                    atomicReference = this.f2410i;
                }
            } catch (Throwable th) {
                this.f2410i.notify();
                throw th;
            }
        }
    }
}
