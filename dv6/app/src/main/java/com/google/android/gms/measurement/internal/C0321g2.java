package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0321g2 implements V.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ K1 f2196a;

    C0321g2(C0326h2 c0326h2, K1 k1) {
        this.f2196a = k1;
    }

    @Override // V.g
    public final boolean a() {
        return this.f2196a.q() && Log.isLoggable(this.f2196a.f().C(), 3);
    }
}
