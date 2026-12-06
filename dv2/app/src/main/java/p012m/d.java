package p012m;

import p010k.c;
import p010k.e;

/* JADX INFO: loaded from: classes.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f3143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f3144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p010k.b f3145e;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f3146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f3148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f3149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p010k.b f3150e;

        b() {
        }

        @Override // m.o.a
        public o a() {
            String str = "";
            if (this.f3146a == null) {
                str = " transportContext";
            }
            if (this.f3147b == null) {
                str = str + " transportName";
            }
            if (this.f3148c == null) {
                str = str + " event";
            }
            if (this.f3149d == null) {
                str = str + " transformer";
            }
            if (this.f3150e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new d(this.f3146a, this.f3147b, this.f3148c, this.f3149d, this.f3150e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // m.o.a
        o.a b(p010k.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f3150e = bVar;
            return this;
        }

        @Override // m.o.a
        o.a c(c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f3148c = cVar;
            return this;
        }

        @Override // m.o.a
        o.a d(e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f3149d = eVar;
            return this;
        }

        @Override // m.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f3146a = pVar;
            return this;
        }

        @Override // m.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f3147b = str;
            return this;
        }
    }

    @Override // p012m.o
    public p010k.b b() {
        return this.f3145e;
    }

    @Override // p012m.o
    c c() {
        return this.f3143c;
    }

    @Override // p012m.o
    e e() {
        return this.f3144d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f3141a.equals(oVar.f()) && this.f3142b.equals(oVar.g()) && this.f3143c.equals(oVar.c()) && this.f3144d.equals(oVar.e()) && this.f3145e.equals(oVar.b());
    }

    @Override // p012m.o
    public p f() {
        return this.f3141a;
    }

    @Override // p012m.o
    public String g() {
        return this.f3142b;
    }

    public int hashCode() {
        return ((((((((this.f3141a.hashCode() ^ 1000003) * 1000003) ^ this.f3142b.hashCode()) * 1000003) ^ this.f3143c.hashCode()) * 1000003) ^ this.f3144d.hashCode()) * 1000003) ^ this.f3145e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f3141a + ", transportName=" + this.f3142b + ", event=" + this.f3143c + ", transformer=" + this.f3144d + ", encoding=" + this.f3145e + "}";
    }

    private d(p pVar, String str, c cVar, e eVar, p010k.b bVar) {
        this.f3141a = pVar;
        this.f3142b = str;
        this.f3143c = cVar;
        this.f3144d = eVar;
        this.f3145e = bVar;
    }
}
