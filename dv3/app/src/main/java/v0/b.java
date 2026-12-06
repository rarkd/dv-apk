package v0;

import c0.C0099d;
import c0.InterfaceC0100e;
import c0.h;
import c0.j;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b implements j {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c(String str, C0099d c0099d, InterfaceC0100e interfaceC0100e) {
        try {
            c.b(str);
            return c0099d.f().a(interfaceC0100e);
        } finally {
            c.a();
        }
    }

    @Override // c0.j
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C0099d c0099dR : componentRegistrar.getComponents()) {
            final String strG = c0099dR.g();
            if (strG != null) {
                c0099dR = c0099dR.r(new h() { // from class: v0.a
                    @Override // c0.h
                    public final Object a(InterfaceC0100e interfaceC0100e) {
                        return b.c(strG, c0099dR, interfaceC0100e);
                    }
                });
            }
            arrayList.add(c0099dR);
        }
        return arrayList;
    }
}
