package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0159h2 extends V3 implements A4 {
    private static final C0159h2 zza;
    private InterfaceC0115b4 zzd = V3.p();

    static {
        C0159h2 c0159h2 = new C0159h2();
        zza = c0159h2;
        V3.v(C0159h2.class, c0159h2);
    }

    private C0159h2() {
    }

    public static C0159h2 F() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C0173j2.class});
        }
        if (i3 == 3) {
            return new C0159h2();
        }
        AbstractC0145f2 abstractC0145f2 = null;
        if (i3 == 4) {
            return new C0152g2(abstractC0145f2);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzd.size();
    }

    public final List G() {
        return this.zzd;
    }
}
