package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class R1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1890d;

    R1(BinderC0301c2 binderC0301c2, String str, String str2, String str3) {
        this.f1890d = binderC0301c2;
        this.f1887a = str;
        this.f1888b = str2;
        this.f1889c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1890d.f2136a.b();
        return this.f1890d.f2136a.W().a0(this.f1887a, this.f1888b, this.f1889c);
    }
}
