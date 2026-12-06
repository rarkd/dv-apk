package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class Y1 extends V3 implements A4 {
    private static final Y1 zza;
    private int zzd;
    private int zze = 1;
    private InterfaceC0115b4 zzf = V3.p();

    static {
        Y1 y1 = new Y1();
        zza = y1;
        V3.v(Y1.class, y1);
    }

    private Y1() {
    }

    public static W1 D() {
        return (W1) zza.z();
    }

    static /* synthetic */ void F(Y1 y1, M1 m1) {
        m1.getClass();
        InterfaceC0115b4 interfaceC0115b4 = y1.zzf;
        if (!interfaceC0115b4.c()) {
            y1.zzf = V3.q(interfaceC0115b4);
        }
        y1.zzf.add(m1);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzd", "zze", X1.f1343a, "zzf", M1.class});
        }
        if (i3 == 3) {
            return new Y1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new W1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }
}
