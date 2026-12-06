package p019t;

import java.util.Map;
import p022w.a;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f3932b;

    b(a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f3931a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f3932b = map;
    }

    @Override // p019t.f
    a e() {
        return this.f3931a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3931a.equals(fVar.e()) && this.f3932b.equals(fVar.h());
    }

    @Override // p019t.f
    Map h() {
        return this.f3932b;
    }

    public int hashCode() {
        return ((this.f3931a.hashCode() ^ 1000003) * 1000003) ^ this.f3932b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f3931a + ", values=" + this.f3932b + "}";
    }
}
