package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0381s3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ V.f f2474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0396v3 f2475j;

    RunnableC0381s3(ServiceConnectionC0396v3 serviceConnectionC0396v3, V.f fVar) {
        this.f2475j = serviceConnectionC0396v3;
        this.f2474i = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2475j) {
            try {
                this.f2475j.f2534a = false;
                if (!this.f2475j.f2536c.z()) {
                    this.f2475j.f2536c.f2160a.f().q().a("Connected to remote service");
                    this.f2475j.f2536c.x(this.f2474i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
