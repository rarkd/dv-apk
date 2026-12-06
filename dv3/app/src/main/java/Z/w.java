package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class w implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f545b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0086d f546c;

    public w(Executor executor, InterfaceC0086d interfaceC0086d) {
        this.f544a = executor;
        this.f546c = interfaceC0086d;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        synchronized (this.f545b) {
            try {
                if (this.f546c == null) {
                    return;
                }
                this.f544a.execute(new v(this, abstractC0091i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
