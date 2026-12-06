package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class O0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ U0 f1196n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O0(U0 u1, Activity activity) {
        super(u1.f1305a, true);
        this.f1196n = u1;
        this.f1195m = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1196n.f1305a.f1317i)).onActivityResumed(M.b.L(this.f1195m), this.f1102j);
    }
}
