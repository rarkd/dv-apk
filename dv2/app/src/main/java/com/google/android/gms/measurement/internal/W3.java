package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;
import V.EnumC0078a;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class W3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o4 f2020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b4 f2021b;

    W3(b4 b4Var, o4 o4Var) {
        this.f2021b = b4Var;
        this.f2020a = o4Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C0079b c0079bV = this.f2021b.V((String) AbstractC0066n.i(this.f2020a.f2373i));
        EnumC0078a enumC0078a = EnumC0078a.ANALYTICS_STORAGE;
        if (c0079bV.i(enumC0078a) && C0079b.b(this.f2020a.f2370D).i(enumC0078a)) {
            return this.f2021b.S(this.f2020a).e0();
        }
        this.f2021b.f().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
