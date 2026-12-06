package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC0274y {
    public A() {
        this.f1622a.add(O.EQUALS);
        this.f1622a.add(O.GREATER_THAN);
        this.f1622a.add(O.GREATER_THAN_EQUALS);
        this.f1622a.add(O.IDENTITY_EQUALS);
        this.f1622a.add(O.IDENTITY_NOT_EQUALS);
        this.f1622a.add(O.LESS_THAN);
        this.f1622a.add(O.LESS_THAN_EQUALS);
        this.f1622a.add(O.NOT_EQUALS);
    }

    private static boolean c(r rVar, r rVar2) {
        if (rVar.getClass().equals(rVar2.getClass())) {
            if ((rVar instanceof C0260w) || (rVar instanceof C0212p)) {
                return true;
            }
            if (rVar instanceof C0170j) {
                return (Double.isNaN(rVar.f().doubleValue()) || Double.isNaN(rVar2.f().doubleValue()) || rVar.f().doubleValue() != rVar2.f().doubleValue()) ? false : true;
            }
            if (rVar instanceof C0253v) {
                return rVar.g().equals(rVar2.g());
            }
            if (rVar instanceof C0149g) {
                return rVar.k().equals(rVar2.k());
            }
            return rVar == rVar2;
        }
        if (((rVar instanceof C0260w) || (rVar instanceof C0212p)) && ((rVar2 instanceof C0260w) || (rVar2 instanceof C0212p))) {
            return true;
        }
        boolean z2 = rVar instanceof C0170j;
        if (z2 && (rVar2 instanceof C0253v)) {
            return c(rVar, new C0170j(rVar2.f()));
        }
        boolean z3 = rVar instanceof C0253v;
        if (z3 && (rVar2 instanceof C0170j)) {
            return c(new C0170j(rVar.f()), rVar2);
        }
        if (rVar instanceof C0149g) {
            return c(new C0170j(rVar.f()), rVar2);
        }
        if (rVar2 instanceof C0149g) {
            return c(rVar, new C0170j(rVar2.f()));
        }
        if ((z3 || z2) && (rVar2 instanceof InterfaceC0198n)) {
            return c(rVar, new C0253v(rVar2.g()));
        }
        if ((rVar instanceof InterfaceC0198n) && ((rVar2 instanceof C0253v) || (rVar2 instanceof C0170j))) {
            return c(new C0253v(rVar.g()), rVar2);
        }
        return false;
    }

    private static boolean d(r rVar, r rVar2) {
        if (rVar instanceof InterfaceC0198n) {
            rVar = new C0253v(rVar.g());
        }
        if (rVar2 instanceof InterfaceC0198n) {
            rVar2 = new C0253v(rVar2.g());
        }
        if ((rVar instanceof C0253v) && (rVar2 instanceof C0253v)) {
            return rVar.g().compareTo(rVar2.g()) < 0;
        }
        double dDoubleValue = rVar.f().doubleValue();
        double dDoubleValue2 = rVar2.f().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(r rVar, r rVar2) {
        if (rVar instanceof InterfaceC0198n) {
            rVar = new C0253v(rVar.g());
        }
        if (rVar2 instanceof InterfaceC0198n) {
            rVar2 = new C0253v(rVar2.g());
        }
        return (((rVar instanceof C0253v) && (rVar2 instanceof C0253v)) || !(Double.isNaN(rVar.f().doubleValue()) || Double.isNaN(rVar2.f().doubleValue()))) && !d(rVar2, rVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0274y
    public final r a(String str, R1 r1, List list) {
        boolean zC;
        boolean zC2;
        AbstractC0235s2.h(AbstractC0235s2.e(str).name(), 2, list);
        r rVarB = r1.b((r) list.get(0));
        r rVarB2 = r1.b((r) list.get(1));
        int iOrdinal = AbstractC0235s2.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zC2 = c(rVarB, rVarB2);
            } else if (iOrdinal == 42) {
                zC = d(rVarB, rVarB2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zC = d(rVarB2, rVarB);
                        break;
                    case 38:
                        zC = e(rVarB2, rVarB);
                        break;
                    case 39:
                        zC = AbstractC0235s2.l(rVarB, rVarB2);
                        break;
                    case 40:
                        zC2 = AbstractC0235s2.l(rVarB, rVarB2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                zC = e(rVarB, rVarB2);
            }
            zC = !zC2;
        } else {
            zC = c(rVarB, rVarB2);
        }
        return zC ? r.f1542f : r.f1543g;
    }
}
