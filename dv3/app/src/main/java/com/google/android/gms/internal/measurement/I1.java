package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class I1 extends V3 implements A4 {
    private static final I1 zza;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        I1 i1 = new I1();
        zza = i1;
        V3.v(I1.class, i1);
    }

    private I1() {
    }

    public static H1 F() {
        return (H1) zza.z();
    }

    static /* synthetic */ void H(I1 i1, int i2) {
        i1.zzd |= 1;
        i1.zze = i2;
    }

    static /* synthetic */ void I(I1 i1, long j2) {
        i1.zzd |= 2;
        i1.zzf = j2;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new I1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new H1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final long E() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzd & 2) != 0;
    }

    public final boolean K() {
        return (this.zzd & 1) != 0;
    }
}
