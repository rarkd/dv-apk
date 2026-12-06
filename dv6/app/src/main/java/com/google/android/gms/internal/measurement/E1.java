package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class E1 extends V3 implements A4 {
    private static final E1 zza;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        E1 e1 = new E1();
        zza = e1;
        V3.v(E1.class, e1);
    }

    private E1() {
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i3 == 3) {
            return new E1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new D1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }
}
