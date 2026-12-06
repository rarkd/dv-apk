package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class D0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f1013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f1014n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D0(V0 v1, BinderC0135e0 binderC0135e0) {
        super(v1, true);
        this.f1014n = v1;
        this.f1013m = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1014n.f1317i)).getCurrentScreenName(this.f1013m);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f1013m.o(null);
    }
}
