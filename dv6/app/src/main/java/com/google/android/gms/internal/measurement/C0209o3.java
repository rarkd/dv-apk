package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0209o3 extends AbstractC0223q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1469a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0278y3 f1471c;

    C0209o3(AbstractC0278y3 abstractC0278y3) {
        this.f1471c = abstractC0278y3;
        this.f1470b = abstractC0278y3.h();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0236s3
    public final byte a() {
        int i2 = this.f1469a;
        if (i2 >= this.f1470b) {
            throw new NoSuchElementException();
        }
        this.f1469a = i2 + 1;
        return this.f1471c.g(i2);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1469a < this.f1470b;
    }
}
