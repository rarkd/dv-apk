package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class I0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f1064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ V0 f1065o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    I0(V0 v1, String str, BinderC0135e0 binderC0135e0) {
        super(v1, true);
        this.f1065o = v1;
        this.f1063m = str;
        this.f1064n = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1065o.f1317i)).getMaxUserProperties(this.f1063m, this.f1064n);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f1064n.o(null);
    }
}
