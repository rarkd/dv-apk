package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0337j3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0392v f2251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2253l;

    RunnableC0337j3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0185l0 interfaceC0185l0, C0392v c0392v, String str) {
        this.f2253l = appMeasurementDynamiteService;
        this.f2250i = interfaceC0185l0;
        this.f2251j = c0392v;
        this.f2252k = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2253l.f1661a.L().p(this.f2250i, this.f2251j, this.f2252k);
    }
}
