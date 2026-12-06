package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class E6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TreeMap f1032a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TreeMap f1033b = new TreeMap();

    private static final int c(R1 r1, C0219q c0219q, r rVar) {
        r rVarA = c0219q.a(r1, Collections.singletonList(rVar));
        if (rVarA instanceof C0170j) {
            return AbstractC0235s2.b(rVarA.f().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i2, C0219q c0219q, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f1033b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f1032a;
        }
        if (treeMap.containsKey(Integer.valueOf(i2))) {
            i2 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i2), c0219q);
    }

    public final void b(R1 r1, C0118c c0118c) {
        C0203n4 c0203n4 = new C0203n4(c0118c);
        for (Integer num : this.f1032a.keySet()) {
            C0110b c0110bClone = c0118c.b().clone();
            int iC = c(r1, (C0219q) this.f1032a.get(num), c0203n4);
            if (iC == 2 || iC == -1) {
                c0118c.f(c0110bClone);
            }
        }
        Iterator it = this.f1033b.keySet().iterator();
        while (it.hasNext()) {
            c(r1, (C0219q) this.f1033b.get((Integer) it.next()), c0203n4);
        }
    }
}
