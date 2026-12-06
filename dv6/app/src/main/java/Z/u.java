package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class u implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f540b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0085c f541c;

    public u(Executor executor, InterfaceC0085c interfaceC0085c) {
        this.f539a = executor;
        this.f541c = interfaceC0085c;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        if (abstractC0091i.k()) {
            synchronized (this.f540b) {
                try {
                    if (this.f541c == null) {
                        return;
                    }
                    this.f539a.execute(new t(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
