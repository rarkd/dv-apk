package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC0274y {
    protected F() {
        this.f1622a.add(O.AND);
        this.f1622a.add(O.NOT);
        this.f1622a.add(O.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0274y
    public final r a(String str, R1 r1, List list) {
        O o2 = O.ADD;
        int iOrdinal = AbstractC0235s2.e(str).ordinal();
        if (iOrdinal == 1) {
            AbstractC0235s2.h(O.AND.name(), 2, list);
            r rVarB = r1.b((r) list.get(0));
            return !rVarB.k().booleanValue() ? rVarB : r1.b((r) list.get(1));
        }
        if (iOrdinal == 47) {
            AbstractC0235s2.h(O.NOT.name(), 1, list);
            return new C0149g(Boolean.valueOf(!r1.b((r) list.get(0)).k().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        AbstractC0235s2.h(O.OR.name(), 2, list);
        r rVarB2 = r1.b((r) list.get(0));
        return rVarB2.k().booleanValue() ? rVarB2 : r1.b((r) list.get(1));
    }
}
