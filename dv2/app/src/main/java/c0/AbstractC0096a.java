package c0;

import java.util.Set;

/* JADX INFO: renamed from: c0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0096a implements InterfaceC0100e {
    AbstractC0096a() {
    }

    @Override // c0.InterfaceC0100e
    public Object a(Class cls) {
        m0.b bVarB = b(cls);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }

    @Override // c0.InterfaceC0100e
    public Set c(Class cls) {
        return (Set) d(cls).get();
    }
}
