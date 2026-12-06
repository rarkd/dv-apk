package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class V4 extends AbstractList implements RandomAccess, InterfaceC0161h4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0161h4 f1330i;

    public V4(InterfaceC0161h4 interfaceC0161h4) {
        this.f1330i = interfaceC0161h4;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final InterfaceC0161h4 e() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final List f() {
        return this.f1330i.f();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i2) {
        return ((C0154g4) this.f1330i).get(i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new U4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        return new T4(this, i2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final void n(AbstractC0278y3 abstractC0278y3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final Object q(int i2) {
        return this.f1330i.q(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1330i.size();
    }
}
