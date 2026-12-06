package com.google.android.gms.measurement;

import V.j;
import V.k;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends p007h.a implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f1647c;

    @Override // V.j
    public void a(Context context, Intent intent) {
        p007h.a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f1647c == null) {
            this.f1647c = new k(this);
        }
        this.f1647c.a(context, intent);
    }
}
