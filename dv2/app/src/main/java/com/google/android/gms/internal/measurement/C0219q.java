package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0219q extends AbstractC0177k implements InterfaceC0198n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final List f1483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final List f1484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected R1 f1485m;

    private C0219q(C0219q c0219q) {
        super(c0219q.f1449i);
        ArrayList arrayList = new ArrayList(c0219q.f1483k.size());
        this.f1483k = arrayList;
        arrayList.addAll(c0219q.f1483k);
        ArrayList arrayList2 = new ArrayList(c0219q.f1484l.size());
        this.f1484l = arrayList2;
        arrayList2.addAll(c0219q.f1484l);
        this.f1485m = c0219q.f1485m;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        R1 r1A = this.f1485m.a();
        for (int i2 = 0; i2 < this.f1483k.size(); i2++) {
            if (i2 < list.size()) {
                r1A.e((String) this.f1483k.get(i2), r1.b((r) list.get(i2)));
            } else {
                r1A.e((String) this.f1483k.get(i2), r.f1537a);
            }
        }
        for (r rVar : this.f1484l) {
            r rVarB = r1A.b(rVar);
            if (rVarB instanceof C0232s) {
                rVarB = r1A.b(rVar);
            }
            if (rVarB instanceof C0156h) {
                return ((C0156h) rVarB).a();
            }
        }
        return r.f1537a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k, com.google.android.gms.internal.measurement.r
    public final r d() {
        return new C0219q(this);
    }

    public C0219q(String str, List list, List list2, R1 r1) {
        super(str);
        this.f1483k = new ArrayList();
        this.f1485m = r1;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f1483k.add(((r) it.next()).g());
            }
        }
        this.f1484l = new ArrayList(list2);
    }
}
