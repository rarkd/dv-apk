package p011l;

/* JADX INFO: loaded from: classes.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f3011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p011l.a f3012b;

    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f3013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p011l.a f3014b;

        b() {
        }

        @Override // l.k.a
        public k a() {
            return new e(this.f3013a, this.f3014b);
        }

        @Override // l.k.a
        public k.a b(p011l.a aVar) {
            this.f3014b = aVar;
            return this;
        }

        @Override // l.k.a
        public k.a c(k.b bVar) {
            this.f3013a = bVar;
            return this;
        }
    }

    @Override // p011l.k
    public p011l.a b() {
        return this.f3012b;
    }

    @Override // p011l.k
    public k.b c() {
        return this.f3011a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        k.b bVar = this.f3011a;
        if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
            p011l.a aVar = this.f3012b;
            if (aVar == null) {
                if (kVar.b() == null) {
                    return true;
                }
            } else if (aVar.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f3011a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        p011l.a aVar = this.f3012b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f3011a + ", androidClientInfo=" + this.f3012b + "}";
    }

    private e(k.b bVar, p011l.a aVar) {
        this.f3011a = bVar;
        this.f3012b = aVar;
    }
}
