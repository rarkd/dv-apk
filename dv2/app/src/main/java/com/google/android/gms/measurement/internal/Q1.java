package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class Q1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1879d;

    Q1(BinderC0301c2 binderC0301c2, String str, String str2, String str3) {
        this.f1879d = binderC0301c2;
        this.f1876a = str;
        this.f1877b = str2;
        this.f1878c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1879d.f2136a.b();
        return this.f1879d.f2136a.W().a0(this.f1876a, this.f1877b, this.f1878c);
    }
}
