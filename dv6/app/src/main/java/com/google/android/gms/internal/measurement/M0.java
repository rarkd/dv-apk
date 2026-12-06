package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class M0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f1106m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ Activity f1107n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ U0 f1108o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    M0(U0 u1, Bundle bundle, Activity activity) {
        super(u1.f1305a, true);
        this.f1108o = u1;
        this.f1106m = bundle;
        this.f1107n = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        Bundle bundle;
        if (this.f1106m != null) {
            bundle = new Bundle();
            if (this.f1106m.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f1106m.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1108o.f1305a.f1317i)).onActivityCreated(M.b.L(this.f1107n), bundle, this.f1102j);
    }
}
