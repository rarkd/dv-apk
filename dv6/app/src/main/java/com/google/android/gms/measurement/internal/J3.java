package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0185l0;

/* JADX INFO: loaded from: classes.dex */
final class J3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f1775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f1776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f1777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f1778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f1779m;

    J3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0185l0 interfaceC0185l0, String str, String str2, boolean z2) {
        this.f1779m = appMeasurementDynamiteService;
        this.f1775i = interfaceC0185l0;
        this.f1776j = str;
        this.f1777k = str2;
        this.f1778l = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1779m.f1661a.L().V(this.f1775i, this.f1776j, this.f1777k, this.f1778l);
    }
}
