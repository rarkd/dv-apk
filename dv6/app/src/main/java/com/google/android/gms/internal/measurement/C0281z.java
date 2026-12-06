package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0281z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f1639a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final M f1640b = new M();

    public C0281z() {
        b(new C0267x());
        b(new A());
        b(new B());
        b(new F());
        b(new K());
        b(new L());
        b(new N());
    }

    public final r a(R1 r1, r rVar) {
        AbstractC0235s2.c(r1);
        if (!(rVar instanceof C0232s)) {
            return rVar;
        }
        C0232s c0232s = (C0232s) rVar;
        ArrayList arrayListB = c0232s.b();
        String strA = c0232s.a();
        return (this.f1639a.containsKey(strA) ? (AbstractC0274y) this.f1639a.get(strA) : this.f1640b).a(strA, r1, arrayListB);
    }

    final void b(AbstractC0274y abstractC0274y) {
        Iterator it = abstractC0274y.f1622a.iterator();
        while (it.hasNext()) {
            this.f1639a.put(((O) it.next()).b().toString(), abstractC0274y);
        }
    }
}
