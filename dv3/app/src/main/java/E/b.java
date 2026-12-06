package E;

import F.AbstractC0065m;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D.a f162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D.a.d f163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f164d;

    private b(D.a aVar, D.a.d dVar, String str) {
        this.f162b = aVar;
        this.f163c = dVar;
        this.f164d = str;
        this.f161a = AbstractC0065m.b(aVar, dVar, str);
    }

    public static b a(D.a aVar, D.a.d dVar, String str) {
        return new b(aVar, dVar, str);
    }

    public final String b() {
        return this.f162b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return AbstractC0065m.a(this.f162b, bVar.f162b) && AbstractC0065m.a(this.f163c, bVar.f163c) && AbstractC0065m.a(this.f164d, bVar.f164d);
    }

    public final int hashCode() {
        return this.f161a;
    }
}
