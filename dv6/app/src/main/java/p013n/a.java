package p013n;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f3195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3196b;

    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f3197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f3198b;

        b() {
        }

        @Override // n.f.a
        public f a() {
            String str = "";
            if (this.f3197a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f3197a, this.f3198b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n.f.a
        public f.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f3197a = iterable;
            return this;
        }

        @Override // n.f.a
        public f.a c(byte[] bArr) {
            this.f3198b = bArr;
            return this;
        }
    }

    @Override // p013n.f
    public Iterable b() {
        return this.f3195a;
    }

    @Override // p013n.f
    public byte[] c() {
        return this.f3196b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f3195a.equals(fVar.b())) {
            if (Arrays.equals(this.f3196b, fVar instanceof a ? ((a) fVar).f3196b : fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3195a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3196b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f3195a + ", extras=" + Arrays.toString(this.f3196b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f3195a = iterable;
        this.f3196b = bArr;
    }
}
