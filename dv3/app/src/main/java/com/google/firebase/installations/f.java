package com.google.firebase.installations;

import Z.j;

/* JADX INFO: loaded from: classes.dex */
class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f2625a;

    public f(j jVar) {
        this.f2625a = jVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(o0.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f2625a.e(dVar.d());
        return true;
    }
}
