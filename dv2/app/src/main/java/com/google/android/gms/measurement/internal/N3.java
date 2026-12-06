package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class N3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J.d f1850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1851b;

    public N3(J.d dVar) {
        AbstractC0066n.i(dVar);
        this.f1850a = dVar;
    }

    public final void a() {
        this.f1851b = 0L;
    }

    public final void b() {
        this.f1851b = this.f1850a.b();
    }

    public final boolean c(long j2) {
        return this.f1851b == 0 || this.f1850a.b() - this.f1851b >= 3600000;
    }
}
