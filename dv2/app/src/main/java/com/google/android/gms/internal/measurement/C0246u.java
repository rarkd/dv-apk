package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0246u implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1584a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0253v f1585b;

    C0246u(C0253v c0253v) {
        this.f1585b = c0253v;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1584a < this.f1585b.f1595i.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i2 = this.f1584a;
        C0253v c0253v = this.f1585b;
        if (i2 >= c0253v.f1595i.length()) {
            throw new NoSuchElementException();
        }
        String str = c0253v.f1595i;
        this.f1584a = i2 + 1;
        return new C0253v(String.valueOf(str.charAt(i2)));
    }
}
