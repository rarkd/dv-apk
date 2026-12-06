package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class H3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G3 f1741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ M3 f1742b;

    H3(M3 m3) {
        this.f1742b = m3;
    }

    final void a(long j2) {
        this.f1741a = new G3(this, this.f1742b.f2160a.a().a(), j2);
        this.f1742b.f1842c.postDelayed(this.f1741a, 2000L);
    }

    final void b() {
        this.f1742b.h();
        G3 g3 = this.f1741a;
        if (g3 != null) {
            this.f1742b.f1842c.removeCallbacks(g3);
        }
        this.f1742b.f2160a.F().f2498r.a(false);
    }
}
