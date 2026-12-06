package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0233s0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f1552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f1553n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0233s0(V0 v1, Bundle bundle) {
        super(v1, true);
        this.f1553n = v1;
        this.f1552m = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1553n.f1317i)).setConditionalUserProperty(this.f1552m, this.f1101i);
    }
}
