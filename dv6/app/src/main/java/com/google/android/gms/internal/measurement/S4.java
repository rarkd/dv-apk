package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class S4 extends Q4 {
    S4() {
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* synthetic */ int a(Object obj) {
        return ((R4) obj).a();
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* synthetic */ int b(Object obj) {
        return ((R4) obj).b();
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* bridge */ /* synthetic */ Object c(Object obj) {
        V3 v3 = (V3) obj;
        R4 r4 = v3.zzc;
        if (r4 != R4.c()) {
            return r4;
        }
        R4 r4F = R4.f();
        v3.zzc = r4F;
        return r4F;
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* synthetic */ Object d(Object obj) {
        return ((V3) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        if (R4.c().equals(obj2)) {
            return obj;
        }
        if (R4.c().equals(obj)) {
            return R4.e((R4) obj, (R4) obj2);
        }
        ((R4) obj).d((R4) obj2);
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* bridge */ /* synthetic */ void f(Object obj, int i2, long j2) {
        ((R4) obj).j(i2 << 3, Long.valueOf(j2));
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final void g(Object obj) {
        ((V3) obj).zzc.h();
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* synthetic */ void h(Object obj, Object obj2) {
        ((V3) obj).zzc = (R4) obj2;
    }

    @Override // com.google.android.gms.internal.measurement.Q4
    final /* synthetic */ void i(Object obj, InterfaceC0162h5 interfaceC0162h5) {
        ((R4) obj).k(interfaceC0162h5);
    }
}
