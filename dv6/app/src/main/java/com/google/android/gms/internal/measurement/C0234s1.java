package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0234s1 extends V3 implements A4 {
    private static final C0234s1 zza;
    private int zzd;
    private String zze = "";
    private InterfaceC0115b4 zzf = V3.p();
    private boolean zzg;

    static {
        C0234s1 c0234s1 = new C0234s1();
        zza = c0234s1;
        V3.v(C0234s1.class, c0234s1);
    }

    private C0234s1() {
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzd", "zze", "zzf", C0276y1.class, "zzg"});
        }
        if (i3 == 3) {
            return new C0234s1();
        }
        AbstractC0214p1 abstractC0214p1 = null;
        if (i3 == 4) {
            return new C0227r1(abstractC0214p1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final String E() {
        return this.zze;
    }
}
