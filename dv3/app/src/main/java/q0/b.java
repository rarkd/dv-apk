package q0;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f3852a;

    private b() {
    }

    public static b b() {
        if (f3852a == null) {
            f3852a = new b();
        }
        return f3852a;
    }

    @Override // q0.a
    public long a() {
        return System.currentTimeMillis();
    }
}
