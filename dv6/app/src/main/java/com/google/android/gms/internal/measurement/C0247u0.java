package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0247u0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1587n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f1588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ V0 f1589p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0247u0(V0 v1, String str, String str2, BinderC0135e0 binderC0135e0) {
        super(v1, true);
        this.f1589p = v1;
        this.f1586m = str;
        this.f1587n = str2;
        this.f1588o = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1589p.f1317i)).getConditionalUserProperties(this.f1586m, this.f1587n, this.f1588o);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f1588o.o(null);
    }
}
