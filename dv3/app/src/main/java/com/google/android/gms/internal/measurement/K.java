package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC0274y {
    protected K() {
        this.f1622a.add(O.FOR_IN);
        this.f1622a.add(O.FOR_IN_CONST);
        this.f1622a.add(O.FOR_IN_LET);
        this.f1622a.add(O.FOR_LET);
        this.f1622a.add(O.FOR_OF);
        this.f1622a.add(O.FOR_OF_CONST);
        this.f1622a.add(O.FOR_OF_LET);
        this.f1622a.add(O.WHILE);
    }

    private static r c(I i2, Iterator it, r rVar) {
        if (it != null) {
            while (it.hasNext()) {
                r rVarC = i2.a((r) it.next()).c((C0142f) rVar);
                if (rVarC instanceof C0156h) {
                    C0156h c0156h = (C0156h) rVarC;
                    if ("break".equals(c0156h.b())) {
                        return r.f1537a;
                    }
                    if ("return".equals(c0156h.b())) {
                        return c0156h;
                    }
                }
            }
        }
        return r.f1537a;
    }

    private static r d(I i2, r rVar, r rVar2) {
        return c(i2, rVar.h(), rVar2);
    }

    private static r e(I i2, r rVar, r rVar2) {
        if (rVar instanceof Iterable) {
            return c(i2, ((Iterable) rVar).iterator(), rVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0274y
    public final r a(String str, R1 r1, List list) {
        O o2 = O.ADD;
        int iOrdinal = AbstractC0235s2.e(str).ordinal();
        if (iOrdinal == 65) {
            AbstractC0235s2.h(O.WHILE.name(), 4, list);
            r rVar = (r) list.get(0);
            r rVar2 = (r) list.get(1);
            r rVar3 = (r) list.get(2);
            r rVarB = r1.b((r) list.get(3));
            if (r1.b(rVar3).k().booleanValue()) {
                r rVarC = r1.c((C0142f) rVarB);
                if (rVarC instanceof C0156h) {
                    C0156h c0156h = (C0156h) rVarC;
                    if ("break".equals(c0156h.b())) {
                        return r.f1537a;
                    }
                    if ("return".equals(c0156h.b())) {
                        return c0156h;
                    }
                }
            }
            while (r1.b(rVar).k().booleanValue()) {
                r rVarC2 = r1.c((C0142f) rVarB);
                if (rVarC2 instanceof C0156h) {
                    C0156h c0156h2 = (C0156h) rVarC2;
                    if ("break".equals(c0156h2.b())) {
                        return r.f1537a;
                    }
                    if ("return".equals(c0156h2.b())) {
                        return c0156h2;
                    }
                }
                r1.b(rVar2);
            }
            return r.f1537a;
        }
        switch (iOrdinal) {
            case 26:
                AbstractC0235s2.h(O.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C0253v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strG = ((r) list.get(0)).g();
                return d(new J(r1, strG), r1.b((r) list.get(1)), r1.b((r) list.get(2)));
            case 27:
                AbstractC0235s2.h(O.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C0253v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String strG2 = ((r) list.get(0)).g();
                return d(new G(r1, strG2), r1.b((r) list.get(1)), r1.b((r) list.get(2)));
            case 28:
                AbstractC0235s2.h(O.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C0253v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strG3 = ((r) list.get(0)).g();
                return d(new H(r1, strG3), r1.b((r) list.get(1)), r1.b((r) list.get(2)));
            case 29:
                AbstractC0235s2.h(O.FOR_LET.name(), 4, list);
                r rVarB2 = r1.b((r) list.get(0));
                if (!(rVarB2 instanceof C0142f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C0142f c0142f = (C0142f) rVarB2;
                r rVar4 = (r) list.get(1);
                r rVar5 = (r) list.get(2);
                r rVarB3 = r1.b((r) list.get(3));
                R1 r1A = r1.a();
                for (int i2 = 0; i2 < c0142f.t(); i2++) {
                    String strG4 = c0142f.u(i2).g();
                    r1A.g(strG4, r1.d(strG4));
                }
                while (r1.b(rVar4).k().booleanValue()) {
                    r rVarC3 = r1.c((C0142f) rVarB3);
                    if (rVarC3 instanceof C0156h) {
                        C0156h c0156h3 = (C0156h) rVarC3;
                        if ("break".equals(c0156h3.b())) {
                            return r.f1537a;
                        }
                        if ("return".equals(c0156h3.b())) {
                            return c0156h3;
                        }
                    }
                    R1 r1A2 = r1.a();
                    for (int i3 = 0; i3 < c0142f.t(); i3++) {
                        String strG5 = c0142f.u(i3).g();
                        r1A2.g(strG5, r1A.d(strG5));
                    }
                    r1A2.b(rVar5);
                    r1A = r1A2;
                }
                return r.f1537a;
            case 30:
                AbstractC0235s2.h(O.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C0253v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String strG6 = ((r) list.get(0)).g();
                return e(new J(r1, strG6), r1.b((r) list.get(1)), r1.b((r) list.get(2)));
            case 31:
                AbstractC0235s2.h(O.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C0253v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String strG7 = ((r) list.get(0)).g();
                return e(new G(r1, strG7), r1.b((r) list.get(1)), r1.b((r) list.get(2)));
            case 32:
                AbstractC0235s2.h(O.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C0253v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String strG8 = ((r) list.get(0)).g();
                return e(new H(r1, strG8), r1.b((r) list.get(1)), r1.b((r) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
