package p010k;

/* JADX INFO: loaded from: classes.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f2921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f2922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f2923c;

    a(Integer num, Object obj, d dVar) {
        this.f2921a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f2922b = obj;
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f2923c = dVar;
    }

    @Override // p010k.c
    public Integer a() {
        return this.f2921a;
    }

    @Override // p010k.c
    public Object b() {
        return this.f2922b;
    }

    @Override // p010k.c
    public d c() {
        return this.f2923c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f2921a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f2922b.equals(cVar.b()) && this.f2923c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f2921a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f2922b.hashCode()) * 1000003) ^ this.f2923c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f2921a + ", payload=" + this.f2922b + ", priority=" + this.f2923c + "}";
    }
}
