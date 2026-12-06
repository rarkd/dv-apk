package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0404x1 extends Z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2555b;

    AbstractC0404x1(K1 k1) {
        super(k1);
        this.f2160a.i();
    }

    protected final void i() {
        if (!m()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f2555b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (n()) {
            return;
        }
        this.f2160a.g();
        this.f2555b = true;
    }

    public final void k() {
        if (this.f2555b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f2160a.g();
        this.f2555b = true;
    }

    protected void l() {
    }

    final boolean m() {
        return this.f2555b;
    }

    protected abstract boolean n();
}
