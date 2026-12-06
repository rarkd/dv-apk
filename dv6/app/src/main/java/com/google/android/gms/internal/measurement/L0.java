package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
abstract class L0 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f1101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f1102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f1103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ V0 f1104l;

    L0(V0 v1, boolean z2) {
        this.f1104l = v1;
        this.f1101i = v1.f1310b.a();
        this.f1102j = v1.f1310b.b();
        this.f1103k = z2;
    }

    abstract void a();

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1104l.f1315g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e2) {
            this.f1104l.h(e2, false, this.f1103k);
            b();
        }
    }
}
