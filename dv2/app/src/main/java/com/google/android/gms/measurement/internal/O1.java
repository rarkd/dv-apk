package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class O1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1857d;

    O1(BinderC0301c2 binderC0301c2, String str, String str2, String str3) {
        this.f1857d = binderC0301c2;
        this.f1854a = str;
        this.f1855b = str2;
        this.f1856c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1857d.f2136a.b();
        return this.f1857d.f2136a.W().d0(this.f1854a, this.f1855b, this.f1856c);
    }
}
