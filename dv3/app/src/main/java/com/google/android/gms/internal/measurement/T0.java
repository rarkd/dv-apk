package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class T0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ U0 f1297n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    T0(U0 u1, Activity activity) {
        super(u1.f1305a, true);
        this.f1297n = u1;
        this.f1296m = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1297n.f1305a.f1317i)).onActivityDestroyed(M.b.L(this.f1296m), this.f1102j);
    }
}
