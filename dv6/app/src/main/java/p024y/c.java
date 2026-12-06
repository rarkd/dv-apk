package p024y;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class c extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f4120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f4121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CountDownLatch f4122k = new CountDownLatch(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f4123l = false;

    public c(a aVar, long j2) {
        this.f4120i = new WeakReference(aVar);
        this.f4121j = j2;
        start();
    }

    private final void a() {
        a aVar = (a) this.f4120i.get();
        if (aVar != null) {
            aVar.c();
            this.f4123l = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f4122k.await(this.f4121j, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
