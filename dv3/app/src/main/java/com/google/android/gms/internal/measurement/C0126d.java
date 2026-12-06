package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0126d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f1390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f1391b;

    C0126d(C0142f c0142f, Iterator it, Iterator it2) {
        this.f1390a = it;
        this.f1391b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1390a.hasNext()) {
            return true;
        }
        return this.f1391b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f1390a.hasNext()) {
            return new C0253v(((Integer) this.f1390a.next()).toString());
        }
        if (this.f1391b.hasNext()) {
            return new C0253v((String) this.f1391b.next());
        }
        throw new NoSuchElementException();
    }
}
