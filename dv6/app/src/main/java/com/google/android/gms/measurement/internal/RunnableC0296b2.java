package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0296b2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f2098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0301c2 f2099m;

    RunnableC0296b2(BinderC0301c2 binderC0301c2, String str, String str2, String str3, long j2) {
        this.f2099m = binderC0301c2;
        this.f2095i = str;
        this.f2096j = str2;
        this.f2097k = str3;
        this.f2098l = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f2095i;
        if (str == null) {
            this.f2099m.f2136a.w(this.f2096j, null);
        } else {
            this.f2099m.f2136a.w(this.f2096j, new P2(this.f2097k, str, this.f2098l));
        }
    }
}
