package p012m;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f3175a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Runnable f3176i;

        a(Runnable runnable) {
            this.f3176i = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3176i.run();
            } catch (Exception e2) {
                p016q.a.d("Executor", "Background execution failure.", e2);
            }
        }
    }

    n(Executor executor) {
        this.f3175a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3175a.execute(new a(runnable));
    }
}
