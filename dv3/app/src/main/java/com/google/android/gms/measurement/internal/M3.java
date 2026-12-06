package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC0127d0;

/* JADX INFO: loaded from: classes.dex */
public final class M3 extends AbstractC0404x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f1842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final L3 f1843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final K3 f1844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final H3 f1845f;

    M3(K1 k1) {
        super(k1);
        this.f1843d = new L3(this);
        this.f1844e = new K3(this);
        this.f1845f = new H3(this);
    }

    static /* bridge */ /* synthetic */ void q(M3 m3, long j2) {
        m3.h();
        m3.s();
        m3.f2160a.f().v().b("Activity paused, time", Long.valueOf(j2));
        m3.f1845f.a(j2);
        if (m3.f2160a.z().D()) {
            m3.f1844e.b(j2);
        }
    }

    static /* bridge */ /* synthetic */ void r(M3 m3, long j2) {
        m3.h();
        m3.s();
        m3.f2160a.f().v().b("Activity resumed, time", Long.valueOf(j2));
        if (m3.f2160a.z().D() || m3.f2160a.F().f2498r.b()) {
            m3.f1844e.c(j2);
        }
        m3.f1845f.b();
        L3 l3 = m3.f1843d;
        l3.f1832a.h();
        if (l3.f1832a.f2160a.o()) {
            l3.b(l3.f1832a.f2160a.a().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.f1842c == null) {
            this.f1842c = new HandlerC0127d0(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0404x1
    protected final boolean n() {
        return false;
    }
}
