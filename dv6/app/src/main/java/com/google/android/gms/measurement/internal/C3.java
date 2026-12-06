package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1677a;

    public C3(Context context) {
        AbstractC0066n.i(context);
        this.f1677a = context;
    }

    private final C0320g1 k() {
        return K1.H(this.f1677a, null, null).f();
    }

    public final int a(final Intent intent, int i2, final int i3) {
        K1 k1H = K1.H(this.f1677a, null, null);
        final C0320g1 c0320g1F = k1H.f();
        if (intent == null) {
            c0320g1F.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        k1H.e();
        c0320g1F.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i3), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.A3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1657i.c(i3, c0320g1F, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC0301c2(b4.f0(this.f1677a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void c(int i2, C0320g1 c0320g1, Intent intent) {
        if (((V.z) this.f1677a).b(i2)) {
            c0320g1.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i2));
            k().v().a("Completed wakeful intent.");
            ((V.z) this.f1677a).a(intent);
        }
    }

    final /* synthetic */ void d(C0320g1 c0320g1, JobParameters jobParameters) {
        c0320g1.v().a("AppMeasurementJobService processed last upload request.");
        ((V.z) this.f1677a).c(jobParameters, false);
    }

    public final void e() {
        K1 k1H = K1.H(this.f1677a, null, null);
        C0320g1 c0320g1F = k1H.f();
        k1H.e();
        c0320g1F.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        K1 k1H = K1.H(this.f1677a, null, null);
        C0320g1 c0320g1F = k1H.f();
        k1H.e();
        c0320g1F.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        b4 b4VarF0 = b4.f0(this.f1677a);
        b4VarF0.c().z(new B3(this, b4VarF0, runnable));
    }

    public final boolean i(final JobParameters jobParameters) {
        K1 k1H = K1.H(this.f1677a, null, null);
        final C0320g1 c0320g1F = k1H.f();
        String string = jobParameters.getExtras().getString("action");
        k1H.e();
        c0320g1F.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.z3
            @Override // java.lang.Runnable
            public final void run() {
                this.f2580i.d(c0320g1F, jobParameters);
            }
        });
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
