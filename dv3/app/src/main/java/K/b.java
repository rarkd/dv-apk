package K;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f396i;

    public b(Runnable runnable, int i2) {
        this.f396i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.f396i.run();
    }
}
