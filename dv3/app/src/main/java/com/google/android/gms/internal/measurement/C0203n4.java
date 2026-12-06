package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0203n4 extends C0205o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0118c f1465j;

    public C0203n4(C0118c c0118c) {
        this.f1465j = c0118c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.google.android.gms.internal.measurement.C0205o, com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        byte b2;
        switch (str) {
            case "getEventName":
                b2 = 0;
                break;
            case "getTimestamp":
                b2 = 3;
                break;
            case "getParamValue":
                b2 = 1;
                break;
            case "getParams":
                b2 = 2;
                break;
            case "setParamValue":
                b2 = 5;
                break;
            case "setEventName":
                b2 = 4;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            AbstractC0235s2.h("getEventName", 0, list);
            return new C0253v(this.f1465j.b().d());
        }
        if (b2 == 1) {
            AbstractC0235s2.h("getParamValue", 1, list);
            return T2.b(this.f1465j.b().c(r1.b((r) list.get(0)).g()));
        }
        if (b2 == 2) {
            AbstractC0235s2.h("getParams", 0, list);
            Map mapE = this.f1465j.b().e();
            C0205o c0205o = new C0205o();
            for (String str2 : mapE.keySet()) {
                c0205o.r(str2, T2.b(mapE.get(str2)));
            }
            return c0205o;
        }
        if (b2 == 3) {
            AbstractC0235s2.h("getTimestamp", 0, list);
            return new C0170j(Double.valueOf(this.f1465j.b().a()));
        }
        if (b2 != 4) {
            if (b2 != 5) {
                return super.l(str, r1, list);
            }
            AbstractC0235s2.h("setParamValue", 2, list);
            String strG = r1.b((r) list.get(0)).g();
            r rVarB = r1.b((r) list.get(1));
            this.f1465j.b().g(strG, AbstractC0235s2.f(rVarB));
            return rVarB;
        }
        AbstractC0235s2.h("setEventName", 1, list);
        r rVarB2 = r1.b((r) list.get(0));
        if (r.f1537a.equals(rVarB2) || r.f1538b.equals(rVarB2)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.f1465j.b().f(rVarB2.g());
        return new C0253v(rVarB2.g());
    }
}
