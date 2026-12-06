package com.google.android.gms.common.api.internal;

import C.C0038b;
import F.AbstractC0055c;
import F.InterfaceC0061i;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class o implements AbstractC0055c.InterfaceC0002c, E.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D.a.f f924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E.b f925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0061i f926c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f927d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f928e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ b f929f;

    public o(b bVar, D.a.f fVar, E.b bVar2) {
        this.f929f = bVar;
        this.f924a = fVar;
        this.f925b = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        InterfaceC0061i interfaceC0061i;
        if (!this.f928e || (interfaceC0061i = this.f926c) == null) {
            return;
        }
        this.f924a.l(interfaceC0061i, this.f927d);
    }

    @Override // E.u
    public final void a(InterfaceC0061i interfaceC0061i, Set set) {
        if (interfaceC0061i == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new C0038b(4));
        } else {
            this.f926c = interfaceC0061i;
            this.f927d = set;
            h();
        }
    }

    @Override // F.AbstractC0055c.InterfaceC0002c
    public final void b(C0038b c0038b) {
        this.f929f.f886p.post(new n(this, c0038b));
    }

    @Override // E.u
    public final void c(C0038b c0038b) {
        l lVar = (l) this.f929f.f882l.get(this.f925b);
        if (lVar != null) {
            lVar.H(c0038b);
        }
    }
}
