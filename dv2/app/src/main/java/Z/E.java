package Z;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f512a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f514c;

    E() {
    }

    public final void a(D d2) {
        synchronized (this.f512a) {
            try {
                if (this.f513b == null) {
                    this.f513b = new ArrayDeque();
                }
                this.f513b.add(d2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC0091i abstractC0091i) {
        D d2;
        synchronized (this.f512a) {
            if (this.f513b != null && !this.f514c) {
                this.f514c = true;
                while (true) {
                    synchronized (this.f512a) {
                        try {
                            d2 = (D) this.f513b.poll();
                            if (d2 == null) {
                                this.f514c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    d2.a(abstractC0091i);
                }
            }
        }
    }
}
