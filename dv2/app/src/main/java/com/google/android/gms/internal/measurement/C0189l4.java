package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0189l4 extends AbstractC0210o4 {
    /* synthetic */ C0189l4(AbstractC0182k4 abstractC0182k4) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0210o4
    final void a(Object obj, long j2) {
        ((InterfaceC0115b4) AbstractC0108a5.k(obj, j2)).b();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0210o4
    final void b(Object obj, Object obj2, long j2) {
        InterfaceC0115b4 interfaceC0115b4I = (InterfaceC0115b4) AbstractC0108a5.k(obj, j2);
        InterfaceC0115b4 interfaceC0115b4 = (InterfaceC0115b4) AbstractC0108a5.k(obj2, j2);
        int size = interfaceC0115b4I.size();
        int size2 = interfaceC0115b4.size();
        if (size > 0 && size2 > 0) {
            if (!interfaceC0115b4I.c()) {
                interfaceC0115b4I = interfaceC0115b4I.i(size2 + size);
            }
            interfaceC0115b4I.addAll(interfaceC0115b4);
        }
        if (size > 0) {
            interfaceC0115b4 = interfaceC0115b4I;
        }
        AbstractC0108a5.x(obj, j2, interfaceC0115b4);
    }
}
