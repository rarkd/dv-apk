package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0167i3 implements InterfaceC0286z4 {
    protected int zzb = 0;

    protected static void i(Iterable iterable, List list) {
        AbstractC0123c4.e(iterable);
        if (iterable instanceof InterfaceC0161h4) {
            List listF = ((InterfaceC0161h4) iterable).f();
            InterfaceC0161h4 interfaceC0161h4 = (InterfaceC0161h4) list;
            int size = list.size();
            for (Object obj : listF) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC0161h4.size() - size) + " is null.";
                    int size2 = interfaceC0161h4.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        interfaceC0161h4.remove(size2);
                    }
                } else if (obj instanceof AbstractC0278y3) {
                    interfaceC0161h4.n((AbstractC0278y3) obj);
                } else {
                    interfaceC0161h4.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof G4) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        throw new NullPointerException(str2);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    abstract int g(K4 k4);

    public final byte[] j() {
        try {
            byte[] bArr = new byte[c()];
            G3 g3C = G3.c(bArr);
            a(g3C);
            g3C.d();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e2);
        }
    }
}
