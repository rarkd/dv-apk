package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ l f904j;

    i(l lVar, int i2) {
        this.f904j = lVar;
        this.f903i = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f904j.k(this.f903i);
    }
}
