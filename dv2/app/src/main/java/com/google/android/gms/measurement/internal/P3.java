package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes.dex */
public final class P3 extends R3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AlarmManager f1871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC0358o f1872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f1873f;

    protected P3(b4 b4Var) {
        super(b4Var);
        this.f1871d = (AlarmManager) this.f2160a.d().getSystemService("alarm");
    }

    private final int o() {
        if (this.f1873f == null) {
            this.f1873f = Integer.valueOf("measurement".concat(String.valueOf(this.f2160a.d().getPackageName())).hashCode());
        }
        return this.f1873f.intValue();
    }

    private final PendingIntent p() {
        Context contextD = this.f2160a.d();
        return PendingIntent.getBroadcast(contextD, 0, new Intent().setClassName(contextD, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.W.f1336a);
    }

    private final AbstractC0358o q() {
        if (this.f1872e == null) {
            this.f1872e = new O3(this, this.f1885b.c0());
        }
        return this.f1872e;
    }

    private final void r() {
        JobScheduler jobScheduler = (JobScheduler) this.f2160a.d().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(o());
        }
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        AlarmManager alarmManager = this.f1871d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        r();
        return false;
    }

    public final void m() {
        i();
        this.f2160a.f().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.f1871d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        if (Build.VERSION.SDK_INT >= 24) {
            r();
        }
    }

    public final void n(long j2) {
        i();
        this.f2160a.e();
        Context contextD = this.f2160a.d();
        if (!j4.Y(contextD)) {
            this.f2160a.f().q().a("Receiver not registered/enabled");
        }
        if (!j4.Z(contextD, false)) {
            this.f2160a.f().q().a("Service not registered/enabled");
        }
        m();
        this.f2160a.f().v().b("Scheduling upload, millis", Long.valueOf(j2));
        long jB = this.f2160a.a().b() + j2;
        this.f2160a.z();
        if (j2 < Math.max(0L, ((Long) V0.f1999y.a(null)).longValue()) && !q().e()) {
            q().d(j2);
        }
        this.f2160a.e();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.f1871d;
            if (alarmManager != null) {
                this.f2160a.z();
                alarmManager.setInexactRepeating(2, jB, Math.max(((Long) V0.f1990t.a(null)).longValue(), j2), p());
                return;
            }
            return;
        }
        Context contextD2 = this.f2160a.d();
        ComponentName componentName = new ComponentName(contextD2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iO = o();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.Y.a(contextD2, new JobInfo.Builder(iO, componentName).setMinimumLatency(j2).setOverrideDeadline(j2 + j2).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }
}
