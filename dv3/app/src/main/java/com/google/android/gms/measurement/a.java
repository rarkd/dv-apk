package com.google.android.gms.measurement;

import F.AbstractC0066n;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.J2;
import com.google.android.gms.measurement.internal.K1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f1649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final J2 f1650b;

    public a(K1 k1) {
        super(null);
        AbstractC0066n.i(k1);
        this.f1649a = k1;
        this.f1650b = k1.I();
    }

    @Override // V.w
    public final long b() {
        return this.f1649a.N().r0();
    }

    @Override // V.w
    public final String f() {
        return this.f1650b.V();
    }

    @Override // V.w
    public final String g() {
        return this.f1650b.W();
    }

    @Override // V.w
    public final int h(String str) {
        this.f1650b.Q(str);
        return 25;
    }

    @Override // V.w
    public final String i() {
        return this.f1650b.X();
    }

    @Override // V.w
    public final String j() {
        return this.f1650b.V();
    }

    @Override // V.w
    public final void k(String str) {
        this.f1649a.y().l(str, this.f1649a.a().b());
    }

    @Override // V.w
    public final Map l(String str, String str2, boolean z2) {
        return this.f1650b.a0(str, str2, z2);
    }

    @Override // V.w
    public final void m(String str) {
        this.f1649a.y().m(str, this.f1649a.a().b());
    }

    @Override // V.w
    public final void n(Bundle bundle) {
        this.f1650b.D(bundle);
    }

    @Override // V.w
    public final void o(String str, String str2, Bundle bundle) {
        this.f1649a.I().o(str, str2, bundle);
    }

    @Override // V.w
    public final void p(String str, String str2, Bundle bundle) {
        this.f1650b.r(str, str2, bundle);
    }

    @Override // V.w
    public final List q(String str, String str2) {
        return this.f1650b.Z(str, str2);
    }
}
