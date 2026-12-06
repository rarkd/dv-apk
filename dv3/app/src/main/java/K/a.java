package K;

import F.AbstractC0066n;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f395b = Executors.defaultThreadFactory();

    public a(String str) {
        AbstractC0066n.j(str, "Name must not be null");
        this.f394a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f395b.newThread(new b(runnable, 0));
        threadNewThread.setName(this.f394a);
        return threadNewThread;
    }
}
