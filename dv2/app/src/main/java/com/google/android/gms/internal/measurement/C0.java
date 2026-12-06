package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class C0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f991n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0(V0 v1, BinderC0135e0 binderC0135e0) {
        super(v1, true);
        this.f991n = v1;
        this.f990m = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f991n.f1317i)).generateEventId(this.f990m);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f990m.o(null);
    }
}
