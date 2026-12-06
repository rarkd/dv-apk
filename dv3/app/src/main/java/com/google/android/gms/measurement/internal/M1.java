package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class M1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0303d f1835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f1836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f1837k;

    M1(BinderC0301c2 binderC0301c2, C0303d c0303d, o4 o4Var) {
        this.f1837k = binderC0301c2;
        this.f1835i = c0303d;
        this.f1836j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1837k.f2136a.b();
        if (this.f1835i.f2144k.d() == null) {
            this.f1837k.f2136a.t(this.f1835i, this.f1836j);
        } else {
            this.f1837k.f2136a.z(this.f1835i, this.f1836j);
        }
    }
}
