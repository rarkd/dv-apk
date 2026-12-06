package p013n;

/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f3199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3200b;

    b(g.a aVar, long j2) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f3199a = aVar;
        this.f3200b = j2;
    }

    @Override // p013n.g
    public long b() {
        return this.f3200b;
    }

    @Override // p013n.g
    public g.a c() {
        return this.f3199a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f3199a.equals(gVar.c()) && this.f3200b == gVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f3199a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.f3200b;
        return iHashCode ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f3199a + ", nextRequestWaitMillis=" + this.f3200b + "}";
    }
}
