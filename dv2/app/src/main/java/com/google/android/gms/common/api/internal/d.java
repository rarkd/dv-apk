package com.google.android.gms.common.api.internal;

import Z.AbstractC0091i;
import Z.InterfaceC0086d;

/* JADX INFO: loaded from: classes.dex */
final class d implements InterfaceC0086d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Z.j f895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f896b;

    d(e eVar, Z.j jVar) {
        this.f896b = eVar;
        this.f895a = jVar;
    }

    @Override // Z.InterfaceC0086d
    public final void a(AbstractC0091i abstractC0091i) {
        this.f896b.f898b.remove(this.f895a);
    }
}
