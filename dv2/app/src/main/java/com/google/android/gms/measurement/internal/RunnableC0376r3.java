package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0376r3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ ComponentName f2455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0396v3 f2456j;

    RunnableC0376r3(ServiceConnectionC0396v3 serviceConnectionC0396v3, ComponentName componentName) {
        this.f2456j = serviceConnectionC0396v3;
        this.f2455i = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0401w3.M(this.f2456j.f2536c, this.f2455i);
    }
}
