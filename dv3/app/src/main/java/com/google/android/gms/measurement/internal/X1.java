package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;
import V.EnumC0078a;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C0129d2;
import com.google.android.gms.internal.measurement.C0137e2;
import com.google.android.gms.internal.measurement.g6;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class X1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0392v f2038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2040c;

    X1(BinderC0301c2 binderC0301c2, C0392v c0392v, String str) {
        this.f2040c = binderC0301c2;
        this.f2038a = c0392v;
        this.f2039b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        g4 g4Var;
        String str;
        r rVarC;
        long j2;
        String str2;
        byte[] bArr;
        b4 b4Var;
        this.f2040c.f2136a.b();
        O2 o2D0 = this.f2040c.f2136a.d0();
        C0392v c0392v = this.f2038a;
        String str3 = this.f2039b;
        o2D0.h();
        K1.t();
        AbstractC0066n.i(c0392v);
        AbstractC0066n.e(str3);
        if (!o2D0.f2160a.z().B(str3, V0.f1946U)) {
            o2D0.f2160a.f().q().b("Generating ScionPayload disabled. packageName", str3);
            return new byte[0];
        }
        if (!"_iap".equals(c0392v.f2525i) && !"_iapx".equals(c0392v.f2525i)) {
            o2D0.f2160a.f().q().c("Generating a payload for this event is not available. package_name, event_name", str3, c0392v.f2525i);
            return null;
        }
        com.google.android.gms.internal.measurement.S1 s1D = com.google.android.gms.internal.measurement.T1.D();
        o2D0.f1885b.W().e0();
        try {
            C0356n2 c0356n2R = o2D0.f1885b.W().R(str3);
            if (c0356n2R == null) {
                o2D0.f2160a.f().q().b("Log and bundle not available. package_name", str3);
                bArr = new byte[0];
                b4Var = o2D0.f1885b;
            } else {
                if (c0356n2R.J()) {
                    com.google.android.gms.internal.measurement.U1 u1O1 = com.google.android.gms.internal.measurement.V1.O1();
                    u1O1.V(1);
                    u1O1.Q("android");
                    if (!TextUtils.isEmpty(c0356n2R.d0())) {
                        u1O1.u(c0356n2R.d0());
                    }
                    if (!TextUtils.isEmpty(c0356n2R.f0())) {
                        u1O1.w((String) AbstractC0066n.i(c0356n2R.f0()));
                    }
                    if (!TextUtils.isEmpty(c0356n2R.g0())) {
                        u1O1.x((String) AbstractC0066n.i(c0356n2R.g0()));
                    }
                    if (c0356n2R.L() != -2147483648L) {
                        u1O1.y((int) c0356n2R.L());
                    }
                    u1O1.M(c0356n2R.W());
                    u1O1.G(c0356n2R.U());
                    String strI0 = c0356n2R.i0();
                    String strB0 = c0356n2R.b0();
                    if (!TextUtils.isEmpty(strI0)) {
                        u1O1.L(strI0);
                    } else if (!TextUtils.isEmpty(strB0)) {
                        u1O1.t(strB0);
                    }
                    C0079b c0079bV = o2D0.f1885b.V(str3);
                    u1O1.D(c0356n2R.T());
                    if (o2D0.f2160a.o() && o2D0.f2160a.z().C(u1O1.h0()) && c0079bV.i(EnumC0078a.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        u1O1.F(null);
                    }
                    u1O1.C(c0079bV.h());
                    if (c0079bV.i(EnumC0078a.AD_STORAGE) && c0356n2R.I()) {
                        Pair pairN = o2D0.f1885b.e0().n(c0356n2R.d0(), c0079bV);
                        if (c0356n2R.I() && !TextUtils.isEmpty((CharSequence) pairN.first)) {
                            try {
                                u1O1.W(O2.b((String) pairN.first, Long.toString(c0392v.f2528l)));
                                Object obj = pairN.second;
                                if (obj != null) {
                                    u1O1.O(((Boolean) obj).booleanValue());
                                }
                            } catch (SecurityException e2) {
                                o2D0.f2160a.f().q().b("Resettable device id encryption failed", e2.getMessage());
                                bArr = new byte[0];
                                b4Var = o2D0.f1885b;
                            }
                        }
                    }
                    o2D0.f2160a.A().k();
                    u1O1.E(Build.MODEL);
                    o2D0.f2160a.A().k();
                    u1O1.P(Build.VERSION.RELEASE);
                    u1O1.b0((int) o2D0.f2160a.A().p());
                    u1O1.f0(o2D0.f2160a.A().q());
                    try {
                        if (c0079bV.i(EnumC0078a.ANALYTICS_STORAGE) && c0356n2R.e0() != null) {
                            u1O1.v(O2.b((String) AbstractC0066n.i(c0356n2R.e0()), Long.toString(c0392v.f2528l)));
                        }
                        if (!TextUtils.isEmpty(c0356n2R.h0())) {
                            u1O1.K((String) AbstractC0066n.i(c0356n2R.h0()));
                        }
                        String strD0 = c0356n2R.d0();
                        List listC0 = o2D0.f1885b.W().c0(strD0);
                        Iterator it = listC0.iterator();
                        do {
                            if (!it.hasNext()) {
                                g4Var = null;
                                break;
                            }
                            g4Var = (g4) it.next();
                        } while (!"_lte".equals(g4Var.f2203c));
                        if (g4Var == null || g4Var.f2205e == null) {
                            g4 g4Var2 = new g4(strD0, "auto", "_lte", o2D0.f2160a.a().a(), 0L);
                            listC0.add(g4Var2);
                            o2D0.f1885b.W().x(g4Var2);
                        }
                        d4 d4VarG0 = o2D0.f1885b.g0();
                        d4VarG0.f2160a.f().v().a("Checking account type status for ad personalization signals");
                        if (d4VarG0.f2160a.A().s()) {
                            String strD1 = c0356n2R.d0();
                            AbstractC0066n.i(strD1);
                            if (c0356n2R.I() && d4VarG0.f1885b.a0().B(strD1)) {
                                d4VarG0.f2160a.f().q().a("Turning off ad personalization due to account type");
                                Iterator it2 = listC0.iterator();
                                while (it2.hasNext()) {
                                    if ("_npa".equals(((g4) it2.next()).f2203c)) {
                                        it2.remove();
                                        break;
                                    }
                                }
                                listC0.add(new g4(strD1, "auto", "_npa", d4VarG0.f2160a.a().a(), 1L));
                            }
                        }
                        C0137e2[] c0137e2Arr = new C0137e2[listC0.size()];
                        for (int i2 = 0; i2 < listC0.size(); i2++) {
                            C0129d2 c0129d2G = C0137e2.G();
                            c0129d2G.w(((g4) listC0.get(i2)).f2203c);
                            c0129d2G.x(((g4) listC0.get(i2)).f2204d);
                            o2D0.f1885b.g0().K(c0129d2G, ((g4) listC0.get(i2)).f2205e);
                            c0137e2Arr[i2] = (C0137e2) c0129d2G.m();
                        }
                        u1O1.u0(Arrays.asList(c0137e2Arr));
                        C0325h1 c0325h1B = C0325h1.b(c0392v);
                        o2D0.f2160a.N().z(c0325h1B.f2213d, o2D0.f1885b.W().Q(str3));
                        o2D0.f2160a.N().A(c0325h1B, o2D0.f2160a.z().n(str3));
                        Bundle bundle = c0325h1B.f2213d;
                        bundle.putLong("_c", 1L);
                        o2D0.f2160a.f().q().a("Marking in-app purchase as real-time");
                        bundle.putLong("_r", 1L);
                        bundle.putString("_o", c0392v.f2527k);
                        if (o2D0.f2160a.N().T(u1O1.h0())) {
                            o2D0.f2160a.N().C(bundle, "_dbg", 1L);
                            o2D0.f2160a.N().C(bundle, "_r", 1L);
                        }
                        r rVarV = o2D0.f1885b.W().V(str3, c0392v.f2525i);
                        if (rVarV == null) {
                            str = null;
                            rVarC = new r(str3, c0392v.f2525i, 0L, 0L, 0L, c0392v.f2528l, 0L, null, null, null, null);
                            j2 = 0;
                        } else {
                            str = null;
                            long j3 = rVarV.f2441f;
                            rVarC = rVarV.c(c0392v.f2528l);
                            j2 = j3;
                        }
                        o2D0.f1885b.W().q(rVarC);
                        C0368q c0368q = new C0368q(o2D0.f2160a, c0392v.f2527k, str3, c0392v.f2525i, c0392v.f2528l, j2, bundle);
                        com.google.android.gms.internal.measurement.J1 j1H = com.google.android.gms.internal.measurement.K1.H();
                        j1H.D(c0368q.f2419d);
                        j1H.z(c0368q.f2417b);
                        j1H.C(c0368q.f2420e);
                        C0377s c0377s = new C0377s(c0368q.f2421f);
                        while (c0377s.hasNext()) {
                            String next = c0377s.next();
                            com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
                            n1H.A(next);
                            Object objL = c0368q.f2421f.l(next);
                            if (objL != null) {
                                o2D0.f1885b.g0().J(n1H, objL);
                                j1H.v(n1H);
                            }
                        }
                        u1O1.v0(j1H);
                        com.google.android.gms.internal.measurement.W1 w1D = com.google.android.gms.internal.measurement.Y1.D();
                        com.google.android.gms.internal.measurement.L1 l1D = com.google.android.gms.internal.measurement.M1.D();
                        l1D.r(rVarC.f2438c);
                        l1D.s(c0392v.f2525i);
                        w1D.r(l1D);
                        u1O1.S(w1D);
                        u1O1.q0(o2D0.f1885b.T().m(c0356n2R.d0(), Collections.emptyList(), u1O1.l0(), Long.valueOf(j1H.t()), Long.valueOf(j1H.t())));
                        if (j1H.H()) {
                            u1O1.a0(j1H.t());
                            u1O1.H(j1H.t());
                        }
                        long jX = c0356n2R.X();
                        if (jX != 0) {
                            u1O1.T(jX);
                        }
                        long jZ = c0356n2R.Z();
                        if (jZ != 0) {
                            u1O1.U(jZ);
                        } else if (jX != 0) {
                            u1O1.U(jX);
                        }
                        String strB = c0356n2R.b();
                        g6.c();
                        if (o2D0.f2160a.z().B(str, V0.f1979n0)) {
                            str2 = str3;
                            if (o2D0.f2160a.z().B(str2, V0.f1983p0) && strB != null) {
                                u1O1.Z(strB);
                            }
                        } else {
                            str2 = str3;
                        }
                        c0356n2R.e();
                        u1O1.z((int) c0356n2R.Y());
                        o2D0.f2160a.z().q();
                        u1O1.d0(74029L);
                        u1O1.c0(o2D0.f2160a.a().a());
                        u1O1.Y(true);
                        if (o2D0.f2160a.z().B(str, V0.f1991t0)) {
                            o2D0.f1885b.h(u1O1.h0(), u1O1);
                        }
                        s1D.r(u1O1);
                        c0356n2R.C(u1O1.o0());
                        c0356n2R.z(u1O1.n0());
                        o2D0.f1885b.W().p(c0356n2R);
                        o2D0.f1885b.W().o();
                        o2D0.f1885b.W().f0();
                        try {
                            return o2D0.f1885b.g0().O(((com.google.android.gms.internal.measurement.T1) s1D.m()).j());
                        } catch (IOException e3) {
                            o2D0.f2160a.f().r().c("Data loss. Failed to bundle and serialize. appId", C0320g1.z(str2), e3);
                            return str;
                        }
                    } catch (SecurityException e4) {
                        o2D0.f2160a.f().q().b("app instance id encryption failed", e4.getMessage());
                        byte[] bArr2 = new byte[0];
                        o2D0.f1885b.W().f0();
                        return bArr2;
                    }
                }
                o2D0.f2160a.f().q().b("Log and bundle disabled. package_name", str3);
                bArr = new byte[0];
                b4Var = o2D0.f1885b;
            }
            b4Var.W().f0();
            return bArr;
        } catch (Throwable th) {
            o2D0.f1885b.W().f0();
            throw th;
        }
    }
}
