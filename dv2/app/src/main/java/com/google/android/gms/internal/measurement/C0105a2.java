package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0105a2 extends V3 implements A4 {
    private static final C0105a2 zza;
    private InterfaceC0107a4 zzd = V3.n();
    private InterfaceC0107a4 zze = V3.n();
    private InterfaceC0115b4 zzf = V3.p();
    private InterfaceC0115b4 zzg = V3.p();

    static {
        C0105a2 c0105a2 = new C0105a2();
        zza = c0105a2;
        V3.v(C0105a2.class, c0105a2);
    }

    private C0105a2() {
    }

    public static Z1 I() {
        return (Z1) zza.z();
    }

    public static C0105a2 K() {
        return zza;
    }

    static /* synthetic */ void Q(C0105a2 c0105a2, Iterable iterable) {
        InterfaceC0107a4 interfaceC0107a4 = c0105a2.zzd;
        if (!interfaceC0107a4.c()) {
            c0105a2.zzd = V3.o(interfaceC0107a4);
        }
        AbstractC0167i3.i(iterable, c0105a2.zzd);
    }

    static /* synthetic */ void S(C0105a2 c0105a2, Iterable iterable) {
        InterfaceC0107a4 interfaceC0107a4 = c0105a2.zze;
        if (!interfaceC0107a4.c()) {
            c0105a2.zze = V3.o(interfaceC0107a4);
        }
        AbstractC0167i3.i(iterable, c0105a2.zze);
    }

    static /* synthetic */ void U(C0105a2 c0105a2, Iterable iterable) {
        c0105a2.a0();
        AbstractC0167i3.i(iterable, c0105a2.zzf);
    }

    static /* synthetic */ void W(C0105a2 c0105a2, int i2) {
        c0105a2.a0();
        c0105a2.zzf.remove(i2);
    }

    static /* synthetic */ void X(C0105a2 c0105a2, Iterable iterable) {
        c0105a2.b0();
        AbstractC0167i3.i(iterable, c0105a2.zzg);
    }

    static /* synthetic */ void Z(C0105a2 c0105a2, int i2) {
        c0105a2.b0();
        c0105a2.zzg.remove(i2);
    }

    private final void a0() {
        InterfaceC0115b4 interfaceC0115b4 = this.zzf;
        if (interfaceC0115b4.c()) {
            return;
        }
        this.zzf = V3.q(interfaceC0115b4);
    }

    private final void b0() {
        InterfaceC0115b4 interfaceC0115b4 = this.zzg;
        if (interfaceC0115b4.c()) {
            return;
        }
        this.zzg = V3.q(interfaceC0115b4);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzd", "zze", "zzf", I1.class, "zzg", C0121c2.class});
        }
        if (i3 == 3) {
            return new C0105a2();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new Z1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzf.size();
    }

    public final int E() {
        return this.zze.size();
    }

    public final int F() {
        return this.zzg.size();
    }

    public final int G() {
        return this.zzd.size();
    }

    public final I1 H(int i2) {
        return (I1) this.zzf.get(i2);
    }

    public final C0121c2 L(int i2) {
        return (C0121c2) this.zzg.get(i2);
    }

    public final List M() {
        return this.zzf;
    }

    public final List N() {
        return this.zze;
    }

    public final List O() {
        return this.zzg;
    }

    public final List P() {
        return this.zzd;
    }
}
