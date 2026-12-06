package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0371q2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Object f2430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f2431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ J2 f2432m;

    RunnableC0371q2(J2 j2, String str, String str2, Object obj, long j3) {
        this.f2432m = j2;
        this.f2428i = str;
        this.f2429j = str2;
        this.f2430k = obj;
        this.f2431l = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2432m.M(this.f2428i, this.f2429j, this.f2430k, this.f2431l);
    }
}
