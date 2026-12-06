package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0291a2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2079j;

    RunnableC0291a2(BinderC0301c2 binderC0301c2, o4 o4Var) {
        this.f2079j = binderC0301c2;
        this.f2078i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2079j.f2136a.b();
        this.f2079j.f2136a.q(this.f2078i);
    }
}
