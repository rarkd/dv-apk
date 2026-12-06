package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0120c1 extends V3 implements A4 {
    private static final C0120c1 zza;
    private int zzd;
    private C0207o1 zze;
    private C0158h1 zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        C0120c1 c0120c1 = new C0120c1();
        zza = c0120c1;
        V3.v(C0120c1.class, c0120c1);
    }

    private C0120c1() {
    }

    public static C0120c1 E() {
        return zza;
    }

    static /* synthetic */ void I(C0120c1 c0120c1, String str) {
        c0120c1.zzd |= 8;
        c0120c1.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i3 == 3) {
            return new C0120c1();
        }
        W0 w1 = null;
        if (i3 == 4) {
            return new C0112b1(w1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final C0158h1 F() {
        C0158h1 c0158h1 = this.zzf;
        return c0158h1 == null ? C0158h1.E() : c0158h1;
    }

    public final C0207o1 G() {
        C0207o1 c0207o1 = this.zze;
        return c0207o1 == null ? C0207o1.F() : c0207o1;
    }

    public final String H() {
        return this.zzh;
    }

    public final boolean J() {
        return this.zzg;
    }

    public final boolean K() {
        return (this.zzd & 4) != 0;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 8) != 0;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }
}
