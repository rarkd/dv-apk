package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0268x0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f1615n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0268x0(V0 v1, String str) {
        super(v1, true);
        this.f1615n = v1;
        this.f1614m = str;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1615n.f1317i)).beginAdUnitExposure(this.f1614m, this.f1102j);
    }
}
