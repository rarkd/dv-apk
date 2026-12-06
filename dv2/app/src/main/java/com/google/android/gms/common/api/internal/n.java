package com.google.android.gms.common.api.internal;

import C.C0038b;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0038b f922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o f923j;

    n(o oVar, C0038b c0038b) {
        this.f923j = oVar;
        this.f922i = c0038b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f923j;
        l lVar = (l) oVar.f929f.f882l.get(oVar.f925b);
        if (lVar == null) {
            return;
        }
        if (!this.f922i.k()) {
            lVar.G(this.f922i, null);
            return;
        }
        this.f923j.f928e = true;
        if (this.f923j.f924a.m()) {
            this.f923j.h();
            return;
        }
        try {
            o oVar2 = this.f923j;
            oVar2.f924a.l(null, oVar2.f924a.i());
        } catch (SecurityException e2) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
            this.f923j.f924a.k("Failed to get service from broker.");
            lVar.G(new C0038b(10), null);
        }
    }
}
