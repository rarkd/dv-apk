package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0353n implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0316f2 f2306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AbstractC0358o f2307j;

    RunnableC0353n(AbstractC0358o abstractC0358o, InterfaceC0316f2 interfaceC0316f2) {
        this.f2307j = abstractC0358o;
        this.f2306i = interfaceC0316f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2306i.e();
        if (C0298c.a()) {
            this.f2306i.c().z(this);
            return;
        }
        boolean zE = this.f2307j.e();
        this.f2307j.f2353c = 0L;
        if (zE) {
            this.f2307j.c();
        }
    }
}
