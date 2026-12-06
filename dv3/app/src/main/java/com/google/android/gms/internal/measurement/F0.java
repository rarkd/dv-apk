package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class F0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1034m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1035n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ boolean f1036o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ BinderC0135e0 f1037p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V0 f1038q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    F0(V0 v1, String str, String str2, boolean z2, BinderC0135e0 binderC0135e0) {
        super(v1, true);
        this.f1038q = v1;
        this.f1034m = str;
        this.f1035n = str2;
        this.f1036o = z2;
        this.f1037p = binderC0135e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1038q.f1317i)).getUserProperties(this.f1034m, this.f1035n, this.f1036o, this.f1037p);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f1037p.o(null);
    }
}
