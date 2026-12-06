package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class J1 extends T3 implements A4 {
    /* synthetic */ J1(B1 b1) {
        super(K1.zza);
    }

    public final J1 A(int i2, N1 n1) {
        o();
        K1.M((K1) this.f1299j, i2, (O1) n1.m());
        return this;
    }

    public final J1 B(int i2, O1 o1) {
        o();
        K1.M((K1) this.f1299j, i2, o1);
        return this;
    }

    public final J1 C(long j2) {
        o();
        K1.T((K1) this.f1299j, j2);
        return this;
    }

    public final J1 D(long j2) {
        o();
        K1.S((K1) this.f1299j, j2);
        return this;
    }

    public final O1 E(int i2) {
        return ((K1) this.f1299j).J(i2);
    }

    public final String F() {
        return ((K1) this.f1299j).K();
    }

    public final List G() {
        return Collections.unmodifiableList(((K1) this.f1299j).L());
    }

    public final boolean H() {
        return ((K1) this.f1299j).W();
    }

    public final int r() {
        return ((K1) this.f1299j).E();
    }

    public final long s() {
        return ((K1) this.f1299j).F();
    }

    public final long t() {
        return ((K1) this.f1299j).G();
    }

    public final J1 u(Iterable iterable) {
        o();
        K1.O((K1) this.f1299j, iterable);
        return this;
    }

    public final J1 v(N1 n1) {
        o();
        K1.N((K1) this.f1299j, (O1) n1.m());
        return this;
    }

    public final J1 w(O1 o1) {
        o();
        K1.N((K1) this.f1299j, o1);
        return this;
    }

    public final J1 x() {
        o();
        ((K1) this.f1299j).zze = V3.p();
        return this;
    }

    public final J1 y(int i2) {
        o();
        K1.Q((K1) this.f1299j, i2);
        return this;
    }

    public final J1 z(String str) {
        o();
        K1.R((K1) this.f1299j, str);
        return this;
    }
}
