package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class q implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0083a f531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f532c;

    public q(Executor executor, InterfaceC0083a interfaceC0083a, H h2) {
        this.f530a = executor;
        this.f531b = interfaceC0083a;
        this.f532c = h2;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        this.f530a.execute(new p(this, abstractC0091i));
    }
}
