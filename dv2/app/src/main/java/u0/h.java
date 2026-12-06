package u0;

import android.content.Context;
import c0.C0099d;
import c0.InterfaceC0100e;
import c0.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    public interface a {
        String a(Object obj);
    }

    public static C0099d b(String str, String str2) {
        return C0099d.j(f.a(str, str2), f.class);
    }

    public static C0099d c(final String str, final a aVar) {
        return C0099d.k(f.class).b(r.i(Context.class)).f(new c0.h() { // from class: u0.g
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return h.d(str, aVar, interfaceC0100e);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f d(String str, a aVar, InterfaceC0100e interfaceC0100e) {
        return f.a(str, aVar.a((Context) interfaceC0100e.a(Context.class)));
    }
}
