package Z;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class n implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f527a = new CountDownLatch(1);

    /* synthetic */ n(m mVar) {
    }

    public final void a() throws InterruptedException {
        this.f527a.await();
    }

    @Override // Z.InterfaceC0085c
    public final void b() {
        this.f527a.countDown();
    }

    @Override // Z.InterfaceC0087e
    public final void c(Exception exc) {
        this.f527a.countDown();
    }

    @Override // Z.InterfaceC0088f
    public final void d(Object obj) {
        this.f527a.countDown();
    }

    public final boolean e(long j2, TimeUnit timeUnit) {
        return this.f527a.await(j2, timeUnit);
    }
}
