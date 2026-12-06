package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class F implements Executor {
    F() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
