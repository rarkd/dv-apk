package p015p;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f3809c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3811b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3812a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3813b = 0;

        a() {
        }

        public e a() {
            return new e(this.f3812a, this.f3813b);
        }

        public a b(long j2) {
            this.f3812a = j2;
            return this;
        }

        public a c(long j2) {
            this.f3813b = j2;
            return this;
        }
    }

    e(long j2, long j3) {
        this.f3810a = j2;
        this.f3811b = j3;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f3810a;
    }

    public long b() {
        return this.f3811b;
    }
}
