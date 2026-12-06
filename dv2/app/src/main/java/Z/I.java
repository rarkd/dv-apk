package Z;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class I implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ H f522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Callable f523j;

    I(H h2, Callable callable) {
        this.f522i = h2;
        this.f523j = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f522i.q(this.f523j.call());
        } catch (Exception e2) {
            this.f522i.p(e2);
        } catch (Throwable th) {
            this.f522i.p(new RuntimeException(th));
        }
    }
}
