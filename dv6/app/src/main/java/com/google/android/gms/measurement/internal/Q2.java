package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class Q2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Bundle f1880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ P2 f1881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ P2 f1882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f1883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ W2 f1884m;

    Q2(W2 w2, Bundle bundle, P2 p2, P2 p3, long j2) {
        this.f1884m = w2;
        this.f1880i = bundle;
        this.f1881j = p2;
        this.f1882k = p3;
        this.f1883l = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W2.w(this.f1884m, this.f1880i, this.f1881j, this.f1882k, this.f1883l);
    }
}
