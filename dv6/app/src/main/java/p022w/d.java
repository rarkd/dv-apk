package p022w;

import p014o.b;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f4098a = new d();
    }

    public static d a() {
        return a.f4098a;
    }

    public static p022w.a c() {
        return (p022w.a) p014o.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p022w.a get() {
        return c();
    }
}
