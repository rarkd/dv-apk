package p012m;

import p010k.b;
import p010k.c;
import p010k.e;

/* JADX INFO: loaded from: classes.dex */
abstract class o {

    public static abstract class a {
        public abstract o a();

        abstract a b(b bVar);

        abstract a c(c cVar);

        abstract a d(e eVar);

        public abstract a e(p pVar);

        public abstract a f(String str);
    }

    o() {
    }

    public static a a() {
        return new d.b();
    }

    public abstract b b();

    abstract c c();

    public byte[] d() {
        return (byte[]) e().a(c().b());
    }

    abstract e e();

    public abstract p f();

    public abstract String g();
}
