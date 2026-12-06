package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class T2 {
    public static r a(C0222q2 c0222q2) {
        if (c0222q2 == null) {
            return r.f1537a;
        }
        int iM = c0222q2.M() - 1;
        if (iM == 1) {
            return c0222q2.L() ? new C0253v(c0222q2.G()) : r.f1544h;
        }
        if (iM == 2) {
            return c0222q2.K() ? new C0170j(Double.valueOf(c0222q2.D())) : new C0170j(null);
        }
        if (iM == 3) {
            return c0222q2.J() ? new C0149g(Boolean.valueOf(c0222q2.I())) : new C0149g(null);
        }
        if (iM != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listH = c0222q2.H();
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(a((C0222q2) it.next()));
        }
        return new C0232s(c0222q2.F(), arrayList);
    }

    public static r b(Object obj) {
        if (obj == null) {
            return r.f1538b;
        }
        if (obj instanceof String) {
            return new C0253v((String) obj);
        }
        if (obj instanceof Double) {
            return new C0170j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0170j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0170j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0149g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C0142f c0142f = new C0142f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c0142f.B(c0142f.t(), b(it.next()));
            }
            return c0142f;
        }
        C0205o c0205o = new C0205o();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            r rVarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c0205o.r((String) string, rVarB);
            }
        }
        return c0205o;
    }
}
