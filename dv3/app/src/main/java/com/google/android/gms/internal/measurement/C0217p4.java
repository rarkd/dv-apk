package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0217p4 extends AbstractC0174j3 implements RandomAccess, InterfaceC0107a4, G4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final C0217p4 f1478l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f1479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1480k;

    static {
        C0217p4 c0217p4 = new C0217p4(new long[0], 0);
        f1478l = c0217p4;
        c0217p4.b();
    }

    private C0217p4(long[] jArr, int i2) {
        this.f1479j = jArr;
        this.f1480k = i2;
    }

    public static C0217p4 g() {
        return f1478l;
    }

    private final String j(int i2) {
        return "Index:" + i2 + ", Size:" + this.f1480k;
    }

    private final void k(int i2) {
        if (i2 < 0 || i2 >= this.f1480k) {
            throw new IndexOutOfBoundsException(j(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0107a4
    public final long a(int i2) {
        k(i2);
        return this.f1479j[i2];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i2 < 0 || i2 > (i3 = this.f1480k)) {
            throw new IndexOutOfBoundsException(j(i2));
        }
        long[] jArr = this.f1479j;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[((i3 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.f1479j, i2, jArr2, i2 + 1, this.f1480k - i2);
            this.f1479j = jArr2;
        }
        this.f1479j[i2] = jLongValue;
        this.f1480k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        AbstractC0123c4.e(collection);
        if (!(collection instanceof C0217p4)) {
            return super.addAll(collection);
        }
        C0217p4 c0217p4 = (C0217p4) collection;
        int i2 = c0217p4.f1480k;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.f1480k;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        long[] jArr = this.f1479j;
        if (i4 > jArr.length) {
            this.f1479j = Arrays.copyOf(jArr, i4);
        }
        System.arraycopy(c0217p4.f1479j, 0, this.f1479j, this.f1480k, c0217p4.f1480k);
        this.f1480k = i4;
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
        if (!(obj instanceof C0217p4)) {
            return super.equals(obj);
        }
        C0217p4 c0217p4 = (C0217p4) obj;
        if (this.f1480k != c0217p4.f1480k) {
            return false;
        }
        long[] jArr = c0217p4.f1479j;
        for (int i2 = 0; i2 < this.f1480k; i2++) {
            if (this.f1479j[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        k(i2);
        return Long.valueOf(this.f1479j[i2]);
    }

    public final void h(long j2) {
        d();
        int i2 = this.f1480k;
        long[] jArr = this.f1479j;
        if (i2 == jArr.length) {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            this.f1479j = jArr2;
        }
        long[] jArr3 = this.f1479j;
        int i3 = this.f1480k;
        this.f1480k = i3 + 1;
        jArr3[i3] = j2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i2 = 0; i2 < this.f1480k; i2++) {
            iC = (iC * 31) + AbstractC0123c4.c(this.f1479j[i2]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i2 = this.f1480k;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f1479j[i3] == jLongValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0115b4
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0107a4 i(int i2) {
        if (i2 >= this.f1480k) {
            return new C0217p4(Arrays.copyOf(this.f1479j, i2), this.f1480k);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        d();
        k(i2);
        long[] jArr = this.f1479j;
        long j2 = jArr[i2];
        int i3 = this.f1480k;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, (i3 - i2) - 1);
        }
        this.f1480k--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i2, int i3) {
        d();
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f1479j;
        System.arraycopy(jArr, i3, jArr, i2, this.f1480k - i3);
        this.f1480k -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        k(i2);
        long[] jArr = this.f1479j;
        long j2 = jArr[i2];
        jArr[i2] = jLongValue;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1480k;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0174j3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Long) obj).longValue());
        return true;
    }
}
