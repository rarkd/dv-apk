package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0199n0;

/* JADX INFO: loaded from: classes.dex */
final class n4 implements V.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0199n0 f2348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2349b;

    n4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0199n0 interfaceC0199n0) {
        this.f2349b = appMeasurementDynamiteService;
        this.f2348a = interfaceC0199n0;
    }

    @Override // V.u
    public final void a(String str, String str2, Bundle bundle, long j2) {
        try {
            this.f2348a.j(str, str2, bundle, j2);
        } catch (RemoteException e2) {
            K1 k1 = this.f2349b.f1661a;
            if (k1 != null) {
                k1.f().w().b("Event listener threw exception", e2);
            }
        }
    }
}
