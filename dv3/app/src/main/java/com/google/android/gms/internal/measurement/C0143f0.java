package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0143f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0221q1 f1406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    R1 f1407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C0118c f1408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E6 f1409d;

    public C0143f0() {
        C0221q1 c0221q1 = new C0221q1();
        this.f1406a = c0221q1;
        this.f1407b = c0221q1.f1495b.a();
        this.f1408c = new C0118c();
        this.f1409d = new E6();
        c0221q1.f1497d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f1351a.b();
            }
        });
        c0221q1.f1497d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.C
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new R3(this.f989a.f1408c);
            }
        });
    }

    public final C0118c a() {
        return this.f1408c;
    }

    final /* synthetic */ AbstractC0177k b() {
        return new A6(this.f1409d);
    }

    public final void c(C0187l2 c0187l2) throws C0282z0 {
        AbstractC0177k abstractC0177k;
        try {
            this.f1407b = this.f1406a.f1495b.a();
            if (this.f1406a.a(this.f1407b, (C0222q2[]) c0187l2.F().toArray(new C0222q2[0])) instanceof C0156h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C0173j2 c0173j2 : c0187l2.D().G()) {
                List listF = c0173j2.F();
                String strE = c0173j2.E();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    r rVarA = this.f1406a.a(this.f1407b, (C0222q2) it.next());
                    if (!(rVarA instanceof C0205o)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    R1 r1 = this.f1407b;
                    if (r1.h(strE)) {
                        r rVarD = r1.d(strE);
                        if (!(rVarD instanceof AbstractC0177k)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strE)));
                        }
                        abstractC0177k = (AbstractC0177k) rVarD;
                    } else {
                        abstractC0177k = null;
                    }
                    if (abstractC0177k == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strE)));
                    }
                    abstractC0177k.a(this.f1407b, Collections.singletonList(rVarA));
                }
            }
        } catch (Throwable th) {
            throw new C0282z0(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.f1406a.f1497d.a(str, callable);
    }

    public final boolean e(C0110b c0110b) throws C0282z0 {
        try {
            this.f1408c.d(c0110b);
            this.f1406a.f1496c.g("runtime.counter", new C0170j(Double.valueOf(0.0d)));
            this.f1409d.b(this.f1407b.a(), this.f1408c);
            return g() || f();
        } catch (Throwable th) {
            throw new C0282z0(th);
        }
    }

    public final boolean f() {
        return !this.f1408c.c().isEmpty();
    }

    public final boolean g() {
        C0118c c0118c = this.f1408c;
        return !c0118c.b().equals(c0118c.a());
    }
}
