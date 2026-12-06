package p020u;

/* JADX INFO: renamed from: u.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0442a extends AbstractC0446e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4051f;

    /* JADX INFO: renamed from: u.a$b */
    static final class b extends AbstractC0446e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f4054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4056e;

        b() {
        }

        @Override // p020u.AbstractC0446e.a
        AbstractC0446e a() {
            String str = "";
            if (this.f4052a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f4053b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f4054c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f4055d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f4056e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C0442a(this.f4052a.longValue(), this.f4053b.intValue(), this.f4054c.intValue(), this.f4055d.longValue(), this.f4056e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p020u.AbstractC0446e.a
        AbstractC0446e.a b(int i2) {
            this.f4054c = Integer.valueOf(i2);
            return this;
        }

        @Override // p020u.AbstractC0446e.a
        AbstractC0446e.a c(long j2) {
            this.f4055d = Long.valueOf(j2);
            return this;
        }

        @Override // p020u.AbstractC0446e.a
        AbstractC0446e.a d(int i2) {
            this.f4053b = Integer.valueOf(i2);
            return this;
        }

        @Override // p020u.AbstractC0446e.a
        AbstractC0446e.a e(int i2) {
            this.f4056e = Integer.valueOf(i2);
            return this;
        }

        @Override // p020u.AbstractC0446e.a
        AbstractC0446e.a f(long j2) {
            this.f4052a = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p020u.AbstractC0446e
    int b() {
        return this.f4049d;
    }

    @Override // p020u.AbstractC0446e
    long c() {
        return this.f4050e;
    }

    @Override // p020u.AbstractC0446e
    int d() {
        return this.f4048c;
    }

    @Override // p020u.AbstractC0446e
    int e() {
        return this.f4051f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0446e)) {
            return false;
        }
        AbstractC0446e abstractC0446e = (AbstractC0446e) obj;
        return this.f4047b == abstractC0446e.f() && this.f4048c == abstractC0446e.d() && this.f4049d == abstractC0446e.b() && this.f4050e == abstractC0446e.c() && this.f4051f == abstractC0446e.e();
    }

    @Override // p020u.AbstractC0446e
    long f() {
        return this.f4047b;
    }

    public int hashCode() {
        long j2 = this.f4047b;
        int i2 = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.f4048c) * 1000003) ^ this.f4049d) * 1000003;
        long j3 = this.f4050e;
        return this.f4051f ^ ((i2 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f4047b + ", loadBatchSize=" + this.f4048c + ", criticalSectionEnterTimeoutMs=" + this.f4049d + ", eventCleanUpAge=" + this.f4050e + ", maxBlobByteSizePerRow=" + this.f4051f + "}";
    }

    private C0442a(long j2, int i2, int i3, long j3, int i4) {
        this.f4047b = j2;
        this.f4048c = i2;
        this.f4049d = i3;
        this.f4050e = j3;
        this.f4051f = i4;
    }
}
