package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class G2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f1725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1726j;

    G2(J2 j2, boolean z2) {
        this.f1726j = j2;
        this.f1725i = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = this.f1726j.f2160a.o();
        boolean zN = this.f1726j.f2160a.n();
        this.f1726j.f2160a.k(this.f1725i);
        if (zN == this.f1725i) {
            this.f1726j.f2160a.f().v().b("Default data collection state already set to", Boolean.valueOf(this.f1725i));
        }
        if (this.f1726j.f2160a.o() == zO || this.f1726j.f2160a.o() != this.f1726j.f2160a.n()) {
            this.f1726j.f2160a.f().x().c("Default data collection is different than actual status", Boolean.valueOf(this.f1725i), Boolean.valueOf(zO));
        }
        this.f1726j.P();
    }
}
