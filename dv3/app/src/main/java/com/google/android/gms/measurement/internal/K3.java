package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.H5;

/* JADX INFO: loaded from: classes.dex */
final class K3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f1821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f1822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0358o f1823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ M3 f1824d;

    public K3(M3 m3) {
        this.f1824d = m3;
        this.f1823c = new I3(this, m3.f2160a);
        long jB = m3.f2160a.a().b();
        this.f1821a = jB;
        this.f1822b = jB;
    }

    final void a() {
        this.f1823c.b();
        this.f1821a = 0L;
        this.f1822b = 0L;
    }

    final void b(long j2) {
        this.f1823c.b();
    }

    final void c(long j2) {
        this.f1824d.h();
        this.f1823c.b();
        this.f1821a = j2;
        this.f1822b = j2;
    }

    public final boolean d(boolean z2, boolean z3, long j2) {
        this.f1824d.h();
        this.f1824d.i();
        H5.c();
        if (!this.f1824d.f2160a.z().B(null, V0.f1963f0) || this.f1824d.f2160a.o()) {
            this.f1824d.f2160a.F().f2495o.b(this.f1824d.f2160a.a().a());
        }
        long j3 = j2 - this.f1821a;
        if (!z2 && j3 < 1000) {
            this.f1824d.f2160a.f().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j3));
            return false;
        }
        if (!z3) {
            j3 = j2 - this.f1822b;
            this.f1822b = j2;
        }
        this.f1824d.f2160a.f().v().b("Recording user engagement, ms", Long.valueOf(j3));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j3);
        j4.y(this.f1824d.f2160a.K().s(!this.f1824d.f2160a.z().D()), bundle, true);
        if (!z3) {
            this.f1824d.f2160a.I().u("auto", "_e", bundle);
        }
        this.f1821a = j2;
        this.f1823c.b();
        this.f1823c.d(3600000L);
        return true;
    }
}
