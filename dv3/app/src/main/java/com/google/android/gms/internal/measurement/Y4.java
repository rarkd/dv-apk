package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class Y4 extends Z4 {
    Y4(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final double a(Object obj, long j2) {
        return Double.longBitsToDouble(k(obj, j2));
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final float b(Object obj, long j2) {
        return Float.intBitsToFloat(j(obj, j2));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.a5.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.a5.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.a5.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.a5.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.Z4
    public final void c(Object obj, long j2, boolean z2) {
        if (AbstractC0108a5.f1359h) {
            AbstractC0108a5.n(obj, j2, z2);
        } else {
            AbstractC0108a5.o(obj, j2, z2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void d(Object obj, long j2, byte b2) {
        if (AbstractC0108a5.f1359h) {
            AbstractC0108a5.d(obj, j2, b2);
        } else {
            AbstractC0108a5.e(obj, j2, b2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void e(Object obj, long j2, double d2) {
        o(obj, j2, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void f(Object obj, long j2, float f2) {
        n(obj, j2, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final boolean g(Object obj, long j2) {
        return AbstractC0108a5.f1359h ? AbstractC0108a5.y(obj, j2) : AbstractC0108a5.z(obj, j2);
    }
}
