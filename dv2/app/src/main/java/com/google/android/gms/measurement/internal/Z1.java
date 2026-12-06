package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class Z1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2063b;

    Z1(BinderC0301c2 binderC0301c2, String str) {
        this.f2063b = binderC0301c2;
        this.f2062a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f2063b.f2136a.b();
        return this.f2063b.f2136a.W().c0(this.f2062a);
    }
}
