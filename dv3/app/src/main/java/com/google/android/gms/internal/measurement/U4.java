package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class U4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ V4 f1307b;

    U4(V4 v4) {
        this.f1307b = v4;
        this.f1306a = v4.f1330i.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1306a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f1306a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
