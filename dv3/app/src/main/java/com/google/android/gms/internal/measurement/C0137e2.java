package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0137e2 extends V3 implements A4 {
    private static final C0137e2 zza;
    private int zzd;
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        C0137e2 c0137e2 = new C0137e2();
        zza = c0137e2;
        V3.v(C0137e2.class, c0137e2);
    }

    private C0137e2() {
    }

    public static C0129d2 G() {
        return (C0129d2) zza.z();
    }

    static /* synthetic */ void K(C0137e2 c0137e2, long j2) {
        c0137e2.zzd |= 1;
        c0137e2.zze = j2;
    }

    static /* synthetic */ void L(C0137e2 c0137e2, String str) {
        str.getClass();
        c0137e2.zzd |= 2;
        c0137e2.zzf = str;
    }

    static /* synthetic */ void M(C0137e2 c0137e2, String str) {
        str.getClass();
        c0137e2.zzd |= 4;
        c0137e2.zzg = str;
    }

    static /* synthetic */ void N(C0137e2 c0137e2) {
        c0137e2.zzd &= -5;
        c0137e2.zzg = zza.zzg;
    }

    static /* synthetic */ void O(C0137e2 c0137e2, long j2) {
        c0137e2.zzd |= 8;
        c0137e2.zzh = j2;
    }

    static /* synthetic */ void P(C0137e2 c0137e2) {
        c0137e2.zzd &= -9;
        c0137e2.zzh = 0L;
    }

    static /* synthetic */ void Q(C0137e2 c0137e2, double d2) {
        c0137e2.zzd |= 32;
        c0137e2.zzj = d2;
    }

    static /* synthetic */ void R(C0137e2 c0137e2) {
        c0137e2.zzd &= -33;
        c0137e2.zzj = 0.0d;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i3 == 3) {
            return new C0137e2();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new C0129d2(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final double D() {
        return this.zzj;
    }

    public final long E() {
        return this.zzh;
    }

    public final long F() {
        return this.zze;
    }

    public final String I() {
        return this.zzf;
    }

    public final String J() {
        return this.zzg;
    }

    public final boolean S() {
        return (this.zzd & 32) != 0;
    }

    public final boolean T() {
        return (this.zzd & 8) != 0;
    }

    public final boolean U() {
        return (this.zzd & 1) != 0;
    }

    public final boolean V() {
        return (this.zzd & 4) != 0;
    }
}
