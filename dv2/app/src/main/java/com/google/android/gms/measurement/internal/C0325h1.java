package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0325h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f2213d;

    public C0325h1(String str, String str2, Bundle bundle, long j2) {
        this.f2210a = str;
        this.f2211b = str2;
        this.f2213d = bundle;
        this.f2212c = j2;
    }

    public static C0325h1 b(C0392v c0392v) {
        return new C0325h1(c0392v.f2525i, c0392v.f2527k, c0392v.f2526j.h(), c0392v.f2528l);
    }

    public final C0392v a() {
        return new C0392v(this.f2210a, new C0382t(new Bundle(this.f2213d)), this.f2211b, this.f2212c);
    }

    public final String toString() {
        return "origin=" + this.f2211b + ",name=" + this.f2210a + ",params=" + this.f2213d.toString();
    }
}
