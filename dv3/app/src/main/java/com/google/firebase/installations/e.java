package com.google.firebase.installations;

import Z.j;

/* JADX INFO: loaded from: classes.dex */
class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f2624b;

    public e(i iVar, j jVar) {
        this.f2623a = iVar;
        this.f2624b = jVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(Exception exc) {
        this.f2624b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(o0.d dVar) {
        if (!dVar.k() || this.f2623a.f(dVar)) {
            return false;
        }
        this.f2624b.c(g.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }
}
