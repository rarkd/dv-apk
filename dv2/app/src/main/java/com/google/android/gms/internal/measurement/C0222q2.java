package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0222q2 extends V3 implements A4 {
    private static final C0222q2 zza;
    private int zzd;
    private int zze;
    private InterfaceC0115b4 zzf = V3.p();
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        C0222q2 c0222q2 = new C0222q2();
        zza = c0222q2;
        V3.v(C0222q2.class, c0222q2);
    }

    private C0222q2() {
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzd", "zze", C0208o2.f1468a, "zzf", C0222q2.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i3 == 3) {
            return new C0222q2();
        }
        AbstractC0145f2 abstractC0145f2 = null;
        if (i3 == 4) {
            return new C0194m2(abstractC0145f2);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final double D() {
        return this.zzj;
    }

    public final String F() {
        return this.zzg;
    }

    public final String G() {
        return this.zzh;
    }

    public final List H() {
        return this.zzf;
    }

    public final boolean I() {
        return this.zzi;
    }

    public final boolean J() {
        return (this.zzd & 8) != 0;
    }

    public final boolean K() {
        return (this.zzd & 16) != 0;
    }

    public final boolean L() {
        return (this.zzd & 4) != 0;
    }

    public final int M() {
        int iA = AbstractC0215p2.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
