package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0366p2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ long f2403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ Bundle f2404l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f2405m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ boolean f2406n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ boolean f2407o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ String f2408p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ J2 f2409q;

    RunnableC0366p2(J2 j2, String str, String str2, long j3, Bundle bundle, boolean z2, boolean z3, boolean z4, String str3) {
        this.f2409q = j2;
        this.f2401i = str;
        this.f2402j = str2;
        this.f2403k = j3;
        this.f2404l = bundle;
        this.f2405m = z2;
        this.f2406n = z3;
        this.f2407o = z4;
        this.f2408p = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2409q.w(this.f2401i, this.f2402j, this.f2403k, this.f2404l, this.f2405m, this.f2406n, this.f2407o, this.f2408p);
    }
}
