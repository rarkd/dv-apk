package p000a;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, Set {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f556m = new int[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object[] f557n = new Object[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Object[] f558o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f559p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Object[] f560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f561r;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Object[] f563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f564k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e f565l;

    class a extends e {
        a() {
        }

        @Override // p000a.e
        protected void a() {
            b.this.clear();
        }

        @Override // p000a.e
        protected Object b(int i2, int i3) {
            return b.this.f563j[i2];
        }

        @Override // p000a.e
        protected Map c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // p000a.e
        protected int d() {
            return b.this.f564k;
        }

        @Override // p000a.e
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // p000a.e
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // p000a.e
        protected void g(Object obj, Object obj2) {
            b.this.add(obj);
        }

        @Override // p000a.e
        protected void h(int i2) {
            b.this.p(i2);
        }

        @Override // p000a.e
        protected Object i(int i2, Object obj) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void d(int i2) {
        if (i2 == 8) {
            synchronized (b.class) {
                try {
                    Object[] objArr = f560q;
                    if (objArr != null) {
                        this.f563j = objArr;
                        f560q = (Object[]) objArr[0];
                        this.f562i = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f561r--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i2 == 4) {
            synchronized (b.class) {
                try {
                    Object[] objArr2 = f558o;
                    if (objArr2 != null) {
                        this.f563j = objArr2;
                        f558o = (Object[]) objArr2[0];
                        this.f562i = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f559p--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f562i = new int[i2];
        this.f563j = new Object[i2];
    }

    private static void h(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                try {
                    if (f561r < 10) {
                        objArr[0] = f560q;
                        objArr[1] = iArr;
                        for (int i3 = i2 - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f560q = objArr;
                        f561r++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                try {
                    if (f559p < 10) {
                        objArr[0] = f558o;
                        objArr[1] = iArr;
                        for (int i4 = i2 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f558o = objArr;
                        f559p++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private e j() {
        if (this.f565l == null) {
            this.f565l = new a();
        }
        return this.f565l;
    }

    private int k(Object obj, int i2) {
        int i3 = this.f564k;
        if (i3 == 0) {
            return -1;
        }
        int iA = c.a(this.f562i, i3, i2);
        if (iA < 0 || obj.equals(this.f563j[iA])) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f562i[i4] == i2) {
            if (obj.equals(this.f563j[i4])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f562i[i5] == i2; i5--) {
            if (obj.equals(this.f563j[i5])) {
                return i5;
            }
        }
        return ~i4;
    }

    private int l() {
        int i2 = this.f564k;
        if (i2 == 0) {
            return -1;
        }
        int iA = c.a(this.f562i, i2, 0);
        if (iA < 0 || this.f563j[iA] == null) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f562i[i3] == 0) {
            if (this.f563j[i3] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f562i[i4] == 0; i4--) {
            if (this.f563j[i4] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i2;
        int iK;
        if (obj == null) {
            iK = l();
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iK = k(obj, iHashCode);
        }
        if (iK >= 0) {
            return false;
        }
        int i3 = ~iK;
        int i4 = this.f564k;
        int[] iArr = this.f562i;
        if (i4 >= iArr.length) {
            int i5 = 8;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.f563j;
            d(i5);
            int[] iArr2 = this.f562i;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f563j, 0, objArr.length);
            }
            h(iArr, objArr, this.f564k);
        }
        int i6 = this.f564k;
        if (i3 < i6) {
            int[] iArr3 = this.f562i;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f563j;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f564k - i3);
        }
        this.f562i[i3] = i2;
        this.f563j[i3] = obj;
        this.f564k++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        g(this.f564k + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i2 = this.f564k;
        if (i2 != 0) {
            h(this.f562i, this.f563j, i2);
            this.f562i = f556m;
            this.f563j = f557n;
            this.f564k = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f564k; i2++) {
                try {
                    if (!set.contains(r(i2))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public void g(int i2) {
        int[] iArr = this.f562i;
        if (iArr.length < i2) {
            Object[] objArr = this.f563j;
            d(i2);
            int i3 = this.f564k;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f562i, 0, i3);
                System.arraycopy(objArr, 0, this.f563j, 0, this.f564k);
            }
            h(iArr, objArr, this.f564k);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f562i;
        int i2 = this.f564k;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    public int indexOf(Object obj) {
        return obj == null ? l() : k(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f564k <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return j().m().iterator();
    }

    public Object p(int i2) {
        Object[] objArr = this.f563j;
        Object obj = objArr[i2];
        int i3 = this.f564k;
        if (i3 <= 1) {
            h(this.f562i, objArr, i3);
            this.f562i = f556m;
            this.f563j = f557n;
            this.f564k = 0;
        } else {
            int[] iArr = this.f562i;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                int i4 = i3 - 1;
                this.f564k = i4;
                if (i2 < i4) {
                    int i5 = i2 + 1;
                    System.arraycopy(iArr, i5, iArr, i2, i4 - i2);
                    Object[] objArr2 = this.f563j;
                    System.arraycopy(objArr2, i5, objArr2, i2, this.f564k - i2);
                }
                this.f563j[this.f564k] = null;
            } else {
                d(i3 > 8 ? i3 + (i3 >> 1) : 8);
                this.f564k--;
                if (i2 > 0) {
                    System.arraycopy(iArr, 0, this.f562i, 0, i2);
                    System.arraycopy(objArr, 0, this.f563j, 0, i2);
                }
                int i6 = this.f564k;
                if (i2 < i6) {
                    int i7 = i2 + 1;
                    System.arraycopy(iArr, i7, this.f562i, i2, i6 - i2);
                    System.arraycopy(objArr, i7, this.f563j, i2, this.f564k - i2);
                }
            }
        }
        return obj;
    }

    public Object r(int i2) {
        return this.f563j[i2];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        p(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z2 = false;
        for (int i2 = this.f564k - 1; i2 >= 0; i2--) {
            if (!collection.contains(this.f563j[i2])) {
                p(i2);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f564k;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i2 = this.f564k;
        Object[] objArr = new Object[i2];
        System.arraycopy(this.f563j, 0, objArr, 0, i2);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f564k * 14);
        sb.append('{');
        for (int i2 = 0; i2 < this.f564k; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objR = r(i2);
            if (objR != this) {
                sb.append(objR);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public b(int i2) {
        if (i2 == 0) {
            this.f562i = f556m;
            this.f563j = f557n;
        } else {
            d(i2);
        }
        this.f564k = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f564k) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f564k);
        }
        System.arraycopy(this.f563j, 0, objArr, 0, this.f564k);
        int length = objArr.length;
        int i2 = this.f564k;
        if (length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
