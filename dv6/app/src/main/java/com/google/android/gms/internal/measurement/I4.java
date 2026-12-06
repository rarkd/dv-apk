package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class I4 extends AbstractC0174j3 implements RandomAccess {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final I4 f1068l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Object[] f1069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1070k;

    static {
        I4 i4 = new I4(new Object[0], 0);
        f1068l = i4;
        i4.b();
    }

    private I4(Object[] objArr, int i2) {
        this.f1069j = objArr;
        this.f1070k = i2;
    }

    public static I4 g() {
        return f1068l;
    }

    private final String h(int i2) {
        return "Index:" + i2 + ", Size:" + this.f1070k;
    }

    private final void j(int i2) {
        if (i2 < 0 || i2 >= this.f1070k) {
            throw new IndexOutOfBoundsException(h(i2));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        d();
        if (i2 < 0 || i2 > (i3 = this.f1070k)) {
            throw new IndexOutOfBoundsException(h(i2));
        }
        Object[] objArr = this.f1069j;
        if (i3 < objArr.length) {
            System.arraycopy(objArr, i2, objArr, i2 + 1, i3 - i2);
        } else {
            Object[] objArr2 = new Object[((i3 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i2);
            System.arraycopy(this.f1069j, i2, objArr2, i2 + 1, this.f1070k - i2);
            this.f1069j = objArr2;
        }
        this.f1069j[i2] = obj;
        this.f1070k++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        j(i2);
        return this.f1069j[i2];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0115b4
    public final /* bridge */ /* synthetic */ InterfaceC0115b4 i(int i2) {
        if (i2 >= this.f1070k) {
            return new I4(Arrays.copyOf(this.f1069j, i2), this.f1070k);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        d();
        j(i2);
        Object[] objArr = this.f1069j;
        Object obj = objArr[i2];
        int i3 = this.f1070k;
        if (i2 < i3 - 1) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, (i3 - i2) - 1);
        }
        this.f1070k--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        d();
        j(i2);
        Object[] objArr = this.f1069j;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1070k;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i2 = this.f1070k;
        Object[] objArr = this.f1069j;
        if (i2 == objArr.length) {
            this.f1069j = Arrays.copyOf(objArr, ((i2 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f1069j;
        int i3 = this.f1070k;
        this.f1070k = i3 + 1;
        objArr2[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
