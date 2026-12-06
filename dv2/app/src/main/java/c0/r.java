package c0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f793c;

    private r(Class cls, int i2, int i3) {
        this.f791a = (Class) D.c(cls, "Null dependency anInterface.");
        this.f792b = i2;
        this.f793c = i3;
    }

    private static String a(int i2) {
        if (i2 == 0) {
            return "direct";
        }
        if (i2 == 1) {
            return "provider";
        }
        if (i2 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i2);
    }

    public static r g(Class cls) {
        return new r(cls, 0, 0);
    }

    public static r h(Class cls) {
        return new r(cls, 0, 1);
    }

    public static r i(Class cls) {
        return new r(cls, 1, 0);
    }

    public static r j(Class cls) {
        return new r(cls, 1, 1);
    }

    public static r k(Class cls) {
        return new r(cls, 2, 0);
    }

    public Class b() {
        return this.f791a;
    }

    public boolean c() {
        return this.f793c == 2;
    }

    public boolean d() {
        return this.f793c == 0;
    }

    public boolean e() {
        return this.f792b == 1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f791a == rVar.f791a && this.f792b == rVar.f792b && this.f793c == rVar.f793c;
    }

    public boolean f() {
        return this.f792b == 2;
    }

    public int hashCode() {
        return ((((this.f791a.hashCode() ^ 1000003) * 1000003) ^ this.f792b) * 1000003) ^ this.f793c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f791a);
        sb.append(", type=");
        int i2 = this.f792b;
        if (i2 == 1) {
            str = "required";
        } else {
            str = i2 == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(a(this.f793c));
        sb.append("}");
        return sb.toString();
    }
}
