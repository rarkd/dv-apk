package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0240t0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ Bundle f1562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ V0 f1563p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0240t0(V0 v1, String str, String str2, Bundle bundle) {
        super(v1, true);
        this.f1563p = v1;
        this.f1560m = str;
        this.f1561n = str2;
        this.f1562o = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1563p.f1317i)).clearConditionalUserProperty(this.f1560m, this.f1561n, this.f1562o);
    }
}
