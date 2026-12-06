package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class O3 extends AbstractC0358o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ P3 f1858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O3(P3 p3, InterfaceC0316f2 interfaceC0316f2) {
        super(interfaceC0316f2);
        this.f1858e = p3;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0358o
    public final void c() {
        this.f1858e.m();
        this.f1858e.f2160a.f().v().a("Starting upload from DelayedRunnable");
        this.f1858e.f1885b.C();
    }
}
