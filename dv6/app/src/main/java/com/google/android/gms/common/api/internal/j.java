package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ k f905i;

    j(k kVar) {
        this.f905i = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f905i.f906a;
        lVar.f908b.k(lVar.f908b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
