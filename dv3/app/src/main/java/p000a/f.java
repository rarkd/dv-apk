package p000a;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Object[] f593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static int f594m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static Object[] f595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static int f596o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Object[] f598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f599k;

    public f() {
        this.f597i = c.f567a;
        this.f598j = c.f569c;
        this.f599k = 0;
    }

    private void a(int i2) {
        if (i2 == 8) {
            synchronized (a.class) {
                try {
                    Object[] objArr = f595n;
                    if (objArr != null) {
                        this.f598j = objArr;
                        f595n = (Object[]) objArr[0];
                        this.f597i = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f596o--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i2 == 4) {
            synchronized (a.class) {
                try {
                    Object[] objArr2 = f593l;
                    if (objArr2 != null) {
                        this.f598j = objArr2;
                        f593l = (Object[]) objArr2[0];
                        this.f597i = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f594m--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f597i = new int[i2];
        this.f598j = new Object[i2 << 1];
    }

    private static int b(int[] iArr, int i2, int i3) {
        try {
            return c.a(iArr, i2, i3);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (a.class) {
                try {
                    if (f596o < 10) {
                        objArr[0] = f595n;
                        objArr[1] = iArr;
                        for (int i3 = (i2 << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f595n = objArr;
                        f596o++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (a.class) {
                try {
                    if (f594m < 10) {
                        objArr[0] = f593l;
                        objArr[1] = iArr;
                        for (int i4 = (i2 << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f593l = objArr;
                        f594m++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void c(int i2) {
        int i3 = this.f599k;
        int[] iArr = this.f597i;
        if (iArr.length < i2) {
            Object[] objArr = this.f598j;
            a(i2);
            if (this.f599k > 0) {
                System.arraycopy(iArr, 0, this.f597i, 0, i3);
                System.arraycopy(objArr, 0, this.f598j, 0, i3 << 1);
            }
            d(iArr, objArr, i3);
        }
        if (this.f599k != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i2 = this.f599k;
        if (i2 > 0) {
            int[] iArr = this.f597i;
            Object[] objArr = this.f598j;
            this.f597i = c.f567a;
            this.f598j = c.f569c;
            this.f599k = 0;
            d(iArr, objArr, i2);
        }
        if (this.f599k > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    int e(Object obj, int i2) {
        int i3 = this.f599k;
        if (i3 == 0) {
            return -1;
        }
        int iB = b(this.f597i, i3, i2);
        if (iB < 0 || obj.equals(this.f598j[iB << 1])) {
            return iB;
        }
        int i4 = iB + 1;
        while (i4 < i3 && this.f597i[i4] == i2) {
            if (obj.equals(this.f598j[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iB - 1; i5 >= 0 && this.f597i[i5] == i2; i5--) {
            if (obj.equals(this.f598j[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (size() != fVar.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f599k; i2++) {
                try {
                    Object objI = i(i2);
                    Object objL = l(i2);
                    Object obj2 = fVar.get(objI);
                    if (objL == null) {
                        if (obj2 != null || !fVar.containsKey(objI)) {
                            return false;
                        }
                    } else if (!objL.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f599k; i3++) {
                try {
                    Object objI2 = i(i3);
                    Object objL2 = l(i3);
                    Object obj3 = map.get(objI2);
                    if (objL2 == null) {
                        if (obj3 != null || !map.containsKey(objI2)) {
                            return false;
                        }
                    } else if (!objL2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    int g() {
        int i2 = this.f599k;
        if (i2 == 0) {
            return -1;
        }
        int iB = b(this.f597i, i2, 0);
        if (iB < 0 || this.f598j[iB << 1] == null) {
            return iB;
        }
        int i3 = iB + 1;
        while (i3 < i2 && this.f597i[i3] == 0) {
            if (this.f598j[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iB - 1; i4 >= 0 && this.f597i[i4] == 0; i4--) {
            if (this.f598j[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public Object get(Object obj) {
        int iF = f(obj);
        if (iF >= 0) {
            return this.f598j[(iF << 1) + 1];
        }
        return null;
    }

    int h(Object obj) {
        int i2 = this.f599k * 2;
        Object[] objArr = this.f598j;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f597i;
        Object[] objArr = this.f598j;
        int i2 = this.f599k;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public Object i(int i2) {
        return this.f598j[i2 << 1];
    }

    public boolean isEmpty() {
        return this.f599k <= 0;
    }

    public Object j(int i2) {
        Object[] objArr = this.f598j;
        int i3 = i2 << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.f599k;
        int i5 = 0;
        if (i4 <= 1) {
            d(this.f597i, objArr, i4);
            this.f597i = c.f567a;
            this.f598j = c.f569c;
        } else {
            int i6 = i4 - 1;
            int[] iArr = this.f597i;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i2 < i6) {
                    int i7 = i2 + 1;
                    int i8 = i6 - i2;
                    System.arraycopy(iArr, i7, iArr, i2, i8);
                    Object[] objArr2 = this.f598j;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i3, i8 << 1);
                }
                Object[] objArr3 = this.f598j;
                int i9 = i6 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                a(i4 > 8 ? i4 + (i4 >> 1) : 8);
                if (i4 != this.f599k) {
                    throw new ConcurrentModificationException();
                }
                if (i2 > 0) {
                    System.arraycopy(iArr, 0, this.f597i, 0, i2);
                    System.arraycopy(objArr, 0, this.f598j, 0, i3);
                }
                if (i2 < i6) {
                    int i10 = i2 + 1;
                    int i11 = i6 - i2;
                    System.arraycopy(iArr, i10, this.f597i, i2, i11);
                    System.arraycopy(objArr, i10 << 1, this.f598j, i3, i11 << 1);
                }
            }
            i5 = i6;
        }
        if (i4 != this.f599k) {
            throw new ConcurrentModificationException();
        }
        this.f599k = i5;
        return obj;
    }

    public Object k(int i2, Object obj) {
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f598j;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public Object l(int i2) {
        return this.f598j[(i2 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i2;
        int iE;
        int i3 = this.f599k;
        if (obj == null) {
            iE = g();
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iE = e(obj, iHashCode);
        }
        if (iE >= 0) {
            int i4 = (iE << 1) + 1;
            Object[] objArr = this.f598j;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~iE;
        int[] iArr = this.f597i;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            Object[] objArr2 = this.f598j;
            a(i6);
            if (i3 != this.f599k) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f597i;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f598j, 0, objArr2.length);
            }
            d(iArr, objArr2, i3);
        }
        if (i5 < i3) {
            int[] iArr3 = this.f597i;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f598j;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f599k - i5) << 1);
        }
        int i8 = this.f599k;
        if (i3 == i8) {
            int[] iArr4 = this.f597i;
            if (i5 < iArr4.length) {
                iArr4[i5] = i2;
                Object[] objArr4 = this.f598j;
                int i9 = i5 << 1;
                objArr4[i9] = obj;
                objArr4[i9 + 1] = obj2;
                this.f599k = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object remove(Object obj) {
        int iF = f(obj);
        if (iF >= 0) {
            return j(iF);
        }
        return null;
    }

    public int size() {
        return this.f599k;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f599k * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f599k; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objI = i(i2);
            if (objI != this) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objL = l(i2);
            if (objL != this) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public f(int i2) {
        if (i2 == 0) {
            this.f597i = c.f567a;
            this.f598j = c.f569c;
        } else {
            a(i2);
        }
        this.f599k = 0;
    }
}
