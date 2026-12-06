package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class R3 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0118c f1280k;

    public R3(C0118c c0118c) {
        super("internal.eventLogger");
        this.f1280k = c0118c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        AbstractC0235s2.h(this.f1449i, 3, list);
        String strG = r1.b((r) list.get(0)).g();
        long jA = (long) AbstractC0235s2.a(r1.b((r) list.get(1)).f().doubleValue());
        r rVarB = r1.b((r) list.get(2));
        this.f1280k.e(strG, jA, rVarB instanceof C0205o ? AbstractC0235s2.g((C0205o) rVarB) : new HashMap());
        return r.f1537a;
    }
}
