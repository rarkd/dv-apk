package com.google.android.gms.measurement;

import V.z;
import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C3;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3 f1646a;

    private final C3 d() {
        if (this.f1646a == null) {
            this.f1646a = new C3(this);
        }
        return this.f1646a;
    }

    @Override // V.z
    public final void a(Intent intent) {
    }

    @Override // V.z
    public final boolean b(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // V.z
    public final void c(JobParameters jobParameters, boolean z2) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d().e();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d().f();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        d().g(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d().i(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d().j(intent);
        return true;
    }
}
