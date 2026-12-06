package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0255v1 extends T3 implements A4 {
    /* synthetic */ C0255v1(AbstractC0214p1 abstractC0214p1) {
        super(C0262w1.zza);
    }

    public final int r() {
        return ((C0262w1) this.f1299j).E();
    }

    public final C0248u1 s(int i2) {
        return ((C0262w1) this.f1299j).G(i2);
    }

    public final C0255v1 t() {
        o();
        ((C0262w1) this.f1299j).zzj = V3.p();
        return this;
    }

    public final C0255v1 u(int i2, C0241t1 c0241t1) {
        o();
        C0262w1.Q((C0262w1) this.f1299j, i2, (C0248u1) c0241t1.m());
        return this;
    }

    public final String v() {
        return ((C0262w1) this.f1299j).L();
    }

    public final List w() {
        return Collections.unmodifiableList(((C0262w1) this.f1299j).M());
    }

    public final List x() {
        return Collections.unmodifiableList(((C0262w1) this.f1299j).N());
    }
}
