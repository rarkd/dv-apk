package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0391u3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0396v3 f2518i;

    RunnableC0391u3(ServiceConnectionC0396v3 serviceConnectionC0396v3) {
        this.f2518i = serviceConnectionC0396v3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2518i.f2536c.f2547d = null;
        this.f2518i.f2536c.D();
    }
}
