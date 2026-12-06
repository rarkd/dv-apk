package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class W1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0392v f2007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2009k;

    W1(BinderC0301c2 binderC0301c2, C0392v c0392v, String str) {
        this.f2009k = binderC0301c2;
        this.f2007i = c0392v;
        this.f2008j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2009k.f2136a.b();
        this.f2009k.f2136a.k(this.f2007i, this.f2008j);
    }
}
