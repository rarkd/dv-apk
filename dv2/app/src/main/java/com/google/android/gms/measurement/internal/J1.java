package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class J1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0326h2 f1759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ K1 f1760j;

    J1(K1 k1, C0326h2 c0326h2) {
        this.f1760j = k1;
        this.f1759i = c0326h2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1.b(this.f1760j, this.f1759i);
        this.f1760j.m(this.f1759i.f2220g);
    }
}
