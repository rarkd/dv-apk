package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0317f3 extends AbstractC0358o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2182e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0317f3(C0401w3 c0401w3, InterfaceC0316f2 interfaceC0316f2) {
        super(interfaceC0316f2);
        this.f2182e = c0401w3;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0358o
    public final void c() {
        C0401w3 c0401w3 = this.f2182e;
        c0401w3.h();
        if (c0401w3.z()) {
            c0401w3.f2160a.f().v().a("Inactivity, disconnecting from the service");
            c0401w3.Q();
        }
    }
}
