package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC0274y {
    protected B() {
        this.f1622a.add(O.APPLY);
        this.f1622a.add(O.BLOCK);
        this.f1622a.add(O.BREAK);
        this.f1622a.add(O.CASE);
        this.f1622a.add(O.DEFAULT);
        this.f1622a.add(O.CONTINUE);
        this.f1622a.add(O.DEFINE_FUNCTION);
        this.f1622a.add(O.FN);
        this.f1622a.add(O.IF);
        this.f1622a.add(O.QUOTE);
        this.f1622a.add(O.RETURN);
        this.f1622a.add(O.SWITCH);
        this.f1622a.add(O.TERNARY);
    }

    private static r c(R1 r1, List list) {
        AbstractC0235s2.i(O.FN.name(), 2, list);
        r rVarB = r1.b((r) list.get(0));
        r rVarB2 = r1.b((r) list.get(1));
        if (!(rVarB2 instanceof C0142f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", rVarB2.getClass().getCanonicalName()));
        }
        List listX = ((C0142f) rVarB2).x();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C0219q(rVarB.g(), listX, arrayList, r1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0128, code lost:
    
        if (r8.equals("continue") == false) goto L64;
     */
    @Override // com.google.android.gms.internal.measurement.AbstractC0274y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.r a(java.lang.String r8, com.google.android.gms.internal.measurement.R1 r9, java.util.List r10) {
        /*
            Method dump skipped, instruction units count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B.a(java.lang.String, com.google.android.gms.internal.measurement.R1, java.util.List):com.google.android.gms.internal.measurement.r");
    }
}
