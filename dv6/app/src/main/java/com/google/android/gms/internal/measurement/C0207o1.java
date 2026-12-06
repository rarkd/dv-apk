package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0207o1 extends V3 implements A4 {
    private static final C0207o1 zza;
    private int zzd;
    private int zze;
    private boolean zzg;
    private String zzf = "";
    private InterfaceC0115b4 zzh = V3.p();

    static {
        C0207o1 c0207o1 = new C0207o1();
        zza = c0207o1;
        V3.v(C0207o1.class, c0207o1);
    }

    private C0207o1() {
    }

    public static C0207o1 F() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzd", "zze", C0193m1.f1461a, "zzf", "zzg", "zzh"});
        }
        if (i3 == 3) {
            return new C0207o1();
        }
        W0 w1 = null;
        if (i3 == 4) {
            return new C0179k1(w1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzh.size();
    }

    public final String G() {
        return this.zzf;
    }

    public final List H() {
        return this.zzh;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzd & 4) != 0;
    }

    public final boolean K() {
        return (this.zzd & 2) != 0;
    }

    public final boolean L() {
        return (this.zzd & 1) != 0;
    }

    public final int M() {
        int iA = AbstractC0200n1.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
