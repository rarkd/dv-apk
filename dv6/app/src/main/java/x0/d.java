package x0;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4109b;

    private d(Object obj, Object obj2) {
        this.f4108a = obj;
        this.f4109b = obj2;
    }

    public static d b(Object obj, Object obj2) {
        return new d(obj, obj2);
    }

    public Object a() {
        return this.f4108a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Object obj2 = this.f4108a;
        if (obj2 == null) {
            if (dVar.f4108a != null) {
                return false;
            }
        } else if (!obj2.equals(dVar.f4108a)) {
            return false;
        }
        Object obj3 = this.f4109b;
        if (obj3 == null) {
            if (dVar.f4109b != null) {
                return false;
            }
        } else if (!obj3.equals(dVar.f4109b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.f4108a;
        int iHashCode = ((obj == null ? 0 : obj.hashCode()) + 31) * 31;
        Object obj2 = this.f4109b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
