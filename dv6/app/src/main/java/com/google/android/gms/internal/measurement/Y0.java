package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 extends V3 implements A4 {
    private static final Y0 zza;
    private int zzd;
    private int zze;
    private InterfaceC0115b4 zzf = V3.p();
    private InterfaceC0115b4 zzg = V3.p();
    private boolean zzh;
    private boolean zzi;

    static {
        Y0 y1 = new Y0();
        zza = y1;
        V3.v(Y0.class, y1);
    }

    private Y0() {
    }

    static /* synthetic */ void L(Y0 y1, int i2, C0172j1 c0172j1) {
        c0172j1.getClass();
        InterfaceC0115b4 interfaceC0115b4 = y1.zzf;
        if (!interfaceC0115b4.c()) {
            y1.zzf = V3.q(interfaceC0115b4);
        }
        y1.zzf.set(i2, c0172j1);
    }

    static /* synthetic */ void M(Y0 y1, int i2, C0104a1 c0104a1) {
        c0104a1.getClass();
        InterfaceC0115b4 interfaceC0115b4 = y1.zzg;
        if (!interfaceC0115b4.c()) {
            y1.zzg = V3.q(interfaceC0115b4);
        }
        y1.zzg.set(i2, c0104a1);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzd", "zze", "zzf", C0172j1.class, "zzg", C0104a1.class, "zzh", "zzi"});
        }
        if (i3 == 3) {
            return new Y0();
        }
        W0 w1 = null;
        if (i3 == 4) {
            return new X0(w1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final int E() {
        return this.zzg.size();
    }

    public final int F() {
        return this.zzf.size();
    }

    public final C0104a1 H(int i2) {
        return (C0104a1) this.zzg.get(i2);
    }

    public final C0172j1 I(int i2) {
        return (C0172j1) this.zzf.get(i2);
    }

    public final List J() {
        return this.zzg;
    }

    public final List K() {
        return this.zzf;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }
}
