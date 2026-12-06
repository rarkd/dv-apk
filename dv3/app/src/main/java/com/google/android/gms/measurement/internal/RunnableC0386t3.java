package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0386t3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0396v3 f2507i;

    RunnableC0386t3(ServiceConnectionC0396v3 serviceConnectionC0396v3) {
        this.f2507i = serviceConnectionC0396v3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3 c0401w3 = this.f2507i.f2536c;
        Context contextD = c0401w3.f2160a.d();
        this.f2507i.f2536c.f2160a.e();
        C0401w3.M(c0401w3, new ComponentName(contextD, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
