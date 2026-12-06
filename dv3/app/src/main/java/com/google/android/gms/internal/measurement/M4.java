package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
abstract class M4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f1110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Q4 f1111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Q4 f1112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Q4 f1113d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f1110a = cls;
        f1111b = C(false);
        f1112c = C(true);
        f1113d = new S4();
    }

    static int A(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (G3.a(i2 << 3) + 1);
    }

    static void B(C0251u4 c0251u4, Object obj, Object obj2, long j2) {
        AbstractC0108a5.x(obj, j2, C0251u4.b(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2)));
    }

    private static Q4 C(boolean z2) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (Q4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z2));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int D(List list) {
        return list.size();
    }

    static int E(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = size * G3.C(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += G3.x((AbstractC0278y3) list.get(i3));
        }
        return iC;
    }

    static int F(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * G3.C(i2));
    }

    static int G(List list) {
        int iZ;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof W3) {
            W3 w3 = (W3) list;
            iZ = 0;
            while (i2 < size) {
                iZ += G3.z(w3.g(i2));
                i2++;
            }
        } else {
            iZ = 0;
            while (i2 < size) {
                iZ += G3.z(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return iZ;
    }

    static int H(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (G3.a(i2 << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (G3.a(i2 << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i2, List list, K4 k4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iY += G3.y(i2, (InterfaceC0286z4) list.get(i3), k4);
        }
        return iY;
    }

    static int M(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * G3.C(i2));
    }

    static int N(List list) {
        int iZ;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof W3) {
            W3 w3 = (W3) list;
            iZ = 0;
            while (i2 < size) {
                iZ += G3.z(w3.g(i2));
                i2++;
            }
        } else {
            iZ = 0;
            while (i2 < size) {
                iZ += G3.z(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return iZ;
    }

    static int O(int i2, List list, boolean z2) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * G3.C(i2));
    }

    static int P(List list) {
        int iB;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0217p4) {
            C0217p4 c0217p4 = (C0217p4) list;
            iB = 0;
            while (i2 < size) {
                iB += G3.b(c0217p4.a(i2));
                i2++;
            }
        } else {
            iB = 0;
            while (i2 < size) {
                iB += G3.b(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return iB;
    }

    static int Q(int i2, Object obj, K4 k4) {
        return G3.a(i2 << 3) + G3.A((InterfaceC0286z4) obj, k4);
    }

    static int R(int i2, List list, K4 k4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = G3.C(i2) * size;
        for (int i3 = 0; i3 < size; i3++) {
            iC += G3.A((InterfaceC0286z4) list.get(i3), k4);
        }
        return iC;
    }

    static int S(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * G3.C(i2));
    }

    static int T(List list) {
        int iA;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof W3) {
            W3 w3 = (W3) list;
            iA = 0;
            while (i2 < size) {
                int iG = w3.g(i2);
                iA += G3.a((iG >> 31) ^ (iG + iG));
                i2++;
            }
        } else {
            iA = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iA += G3.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
        }
        return iA;
    }

    static int U(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * G3.C(i2));
    }

    static int V(List list) {
        int iB;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0217p4) {
            C0217p4 c0217p4 = (C0217p4) list;
            iB = 0;
            while (i2 < size) {
                long jA = c0217p4.a(i2);
                iB += G3.b((jA >> 63) ^ (jA + jA));
                i2++;
            }
        } else {
            iB = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iB += G3.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
        }
        return iB;
    }

    static int W(int i2, List list) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int iC = G3.C(i2) * size;
        if (list instanceof InterfaceC0161h4) {
            InterfaceC0161h4 interfaceC0161h4 = (InterfaceC0161h4) list;
            while (i3 < size) {
                Object objQ = interfaceC0161h4.q(i3);
                iC += objQ instanceof AbstractC0278y3 ? G3.x((AbstractC0278y3) objQ) : G3.B((String) objQ);
                i3++;
            }
        } else {
            while (i3 < size) {
                Object obj = list.get(i3);
                iC += obj instanceof AbstractC0278y3 ? G3.x((AbstractC0278y3) obj) : G3.B((String) obj);
                i3++;
            }
        }
        return iC;
    }

    static int X(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * G3.C(i2));
    }

    static int Y(List list) {
        int iA;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof W3) {
            W3 w3 = (W3) list;
            iA = 0;
            while (i2 < size) {
                iA += G3.a(w3.g(i2));
                i2++;
            }
        } else {
            iA = 0;
            while (i2 < size) {
                iA += G3.a(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return iA;
    }

    static int Z(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * G3.C(i2));
    }

    public static Q4 a() {
        return f1112c;
    }

    static int a0(List list) {
        int iB;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0217p4) {
            C0217p4 c0217p4 = (C0217p4) list;
            iB = 0;
            while (i2 < size) {
                iB += G3.b(c0217p4.a(i2));
                i2++;
            }
        } else {
            iB = 0;
            while (i2 < size) {
                iB += G3.b(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return iB;
    }

    public static Q4 b() {
        return f1113d;
    }

    public static Q4 b0() {
        return f1111b;
    }

    static Object c(Object obj, int i2, List list, Y3 y3, Object obj2, Q4 q4) {
        Object objD = null;
        if (y3 == null) {
            return null;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                Integer num = (Integer) list.get(i4);
                int iIntValue = num.intValue();
                if (y3.a(iIntValue)) {
                    if (i4 != i3) {
                        list.set(i3, num);
                    }
                    i3++;
                } else {
                    objD = d(obj, i2, iIntValue, objD, q4);
                }
            }
            if (i3 != size) {
                list.subList(i3, size).clear();
                return objD;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!y3.a(iIntValue2)) {
                    objD = d(obj, i2, iIntValue2, objD, q4);
                    it.remove();
                }
            }
        }
        return objD;
    }

    static Object d(Object obj, int i2, int i3, Object obj2, Q4 q4) {
        if (obj2 == null) {
            obj2 = q4.c(obj);
        }
        q4.f(obj2, i2, i3);
        return obj2;
    }

    static void e(L3 l3, Object obj, Object obj2) {
        l3.a(obj2);
        throw null;
    }

    static void f(Q4 q4, Object obj, Object obj2) {
        q4.h(obj, q4.e(q4.d(obj), q4.d(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!V3.class.isAssignableFrom(cls) && (cls2 = f1110a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.a(i2, list, z2);
    }

    public static void i(int i2, List list, InterfaceC0162h5 interfaceC0162h5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.j(i2, list);
    }

    public static void j(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.e(i2, list, z2);
    }

    public static void k(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.B(i2, list, z2);
    }

    public static void l(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.m(i2, list, z2);
    }

    public static void m(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.n(i2, list, z2);
    }

    public static void n(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.q(i2, list, z2);
    }

    public static void o(int i2, List list, InterfaceC0162h5 interfaceC0162h5, K4 k4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((H3) interfaceC0162h5).l(i2, list.get(i3), k4);
        }
    }

    public static void p(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.u(i2, list, z2);
    }

    public static void q(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.y(i2, list, z2);
    }

    public static void r(int i2, List list, InterfaceC0162h5 interfaceC0162h5, K4 k4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((H3) interfaceC0162h5).x(i2, list.get(i3), k4);
        }
    }

    public static void s(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.d(i2, list, z2);
    }

    public static void t(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.h(i2, list, z2);
    }

    public static void u(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.t(i2, list, z2);
    }

    public static void v(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.w(i2, list, z2);
    }

    public static void w(int i2, List list, InterfaceC0162h5 interfaceC0162h5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.b(i2, list);
    }

    public static void x(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.k(i2, list, z2);
    }

    public static void y(int i2, List list, InterfaceC0162h5 interfaceC0162h5, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0162h5.D(i2, list, z2);
    }

    static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
