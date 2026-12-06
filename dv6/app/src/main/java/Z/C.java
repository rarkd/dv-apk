package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class C implements InterfaceC0088f, InterfaceC0087e, InterfaceC0085c, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0090h f510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f511c;

    public C(Executor executor, InterfaceC0090h interfaceC0090h, H h2) {
        this.f509a = executor;
        this.f510b = interfaceC0090h;
        this.f511c = h2;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        this.f509a.execute(new B(this, abstractC0091i));
    }

    @Override // Z.InterfaceC0085c
    public final void b() {
        this.f511c.r();
    }

    @Override // Z.InterfaceC0087e
    public final void c(Exception exc) {
        this.f511c.p(exc);
    }

    @Override // Z.InterfaceC0088f
    public final void d(Object obj) {
        this.f511c.q(obj);
    }
}
