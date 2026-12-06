package com.google.firebase.installations;

/* JADX INFO: loaded from: classes.dex */
final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2595c;

    static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f2597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f2598c;

        b() {
        }

        @Override // com.google.firebase.installations.g.a
        public g a() {
            String str = "";
            if (this.f2596a == null) {
                str = " token";
            }
            if (this.f2597b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f2598c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f2596a, this.f2597b.longValue(), this.f2598c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.g.a
        public g.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f2596a = str;
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a c(long j2) {
            this.f2598c = Long.valueOf(j2);
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a d(long j2) {
            this.f2597b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // com.google.firebase.installations.g
    public String b() {
        return this.f2593a;
    }

    @Override // com.google.firebase.installations.g
    public long c() {
        return this.f2595c;
    }

    @Override // com.google.firebase.installations.g
    public long d() {
        return this.f2594b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f2593a.equals(gVar.b()) && this.f2594b == gVar.d() && this.f2595c == gVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f2593a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.f2594b;
        long j3 = this.f2595c;
        return ((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f2593a + ", tokenExpirationTimestamp=" + this.f2594b + ", tokenCreationTimestamp=" + this.f2595c + "}";
    }

    private a(String str, long j2, long j3) {
        this.f2593a = str;
        this.f2594b = j2;
        this.f2595c = j3;
    }
}
