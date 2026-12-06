package com.google.android.gms.measurement;

import V.z;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.C3;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3 f1648a;

    private final C3 d() {
        if (this.f1648a == null) {
            this.f1648a = new C3(this);
        }
        return this.f1648a;
    }

    @Override // V.z
    public final void a(Intent intent) {
        p007h.a.b(intent);
    }

    @Override // V.z
    public final boolean b(int i2) {
        return stopSelfResult(i2);
    }

    @Override // V.z
    public final void c(JobParameters jobParameters, boolean z2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return d().b(intent);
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

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        d().a(intent, i2, i3);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d().j(intent);
        return true;
    }
}
