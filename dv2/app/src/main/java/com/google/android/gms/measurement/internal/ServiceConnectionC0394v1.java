package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0394v1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0399w1 f2531b;

    ServiceConnectionC0394v1(C0399w1 c0399w1, String str) {
        this.f2531b = c0399w1;
        this.f2530a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f2531b.f2540a.f().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.V vE = com.google.android.gms.internal.measurement.U.e(iBinder);
            if (vE == null) {
                this.f2531b.f2540a.f().w().a("Install Referrer Service implementation was not found");
            } else {
                this.f2531b.f2540a.f().v().a("Install Referrer Service connected");
                this.f2531b.f2540a.c().z(new RunnableC0389u1(this, vE, this));
            }
        } catch (RuntimeException e2) {
            this.f2531b.f2540a.f().w().b("Exception occurred while calling Install Referrer API", e2);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f2531b.f2540a.f().v().a("Install Referrer Service disconnected");
    }
}
