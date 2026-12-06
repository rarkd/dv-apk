package p014o;

/* JADX INFO: loaded from: classes.dex */
public final class a implements y0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f3231c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile y0.a f3232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f3233b = f3231c;

    private a(y0.a aVar) {
        this.f3232a = aVar;
    }

    public static y0.a a(y0.a aVar) {
        d.b(aVar);
        return aVar instanceof a ? aVar : new a(aVar);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == f3231c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // y0.a
    public Object get() {
        Object obj = this.f3233b;
        Object obj2 = f3231c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f3233b;
                    if (obj == obj2) {
                        obj = this.f3232a.get();
                        this.f3233b = b(this.f3233b, obj);
                        this.f3232a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
