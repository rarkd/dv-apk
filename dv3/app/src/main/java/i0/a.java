package i0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f2879b = d.a.DEFAULT;

    /* JADX INFO: renamed from: i0.a$a, reason: collision with other inner class name */
    private static final class C0011a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f2881b;

        C0011a(int i2, d.a aVar) {
            this.f2880a = i2;
            this.f2881b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f2880a == dVar.tag() && this.f2881b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f2880a) + (this.f2881b.hashCode() ^ 2041407134);
        }

        @Override // i0.d
        public d.a intEncoding() {
            return this.f2881b;
        }

        @Override // i0.d
        public int tag() {
            return this.f2880a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f2880a + "intEncoding=" + this.f2881b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0011a(this.f2878a, this.f2879b);
    }

    public a c(int i2) {
        this.f2878a = i2;
        return this;
    }
}
