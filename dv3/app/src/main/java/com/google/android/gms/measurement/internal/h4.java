package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class h4 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ m4 f2225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2226j;

    h4(AppMeasurementDynamiteService appMeasurementDynamiteService, m4 m4Var) {
        this.f2226j = appMeasurementDynamiteService;
        this.f2225i = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2226j.f1661a.I().H(this.f2225i);
    }
}
