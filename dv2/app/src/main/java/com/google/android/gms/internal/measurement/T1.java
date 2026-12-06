package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class T1 extends V3 implements A4 {
    private static final T1 zza;
    private InterfaceC0115b4 zzd = V3.p();

    static {
        T1 t1 = new T1();
        zza = t1;
        V3.v(T1.class, t1);
    }

    private T1() {
    }

    public static S1 D() {
        return (S1) zza.z();
    }

    static /* synthetic */ void H(T1 t1, V1 v1) {
        v1.getClass();
        InterfaceC0115b4 interfaceC0115b4 = t1.zzd;
        if (!interfaceC0115b4.c()) {
            t1.zzd = V3.q(interfaceC0115b4);
        }
        t1.zzd.add(v1);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", V1.class});
        }
        if (i3 == 3) {
            return new T1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new S1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final V1 F(int i2) {
        return (V1) this.zzd.get(0);
    }

    public final List G() {
        return this.zzd;
    }
}
