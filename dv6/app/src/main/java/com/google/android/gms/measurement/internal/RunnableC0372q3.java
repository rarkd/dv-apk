package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0372q3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ V.f f2433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0396v3 f2434j;

    RunnableC0372q3(ServiceConnectionC0396v3 serviceConnectionC0396v3, V.f fVar) {
        this.f2434j = serviceConnectionC0396v3;
        this.f2433i = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2434j) {
            try {
                this.f2434j.f2534a = false;
                if (!this.f2434j.f2536c.z()) {
                    this.f2434j.f2536c.f2160a.f().v().a("Connected to service");
                    this.f2434j.f2536c.x(this.f2433i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
