package o0;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f3237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f3241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f3242h;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f3244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3246d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f3247e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f3248f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3249g;

        @Override // o0.d.a
        public d a() {
            String str = "";
            if (this.f3244b == null) {
                str = " registrationStatus";
            }
            if (this.f3247e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f3248f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f3243a, this.f3244b, this.f3245c, this.f3246d, this.f3247e.longValue(), this.f3248f.longValue(), this.f3249g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o0.d.a
        public d.a b(String str) {
            this.f3245c = str;
            return this;
        }

        @Override // o0.d.a
        public d.a c(long j2) {
            this.f3247e = Long.valueOf(j2);
            return this;
        }

        @Override // o0.d.a
        public d.a d(String str) {
            this.f3243a = str;
            return this;
        }

        @Override // o0.d.a
        public d.a e(String str) {
            this.f3249g = str;
            return this;
        }

        @Override // o0.d.a
        public d.a f(String str) {
            this.f3246d = str;
            return this;
        }

        @Override // o0.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f3244b = aVar;
            return this;
        }

        @Override // o0.d.a
        public d.a h(long j2) {
            this.f3248f = Long.valueOf(j2);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f3243a = dVar.d();
            this.f3244b = dVar.g();
            this.f3245c = dVar.b();
            this.f3246d = dVar.f();
            this.f3247e = Long.valueOf(dVar.c());
            this.f3248f = Long.valueOf(dVar.h());
            this.f3249g = dVar.e();
        }
    }

    @Override // o0.d
    public String b() {
        return this.f3238d;
    }

    @Override // o0.d
    public long c() {
        return this.f3240f;
    }

    @Override // o0.d
    public String d() {
        return this.f3236b;
    }

    @Override // o0.d
    public String e() {
        return this.f3242h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f3236b;
        if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
            if (this.f3237c.equals(dVar.g()) && ((str = this.f3238d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f3239e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f3240f == dVar.c() && this.f3241g == dVar.h()) {
                String str4 = this.f3242h;
                if (str4 == null) {
                    if (dVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // o0.d
    public String f() {
        return this.f3239e;
    }

    @Override // o0.d
    public c.a g() {
        return this.f3237c;
    }

    @Override // o0.d
    public long h() {
        return this.f3241g;
    }

    public int hashCode() {
        String str = this.f3236b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f3237c.hashCode()) * 1000003;
        String str2 = this.f3238d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f3239e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j2 = this.f3240f;
        int i2 = (iHashCode3 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f3241g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str4 = this.f3242h;
        return i3 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // o0.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f3236b + ", registrationStatus=" + this.f3237c + ", authToken=" + this.f3238d + ", refreshToken=" + this.f3239e + ", expiresInSecs=" + this.f3240f + ", tokenCreationEpochInSecs=" + this.f3241g + ", fisError=" + this.f3242h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j2, long j3, String str4) {
        this.f3236b = str;
        this.f3237c = aVar;
        this.f3238d = str2;
        this.f3239e = str3;
        this.f3240f = j2;
        this.f3241g = j3;
        this.f3242h = str4;
    }
}
