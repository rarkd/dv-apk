package p011l;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f3016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f3018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f3021g;

    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f3024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f3025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3026e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f3027f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f3028g;

        b() {
        }

        @Override // l.l.a
        public l a() {
            String str = "";
            if (this.f3022a == null) {
                str = " eventTimeMs";
            }
            if (this.f3024c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f3027f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f3022a.longValue(), this.f3023b, this.f3024c.longValue(), this.f3025d, this.f3026e, this.f3027f.longValue(), this.f3028g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // l.l.a
        public l.a b(Integer num) {
            this.f3023b = num;
            return this;
        }

        @Override // l.l.a
        public l.a c(long j2) {
            this.f3022a = Long.valueOf(j2);
            return this;
        }

        @Override // l.l.a
        public l.a d(long j2) {
            this.f3024c = Long.valueOf(j2);
            return this;
        }

        @Override // l.l.a
        public l.a e(o oVar) {
            this.f3028g = oVar;
            return this;
        }

        @Override // l.l.a
        l.a f(byte[] bArr) {
            this.f3025d = bArr;
            return this;
        }

        @Override // l.l.a
        l.a g(String str) {
            this.f3026e = str;
            return this;
        }

        @Override // l.l.a
        public l.a h(long j2) {
            this.f3027f = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p011l.l
    public Integer b() {
        return this.f3016b;
    }

    @Override // p011l.l
    public long c() {
        return this.f3015a;
    }

    @Override // p011l.l
    public long d() {
        return this.f3017c;
    }

    @Override // p011l.l
    public o e() {
        return this.f3021g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f3015a == lVar.c() && ((num = this.f3016b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f3017c == lVar.d()) {
            if (Arrays.equals(this.f3018d, lVar instanceof f ? ((f) lVar).f3018d : lVar.f()) && ((str = this.f3019e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f3020f == lVar.h()) {
                o oVar = this.f3021g;
                if (oVar == null) {
                    if (lVar.e() == null) {
                        return true;
                    }
                } else if (oVar.equals(lVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p011l.l
    public byte[] f() {
        return this.f3018d;
    }

    @Override // p011l.l
    public String g() {
        return this.f3019e;
    }

    @Override // p011l.l
    public long h() {
        return this.f3020f;
    }

    public int hashCode() {
        long j2 = this.f3015a;
        int i2 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f3016b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j3 = this.f3017c;
        int iHashCode2 = (((((i2 ^ iHashCode) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3018d)) * 1000003;
        String str = this.f3019e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j4 = this.f3020f;
        int i3 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003;
        o oVar = this.f3021g;
        return i3 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f3015a + ", eventCode=" + this.f3016b + ", eventUptimeMs=" + this.f3017c + ", sourceExtension=" + Arrays.toString(this.f3018d) + ", sourceExtensionJsonProto3=" + this.f3019e + ", timezoneOffsetSeconds=" + this.f3020f + ", networkConnectionInfo=" + this.f3021g + "}";
    }

    private f(long j2, Integer num, long j3, byte[] bArr, String str, long j4, o oVar) {
        this.f3015a = j2;
        this.f3016b = num;
        this.f3017c = j3;
        this.f3018d = bArr;
        this.f3019e = str;
        this.f3020f = j4;
        this.f3021g = oVar;
    }
}
