package k0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f2930b;

    a(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f2929a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f2930b = list;
    }

    @Override // k0.s
    public List b() {
        return this.f2930b;
    }

    @Override // k0.s
    public String c() {
        return this.f2929a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f2929a.equals(sVar.c()) && this.f2930b.equals(sVar.b());
    }

    public int hashCode() {
        return ((this.f2929a.hashCode() ^ 1000003) * 1000003) ^ this.f2930b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f2929a + ", usedDates=" + this.f2930b + "}";
    }
}
