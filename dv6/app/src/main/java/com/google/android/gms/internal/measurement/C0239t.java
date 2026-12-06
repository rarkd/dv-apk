package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0239t implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1558a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0253v f1559b;

    C0239t(C0253v c0253v) {
        this.f1559b = c0253v;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1558a < this.f1559b.f1595i.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i2 = this.f1558a;
        if (i2 >= this.f1559b.f1595i.length()) {
            throw new NoSuchElementException();
        }
        this.f1558a = i2 + 1;
        return new C0253v(String.valueOf(i2));
    }
}
