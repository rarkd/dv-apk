package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
abstract class R3 extends Q3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1896c;

    R3(b4 b4Var) {
        super(b4Var);
        this.f1885b.r();
    }

    protected final void i() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f1896c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f1885b.m();
        this.f1896c = true;
    }

    final boolean k() {
        return this.f1896c;
    }

    protected abstract boolean l();
}
