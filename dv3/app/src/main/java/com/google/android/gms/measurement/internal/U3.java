package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class U3 implements InterfaceC0330i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b4 f1924b;

    U3(b4 b4Var, String str) {
        this.f1924b = b4Var;
        this.f1923a = str;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0330i1
    public final void a(String str, int i2, Throwable th, byte[] bArr, Map map) {
        this.f1924b.p(i2, th, bArr, this.f1923a);
    }
}
