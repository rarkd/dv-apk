package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0134e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1397a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0142f f1398b;

    C0134e(C0142f c0142f) {
        this.f1398b = c0142f;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1397a < this.f1398b.t();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f1397a < this.f1398b.t()) {
            C0142f c0142f = this.f1398b;
            int i2 = this.f1397a;
            this.f1397a = i2 + 1;
            return c0142f.u(i2);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.f1397a);
    }
}
