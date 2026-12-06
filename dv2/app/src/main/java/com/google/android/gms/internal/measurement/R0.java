package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class R0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ U0 f1267n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    R0(U0 u1, Activity activity) {
        super(u1.f1305a, true);
        this.f1267n = u1;
        this.f1266m = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1267n.f1305a.f1317i)).onActivityStopped(M.b.L(this.f1266m), this.f1102j);
    }
}
