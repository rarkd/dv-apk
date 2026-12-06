package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class H3 implements InterfaceC0162h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3 f1057a;

    private H3(G3 g3) {
        AbstractC0123c4.f(g3, "output");
        this.f1057a = g3;
        g3.f1051a = this;
    }

    public static H3 K(G3 g3) {
        H3 h3 = g3.f1051a;
        return h3 != null ? h3 : new H3(g3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void A(int i2, int i3) {
        this.f1057a.k(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void B(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.o(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iZ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZ += G3.z(((Integer) list.get(i4)).intValue());
        }
        this.f1057a.u(iZ);
        while (i3 < list.size()) {
            this.f1057a.p(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void C(int i2, boolean z2) {
        this.f1057a.i(i2, z2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void D(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.v(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iB = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iB += G3.b(((Long) list.get(i4)).longValue());
        }
        this.f1057a.u(iB);
        while (i3 < list.size()) {
            this.f1057a.w(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void E(int i2, int i3) {
        this.f1057a.t(i2, (i3 >> 31) ^ (i3 + i3));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void F(int i2, String str) {
        this.f1057a.r(i2, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void G(int i2, long j2) {
        this.f1057a.v(i2, (j2 >> 63) ^ (j2 + j2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void H(int i2) {
        this.f1057a.s(i2, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void I(int i2, long j2) {
        this.f1057a.v(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void J(int i2, int i3) {
        this.f1057a.o(i2, i3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void a(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.i(i2, ((Boolean) list.get(i3)).booleanValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).booleanValue();
            i4++;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.h(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void b(int i2, List list) {
        int i3 = 0;
        if (!(list instanceof InterfaceC0161h4)) {
            while (i3 < list.size()) {
                this.f1057a.r(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        InterfaceC0161h4 interfaceC0161h4 = (InterfaceC0161h4) list;
        while (i3 < list.size()) {
            Object objQ = interfaceC0161h4.q(i3);
            if (objQ instanceof String) {
                this.f1057a.r(i2, (String) objQ);
            } else {
                this.f1057a.j(i2, (AbstractC0278y3) objQ);
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void c(int i2, long j2) {
        this.f1057a.m(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void d(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.k(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).intValue();
            i4 += 4;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.l(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void e(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.m(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Double) list.get(i5)).doubleValue();
            i4 += 8;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.n(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void f(int i2, double d2) {
        this.f1057a.m(i2, Double.doubleToRawLongBits(d2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void g(int i2, int i3) {
        this.f1057a.t(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void h(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.m(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).longValue();
            i4 += 8;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.n(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void i(int i2, long j2) {
        this.f1057a.v(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void j(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f1057a.j(i2, (AbstractC0278y3) list.get(i3));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void k(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.t(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iA = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iA += G3.a(((Integer) list.get(i4)).intValue());
        }
        this.f1057a.u(iA);
        while (i3 < list.size()) {
            this.f1057a.u(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void l(int i2, Object obj, K4 k4) {
        G3 g3 = this.f1057a;
        g3.s(i2, 3);
        k4.f((InterfaceC0286z4) obj, g3.f1051a);
        g3.s(i2, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void m(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.k(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).intValue();
            i4 += 4;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.l(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void n(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.m(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).longValue();
            i4 += 8;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.n(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void o(int i2, int i3) {
        this.f1057a.k(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void p(int i2) {
        this.f1057a.s(i2, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void q(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.k(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Float) list.get(i5)).floatValue();
            i4 += 4;
        }
        this.f1057a.u(i4);
        while (i3 < list.size()) {
            this.f1057a.l(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void r(int i2, float f2) {
        this.f1057a.k(i2, Float.floatToRawIntBits(f2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void s(int i2, AbstractC0278y3 abstractC0278y3) {
        this.f1057a.j(i2, abstractC0278y3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void t(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                G3 g3 = this.f1057a;
                int iIntValue = ((Integer) list.get(i3)).intValue();
                g3.t(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iA = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            iA += G3.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.f1057a.u(iA);
        while (i3 < list.size()) {
            G3 g4 = this.f1057a;
            int iIntValue3 = ((Integer) list.get(i3)).intValue();
            g4.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void u(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.o(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iZ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZ += G3.z(((Integer) list.get(i4)).intValue());
        }
        this.f1057a.u(iZ);
        while (i3 < list.size()) {
            this.f1057a.p(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void v(int i2, long j2) {
        this.f1057a.m(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void w(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                G3 g3 = this.f1057a;
                long jLongValue = ((Long) list.get(i3)).longValue();
                g3.v(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iB = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue2 = ((Long) list.get(i4)).longValue();
            iB += G3.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.f1057a.u(iB);
        while (i3 < list.size()) {
            G3 g4 = this.f1057a;
            long jLongValue3 = ((Long) list.get(i3)).longValue();
            g4.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void x(int i2, Object obj, K4 k4) throws E3 {
        InterfaceC0286z4 interfaceC0286z4 = (InterfaceC0286z4) obj;
        D3 d3 = (D3) this.f1057a;
        d3.u((i2 << 3) | 2);
        d3.u(((AbstractC0167i3) interfaceC0286z4).g(k4));
        k4.f(interfaceC0286z4, d3.f1051a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void y(int i2, List list, boolean z2) {
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                this.f1057a.v(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.f1057a.s(i2, 2);
        int iB = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iB += G3.b(((Long) list.get(i4)).longValue());
        }
        this.f1057a.u(iB);
        while (i3 < list.size()) {
            this.f1057a.w(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0162h5
    public final void z(int i2, int i3) {
        this.f1057a.o(i2, i3);
    }
}
