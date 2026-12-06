package p015p;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f3814c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3816b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3817a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3818b = 0;

        a() {
        }

        public f a() {
            return new f(this.f3817a, this.f3818b);
        }

        public a b(long j2) {
            this.f3818b = j2;
            return this;
        }

        public a c(long j2) {
            this.f3817a = j2;
            return this;
        }
    }

    f(long j2, long j3) {
        this.f3815a = j2;
        this.f3816b = j3;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f3816b;
    }

    public long b() {
        return this.f3815a;
    }
}
