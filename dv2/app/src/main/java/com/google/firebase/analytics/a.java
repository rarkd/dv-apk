package com.google.firebase.analytics;

import V.w;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.V0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ V0 f2585a;

    a(V0 v1) {
        this.f2585a = v1;
    }

    @Override // V.w
    public final long b() {
        return this.f2585a.m();
    }

    @Override // V.w
    public final String f() {
        return this.f2585a.s();
    }

    @Override // V.w
    public final String g() {
        return this.f2585a.t();
    }

    @Override // V.w
    public final int h(String str) {
        return this.f2585a.l(str);
    }

    @Override // V.w
    public final String i() {
        return this.f2585a.u();
    }

    @Override // V.w
    public final String j() {
        return this.f2585a.v();
    }

    @Override // V.w
    public final void k(String str) {
        this.f2585a.B(str);
    }

    @Override // V.w
    public final Map l(String str, String str2, boolean z2) {
        return this.f2585a.x(str, str2, z2);
    }

    @Override // V.w
    public final void m(String str) {
        this.f2585a.D(str);
    }

    @Override // V.w
    public final void n(Bundle bundle) {
        this.f2585a.b(bundle);
    }

    @Override // V.w
    public final void o(String str, String str2, Bundle bundle) {
        this.f2585a.C(str, str2, bundle);
    }

    @Override // V.w
    public final void p(String str, String str2, Bundle bundle) {
        this.f2585a.E(str, str2, bundle);
    }

    @Override // V.w
    public final List q(String str, String str2) {
        return this.f2585a.w(str, str2);
    }
}
