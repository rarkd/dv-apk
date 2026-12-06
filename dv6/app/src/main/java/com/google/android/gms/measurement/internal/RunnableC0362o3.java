package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0185l0;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0362o3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ o4 f2364k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2366m;

    RunnableC0362o3(C0401w3 c0401w3, String str, String str2, o4 o4Var, InterfaceC0185l0 interfaceC0185l0) {
        this.f2366m = c0401w3;
        this.f2362i = str;
        this.f2363j = str2;
        this.f2364k = o4Var;
        this.f2365l = interfaceC0185l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k1;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                C0401w3 c0401w3 = this.f2366m;
                V.f fVar = c0401w3.f2547d;
                if (fVar == null) {
                    c0401w3.f2160a.f().r().c("Failed to get conditional properties; not connected to service", this.f2362i, this.f2363j);
                    k1 = this.f2366m.f2160a;
                } else {
                    AbstractC0066n.i(this.f2364k);
                    arrayList = j4.v(fVar.H(this.f2362i, this.f2363j, this.f2364k));
                    this.f2366m.E();
                    k1 = this.f2366m.f2160a;
                }
            } catch (RemoteException e2) {
                this.f2366m.f2160a.f().r().d("Failed to get conditional properties; remote exception", this.f2362i, this.f2363j, e2);
                k1 = this.f2366m.f2160a;
            }
            j4 j4VarN = k1.N();
        } finally {
            this.f2366m.f2160a.N().E(this.f2365l, arrayList);
        }
    }
}
