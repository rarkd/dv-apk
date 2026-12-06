package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0175j4 extends AbstractC0210o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f1446c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ C0175j4(AbstractC0168i4 abstractC0168i4) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0210o4
    final void a(Object obj, long j2) {
        Object objUnmodifiableList;
        List list = (List) AbstractC0108a5.k(obj, j2);
        if (list instanceof InterfaceC0161h4) {
            objUnmodifiableList = ((InterfaceC0161h4) list).e();
        } else {
            if (f1446c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof G4) && (list instanceof InterfaceC0115b4)) {
                InterfaceC0115b4 interfaceC0115b4 = (InterfaceC0115b4) list;
                if (interfaceC0115b4.c()) {
                    interfaceC0115b4.b();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC0108a5.x(obj, j2, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0210o4
    final void b(Object obj, Object obj2, long j2) {
        List list;
        List list2;
        List listI;
        List list3 = (List) AbstractC0108a5.k(obj2, j2);
        int size = list3.size();
        List list4 = (List) AbstractC0108a5.k(obj, j2);
        if (list4.isEmpty()) {
            if (list4 instanceof InterfaceC0161h4) {
                listI = new C0154g4(size);
            } else {
                listI = ((list4 instanceof G4) && (list4 instanceof InterfaceC0115b4)) ? ((InterfaceC0115b4) list4).i(size) : new ArrayList(size);
            }
            AbstractC0108a5.x(obj, j2, listI);
            list2 = listI;
        } else {
            if (f1446c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                AbstractC0108a5.x(obj, j2, arrayList);
                list = arrayList;
            } else if (list4 instanceof V4) {
                C0154g4 c0154g4 = new C0154g4(list4.size() + size);
                c0154g4.addAll(c0154g4.size(), (V4) list4);
                AbstractC0108a5.x(obj, j2, c0154g4);
                list = c0154g4;
            } else {
                boolean z2 = list4 instanceof G4;
                list2 = list4;
                if (z2) {
                    boolean z3 = list4 instanceof InterfaceC0115b4;
                    list2 = list4;
                    if (z3) {
                        InterfaceC0115b4 interfaceC0115b4 = (InterfaceC0115b4) list4;
                        list2 = list4;
                        if (!interfaceC0115b4.c()) {
                            InterfaceC0115b4 interfaceC0115b4I = interfaceC0115b4.i(list4.size() + size);
                            AbstractC0108a5.x(obj, j2, interfaceC0115b4I);
                            list2 = interfaceC0115b4I;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        AbstractC0108a5.x(obj, j2, list3);
    }
}
