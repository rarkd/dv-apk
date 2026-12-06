package Z;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class G implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f515a = new T.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f515a.post(runnable);
    }
}
