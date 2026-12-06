package F;

/* JADX INFO: renamed from: F.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0067o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0067o f345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0068p f346c = new C0068p(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0068p f347a;

    private C0067o() {
    }

    public static synchronized C0067o b() {
        try {
            if (f345b == null) {
                f345b = new C0067o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f345b;
    }

    public C0068p a() {
        return this.f347a;
    }

    public final synchronized void c(C0068p c0068p) {
        try {
            if (c0068p == null) {
                this.f347a = f346c;
                return;
            }
            C0068p c0068p2 = this.f347a;
            if (c0068p2 == null || c0068p2.k() < c0068p.k()) {
                this.f347a = c0068p;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
