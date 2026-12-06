package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O1 extends V3 implements A4 {
    private static final O1 zza;
    private int zzd;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private InterfaceC0115b4 zzj = V3.p();

    static {
        O1 o1 = new O1();
        zza = o1;
        V3.v(O1.class, o1);
    }

    private O1() {
    }

    public static N1 H() {
        return (N1) zza.z();
    }

    static /* synthetic */ void M(O1 o1, String str) {
        str.getClass();
        o1.zzd |= 1;
        o1.zze = str;
    }

    static /* synthetic */ void N(O1 o1, String str) {
        str.getClass();
        o1.zzd |= 2;
        o1.zzf = str;
    }

    static /* synthetic */ void O(O1 o1) {
        o1.zzd &= -3;
        o1.zzf = zza.zzf;
    }

    static /* synthetic */ void P(O1 o1, long j2) {
        o1.zzd |= 4;
        o1.zzg = j2;
    }

    static /* synthetic */ void Q(O1 o1) {
        o1.zzd &= -5;
        o1.zzg = 0L;
    }

    static /* synthetic */ void R(O1 o1, double d2) {
        o1.zzd |= 16;
        o1.zzi = d2;
    }

    static /* synthetic */ void S(O1 o1) {
        o1.zzd &= -17;
        o1.zzi = 0.0d;
    }

    static /* synthetic */ void T(O1 o1, O1 o2) {
        o2.getClass();
        o1.b0();
        o1.zzj.add(o2);
    }

    static /* synthetic */ void U(O1 o1, Iterable iterable) {
        o1.b0();
        AbstractC0167i3.i(iterable, o1.zzj);
    }

    private final void b0() {
        InterfaceC0115b4 interfaceC0115b4 = this.zzj;
        if (interfaceC0115b4.c()) {
            return;
        }
        this.zzj = V3.q(interfaceC0115b4);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", O1.class});
        }
        if (i3 == 3) {
            return new O1();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new N1(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final double D() {
        return this.zzi;
    }

    public final float E() {
        return this.zzh;
    }

    public final int F() {
        return this.zzj.size();
    }

    public final long G() {
        return this.zzg;
    }

    public final String J() {
        return this.zze;
    }

    public final String K() {
        return this.zzf;
    }

    public final List L() {
        return this.zzj;
    }

    public final boolean W() {
        return (this.zzd & 16) != 0;
    }

    public final boolean X() {
        return (this.zzd & 8) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 4) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 1) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 2) != 0;
    }
}
