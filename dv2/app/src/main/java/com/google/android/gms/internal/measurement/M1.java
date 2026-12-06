package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class M1 extends V3 implements A4 {
    private static final M1 zza;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        M1 m1 = new M1();
        zza = m1;
        V3.v(M1.class, m1);
    }

    private M1() {
    }

    public static L1 D() {
        return (L1) zza.z();
    }

    static /* synthetic */ void F(M1 m1, String str) {
        str.getClass();
        m1.zzd |= 1;
        m1.zze = str;
    }

    static /* synthetic */ void G(M1 m1, long j2) {
        m1.zzd |= 2;
        m1.zzf = j2;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new M1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new L1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }
}
