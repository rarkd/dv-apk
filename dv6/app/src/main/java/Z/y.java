package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class y implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f550b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0087e f551c;

    public y(Executor executor, InterfaceC0087e interfaceC0087e) {
        this.f549a = executor;
        this.f551c = interfaceC0087e;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        if (abstractC0091i.m() || abstractC0091i.k()) {
            return;
        }
        synchronized (this.f550b) {
            try {
                if (this.f551c == null) {
                    return;
                }
                this.f549a.execute(new x(this, abstractC0091i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
