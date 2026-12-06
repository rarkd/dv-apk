package p020u;

import p012m.j;
import p012m.p;

/* JADX INFO: renamed from: u.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0443b extends AbstractC0452k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f4058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f4059c;

    C0443b(long j2, p pVar, j jVar) {
        this.f4057a = j2;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f4058b = pVar;
        if (jVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f4059c = jVar;
    }

    @Override // p020u.AbstractC0452k
    public j b() {
        return this.f4059c;
    }

    @Override // p020u.AbstractC0452k
    public long c() {
        return this.f4057a;
    }

    @Override // p020u.AbstractC0452k
    public p d() {
        return this.f4058b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0452k)) {
            return false;
        }
        AbstractC0452k abstractC0452k = (AbstractC0452k) obj;
        return this.f4057a == abstractC0452k.c() && this.f4058b.equals(abstractC0452k.d()) && this.f4059c.equals(abstractC0452k.b());
    }

    public int hashCode() {
        long j2 = this.f4057a;
        return this.f4059c.hashCode() ^ ((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.f4058b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f4057a + ", transportContext=" + this.f4058b + ", event=" + this.f4059c + "}";
    }
}
