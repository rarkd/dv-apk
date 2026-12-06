package com.google.android.gms.common.api.internal;

import C.C0038b;
import C.C0046j;
import Z.AbstractC0091i;
import android.app.Activity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class p extends A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Z.j f930f;

    private p(E.e eVar) {
        super(eVar, C0046j.n());
        this.f930f = new Z.j();
        this.f861a.a("GmsAvailabilityHelper", this);
    }

    public static p t(Activity activity) {
        E.e eVarD = LifecycleCallback.d(activity);
        p pVar = (p) eVarD.b("GmsAvailabilityHelper", p.class);
        if (pVar == null) {
            return new p(eVarD);
        }
        if (pVar.f930f.a().l()) {
            pVar.f930f = new Z.j();
        }
        return pVar;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        this.f930f.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.A
    protected final void m(C0038b c0038b, int i2) {
        String strG = c0038b.g();
        if (strG == null) {
            strG = "Error connecting to Google Play services";
        }
        this.f930f.b(new D.b(new Status(c0038b, strG, c0038b.d())));
    }

    @Override // com.google.android.gms.common.api.internal.A
    protected final void n() {
        Activity activityC = this.f861a.c();
        if (activityC == null) {
            this.f930f.d(new D.b(new Status(8)));
            return;
        }
        int iG = this.f860e.g(activityC);
        if (iG == 0) {
            this.f930f.e(null);
        } else {
            if (this.f930f.a().l()) {
                return;
            }
            s(new C0038b(iG, null), 0);
        }
    }

    public final AbstractC0091i u() {
        return this.f930f.a();
    }
}
