package p0;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f3822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f3823e;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f3827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f3828e;

        b() {
        }

        @Override // p0.d.a
        public d a() {
            return new a(this.f3824a, this.f3825b, this.f3826c, this.f3827d, this.f3828e);
        }

        @Override // p0.d.a
        public d.a b(f fVar) {
            this.f3827d = fVar;
            return this;
        }

        @Override // p0.d.a
        public d.a c(String str) {
            this.f3825b = str;
            return this;
        }

        @Override // p0.d.a
        public d.a d(String str) {
            this.f3826c = str;
            return this;
        }

        @Override // p0.d.a
        public d.a e(d.b bVar) {
            this.f3828e = bVar;
            return this;
        }

        @Override // p0.d.a
        public d.a f(String str) {
            this.f3824a = str;
            return this;
        }
    }

    @Override // p0.d
    public f b() {
        return this.f3822d;
    }

    @Override // p0.d
    public String c() {
        return this.f3820b;
    }

    @Override // p0.d
    public String d() {
        return this.f3821c;
    }

    @Override // p0.d
    public d.b e() {
        return this.f3823e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f3819a;
        if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
            String str2 = this.f3820b;
            if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                String str3 = this.f3821c;
                if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                    f fVar = this.f3822d;
                    if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                        d.b bVar = this.f3823e;
                        if (bVar == null) {
                            if (dVar.e() == null) {
                                return true;
                            }
                        } else if (bVar.equals(dVar.e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p0.d
    public String f() {
        return this.f3819a;
    }

    public int hashCode() {
        String str = this.f3819a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f3820b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f3821c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f3822d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f3823e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f3819a + ", fid=" + this.f3820b + ", refreshToken=" + this.f3821c + ", authToken=" + this.f3822d + ", responseCode=" + this.f3823e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f3819a = str;
        this.f3820b = str2;
        this.f3821c = str3;
        this.f3822d = fVar;
        this.f3823e = bVar;
    }
}
