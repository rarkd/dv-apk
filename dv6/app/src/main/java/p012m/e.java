package p012m;

import java.util.Arrays;
import p010k.d;

/* JADX INFO: loaded from: classes.dex */
final class e extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f3153c;

    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f3155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f3156c;

        b() {
        }

        @Override // m.p.a
        public p a() {
            String str = "";
            if (this.f3154a == null) {
                str = " backendName";
            }
            if (this.f3156c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new e(this.f3154a, this.f3155b, this.f3156c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // m.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f3154a = str;
            return this;
        }

        @Override // m.p.a
        public p.a c(byte[] bArr) {
            this.f3155b = bArr;
            return this;
        }

        @Override // m.p.a
        public p.a d(d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f3156c = dVar;
            return this;
        }
    }

    @Override // p012m.p
    public String b() {
        return this.f3151a;
    }

    @Override // p012m.p
    public byte[] c() {
        return this.f3152b;
    }

    @Override // p012m.p
    public d d() {
        return this.f3153c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f3151a.equals(pVar.b())) {
            if (Arrays.equals(this.f3152b, pVar instanceof e ? ((e) pVar).f3152b : pVar.c()) && this.f3153c.equals(pVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f3151a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3152b)) * 1000003) ^ this.f3153c.hashCode();
    }

    private e(String str, byte[] bArr, d dVar) {
        this.f3151a = str;
        this.f3152b = bArr;
        this.f3153c = dVar;
    }
}
