package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A6 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final E6 f983k;

    public A6(E6 e6) {
        super("internal.registerCallback");
        this.f983k = e6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        AbstractC0235s2.h(this.f1449i, 3, list);
        String strG = r1.b((r) list.get(0)).g();
        r rVarB = r1.b((r) list.get(1));
        if (!(rVarB instanceof C0219q)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        r rVarB2 = r1.b((r) list.get(2));
        if (!(rVarB2 instanceof C0205o)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C0205o c0205o = (C0205o) rVarB2;
        if (!c0205o.j("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f983k.a(strG, c0205o.j("priority") ? AbstractC0235s2.b(c0205o.p("priority").f().doubleValue()) : 1000, (C0219q) rVarB, c0205o.p("type").g());
        return r.f1537a;
    }
}
