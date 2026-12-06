package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0172j1 extends V3 implements A4 {
    private static final C0172j1 zza;
    private int zzd;
    private int zze;
    private String zzf = "";
    private C0120c1 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C0172j1 c0172j1 = new C0172j1();
        zza = c0172j1;
        V3.v(C0172j1.class, c0172j1);
    }

    private C0172j1() {
    }

    public static C0165i1 F() {
        return (C0165i1) zza.z();
    }

    static /* synthetic */ void I(C0172j1 c0172j1, String str) {
        c0172j1.zzd |= 2;
        c0172j1.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i3 == 3) {
            return new C0172j1();
        }
        W0 w1 = null;
        if (i3 == 4) {
            return new C0165i1(w1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final C0120c1 E() {
        C0120c1 c0120c1 = this.zzg;
        return c0120c1 == null ? C0120c1.E() : c0120c1;
    }

    public final String H() {
        return this.zzf;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzj;
    }

    public final boolean M() {
        return (this.zzd & 1) != 0;
    }

    public final boolean N() {
        return (this.zzd & 32) != 0;
    }
}
