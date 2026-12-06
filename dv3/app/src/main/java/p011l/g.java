package p011l;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f3031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f3032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f3034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f3035g;

    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f3038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f3039d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3040e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f3041f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f3042g;

        b() {
        }

        @Override // l.m.a
        public m a() {
            String str = "";
            if (this.f3036a == null) {
                str = " requestTimeMs";
            }
            if (this.f3037b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f3036a.longValue(), this.f3037b.longValue(), this.f3038c, this.f3039d, this.f3040e, this.f3041f, this.f3042g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // l.m.a
        public m.a b(k kVar) {
            this.f3038c = kVar;
            return this;
        }

        @Override // l.m.a
        public m.a c(List list) {
            this.f3041f = list;
            return this;
        }

        @Override // l.m.a
        m.a d(Integer num) {
            this.f3039d = num;
            return this;
        }

        @Override // l.m.a
        m.a e(String str) {
            this.f3040e = str;
            return this;
        }

        @Override // l.m.a
        public m.a f(p pVar) {
            this.f3042g = pVar;
            return this;
        }

        @Override // l.m.a
        public m.a g(long j2) {
            this.f3036a = Long.valueOf(j2);
            return this;
        }

        @Override // l.m.a
        public m.a h(long j2) {
            this.f3037b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p011l.m
    public k b() {
        return this.f3031c;
    }

    @Override // p011l.m
    public List c() {
        return this.f3034f;
    }

    @Override // p011l.m
    public Integer d() {
        return this.f3032d;
    }

    @Override // p011l.m
    public String e() {
        return this.f3033e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f3029a == mVar.g() && this.f3030b == mVar.h() && ((kVar = this.f3031c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f3032d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f3033e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f3034f) != null ? list.equals(mVar.c()) : mVar.c() == null)) {
            p pVar = this.f3035g;
            if (pVar == null) {
                if (mVar.f() == null) {
                    return true;
                }
            } else if (pVar.equals(mVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p011l.m
    public p f() {
        return this.f3035g;
    }

    @Override // p011l.m
    public long g() {
        return this.f3029a;
    }

    @Override // p011l.m
    public long h() {
        return this.f3030b;
    }

    public int hashCode() {
        long j2 = this.f3029a;
        long j3 = this.f3030b;
        int i2 = (((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        k kVar = this.f3031c;
        int iHashCode = (i2 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f3032d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3033e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f3034f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f3035g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f3029a + ", requestUptimeMs=" + this.f3030b + ", clientInfo=" + this.f3031c + ", logSource=" + this.f3032d + ", logSourceName=" + this.f3033e + ", logEvents=" + this.f3034f + ", qosTier=" + this.f3035g + "}";
    }

    private g(long j2, long j3, k kVar, Integer num, String str, List list, p pVar) {
        this.f3029a = j2;
        this.f3030b = j3;
        this.f3031c = kVar;
        this.f3032d = num;
        this.f3033e = str;
        this.f3034f = list;
        this.f3035g = pVar;
    }
}
