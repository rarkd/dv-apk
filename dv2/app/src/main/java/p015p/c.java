package p015p;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f3790c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3792b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3793a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f3794b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f3793a, this.f3794b);
        }

        public a b(long j2) {
            this.f3793a = j2;
            return this;
        }

        public a c(b bVar) {
            this.f3794b = bVar;
            return this;
        }
    }

    public enum b implements i0.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3803i;

        b(int i2) {
            this.f3803i = i2;
        }

        @Override // i0.c
        public int a() {
            return this.f3803i;
        }
    }

    c(long j2, b bVar) {
        this.f3791a = j2;
        this.f3792b = bVar;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f3791a;
    }

    public b b() {
        return this.f3792b;
    }
}
