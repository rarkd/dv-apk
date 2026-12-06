package c0;

/* JADX INFO: loaded from: classes.dex */
class C implements m0.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m0.a f733c = new m0.a() { // from class: c0.A
        @Override // m0.a
        public final void a(m0.b bVar) {
            C.d(bVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m0.b f734d = new m0.b() { // from class: c0.B
        @Override // m0.b
        public final Object get() {
            return C.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m0.a f735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile m0.b f736b;

    private C(m0.a aVar, m0.b bVar) {
        this.f735a = aVar;
        this.f736b = bVar;
    }

    static C c() {
        return new C(f733c, f734d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object e() {
        return null;
    }

    void f(m0.b bVar) {
        m0.a aVar;
        if (this.f736b != f734d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f735a;
            this.f735a = null;
            this.f736b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // m0.b
    public Object get() {
        return this.f736b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(m0.b bVar) {
    }
}
