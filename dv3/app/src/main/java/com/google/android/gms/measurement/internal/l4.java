package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: loaded from: classes.dex */
final class l4 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2294j;

    l4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0185l0 interfaceC0185l0) {
        this.f2294j = appMeasurementDynamiteService;
        this.f2293i = interfaceC0185l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2294j.f1661a.N().D(this.f2293i, this.f2294j.f1661a.n());
    }
}
