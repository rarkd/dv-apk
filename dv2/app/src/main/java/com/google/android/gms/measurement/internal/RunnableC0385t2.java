package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0385t2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Bundle f2505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2506j;

    RunnableC0385t2(J2 j2, Bundle bundle) {
        this.f2506j = j2;
        this.f2505i = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J2 j2 = this.f2506j;
        Bundle bundle = this.f2505i;
        j2.h();
        j2.i();
        AbstractC0066n.i(bundle);
        String strE = AbstractC0066n.e(bundle.getString("name"));
        if (!j2.f2160a.o()) {
            j2.f2160a.f().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            j2.f2160a.L().s(new C0303d(bundle.getString("app_id"), "", new e4(strE, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), j2.f2160a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
