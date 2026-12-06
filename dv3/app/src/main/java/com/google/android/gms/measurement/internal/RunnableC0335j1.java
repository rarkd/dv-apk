package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0335j1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0330i1 f2242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f2243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Throwable f2244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final byte[] f2245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f2246m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f2247n;

    /* synthetic */ RunnableC0335j1(String str, InterfaceC0330i1 interfaceC0330i1, int i2, Throwable th, byte[] bArr, Map map, V.h hVar) {
        AbstractC0066n.i(interfaceC0330i1);
        this.f2242i = interfaceC0330i1;
        this.f2243j = i2;
        this.f2244k = th;
        this.f2245l = bArr;
        this.f2246m = str;
        this.f2247n = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2242i.a(this.f2246m, this.f2243j, this.f2244k, this.f2245l, this.f2247n);
    }
}
