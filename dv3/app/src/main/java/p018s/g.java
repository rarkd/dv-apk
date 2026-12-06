package p018s;

import p014o.b;
import p014o.d;
import p019t.f;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3875a;

    public g(a aVar) {
        this.f3875a = aVar;
    }

    public static f a(p022w.a aVar) {
        return (f) d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(a aVar) {
        return new g(aVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get() {
        return a((p022w.a) this.f3875a.get());
    }
}
