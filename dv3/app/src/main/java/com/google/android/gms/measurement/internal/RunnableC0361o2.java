package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0361o2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f2360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2361j;

    RunnableC0361o2(J2 j2, long j3) {
        this.f2361j = j2;
        this.f2360i = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2361j.f2160a.F().f2491k.b(this.f2360i);
        this.f2361j.f2160a.f().q().b("Session timeout duration set", Long.valueOf(this.f2360i));
    }
}
