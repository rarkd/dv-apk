package s0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f3880p = new C0029a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f3884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f3885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f3887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f3890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f3891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f3892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f3893m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f3894n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f3895o;

    /* JADX INFO: renamed from: s0.a$a, reason: collision with other inner class name */
    public static final class C0029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3896a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3897b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3898c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f3899d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f3900e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f3901f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3902g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f3903h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3904i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f3905j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f3906k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f3907l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f3908m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f3909n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f3910o = "";

        C0029a() {
        }

        public a a() {
            return new a(this.f3896a, this.f3897b, this.f3898c, this.f3899d, this.f3900e, this.f3901f, this.f3902g, this.f3903h, this.f3904i, this.f3905j, this.f3906k, this.f3907l, this.f3908m, this.f3909n, this.f3910o);
        }

        public C0029a b(String str) {
            this.f3908m = str;
            return this;
        }

        public C0029a c(String str) {
            this.f3902g = str;
            return this;
        }

        public C0029a d(String str) {
            this.f3910o = str;
            return this;
        }

        public C0029a e(b bVar) {
            this.f3907l = bVar;
            return this;
        }

        public C0029a f(String str) {
            this.f3898c = str;
            return this;
        }

        public C0029a g(String str) {
            this.f3897b = str;
            return this;
        }

        public C0029a h(c cVar) {
            this.f3899d = cVar;
            return this;
        }

        public C0029a i(String str) {
            this.f3901f = str;
            return this;
        }

        public C0029a j(long j2) {
            this.f3896a = j2;
            return this;
        }

        public C0029a k(d dVar) {
            this.f3900e = dVar;
            return this;
        }

        public C0029a l(String str) {
            this.f3905j = str;
            return this;
        }

        public C0029a m(int i2) {
            this.f3904i = i2;
            return this;
        }
    }

    public enum b implements i0.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3915i;

        b(int i2) {
            this.f3915i = i2;
        }

        @Override // i0.c
        public int a() {
            return this.f3915i;
        }
    }

    public enum c implements i0.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3921i;

        c(int i2) {
            this.f3921i = i2;
        }

        @Override // i0.c
        public int a() {
            return this.f3921i;
        }
    }

    public enum d implements i0.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3927i;

        d(int i2) {
            this.f3927i = i2;
        }

        @Override // i0.c
        public int a() {
            return this.f3927i;
        }
    }

    a(long j2, String str, String str2, c cVar, d dVar, String str3, String str4, int i2, int i3, String str5, long j3, b bVar, String str6, long j4, String str7) {
        this.f3881a = j2;
        this.f3882b = str;
        this.f3883c = str2;
        this.f3884d = cVar;
        this.f3885e = dVar;
        this.f3886f = str3;
        this.f3887g = str4;
        this.f3888h = i2;
        this.f3889i = i3;
        this.f3890j = str5;
        this.f3891k = j3;
        this.f3892l = bVar;
        this.f3893m = str6;
        this.f3894n = j4;
        this.f3895o = str7;
    }

    public static C0029a p() {
        return new C0029a();
    }

    public String a() {
        return this.f3893m;
    }

    public long b() {
        return this.f3891k;
    }

    public long c() {
        return this.f3894n;
    }

    public String d() {
        return this.f3887g;
    }

    public String e() {
        return this.f3895o;
    }

    public b f() {
        return this.f3892l;
    }

    public String g() {
        return this.f3883c;
    }

    public String h() {
        return this.f3882b;
    }

    public c i() {
        return this.f3884d;
    }

    public String j() {
        return this.f3886f;
    }

    public int k() {
        return this.f3888h;
    }

    public long l() {
        return this.f3881a;
    }

    public d m() {
        return this.f3885e;
    }

    public String n() {
        return this.f3890j;
    }

    public int o() {
        return this.f3889i;
    }
}
