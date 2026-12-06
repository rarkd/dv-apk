package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0276y1 extends V3 implements A4 {
    private static final C0276y1 zza;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C0276y1 c0276y1 = new C0276y1();
        zza = c0276y1;
        V3.v(C0276y1.class, c0276y1);
    }

    private C0276y1() {
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new C0276y1();
        }
        AbstractC0214p1 abstractC0214p1 = null;
        if (i3 == 4) {
            return new C0269x1(abstractC0214p1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }
}
