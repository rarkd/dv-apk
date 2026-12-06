package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
final class H1 extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f1732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final BlockingQueue f1733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1734k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ I1 f1735l;

    public H1(I1 i1, String str, BlockingQueue blockingQueue) {
        this.f1735l = i1;
        AbstractC0066n.i(str);
        AbstractC0066n.i(blockingQueue);
        this.f1732i = new Object();
        this.f1733j = blockingQueue;
        setName(str);
    }

    private final void b() {
        synchronized (this.f1735l.f1752i) {
            try {
                if (!this.f1734k) {
                    this.f1735l.f1753j.release();
                    this.f1735l.f1752i.notifyAll();
                    I1 i1 = this.f1735l;
                    if (this == i1.f1746c) {
                        i1.f1746c = null;
                    } else if (this == i1.f1747d) {
                        i1.f1747d = null;
                    } else {
                        i1.f2160a.f().r().a("Current scheduler thread is neither worker nor network");
                    }
                    this.f1734k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f1735l.f2160a.f().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.f1732i) {
            this.f1732i.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z2 = false;
        while (!z2) {
            try {
                this.f1735l.f1753j.acquire();
                z2 = true;
            } catch (InterruptedException e2) {
                c(e2);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                G1 g1 = (G1) this.f1733j.poll();
                if (g1 != null) {
                    Process.setThreadPriority(true != g1.f1722j ? 10 : threadPriority);
                    g1.run();
                } else {
                    synchronized (this.f1732i) {
                        if (this.f1733j.peek() == null) {
                            I1.B(this.f1735l);
                            try {
                                this.f1732i.wait(30000L);
                            } catch (InterruptedException e3) {
                                c(e3);
                            }
                        }
                    }
                    synchronized (this.f1735l.f1752i) {
                        if (this.f1733j.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
