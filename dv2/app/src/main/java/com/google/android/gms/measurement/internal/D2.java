package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class D2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Boolean f1682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1683j;

    D2(J2 j2, Boolean bool) {
        this.f1683j = j2;
        this.f1682i = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1683j.O(this.f1682i, true);
    }
}
