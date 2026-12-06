package com.google.android.gms.common.api.internal;

import C.C0038b;
import C.C0046j;
import F.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class f extends A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p000a.b f899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f900g;

    f(E.e eVar, b bVar, C0046j c0046j) {
        super(eVar, c0046j);
        this.f899f = new p000a.b();
        this.f900g = bVar;
        this.f861a.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, b bVar, E.b bVar2) {
        E.e eVarD = LifecycleCallback.d(activity);
        f fVar = (f) eVarD.b("ConnectionlessLifecycleHelper", f.class);
        if (fVar == null) {
            fVar = new f(eVarD, bVar, C0046j.n());
        }
        AbstractC0066n.j(bVar2, "ApiKey cannot be null");
        fVar.f899f.add(bVar2);
        bVar.c(fVar);
    }

    private final void v() {
        if (this.f899f.isEmpty()) {
            return;
        }
        this.f900g.c(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.A, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.A, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.f900g.d(this);
    }

    @Override // com.google.android.gms.common.api.internal.A
    protected final void m(C0038b c0038b, int i2) {
        this.f900g.F(c0038b, i2);
    }

    @Override // com.google.android.gms.common.api.internal.A
    protected final void n() {
        this.f900g.a();
    }

    final p000a.b t() {
        return this.f899f;
    }
}
