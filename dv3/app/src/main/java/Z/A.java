package Z;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class A implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f505b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0088f f506c;

    public A(Executor executor, InterfaceC0088f interfaceC0088f) {
        this.f504a = executor;
        this.f506c = interfaceC0088f;
    }

    @Override // Z.D
    public final void a(AbstractC0091i abstractC0091i) {
        if (abstractC0091i.m()) {
            synchronized (this.f505b) {
                try {
                    if (this.f506c == null) {
                        return;
                    }
                    this.f504a.execute(new z(this, abstractC0091i));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
