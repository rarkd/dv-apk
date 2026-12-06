package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class J0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Long f1073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f1075o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ Bundle f1076p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ boolean f1077q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ boolean f1078r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ V0 f1079s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    J0(V0 v1, Long l2, String str, String str2, Bundle bundle, boolean z2, boolean z3) {
        super(v1, true);
        this.f1079s = v1;
        this.f1073m = l2;
        this.f1074n = str;
        this.f1075o = str2;
        this.f1076p = bundle;
        this.f1077q = z2;
        this.f1078r = z3;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        Long l2 = this.f1073m;
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1079s.f1317i)).logEvent(this.f1074n, this.f1075o, this.f1076p, this.f1077q, this.f1078r, l2 == null ? this.f1101i : l2.longValue());
    }
}
