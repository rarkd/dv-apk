package D;

import C.C0040d;
import F.AbstractC0055c;
import F.AbstractC0066n;
import F.C0056d;
import F.InterfaceC0061i;
import android.content.Context;
import android.os.Looper;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0000a f139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f141c;

    /* JADX INFO: renamed from: D.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0000a extends e {
        public f a(Context context, Looper looper, C0056d c0056d, Object obj, D.e.a aVar, D.e.b bVar) {
            return b(context, looper, c0056d, obj, aVar, bVar);
        }

        public f b(Context context, Looper looper, C0056d c0056d, Object obj, E.c cVar, E.h hVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c {
    }

    public interface d {
    }

    public static abstract class e {
    }

    public interface f extends b {
        boolean a();

        C0040d[] b();

        boolean c();

        String d();

        void f(AbstractC0055c.e eVar);

        String g();

        void h(AbstractC0055c.InterfaceC0002c interfaceC0002c);

        Set i();

        void j();

        void k(String str);

        void l(InterfaceC0061i interfaceC0061i, Set set);

        boolean m();

        boolean o();

        int p();
    }

    public static final class g extends c {
    }

    public a(String str, AbstractC0000a abstractC0000a, g gVar) {
        AbstractC0066n.j(abstractC0000a, "Cannot construct an Api with a null ClientBuilder");
        AbstractC0066n.j(gVar, "Cannot construct an Api with a null ClientKey");
        this.f141c = str;
        this.f139a = abstractC0000a;
        this.f140b = gVar;
    }

    public final AbstractC0000a a() {
        return this.f139a;
    }

    public final String b() {
        return this.f141c;
    }
}
