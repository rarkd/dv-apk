package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0221q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0281z f1494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final R1 f1495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final R1 f1496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final C0243t3 f1497d;

    public C0221q1() {
        C0281z c0281z = new C0281z();
        this.f1494a = c0281z;
        R1 r1 = new R1(null, c0281z);
        this.f1496c = r1;
        this.f1495b = r1.a();
        C0243t3 c0243t3 = new C0243t3();
        this.f1497d = c0243t3;
        r1.g("require", new B6(c0243t3));
        c0243t3.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.P0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new D6();
            }
        });
        r1.g("runtime.counter", new C0170j(Double.valueOf(0.0d)));
    }

    public final r a(R1 r1, C0222q2... c0222q2Arr) {
        r rVarA = r.f1537a;
        for (C0222q2 c0222q2 : c0222q2Arr) {
            rVarA = T2.a(c0222q2);
            AbstractC0235s2.c(this.f1496c);
            if ((rVarA instanceof C0232s) || (rVarA instanceof C0219q)) {
                rVarA = this.f1494a.a(r1, rVarA);
            }
        }
        return rVarA;
    }
}
