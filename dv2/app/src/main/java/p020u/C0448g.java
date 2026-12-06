package p020u;

import p014o.b;
import p014o.d;

/* JADX INFO: renamed from: u.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0448g implements b {

    /* JADX INFO: renamed from: u.g$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0448g f4061a = new C0448g();
    }

    public static C0448g a() {
        return a.f4061a;
    }

    public static String b() {
        return (String) d.c(AbstractC0447f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
