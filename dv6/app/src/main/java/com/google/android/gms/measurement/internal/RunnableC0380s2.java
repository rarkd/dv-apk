package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0380s2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Bundle f2472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2473j;

    RunnableC0380s2(J2 j2, Bundle bundle) {
        this.f2473j = j2;
        this.f2472i = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J2 j2 = this.f2473j;
        Bundle bundle = this.f2472i;
        j2.h();
        j2.i();
        AbstractC0066n.i(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        AbstractC0066n.e(string);
        AbstractC0066n.e(string2);
        AbstractC0066n.i(bundle.get("value"));
        if (!j2.f2160a.o()) {
            j2.f2160a.f().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        e4 e4Var = new e4(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            C0392v c0392vW0 = j2.f2160a.N().w0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            j2.f2160a.L().s(new C0303d(bundle.getString("app_id"), string2, e4Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), j2.f2160a.N().w0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), c0392vW0, bundle.getLong("time_to_live"), j2.f2160a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
