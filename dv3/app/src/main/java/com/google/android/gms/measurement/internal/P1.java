package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class P1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1864d;

    P1(BinderC0301c2 binderC0301c2, String str, String str2, String str3) {
        this.f1864d = binderC0301c2;
        this.f1861a = str;
        this.f1862b = str2;
        this.f1863c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1864d.f2136a.b();
        return this.f1864d.f2136a.W().d0(this.f1861a, this.f1862b, this.f1863c);
    }
}
