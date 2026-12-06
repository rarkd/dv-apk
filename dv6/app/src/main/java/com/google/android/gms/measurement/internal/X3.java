package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class X3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2048j = "_err";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Bundle f2049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ Y3 f2050l;

    X3(Y3 y3, String str, String str2, Bundle bundle) {
        this.f2050l = y3;
        this.f2047i = str;
        this.f2049k = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2050l.f2060a.k((C0392v) AbstractC0066n.i(this.f2050l.f2060a.h0().w0(this.f2047i, this.f2048j, this.f2049k, "auto", this.f2050l.f2060a.a().a(), false, true)), this.f2047i);
    }
}
