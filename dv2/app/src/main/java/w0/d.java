package w0;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4102b;

    private d(Object obj, Object obj2) {
        this.f4101a = obj;
        this.f4102b = obj2;
    }

    public static d b(Object obj, Object obj2) {
        return new d(obj, obj2);
    }

    public Object a() {
        return this.f4101a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Object obj2 = this.f4101a;
        if (obj2 == null) {
            if (dVar.f4101a != null) {
                return false;
            }
        } else if (!obj2.equals(dVar.f4101a)) {
            return false;
        }
        Object obj3 = this.f4102b;
        if (obj3 == null) {
            if (dVar.f4102b != null) {
                return false;
            }
        } else if (!obj3.equals(dVar.f4102b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.f4101a;
        int iHashCode = ((obj == null ? 0 : obj.hashCode()) + 31) * 31;
        Object obj2 = this.f4102b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
