package p010k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2924a;

    private b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f2924a = str;
    }

    public static b b(String str) {
        return new b(str);
    }

    public String a() {
        return this.f2924a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f2924a.equals(((b) obj).f2924a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2924a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f2924a + "\"}";
    }
}
