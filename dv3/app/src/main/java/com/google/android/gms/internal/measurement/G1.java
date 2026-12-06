package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class G1 extends V3 implements A4 {
    private static final G1 zza;
    private int zzd;
    private int zze;
    private C0105a2 zzf;
    private C0105a2 zzg;
    private boolean zzh;

    static {
        G1 g1 = new G1();
        zza = g1;
        V3.v(G1.class, g1);
    }

    private G1() {
    }

    public static F1 E() {
        return (F1) zza.z();
    }

    static /* synthetic */ void I(G1 g1, int i2) {
        g1.zzd |= 1;
        g1.zze = i2;
    }

    static /* synthetic */ void J(G1 g1, C0105a2 c0105a2) {
        c0105a2.getClass();
        g1.zzf = c0105a2;
        g1.zzd |= 2;
    }

    static /* synthetic */ void K(G1 g1, C0105a2 c0105a2) {
        g1.zzg = c0105a2;
        g1.zzd |= 4;
    }

    static /* synthetic */ void L(G1 g1, boolean z2) {
        g1.zzd |= 8;
        g1.zzh = z2;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i3 == 3) {
            return new G1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new F1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final C0105a2 G() {
        C0105a2 c0105a2 = this.zzf;
        return c0105a2 == null ? C0105a2.K() : c0105a2;
    }

    public final C0105a2 H() {
        C0105a2 c0105a2 = this.zzg;
        return c0105a2 == null ? C0105a2.K() : c0105a2;
    }

    public final boolean M() {
        return this.zzh;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }

    public final boolean O() {
        return (this.zzd & 8) != 0;
    }

    public final boolean P() {
        return (this.zzd & 4) != 0;
    }
}
