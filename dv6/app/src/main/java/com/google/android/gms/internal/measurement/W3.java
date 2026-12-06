package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class W3 extends AbstractC0174j3 implements RandomAccess, Z3, G4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final W3 f1338l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f1339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1340k;

    static {
        W3 w3 = new W3(new int[0], 0);
        f1338l = w3;
        w3.b();
    }

    private W3(int[] iArr, int i2) {
        this.f1339j = iArr;
        this.f1340k = i2;
    }

    public static W3 h() {
        return f1338l;
    }

    private final String k(int i2) {
        return "Index:" + i2 + ", Size:" + this.f1340k;
    }

    private final void l(int i2) {
        if (i2 < 0 || i2 >= this.f1340k) {
            throw new IndexOutOfBoundsException(k(i2));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i2 < 0 || i2 > (i3 = this.f1340k)) {
            throw new IndexOutOfBoundsException(k(i2));
        }
        int[] iArr = this.f1339j;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i3 - i2);
        } else {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.f1339j, i2, iArr2, i2 + 1, this.f1340k - i2);
            this.f1339j = iArr2;
        }
        this.f1339j[i2] = iIntValue;
        this.f1340k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        AbstractC0123c4.e(collection);
        if (!(collection instanceof W3)) {
            return super.addAll(collection);
        }
        W3 w3 = (W3) collection;
        int i2 = w3.f1340k;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.f1340k;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        int[] iArr = this.f1339j;
        if (i4 > iArr.length) {
            this.f1339j = Arrays.copyOf(iArr, i4);
        }
        System.arraycopy(w3.f1339j, 0, this.f1339j, this.f1340k, w3.f1340k);
        this.f1340k = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W3)) {
            return super.equals(obj);
        }
        W3 w3 = (W3) obj;
        if (this.f1340k != w3.f1340k) {
            return false;
        }
        int[] iArr = w3.f1339j;
        for (int i2 = 0; i2 < this.f1340k; i2++) {
            if (this.f1339j[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    public final int g(int i2) {
        l(i2);
        return this.f1339j[i2];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        l(i2);
        return Integer.valueOf(this.f1339j[i2]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.f1340k; i3++) {
            i2 = (i2 * 31) + this.f1339j[i3];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i2 = this.f1340k;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f1339j[i3] == iIntValue) {
                return i3;
            }
        }
        return -1;
    }

    public final void j(int i2) {
        d();
        int i3 = this.f1340k;
        int[] iArr = this.f1339j;
        if (i3 == iArr.length) {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.f1339j = iArr2;
        }
        int[] iArr3 = this.f1339j;
        int i4 = this.f1340k;
        this.f1340k = i4 + 1;
        iArr3[i4] = i2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0115b4
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final Z3 i(int i2) {
        if (i2 >= this.f1340k) {
            return new W3(Arrays.copyOf(this.f1339j, i2), this.f1340k);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        d();
        l(i2);
        int[] iArr = this.f1339j;
        int i3 = iArr[i2];
        int i4 = this.f1340k;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, (i4 - i2) - 1);
        }
        this.f1340k--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i2, int i3) {
        d();
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f1339j;
        System.arraycopy(iArr, i3, iArr, i2, this.f1340k - i3);
        this.f1340k -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        l(i2);
        int[] iArr = this.f1339j;
        int i3 = iArr[i2];
        iArr[i2] = iIntValue;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1340k;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        j(((Integer) obj).intValue());
        return true;
    }
}
