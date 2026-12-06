package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0377s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f2465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0382t f2466b;

    C0377s(C0382t c0382t) {
        this.f2466b = c0382t;
        this.f2465a = c0382t.f2480i.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f2465a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2465a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
