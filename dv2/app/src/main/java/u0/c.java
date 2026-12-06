package u0;

import c0.C0099d;
import c0.InterfaceC0100e;
import c0.r;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f4090b;

    c(Set set, d dVar) {
        this.f4089a = e(set);
        this.f4090b = dVar;
    }

    public static C0099d c() {
        return C0099d.c(i.class).b(r.k(f.class)).f(new c0.h() { // from class: u0.b
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return c.d(interfaceC0100e);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i d(InterfaceC0100e interfaceC0100e) {
        return new c(interfaceC0100e.c(f.class), d.a());
    }

    private static String e(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            sb.append(fVar.b());
            sb.append('/');
            sb.append(fVar.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // u0.i
    public String a() {
        if (this.f4090b.b().isEmpty()) {
            return this.f4089a;
        }
        return this.f4089a + ' ' + e(this.f4090b.b());
    }
}
