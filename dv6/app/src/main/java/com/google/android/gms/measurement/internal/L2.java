package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: loaded from: classes.dex */
final class L2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f1830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f1831j;

    L2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0185l0 interfaceC0185l0) {
        this.f1831j = appMeasurementDynamiteService;
        this.f1830i = interfaceC0185l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1831j.f1661a.L().R(this.f1830i);
    }
}
