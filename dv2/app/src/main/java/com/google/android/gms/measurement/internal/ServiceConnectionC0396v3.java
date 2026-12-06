package com.google.android.gms.measurement.internal;

import C.C0038b;
import F.AbstractC0055c;
import F.AbstractC0066n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0396v3 implements ServiceConnection, AbstractC0055c.a, AbstractC0055c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile C0300c1 f2535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2536c;

    protected ServiceConnectionC0396v3(C0401w3 c0401w3) {
        this.f2536c = c0401w3;
    }

    @Override // F.AbstractC0055c.a
    public final void a(int i2) {
        AbstractC0066n.d("MeasurementServiceConnection.onConnectionSuspended");
        this.f2536c.f2160a.f().q().a("Service connection suspended");
        this.f2536c.f2160a.c().z(new RunnableC0386t3(this));
    }

    public final void c(Intent intent) {
        this.f2536c.h();
        Context contextD = this.f2536c.f2160a.d();
        I.b bVarB = I.b.b();
        synchronized (this) {
            try {
                if (this.f2534a) {
                    this.f2536c.f2160a.f().v().a("Connection attempt already in progress");
                    return;
                }
                this.f2536c.f2160a.f().v().a("Using local app measurement service");
                this.f2534a = true;
                bVarB.a(contextD, intent, this.f2536c.f2546c, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.f2536c.h();
        Context contextD = this.f2536c.f2160a.d();
        synchronized (this) {
            try {
                if (this.f2534a) {
                    this.f2536c.f2160a.f().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.f2535b != null && (this.f2535b.a() || this.f2535b.c())) {
                    this.f2536c.f2160a.f().v().a("Already awaiting connection attempt");
                    return;
                }
                this.f2535b = new C0300c1(contextD, Looper.getMainLooper(), this, this);
                this.f2536c.f2160a.f().v().a("Connecting to remote service");
                this.f2534a = true;
                AbstractC0066n.i(this.f2535b);
                this.f2535b.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // F.AbstractC0055c.b
    public final void e(C0038b c0038b) {
        AbstractC0066n.d("MeasurementServiceConnection.onConnectionFailed");
        C0320g1 c0320g1E = this.f2536c.f2160a.E();
        if (c0320g1E != null) {
            c0320g1E.w().b("Service connection failed", c0038b);
        }
        synchronized (this) {
            this.f2534a = false;
            this.f2535b = null;
        }
        this.f2536c.f2160a.c().z(new RunnableC0391u3(this));
    }

    @Override // F.AbstractC0055c.a
    public final void f(Bundle bundle) {
        AbstractC0066n.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                AbstractC0066n.i(this.f2535b);
                this.f2536c.f2160a.c().z(new RunnableC0381s3(this, (V.f) this.f2535b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f2535b = null;
                this.f2534a = false;
            }
        }
    }

    public final void g() {
        if (this.f2535b != null && (this.f2535b.c() || this.f2535b.a())) {
            this.f2535b.j();
        }
        this.f2535b = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0066n.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f2534a = false;
                this.f2536c.f2160a.f().r().a("Service connected with null binder");
                return;
            }
            V.f w1 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    w1 = iInterfaceQueryLocalInterface instanceof V.f ? (V.f) iInterfaceQueryLocalInterface : new W0(iBinder);
                    this.f2536c.f2160a.f().v().a("Bound to IMeasurementService interface");
                } else {
                    this.f2536c.f2160a.f().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f2536c.f2160a.f().r().a("Service connect failed to get IMeasurementService");
            }
            if (w1 == null) {
                this.f2534a = false;
                try {
                    I.b.b().c(this.f2536c.f2160a.d(), this.f2536c.f2546c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f2536c.f2160a.c().z(new RunnableC0372q3(this, w1));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0066n.d("MeasurementServiceConnection.onServiceDisconnected");
        this.f2536c.f2160a.f().q().a("Service disconnected");
        this.f2536c.f2160a.c().z(new RunnableC0376r3(this, componentName));
    }
}
