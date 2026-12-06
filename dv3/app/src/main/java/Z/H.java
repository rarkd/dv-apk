package Z;

import F.AbstractC0066n;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class H extends AbstractC0091i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f516a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f517b = new E();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f521f;

    H() {
    }

    private final void u() {
        AbstractC0066n.m(this.f518c, "Task is not yet complete");
    }

    private final void v() {
        if (this.f519d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void w() {
        if (this.f518c) {
            throw C0084b.a(this);
        }
    }

    private final void x() {
        synchronized (this.f516a) {
            try {
                if (this.f518c) {
                    this.f517b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i a(Executor executor, InterfaceC0085c interfaceC0085c) {
        this.f517b.a(new u(executor, interfaceC0085c));
        x();
        return this;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i b(InterfaceC0086d interfaceC0086d) {
        this.f517b.a(new w(k.f525a, interfaceC0086d));
        x();
        return this;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i c(Executor executor, InterfaceC0086d interfaceC0086d) {
        this.f517b.a(new w(executor, interfaceC0086d));
        x();
        return this;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i d(Executor executor, InterfaceC0087e interfaceC0087e) {
        this.f517b.a(new y(executor, interfaceC0087e));
        x();
        return this;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i e(Executor executor, InterfaceC0088f interfaceC0088f) {
        this.f517b.a(new A(executor, interfaceC0088f));
        x();
        return this;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i f(Executor executor, InterfaceC0083a interfaceC0083a) {
        H h2 = new H();
        this.f517b.a(new q(executor, interfaceC0083a, h2));
        x();
        return h2;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i g(Executor executor, InterfaceC0083a interfaceC0083a) {
        H h2 = new H();
        this.f517b.a(new s(executor, interfaceC0083a, h2));
        x();
        return h2;
    }

    @Override // Z.AbstractC0091i
    public final Exception h() {
        Exception exc;
        synchronized (this.f516a) {
            exc = this.f521f;
        }
        return exc;
    }

    @Override // Z.AbstractC0091i
    public final Object i() {
        Object obj;
        synchronized (this.f516a) {
            try {
                u();
                v();
                Exception exc = this.f521f;
                if (exc != null) {
                    throw new C0089g(exc);
                }
                obj = this.f520e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // Z.AbstractC0091i
    public final Object j(Class cls) {
        Object obj;
        synchronized (this.f516a) {
            try {
                u();
                v();
                if (cls.isInstance(this.f521f)) {
                    throw ((Throwable) cls.cast(this.f521f));
                }
                Exception exc = this.f521f;
                if (exc != null) {
                    throw new C0089g(exc);
                }
                obj = this.f520e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // Z.AbstractC0091i
    public final boolean k() {
        return this.f519d;
    }

    @Override // Z.AbstractC0091i
    public final boolean l() {
        boolean z2;
        synchronized (this.f516a) {
            z2 = this.f518c;
        }
        return z2;
    }

    @Override // Z.AbstractC0091i
    public final boolean m() {
        boolean z2;
        synchronized (this.f516a) {
            try {
                z2 = false;
                if (this.f518c && !this.f519d && this.f521f == null) {
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i n(InterfaceC0090h interfaceC0090h) {
        Executor executor = k.f525a;
        H h2 = new H();
        this.f517b.a(new C(executor, interfaceC0090h, h2));
        x();
        return h2;
    }

    @Override // Z.AbstractC0091i
    public final AbstractC0091i o(Executor executor, InterfaceC0090h interfaceC0090h) {
        H h2 = new H();
        this.f517b.a(new C(executor, interfaceC0090h, h2));
        x();
        return h2;
    }

    public final void p(Exception exc) {
        AbstractC0066n.j(exc, "Exception must not be null");
        synchronized (this.f516a) {
            w();
            this.f518c = true;
            this.f521f = exc;
        }
        this.f517b.b(this);
    }

    public final void q(Object obj) {
        synchronized (this.f516a) {
            w();
            this.f518c = true;
            this.f520e = obj;
        }
        this.f517b.b(this);
    }

    public final boolean r() {
        synchronized (this.f516a) {
            try {
                if (this.f518c) {
                    return false;
                }
                this.f518c = true;
                this.f519d = true;
                this.f517b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean s(Exception exc) {
        AbstractC0066n.j(exc, "Exception must not be null");
        synchronized (this.f516a) {
            try {
                if (this.f518c) {
                    return false;
                }
                this.f518c = true;
                this.f521f = exc;
                this.f517b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean t(Object obj) {
        synchronized (this.f516a) {
            try {
                if (this.f518c) {
                    return false;
                }
                this.f518c = true;
                this.f520e = obj;
                this.f517b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
