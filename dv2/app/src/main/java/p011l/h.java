package p011l;

/* JADX INFO: loaded from: classes.dex */
final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3043a;

    h(long j2) {
        this.f3043a = j2;
    }

    @Override // p011l.n
    public long c() {
        return this.f3043a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f3043a == ((n) obj).c();
    }

    public int hashCode() {
        long j2 = this.f3043a;
        return 1000003 ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f3043a + "}";
    }
}
