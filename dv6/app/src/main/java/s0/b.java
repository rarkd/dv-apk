package s0;

import com.google.firebase.messaging.K;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f3928b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0.a f3929a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s0.a f3930a = null;

        a() {
        }

        public b a() {
            return new b(this.f3930a);
        }

        public a b(s0.a aVar) {
            this.f3930a = aVar;
            return this;
        }
    }

    b(s0.a aVar) {
        this.f3929a = aVar;
    }

    public static a b() {
        return new a();
    }

    public s0.a a() {
        return this.f3929a;
    }

    public byte[] c() {
        return K.a(this);
    }
}
