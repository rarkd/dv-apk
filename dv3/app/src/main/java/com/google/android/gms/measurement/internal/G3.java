package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class G3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f1727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f1728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ H3 f1729k;

    G3(H3 h3, long j2, long j3) {
        this.f1729k = h3;
        this.f1727i = j2;
        this.f1728j = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1729k.f1742b.f2160a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.F3
            @Override // java.lang.Runnable
            public final void run() {
                G3 g3 = this.f1718i;
                H3 h3 = g3.f1729k;
                long j2 = g3.f1727i;
                long j3 = g3.f1728j;
                h3.f1742b.h();
                h3.f1742b.f2160a.f().q().a("Application going to the background");
                h3.f1742b.f2160a.F().f2498r.a(true);
                Bundle bundle = new Bundle();
                if (!h3.f1742b.f2160a.z().D()) {
                    h3.f1742b.f1844e.b(j3);
                    h3.f1742b.f1844e.d(false, false, j3);
                }
                h3.f1742b.f2160a.I().v("auto", "_ab", j2, bundle);
            }
        });
    }
}
