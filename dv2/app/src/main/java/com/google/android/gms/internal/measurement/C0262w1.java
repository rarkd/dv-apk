package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0262w1 extends V3 implements A4 {
    private static final C0262w1 zza;
    private int zzd;
    private long zze;
    private int zzg;
    private boolean zzl;
    private String zzf = "";
    private InterfaceC0115b4 zzh = V3.p();
    private InterfaceC0115b4 zzi = V3.p();
    private InterfaceC0115b4 zzj = V3.p();
    private String zzk = "";
    private InterfaceC0115b4 zzm = V3.p();
    private InterfaceC0115b4 zzn = V3.p();
    private String zzo = "";

    static {
        C0262w1 c0262w1 = new C0262w1();
        zza = c0262w1;
        V3.v(C0262w1.class, c0262w1);
    }

    private C0262w1() {
    }

    public static C0255v1 H() {
        return (C0255v1) zza.z();
    }

    public static C0262w1 J() {
        return zza;
    }

    static /* synthetic */ void Q(C0262w1 c0262w1, int i2, C0248u1 c0248u1) {
        c0248u1.getClass();
        InterfaceC0115b4 interfaceC0115b4 = c0262w1.zzi;
        if (!interfaceC0115b4.c()) {
            c0262w1.zzi = V3.q(interfaceC0115b4);
        }
        c0262w1.zzi.set(i2, c0248u1);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", A1.class, "zzi", C0248u1.class, "zzj", Y0.class, "zzk", "zzl", "zzm", C0187l2.class, "zzn", C0234s1.class, "zzo"});
        }
        if (i3 == 3) {
            return new C0262w1();
        }
        AbstractC0214p1 abstractC0214p1 = null;
        if (i3 == 4) {
            return new C0255v1(abstractC0214p1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzm.size();
    }

    public final int E() {
        return this.zzi.size();
    }

    public final long F() {
        return this.zze;
    }

    public final C0248u1 G(int i2) {
        return (C0248u1) this.zzi.get(i2);
    }

    public final String K() {
        return this.zzf;
    }

    public final String L() {
        return this.zzo;
    }

    public final List M() {
        return this.zzj;
    }

    public final List N() {
        return this.zzn;
    }

    public final List O() {
        return this.zzm;
    }

    public final List P() {
        return this.zzh;
    }

    public final boolean S() {
        return this.zzl;
    }

    public final boolean T() {
        return (this.zzd & 2) != 0;
    }

    public final boolean U() {
        return (this.zzd & 1) != 0;
    }
}
