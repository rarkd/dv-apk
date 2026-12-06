package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class s implements InterfaceC0088f, InterfaceC0087e, InterfaceC0085c, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0083a f536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f537c;

    public s(Executor executor, InterfaceC0083a interfaceC0083a, H h2) {
        this.f535a = executor;
        this.f536b = interfaceC0083a;
        this.f537c = h2;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        this.f535a.execute(new r(this, abstractC0091i));
    }

    @Override // Z.InterfaceC0085c
    public final void b() {
        this.f537c.r();
    }

    @Override // Z.InterfaceC0087e
    public final void c(Exception exc) {
        this.f537c.p(exc);
    }

    @Override // Z.InterfaceC0088f
    public final void d(Object obj) {
        this.f537c.q(obj);
    }
}
