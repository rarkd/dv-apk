package c0;

/* JADX INFO: loaded from: classes.dex */
public class x implements m0.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f799c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f800a = f799c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile m0.b f801b;

    public x(m0.b bVar) {
        this.f801b = bVar;
    }

    @Override // m0.b
    public Object get() {
        Object obj = this.f800a;
        Object obj2 = f799c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f800a;
                    if (obj == obj2) {
                        obj = this.f801b.get();
                        this.f800a = obj;
                        this.f801b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
