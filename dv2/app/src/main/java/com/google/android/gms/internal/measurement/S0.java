package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class S0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1288m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f1289n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ U0 f1290o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S0(U0 u1, Activity activity, BinderC0135e0 binderC0135e0) {
        super(u1.f1305a, true);
        this.f1290o = u1;
        this.f1288m = activity;
        this.f1289n = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1290o.f1305a.f1317i)).onActivitySaveInstanceState(M.b.L(this.f1288m), this.f1289n, this.f1102j);
    }
}
