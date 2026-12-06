package p022w;

import p014o.b;
import p014o.d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f4097a = new c();
    }

    public static c a() {
        return a.f4097a;
    }

    public static p022w.a b() {
        return (p022w.a) d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p022w.a get() {
        return b();
    }
}
