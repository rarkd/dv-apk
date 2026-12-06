package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class K0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1090m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1091n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ Object f1092o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ boolean f1093p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V0 f1094q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    K0(V0 v1, String str, String str2, Object obj, boolean z2) {
        super(v1, true);
        this.f1094q = v1;
        this.f1090m = str;
        this.f1091n = str2;
        this.f1092o = obj;
        this.f1093p = z2;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1094q.f1317i)).setUserProperty(this.f1090m, this.f1091n, M.b.L(this.f1092o), this.f1093p, this.f1101i);
    }
}
