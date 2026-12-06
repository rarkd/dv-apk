package p019t;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f3935c;

    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f3938c;

        b() {
        }

        @Override // t.f.b.a
        public f.b a() {
            String str = "";
            if (this.f3936a == null) {
                str = " delta";
            }
            if (this.f3937b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f3938c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f3936a.longValue(), this.f3937b.longValue(), this.f3938c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // t.f.b.a
        public f.b.a b(long j2) {
            this.f3936a = Long.valueOf(j2);
            return this;
        }

        @Override // t.f.b.a
        public f.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f3938c = set;
            return this;
        }

        @Override // t.f.b.a
        public f.b.a d(long j2) {
            this.f3937b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // t.f.b
    long b() {
        return this.f3933a;
    }

    @Override // t.f.b
    Set c() {
        return this.f3935c;
    }

    @Override // t.f.b
    long d() {
        return this.f3934b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.b)) {
            return false;
        }
        f.b bVar = (f.b) obj;
        return this.f3933a == bVar.b() && this.f3934b == bVar.d() && this.f3935c.equals(bVar.c());
    }

    public int hashCode() {
        long j2 = this.f3933a;
        int i2 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        long j3 = this.f3934b;
        return this.f3935c.hashCode() ^ ((i2 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f3933a + ", maxAllowedDelay=" + this.f3934b + ", flags=" + this.f3935c + "}";
    }

    private c(long j2, long j3, Set set) {
        this.f3933a = j2;
        this.f3934b = j3;
        this.f3935c = set;
    }
}
