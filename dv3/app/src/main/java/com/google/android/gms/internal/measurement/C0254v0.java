package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0254v0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f1598o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ V0 f1599p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0254v0(V0 v1, Activity activity, String str, String str2) {
        super(v1, true);
        this.f1599p = v1;
        this.f1596m = activity;
        this.f1597n = str;
        this.f1598o = str2;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0164i0) AbstractC0066n.i(this.f1599p.f1317i)).setCurrentScreen(M.b.L(this.f1596m), this.f1597n, this.f1598o, this.f1101i);
    }
}
