package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0105a2;
import com.google.android.gms.internal.measurement.C0113b2;
import com.google.android.gms.internal.measurement.C0121c2;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0105a2 f2459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BitSet f2460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitSet f2461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f2462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f2463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ C0293b f2464h;

    /* synthetic */ r4(C0293b c0293b, String str, V.D d2) {
        this.f2464h = c0293b;
        this.f2457a = str;
        this.f2458b = true;
        this.f2460d = new BitSet();
        this.f2461e = new BitSet();
        this.f2462f = new p000a.a();
        this.f2463g = new p000a.a();
    }

    final com.google.android.gms.internal.measurement.G1 a(int i2) {
        ArrayList arrayList;
        List listEmptyList;
        com.google.android.gms.internal.measurement.F1 f1E = com.google.android.gms.internal.measurement.G1.E();
        f1E.r(i2);
        f1E.t(this.f2458b);
        C0105a2 c0105a2 = this.f2459c;
        if (c0105a2 != null) {
            f1E.u(c0105a2);
        }
        com.google.android.gms.internal.measurement.Z1 z1I = C0105a2.I();
        z1I.s(d4.H(this.f2460d));
        z1I.u(d4.H(this.f2461e));
        Map map = this.f2462f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f2462f.keySet()) {
                int iIntValue = num.intValue();
                Long l2 = (Long) this.f2462f.get(num);
                if (l2 != null) {
                    com.google.android.gms.internal.measurement.H1 h1F = com.google.android.gms.internal.measurement.I1.F();
                    h1F.s(iIntValue);
                    h1F.r(l2.longValue());
                    arrayList2.add((com.google.android.gms.internal.measurement.I1) h1F.m());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            z1I.r(arrayList);
        }
        Map map2 = this.f2463g;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f2463g.keySet()) {
                C0113b2 c0113b2G = C0121c2.G();
                c0113b2G.s(num2.intValue());
                List list = (List) this.f2463g.get(num2);
                if (list != null) {
                    Collections.sort(list);
                    c0113b2G.r(list);
                }
                arrayList3.add((C0121c2) c0113b2G.m());
            }
            listEmptyList = arrayList3;
        }
        z1I.t(listEmptyList);
        f1E.s(z1I);
        return (com.google.android.gms.internal.measurement.G1) f1E.m();
    }

    final void c(u4 u4Var) {
        int iA = u4Var.a();
        Boolean bool = u4Var.f2521c;
        if (bool != null) {
            this.f2461e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = u4Var.f2522d;
        if (bool2 != null) {
            this.f2460d.set(iA, bool2.booleanValue());
        }
        if (u4Var.f2523e != null) {
            Map map = this.f2462f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l2 = (Long) map.get(numValueOf);
            long jLongValue = u4Var.f2523e.longValue() / 1000;
            if (l2 == null || jLongValue > l2.longValue()) {
                this.f2462f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (u4Var.f2524f != null) {
            Map map2 = this.f2463g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f2463g.put(numValueOf2, arrayList);
            }
            if (u4Var.c()) {
                arrayList.clear();
            }
            A5.c();
            C0323h c0323hZ = this.f2464h.f2160a.z();
            String str = this.f2457a;
            U0 u1 = V0.f1950Y;
            if (c0323hZ.B(str, u1) && u4Var.b()) {
                arrayList.clear();
            }
            A5.c();
            if (!this.f2464h.f2160a.z().B(this.f2457a, u1)) {
                arrayList.add(Long.valueOf(u4Var.f2524f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(u4Var.f2524f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* synthetic */ r4(C0293b c0293b, String str, C0105a2 c0105a2, BitSet bitSet, BitSet bitSet2, Map map, Map map2, V.D d2) {
        this.f2464h = c0293b;
        this.f2457a = str;
        this.f2460d = bitSet;
        this.f2461e = bitSet2;
        this.f2462f = map;
        this.f2463g = new p000a.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f2463g.put(num, arrayList);
        }
        this.f2458b = false;
        this.f2459c = c0105a2;
    }
}
