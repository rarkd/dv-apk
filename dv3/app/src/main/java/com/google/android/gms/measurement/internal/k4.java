package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: loaded from: classes.dex */
final class k4 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2275l;

    k4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0185l0 interfaceC0185l0, String str, String str2) {
        this.f2275l = appMeasurementDynamiteService;
        this.f2272i = interfaceC0185l0;
        this.f2273j = str;
        this.f2274k = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2275l.f1661a.L().T(this.f2272i, this.f2273j, this.f2274k);
    }
}
