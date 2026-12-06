package p012m;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f3130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f3131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f3134f;

    static final class b extends j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i f3137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f3138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f3139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f3140f;

        b() {
        }

        @Override // m.j.a
        public j d() {
            String str = "";
            if (this.f3135a == null) {
                str = " transportName";
            }
            if (this.f3137c == null) {
                str = str + " encodedPayload";
            }
            if (this.f3138d == null) {
                str = str + " eventMillis";
            }
            if (this.f3139e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f3140f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new c(this.f3135a, this.f3136b, this.f3137c, this.f3138d.longValue(), this.f3139e.longValue(), this.f3140f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // m.j.a
        protected Map e() {
            Map map = this.f3140f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // m.j.a
        protected j.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f3140f = map;
            return this;
        }

        @Override // m.j.a
        public j.a g(Integer num) {
            this.f3136b = num;
            return this;
        }

        @Override // m.j.a
        public j.a h(i iVar) {
            if (iVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f3137c = iVar;
            return this;
        }

        @Override // m.j.a
        public j.a i(long j2) {
            this.f3138d = Long.valueOf(j2);
            return this;
        }

        @Override // m.j.a
        public j.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f3135a = str;
            return this;
        }

        @Override // m.j.a
        public j.a k(long j2) {
            this.f3139e = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p012m.j
    protected Map c() {
        return this.f3134f;
    }

    @Override // p012m.j
    public Integer d() {
        return this.f3130b;
    }

    @Override // p012m.j
    public i e() {
        return this.f3131c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f3129a.equals(jVar.j()) && ((num = this.f3130b) != null ? num.equals(jVar.d()) : jVar.d() == null) && this.f3131c.equals(jVar.e()) && this.f3132d == jVar.f() && this.f3133e == jVar.k() && this.f3134f.equals(jVar.c());
    }

    @Override // p012m.j
    public long f() {
        return this.f3132d;
    }

    public int hashCode() {
        int iHashCode = (this.f3129a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f3130b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f3131c.hashCode()) * 1000003;
        long j2 = this.f3132d;
        int i2 = (iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f3133e;
        return ((i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ this.f3134f.hashCode();
    }

    @Override // p012m.j
    public String j() {
        return this.f3129a;
    }

    @Override // p012m.j
    public long k() {
        return this.f3133e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f3129a + ", code=" + this.f3130b + ", encodedPayload=" + this.f3131c + ", eventMillis=" + this.f3132d + ", uptimeMillis=" + this.f3133e + ", autoMetadata=" + this.f3134f + "}";
    }

    private c(String str, Integer num, i iVar, long j2, long j3, Map map) {
        this.f3129a = str;
        this.f3130b = num;
        this.f3131c = iVar;
        this.f3132d = j2;
        this.f3133e = j3;
        this.f3134f = map;
    }
}
