package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class G0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ Object f1047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ V0 f1048o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    G0(V0 v1, boolean z2, int i2, String str, Object obj, Object obj2, Object obj3) {
        super(v1, false);
        this.f1048o = v1;
        this.f1046m = str;
        this.f1047n = obj;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1048o.f1317i)).logHealthData(5, this.f1046m, M.b.L(this.f1047n), M.b.L(null), M.b.L(null));
    }
}
