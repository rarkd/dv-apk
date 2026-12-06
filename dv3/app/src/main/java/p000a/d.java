package p000a;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f577h;

    public d(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f572c = i2;
        this.f570a = new LinkedHashMap(0, 0.75f, true);
    }

    private int f(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (iG >= 0) {
            return iG;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    protected abstract Object a(Object obj);

    public final Object c(Object obj) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f570a.get(obj);
                if (obj2 != null) {
                    this.f576g++;
                    return obj2;
                }
                this.f577h++;
                Object objA = a(obj);
                if (objA == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f574e++;
                        objPut = this.f570a.put(obj, objA);
                        if (objPut != null) {
                            this.f570a.put(obj, objPut);
                        } else {
                            this.f571b += f(obj, objA);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objPut != null) {
                    b(false, obj, objA, objPut);
                    return objPut;
                }
                i(this.f572c);
                return objA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f573d++;
                this.f571b += f(obj, obj2);
                objPut = this.f570a.put(obj, obj2);
                if (objPut != null) {
                    this.f571b -= f(obj, objPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objPut != null) {
            b(false, obj, objPut, obj2);
        }
        i(this.f572c);
        return objPut;
    }

    public final Object e(Object obj) {
        Object objRemove;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                objRemove = this.f570a.remove(obj);
                if (objRemove != null) {
                    this.f571b -= f(obj, objRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objRemove != null) {
            b(false, obj, objRemove, null);
        }
        return objRemove;
    }

    protected int g(Object obj, Object obj2) {
        return 1;
    }

    public final synchronized Map h() {
        return new LinkedHashMap(this.f570a);
    }

    public void i(int i2) {
        Object key;
        Object value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f571b < 0 || (this.f570a.isEmpty() && this.f571b != 0)) {
                        break;
                    }
                    if (this.f571b > i2 && !this.f570a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.f570a.entrySet().iterator().next();
                        key = entry.getKey();
                        value = entry.getValue();
                        this.f570a.remove(key);
                        this.f571b -= f(key, value);
                        this.f575f++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i2;
        int i3;
        try {
            i2 = this.f576g;
            i3 = this.f577h + i2;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f572c), Integer.valueOf(this.f576g), Integer.valueOf(this.f577h), Integer.valueOf(i3 != 0 ? (i2 * 100) / i3 : 0));
    }

    protected void b(boolean z2, Object obj, Object obj2, Object obj3) {
    }
}
