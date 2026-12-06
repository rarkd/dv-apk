package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0154g4 extends AbstractC0174j3 implements RandomAccess, InterfaceC0161h4 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C0154g4 f1429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final InterfaceC0161h4 f1430l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f1431j;

    static {
        C0154g4 c0154g4 = new C0154g4(10);
        f1429k = c0154g4;
        c0154g4.b();
        f1430l = c0154g4;
    }

    public C0154g4(int i2) {
        this.f1431j = new ArrayList(i2);
    }

    private static String h(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC0278y3 ? ((AbstractC0278y3) obj).w(AbstractC0123c4.f1384b) : AbstractC0123c4.g((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        d();
        this.f1431j.add(i2, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        d();
        if (collection instanceof InterfaceC0161h4) {
            collection = ((InterfaceC0161h4) collection).f();
        }
        boolean zAddAll = this.f1431j.addAll(i2, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f1431j.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final InterfaceC0161h4 e() {
        return c() ? new V4(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final List f() {
        return Collections.unmodifiableList(this.f1431j);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final String get(int i2) {
        Object obj = this.f1431j.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0278y3) {
            AbstractC0278y3 abstractC0278y3 = (AbstractC0278y3) obj;
            String strW = abstractC0278y3.w(AbstractC0123c4.f1384b);
            if (abstractC0278y3.r()) {
                this.f1431j.set(i2, strW);
            }
            return strW;
        }
        byte[] bArr = (byte[]) obj;
        String strG = AbstractC0123c4.g(bArr);
        if (AbstractC0123c4.h(bArr)) {
            this.f1431j.set(i2, strG);
        }
        return strG;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0115b4
    public final /* bridge */ /* synthetic */ InterfaceC0115b4 i(int i2) {
        if (i2 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i2);
        arrayList.addAll(this.f1431j);
        return new C0154g4(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final void n(AbstractC0278y3 abstractC0278y3) {
        d();
        this.f1431j.add(abstractC0278y3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0161h4
    public final Object q(int i2) {
        return this.f1431j.get(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        d();
        Object objRemove = this.f1431j.remove(i2);
        ((AbstractList) this).modCount++;
        return h(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        d();
        return h(this.f1431j.set(i2, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1431j.size();
    }

    private C0154g4(ArrayList arrayList) {
        this.f1431j = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
