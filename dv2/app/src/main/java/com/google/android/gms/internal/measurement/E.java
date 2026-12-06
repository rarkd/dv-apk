package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {
    public static r a(String str, C0142f c0142f, R1 r1, List list) {
        String str2;
        byte b2;
        double dA;
        String strG;
        double d2;
        switch (str.hashCode()) {
            case -1776922004:
                str2 = "toString";
                b2 = str.equals(str2) ? (byte) 18 : (byte) -1;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str2 = "toString";
                    b2 = 0;
                } else {
                    str2 = "toString";
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    str2 = "toString";
                    b2 = 2;
                } else {
                    str2 = "toString";
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    b2 = 10;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    b2 = 17;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    str2 = "toString";
                    b2 = 3;
                } else {
                    str2 = "toString";
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b2 = 6;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    b2 = 19;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    b2 = 7;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    b2 = 8;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    b2 = 5;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    b2 = 9;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    b2 = 15;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    b2 = 16;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    str2 = "toString";
                    b2 = 1;
                } else {
                    str2 = "toString";
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b2 = 13;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b2 = 14;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b2 = 11;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b2 = 12;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b2 = 4;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            default:
                str2 = "toString";
                break;
        }
        AbstractC0177k abstractC0177k = null;
        switch (b2) {
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                r rVarD = c0142f.d();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        r rVarB = r1.b((r) it.next());
                        if (rVarB instanceof C0156h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        C0142f c0142f2 = (C0142f) rVarD;
                        int iT = c0142f2.t();
                        if (rVarB instanceof C0142f) {
                            C0142f c0142f3 = (C0142f) rVarB;
                            Iterator itW = c0142f3.w();
                            while (itW.hasNext()) {
                                Integer num = (Integer) itW.next();
                                c0142f2.B(num.intValue() + iT, c0142f3.u(num.intValue()));
                            }
                        } else {
                            c0142f2.B(iT, rVarB);
                        }
                    }
                }
                return rVarD;
            case 1:
                AbstractC0235s2.h("every", 1, list);
                r rVarB2 = r1.b((r) list.get(0));
                if (!(rVarB2 instanceof C0219q)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0142f.t() != 0 && b(c0142f, r1, (C0219q) rVarB2, Boolean.FALSE, Boolean.TRUE).t() != c0142f.t()) {
                    return r.f1543g;
                }
                return r.f1542f;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                AbstractC0235s2.h("filter", 1, list);
                r rVarB3 = r1.b((r) list.get(0));
                if (!(rVarB3 instanceof C0219q)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0142f.s() == 0) {
                    return new C0142f();
                }
                r rVarD2 = c0142f.d();
                C0142f c0142fB = b(c0142f, r1, (C0219q) rVarB3, null, Boolean.TRUE);
                C0142f c0142f4 = new C0142f();
                Iterator itW2 = c0142fB.w();
                while (itW2.hasNext()) {
                    c0142f4.B(c0142f4.t(), ((C0142f) rVarD2).u(((Integer) itW2.next()).intValue()));
                }
                return c0142f4;
            case 3:
                AbstractC0235s2.h("forEach", 1, list);
                r rVarB4 = r1.b((r) list.get(0));
                if (!(rVarB4 instanceof C0219q)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0142f.s() == 0) {
                    return r.f1537a;
                }
                b(c0142f, r1, (C0219q) rVarB4, null, null);
                return r.f1537a;
            case Platform.INFO /* 4 */:
                AbstractC0235s2.j("indexOf", 2, list);
                r rVarB5 = r.f1537a;
                if (!list.isEmpty()) {
                    rVarB5 = r1.b((r) list.get(0));
                }
                if (list.size() > 1) {
                    dA = AbstractC0235s2.a(r1.b((r) list.get(1)).f().doubleValue());
                    if (dA >= c0142f.t()) {
                        return new C0170j(Double.valueOf(-1.0d));
                    }
                    if (dA < 0.0d) {
                        dA += (double) c0142f.t();
                    }
                } else {
                    dA = 0.0d;
                }
                Iterator itW3 = c0142f.w();
                while (itW3.hasNext()) {
                    int iIntValue = ((Integer) itW3.next()).intValue();
                    double d3 = iIntValue;
                    if (d3 >= dA && AbstractC0235s2.l(c0142f.u(iIntValue), rVarB5)) {
                        return new C0170j(Double.valueOf(d3));
                    }
                }
                return new C0170j(Double.valueOf(-1.0d));
            case Platform.WARN /* 5 */:
                AbstractC0235s2.j("join", 1, list);
                if (c0142f.t() == 0) {
                    return r.f1544h;
                }
                if (list.isEmpty()) {
                    strG = ",";
                } else {
                    r rVarB6 = r1.b((r) list.get(0));
                    strG = ((rVarB6 instanceof C0212p) || (rVarB6 instanceof C0260w)) ? "" : rVarB6.g();
                }
                return new C0253v(c0142f.v(strG));
            case 6:
                AbstractC0235s2.j("lastIndexOf", 2, list);
                r rVarB7 = r.f1537a;
                if (!list.isEmpty()) {
                    rVarB7 = r1.b((r) list.get(0));
                }
                double dT = c0142f.t() - 1;
                if (list.size() > 1) {
                    r rVarB8 = r1.b((r) list.get(1));
                    dT = Double.isNaN(rVarB8.f().doubleValue()) ? c0142f.t() - 1 : AbstractC0235s2.a(rVarB8.f().doubleValue());
                    d2 = 0.0d;
                    if (dT < 0.0d) {
                        dT += (double) c0142f.t();
                    }
                } else {
                    d2 = 0.0d;
                }
                if (dT < d2) {
                    return new C0170j(Double.valueOf(-1.0d));
                }
                for (int iMin = (int) Math.min(c0142f.t(), dT); iMin >= 0; iMin--) {
                    if (c0142f.C(iMin) && AbstractC0235s2.l(c0142f.u(iMin), rVarB7)) {
                        return new C0170j(Double.valueOf(iMin));
                    }
                }
                return new C0170j(Double.valueOf(-1.0d));
            case 7:
                AbstractC0235s2.h("map", 1, list);
                r rVarB9 = r1.b((r) list.get(0));
                if (rVarB9 instanceof C0219q) {
                    return c0142f.t() == 0 ? new C0142f() : b(c0142f, r1, (C0219q) rVarB9, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 8:
                AbstractC0235s2.h("pop", 0, list);
                int iT2 = c0142f.t();
                if (iT2 == 0) {
                    return r.f1537a;
                }
                int i2 = iT2 - 1;
                r rVarU = c0142f.u(i2);
                c0142f.A(i2);
                return rVarU;
            case 9:
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c0142f.B(c0142f.t(), r1.b((r) it2.next()));
                    }
                }
                return new C0170j(Double.valueOf(c0142f.t()));
            case 10:
                return c(c0142f, r1, list, true);
            case 11:
                return c(c0142f, r1, list, false);
            case 12:
                AbstractC0235s2.h("reverse", 0, list);
                int iT3 = c0142f.t();
                if (iT3 != 0) {
                    for (int i3 = 0; i3 < iT3 / 2; i3++) {
                        if (c0142f.C(i3)) {
                            r rVarU2 = c0142f.u(i3);
                            c0142f.B(i3, null);
                            int i4 = (iT3 - 1) - i3;
                            if (c0142f.C(i4)) {
                                c0142f.B(i3, c0142f.u(i4));
                            }
                            c0142f.B(i4, rVarU2);
                        }
                    }
                }
                return c0142f;
            case 13:
                AbstractC0235s2.h("shift", 0, list);
                if (c0142f.t() == 0) {
                    return r.f1537a;
                }
                r rVarU3 = c0142f.u(0);
                c0142f.A(0);
                return rVarU3;
            case 14:
                AbstractC0235s2.j("slice", 2, list);
                if (list.isEmpty()) {
                    return c0142f.d();
                }
                double dT2 = c0142f.t();
                double dA2 = AbstractC0235s2.a(r1.b((r) list.get(0)).f().doubleValue());
                double dMax = dA2 < 0.0d ? Math.max(dA2 + dT2, 0.0d) : Math.min(dA2, dT2);
                if (list.size() == 2) {
                    double dA3 = AbstractC0235s2.a(r1.b((r) list.get(1)).f().doubleValue());
                    dT2 = dA3 < 0.0d ? Math.max(dT2 + dA3, 0.0d) : Math.min(dT2, dA3);
                }
                C0142f c0142f5 = new C0142f();
                for (int i5 = (int) dMax; i5 < dT2; i5++) {
                    c0142f5.B(c0142f5.t(), c0142f.u(i5));
                }
                return c0142f5;
            case 15:
                AbstractC0235s2.h("some", 1, list);
                r rVarB10 = r1.b((r) list.get(0));
                if (!(rVarB10 instanceof AbstractC0177k)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0142f.t() == 0) {
                    return r.f1543g;
                }
                AbstractC0177k abstractC0177k2 = (AbstractC0177k) rVarB10;
                Iterator itW4 = c0142f.w();
                while (itW4.hasNext()) {
                    int iIntValue2 = ((Integer) itW4.next()).intValue();
                    if (c0142f.C(iIntValue2) && abstractC0177k2.a(r1, Arrays.asList(c0142f.u(iIntValue2), new C0170j(Double.valueOf(iIntValue2)), c0142f)).k().booleanValue()) {
                        return r.f1542f;
                    }
                }
                return r.f1543g;
            case 16:
                AbstractC0235s2.j("sort", 1, list);
                if (c0142f.t() >= 2) {
                    List listX = c0142f.x();
                    if (!list.isEmpty()) {
                        r rVarB11 = r1.b((r) list.get(0));
                        if (!(rVarB11 instanceof AbstractC0177k)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        abstractC0177k = (AbstractC0177k) rVarB11;
                    }
                    Collections.sort(listX, new D(abstractC0177k, r1));
                    c0142f.y();
                    Iterator it3 = listX.iterator();
                    int i6 = 0;
                    while (it3.hasNext()) {
                        c0142f.B(i6, (r) it3.next());
                        i6++;
                    }
                }
                return c0142f;
            case 17:
                if (list.isEmpty()) {
                    return new C0142f();
                }
                int iA = (int) AbstractC0235s2.a(r1.b((r) list.get(0)).f().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + c0142f.t());
                } else if (iA > c0142f.t()) {
                    iA = c0142f.t();
                }
                int iT4 = c0142f.t();
                C0142f c0142f6 = new C0142f();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) AbstractC0235s2.a(r1.b((r) list.get(1)).f().doubleValue()));
                    if (iMax > 0) {
                        for (int i7 = iA; i7 < Math.min(iT4, iA + iMax); i7++) {
                            c0142f6.B(c0142f6.t(), c0142f.u(iA));
                            c0142f.A(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i8 = 2; i8 < list.size(); i8++) {
                            r rVarB12 = r1.b((r) list.get(i8));
                            if (rVarB12 instanceof C0156h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            c0142f.z((iA + i8) - 2, rVarB12);
                        }
                    }
                } else {
                    while (iA < iT4) {
                        c0142f6.B(c0142f6.t(), c0142f.u(iA));
                        c0142f.B(iA, null);
                        iA++;
                    }
                }
                return c0142f6;
            case 18:
                AbstractC0235s2.h(str2, 0, list);
                return new C0253v(c0142f.v(","));
            case 19:
                if (!list.isEmpty()) {
                    C0142f c0142f7 = new C0142f();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        r rVarB13 = r1.b((r) it4.next());
                        if (rVarB13 instanceof C0156h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        c0142f7.B(c0142f7.t(), rVarB13);
                    }
                    int iT5 = c0142f7.t();
                    Iterator itW5 = c0142f.w();
                    while (itW5.hasNext()) {
                        Integer num2 = (Integer) itW5.next();
                        c0142f7.B(num2.intValue() + iT5, c0142f.u(num2.intValue()));
                    }
                    c0142f.y();
                    Iterator itW6 = c0142f7.w();
                    while (itW6.hasNext()) {
                        Integer num3 = (Integer) itW6.next();
                        c0142f.B(num3.intValue(), c0142f7.u(num3.intValue()));
                    }
                }
                return new C0170j(Double.valueOf(c0142f.t()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static C0142f b(C0142f c0142f, R1 r1, AbstractC0177k abstractC0177k, Boolean bool, Boolean bool2) {
        C0142f c0142f2 = new C0142f();
        Iterator itW = c0142f.w();
        while (itW.hasNext()) {
            int iIntValue = ((Integer) itW.next()).intValue();
            if (c0142f.C(iIntValue)) {
                r rVarA = abstractC0177k.a(r1, Arrays.asList(c0142f.u(iIntValue), new C0170j(Double.valueOf(iIntValue)), c0142f));
                if (rVarA.k().equals(bool)) {
                    return c0142f2;
                }
                if (bool2 == null || rVarA.k().equals(bool2)) {
                    c0142f2.B(iIntValue, rVarA);
                }
            }
        }
        return c0142f2;
    }

    private static r c(C0142f c0142f, R1 r1, List list, boolean z2) {
        r rVarA;
        AbstractC0235s2.i("reduce", 1, list);
        AbstractC0235s2.j("reduce", 2, list);
        r rVarB = r1.b((r) list.get(0));
        if (!(rVarB instanceof AbstractC0177k)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            rVarA = r1.b((r) list.get(1));
            if (rVarA instanceof C0156h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c0142f.t() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            rVarA = null;
        }
        AbstractC0177k abstractC0177k = (AbstractC0177k) rVarB;
        int iT = c0142f.t();
        int i2 = z2 ? 0 : iT - 1;
        int i3 = z2 ? iT - 1 : 0;
        int i4 = true == z2 ? 1 : -1;
        if (rVarA == null) {
            rVarA = c0142f.u(i2);
            i2 += i4;
        }
        while ((i3 - i2) * i4 >= 0) {
            if (c0142f.C(i2)) {
                rVarA = abstractC0177k.a(r1, Arrays.asList(rVarA, c0142f.u(i2), new C0170j(Double.valueOf(i2)), c0142f));
                if (rVarA instanceof C0156h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i2 += i4;
            } else {
                i2 += i4;
            }
        }
        return rVarA;
    }
}
