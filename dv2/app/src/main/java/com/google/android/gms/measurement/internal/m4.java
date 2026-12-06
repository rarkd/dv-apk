package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0199n0;

/* JADX INFO: loaded from: classes.dex */
final class m4 implements V.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0199n0 f2304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2305b;

    m4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0199n0 interfaceC0199n0) {
        this.f2305b = appMeasurementDynamiteService;
        this.f2304a = interfaceC0199n0;
    }

    @Override // V.t
    public final void a(String str, String str2, Bundle bundle, long j2) {
        try {
            this.f2304a.j(str, str2, bundle, j2);
        } catch (RemoteException e2) {
            K1 k1 = this.f2305b.f1661a;
            if (k1 != null) {
                k1.f().w().b("Event interceptor threw exception", e2);
            }
        }
    }
}
