package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC0127d0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0358o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Handler f2350d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0316f2 f2351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f2352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f2353c;

    AbstractC0358o(InterfaceC0316f2 interfaceC0316f2) {
        AbstractC0066n.i(interfaceC0316f2);
        this.f2351a = interfaceC0316f2;
        this.f2352b = new RunnableC0353n(this, interfaceC0316f2);
    }

    private final Handler f() {
        Handler handler;
        if (f2350d != null) {
            return f2350d;
        }
        synchronized (AbstractC0358o.class) {
            try {
                if (f2350d == null) {
                    f2350d = new HandlerC0127d0(this.f2351a.d().getMainLooper());
                }
                handler = f2350d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    final void b() {
        this.f2353c = 0L;
        f().removeCallbacks(this.f2352b);
    }

    public abstract void c();

    public final void d(long j2) {
        b();
        if (j2 >= 0) {
            this.f2353c = this.f2351a.a().a();
            if (f().postDelayed(this.f2352b, j2)) {
                return;
            }
            this.f2351a.f().r().b("Failed to schedule delayed post. time", Long.valueOf(j2));
        }
    }

    public final boolean e() {
        return this.f2353c != 0;
    }
}
