package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class B0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f985n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    B0(V0 v1, BinderC0135e0 binderC0135e0) {
        super(v1, true);
        this.f985n = v1;
        this.f984m = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f985n.f1317i)).getCachedAppInstanceId(this.f984m);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f984m.o(null);
    }
}
