package p0;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f3831c;

    /* JADX INFO: renamed from: p0.b$b, reason: collision with other inner class name */
    static final class C0028b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f3834c;

        C0028b() {
        }

        @Override // p0.f.a
        public f a() {
            String str = "";
            if (this.f3833b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f3832a, this.f3833b.longValue(), this.f3834c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p0.f.a
        public f.a b(f.b bVar) {
            this.f3834c = bVar;
            return this;
        }

        @Override // p0.f.a
        public f.a c(String str) {
            this.f3832a = str;
            return this;
        }

        @Override // p0.f.a
        public f.a d(long j2) {
            this.f3833b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p0.f
    public f.b b() {
        return this.f3831c;
    }

    @Override // p0.f
    public String c() {
        return this.f3829a;
    }

    @Override // p0.f
    public long d() {
        return this.f3830b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f3829a;
        if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
            if (this.f3830b == fVar.d()) {
                f.b bVar = this.f3831c;
                if (bVar == null) {
                    if (fVar.b() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f3829a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.f3830b;
        int i2 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        f.b bVar = this.f3831c;
        return i2 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f3829a + ", tokenExpirationTimestamp=" + this.f3830b + ", responseCode=" + this.f3831c + "}";
    }

    private b(String str, long j2, f.b bVar) {
        this.f3829a = str;
        this.f3830b = j2;
        this.f3831c = bVar;
    }
}
