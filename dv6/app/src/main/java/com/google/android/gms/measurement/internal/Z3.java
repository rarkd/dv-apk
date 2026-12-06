package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.measurement.V1 f2066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List f2067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f2068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f2069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b4 f2070e;

    /* synthetic */ Z3(b4 b4Var, V.A a2) {
        this.f2070e = b4Var;
    }

    private static final long b(com.google.android.gms.internal.measurement.K1 k1) {
        return ((k1.G() / 1000) / 60) / 60;
    }

    public final boolean a(long j2, com.google.android.gms.internal.measurement.K1 k1) {
        AbstractC0066n.i(k1);
        if (this.f2068c == null) {
            this.f2068c = new ArrayList();
        }
        if (this.f2067b == null) {
            this.f2067b = new ArrayList();
        }
        if (!this.f2068c.isEmpty() && b((com.google.android.gms.internal.measurement.K1) this.f2068c.get(0)) != b(k1)) {
            return false;
        }
        long jC = this.f2069d + ((long) k1.c());
        this.f2070e.U();
        if (jC >= Math.max(0, ((Integer) V0.f1970j.a(null)).intValue())) {
            return false;
        }
        this.f2069d = jC;
        this.f2068c.add(k1);
        this.f2067b.add(Long.valueOf(j2));
        int size = this.f2068c.size();
        this.f2070e.U();
        return size < Math.max(1, ((Integer) V0.f1972k.a(null)).intValue());
    }
}
