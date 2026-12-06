package p011l;

/* JADX INFO: loaded from: classes.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f3044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f3045b;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f3046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f3047b;

        b() {
        }

        @Override // l.o.a
        public o a() {
            return new i(this.f3046a, this.f3047b);
        }

        @Override // l.o.a
        public o.a b(o.b bVar) {
            this.f3047b = bVar;
            return this;
        }

        @Override // l.o.a
        public o.a c(o.c cVar) {
            this.f3046a = cVar;
            return this;
        }
    }

    @Override // p011l.o
    public o.b b() {
        return this.f3045b;
    }

    @Override // p011l.o
    public o.c c() {
        return this.f3044a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.c cVar = this.f3044a;
        if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
            o.b bVar = this.f3045b;
            if (bVar == null) {
                if (oVar.b() == null) {
                    return true;
                }
            } else if (bVar.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f3044a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f3045b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f3044a + ", mobileSubtype=" + this.f3045b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f3044a = cVar;
        this.f3045b = bVar;
    }
}
