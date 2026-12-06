package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class N1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0303d f1848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1849j;

    N1(BinderC0301c2 binderC0301c2, C0303d c0303d) {
        this.f1849j = binderC0301c2;
        this.f1848i = c0303d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1849j.f2136a.b();
        if (this.f1848i.f2144k.d() == null) {
            this.f1849j.f2136a.s(this.f1848i);
        } else {
            this.f1849j.f2136a.y(this.f1848i);
        }
    }
}
