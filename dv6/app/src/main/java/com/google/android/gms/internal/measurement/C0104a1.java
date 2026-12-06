package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0104a1 extends V3 implements A4 {
    private static final C0104a1 zza;
    private int zzd;
    private int zze;
    private String zzf = "";
    private InterfaceC0115b4 zzg = V3.p();
    private boolean zzh;
    private C0158h1 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        C0104a1 c0104a1 = new C0104a1();
        zza = c0104a1;
        V3.v(C0104a1.class, c0104a1);
    }

    private C0104a1() {
    }

    public static Z0 F() {
        return (Z0) zza.z();
    }

    static /* synthetic */ void L(C0104a1 c0104a1, String str) {
        c0104a1.zzd |= 2;
        c0104a1.zzf = str;
    }

    static /* synthetic */ void M(C0104a1 c0104a1, int i2, C0120c1 c0120c1) {
        c0120c1.getClass();
        InterfaceC0115b4 interfaceC0115b4 = c0104a1.zzg;
        if (!interfaceC0115b4.c()) {
            c0104a1.zzg = V3.q(interfaceC0115b4);
        }
        c0104a1.zzg.set(i2, c0120c1);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", C0120c1.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i3 == 3) {
            return new C0104a1();
        }
        W0 w1 = null;
        if (i3 == 4) {
            return new Z0(w1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzg.size();
    }

    public final int E() {
        return this.zze;
    }

    public final C0120c1 H(int i2) {
        return (C0120c1) this.zzg.get(i2);
    }

    public final C0158h1 I() {
        C0158h1 c0158h1 = this.zzi;
        return c0158h1 == null ? C0158h1.E() : c0158h1;
    }

    public final String J() {
        return this.zzf;
    }

    public final List K() {
        return this.zzg;
    }

    public final boolean N() {
        return this.zzj;
    }

    public final boolean O() {
        return this.zzk;
    }

    public final boolean P() {
        return this.zzl;
    }

    public final boolean Q() {
        return (this.zzd & 8) != 0;
    }

    public final boolean R() {
        return (this.zzd & 1) != 0;
    }

    public final boolean S() {
        return (this.zzd & 64) != 0;
    }
}
