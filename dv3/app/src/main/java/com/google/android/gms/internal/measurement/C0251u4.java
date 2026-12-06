package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0251u4 {
    C0251u4() {
    }

    public static final int a(int i2, Object obj, Object obj2) {
        C0244t4 c0244t4 = (C0244t4) obj;
        p012m.b.a(obj2);
        if (c0244t4.isEmpty()) {
            return 0;
        }
        Iterator it = c0244t4.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        C0244t4 c0244t4B = (C0244t4) obj;
        C0244t4 c0244t4 = (C0244t4) obj2;
        if (!c0244t4.isEmpty()) {
            if (!c0244t4B.g()) {
                c0244t4B = c0244t4B.b();
            }
            c0244t4B.d(c0244t4);
        }
        return c0244t4B;
    }
}
