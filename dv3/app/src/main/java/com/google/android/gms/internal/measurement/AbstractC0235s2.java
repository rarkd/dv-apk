package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0235s2 {
    public static double a(double d2) {
        if (Double.isNaN(d2)) {
            return 0.0d;
        }
        if (Double.isInfinite(d2) || d2 == 0.0d || d2 == 0.0d) {
            return d2;
        }
        return ((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2));
    }

    public static int b(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2) || d2 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2))) % 4.294967296E9d);
    }

    public static int c(R1 r1) {
        int iB = b(r1.d("runtime.counter").f().doubleValue() + 1.0d);
        if (iB > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        r1.g("runtime.counter", new C0170j(Double.valueOf(iB)));
        return iB;
    }

    public static long d(double d2) {
        return ((long) b(d2)) & 4294967295L;
    }

    public static O e(String str) {
        O oA = null;
        if (str != null && !str.isEmpty()) {
            oA = O.a(Integer.parseInt(str));
        }
        if (oA != null) {
            return oA;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object f(r rVar) {
        if (r.f1538b.equals(rVar)) {
            return null;
        }
        if (r.f1537a.equals(rVar)) {
            return "";
        }
        if (rVar instanceof C0205o) {
            return g((C0205o) rVar);
        }
        if (!(rVar instanceof C0142f)) {
            return !rVar.f().isNaN() ? rVar.f() : rVar.g();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C0142f) rVar).iterator();
        while (it.hasNext()) {
            Object objF = f((r) it.next());
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        return arrayList;
    }

    public static Map g(C0205o c0205o) {
        HashMap map = new HashMap();
        for (String str : c0205o.a()) {
            Object objF = f(c0205o.p(str));
            if (objF != null) {
                map.put(str, objF);
            }
        }
        return map;
    }

    public static void h(String str, int i2, List list) {
        if (list.size() != i2) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i2), Integer.valueOf(list.size())));
        }
    }

    public static void i(String str, int i2, List list) {
        if (list.size() < i2) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i2), Integer.valueOf(list.size())));
        }
    }

    public static void j(String str, int i2, List list) {
        if (list.size() > i2) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i2), Integer.valueOf(list.size())));
        }
    }

    public static boolean k(r rVar) {
        if (rVar == null) {
            return false;
        }
        Double dF = rVar.f();
        return !dF.isNaN() && dF.doubleValue() >= 0.0d && dF.equals(Double.valueOf(Math.floor(dF.doubleValue())));
    }

    public static boolean l(r rVar, r rVar2) {
        if (!rVar.getClass().equals(rVar2.getClass())) {
            return false;
        }
        if ((rVar instanceof C0260w) || (rVar instanceof C0212p)) {
            return true;
        }
        if (rVar instanceof C0170j) {
            if (Double.isNaN(rVar.f().doubleValue()) || Double.isNaN(rVar2.f().doubleValue())) {
                return false;
            }
            return rVar.f().equals(rVar2.f());
        }
        if (rVar instanceof C0253v) {
            return rVar.g().equals(rVar2.g());
        }
        if (rVar instanceof C0149g) {
            return rVar.k().equals(rVar2.k());
        }
        return rVar == rVar2;
    }
}
