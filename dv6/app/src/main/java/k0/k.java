package k0;

/* JADX INFO: loaded from: classes.dex */
public interface k {

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f2946i;

        a(int i2) {
            this.f2946i = i2;
        }

        public int a() {
            return this.f2946i;
        }
    }

    a b(String str);
}
