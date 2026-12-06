package p011l;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    public static abstract class a {
        public abstract k a();

        public abstract a b(p011l.a aVar);

        public abstract a c(b bVar);
    }

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3051i;

        b(int i2) {
            this.f3051i = i2;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract p011l.a b();

    public abstract b c();
}
