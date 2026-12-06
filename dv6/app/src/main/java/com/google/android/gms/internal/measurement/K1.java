package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K1 extends V3 implements A4 {
    private static final K1 zza;
    private int zzd;
    private InterfaceC0115b4 zze = V3.p();
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;

    static {
        K1 k1 = new K1();
        zza = k1;
        V3.v(K1.class, k1);
    }

    private K1() {
    }

    public static J1 H() {
        return (J1) zza.z();
    }

    static /* synthetic */ void M(K1 k1, int i2, O1 o1) {
        o1.getClass();
        k1.X();
        k1.zze.set(i2, o1);
    }

    static /* synthetic */ void N(K1 k1, O1 o1) {
        o1.getClass();
        k1.X();
        k1.zze.add(o1);
    }

    static /* synthetic */ void O(K1 k1, Iterable iterable) {
        k1.X();
        AbstractC0167i3.i(iterable, k1.zze);
    }

    static /* synthetic */ void Q(K1 k1, int i2) {
        k1.X();
        k1.zze.remove(i2);
    }

    static /* synthetic */ void R(K1 k1, String str) {
        str.getClass();
        k1.zzd |= 1;
        k1.zzf = str;
    }

    static /* synthetic */ void S(K1 k1, long j2) {
        k1.zzd |= 2;
        k1.zzg = j2;
    }

    static /* synthetic */ void T(K1 k1, long j2) {
        k1.zzd |= 4;
        k1.zzh = j2;
    }

    private final void X() {
        InterfaceC0115b4 interfaceC0115b4 = this.zze;
        if (interfaceC0115b4.c()) {
            return;
        }
        this.zze = V3.q(interfaceC0115b4);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzd", "zze", O1.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i3 == 3) {
            return new K1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new J1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzi;
    }

    public final int E() {
        return this.zze.size();
    }

    public final long F() {
        return this.zzh;
    }

    public final long G() {
        return this.zzg;
    }

    public final O1 J(int i2) {
        return (O1) this.zze.get(i2);
    }

    public final String K() {
        return this.zzf;
    }

    public final List L() {
        return this.zze;
    }

    public final boolean U() {
        return (this.zzd & 8) != 0;
    }

    public final boolean V() {
        return (this.zzd & 4) != 0;
    }

    public final boolean W() {
        return (this.zzd & 2) != 0;
    }
}
