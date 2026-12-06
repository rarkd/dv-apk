package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class I1 extends AbstractC0311e2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicLong f1745l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private H1 f1746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private H1 f1747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f1748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue f1749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f1750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f1751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f1752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Semaphore f1753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f1754k;

    I1(K1 k1) {
        super(k1);
        this.f1752i = new Object();
        this.f1753j = new Semaphore(2);
        this.f1748e = new PriorityBlockingQueue();
        this.f1749f = new LinkedBlockingQueue();
        this.f1750g = new F1(this, "Thread death: Uncaught exception on worker thread");
        this.f1751h = new F1(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean B(I1 i1) {
        boolean z2 = i1.f1754k;
        return false;
    }

    private final void D(G1 g1) {
        synchronized (this.f1752i) {
            try {
                this.f1748e.add(g1);
                H1 h1 = this.f1746c;
                if (h1 == null) {
                    H1 h2 = new H1(this, "Measurement Worker", this.f1748e);
                    this.f1746c = h2;
                    h2.setUncaughtExceptionHandler(this.f1750g);
                    this.f1746c.start();
                } else {
                    h1.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) {
        k();
        AbstractC0066n.i(runnable);
        D(new G1(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.f1746c;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306d2
    public final void g() {
        if (Thread.currentThread() != this.f1747d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306d2
    public final void h() {
        if (Thread.currentThread() != this.f1746c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0311e2
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j2, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f2160a.c().z(runnable);
            try {
                atomicReference.wait(j2);
            } catch (InterruptedException unused) {
                this.f2160a.f().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f2160a.f().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) {
        k();
        AbstractC0066n.i(callable);
        G1 g1 = new G1(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f1746c) {
            if (!this.f1748e.isEmpty()) {
                this.f2160a.f().w().a("Callable skipped the worker queue.");
            }
            g1.run();
        } else {
            D(g1);
        }
        return g1;
    }

    public final Future t(Callable callable) {
        k();
        AbstractC0066n.i(callable);
        G1 g1 = new G1(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f1746c) {
            g1.run();
        } else {
            D(g1);
        }
        return g1;
    }

    public final void y(Runnable runnable) {
        k();
        AbstractC0066n.i(runnable);
        G1 g1 = new G1(this, runnable, false, "Task exception on network thread");
        synchronized (this.f1752i) {
            try {
                this.f1749f.add(g1);
                H1 h1 = this.f1747d;
                if (h1 == null) {
                    H1 h2 = new H1(this, "Measurement Network", this.f1749f);
                    this.f1747d = h2;
                    h2.setUncaughtExceptionHandler(this.f1751h);
                    this.f1747d.start();
                } else {
                    h1.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) {
        k();
        AbstractC0066n.i(runnable);
        D(new G1(this, runnable, false, "Task exception on worker thread"));
    }
}
