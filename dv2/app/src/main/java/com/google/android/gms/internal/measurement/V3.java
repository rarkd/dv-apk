package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class V3 extends AbstractC0167i3 {
    private static final Map zza = new ConcurrentHashMap();
    private int zzd = -1;
    protected R4 zzc = R4.c();

    static V3 B(Class cls) {
        Map map = zza;
        V3 v3 = (V3) map.get(cls);
        if (v3 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                v3 = (V3) map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (v3 == null) {
            v3 = (V3) ((V3) AbstractC0108a5.j(cls)).C(6, null, null);
            if (v3 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, v3);
        }
        return v3;
    }

    private final int k(K4 k4) {
        return k4 == null ? H4.a().b(getClass()).b(this) : k4.b(this);
    }

    protected static Z3 m() {
        return W3.h();
    }

    protected static InterfaceC0107a4 n() {
        return C0217p4.g();
    }

    protected static InterfaceC0107a4 o(InterfaceC0107a4 interfaceC0107a4) {
        int size = interfaceC0107a4.size();
        return interfaceC0107a4.i(size == 0 ? 10 : size + size);
    }

    protected static InterfaceC0115b4 p() {
        return I4.g();
    }

    protected static InterfaceC0115b4 q(InterfaceC0115b4 interfaceC0115b4) {
        int size = interfaceC0115b4.size();
        return interfaceC0115b4.i(size == 0 ? 10 : size + size);
    }

    static Object r(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object s(InterfaceC0286z4 interfaceC0286z4, String str, Object[] objArr) {
        return new J4(interfaceC0286z4, str, objArr);
    }

    protected static void v(Class cls, V3 v3) {
        zza.put(cls, v3);
        v3.t();
    }

    public final T3 A() {
        T3 t3 = (T3) C(5, null, null);
        t3.k(this);
        return t3;
    }

    protected abstract Object C(int i2, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC0286z4
    public final void a(G3 g3) {
        H4.a().b(getClass()).f(this, H3.K(g3));
    }

    @Override // com.google.android.gms.internal.measurement.A4
    public final /* synthetic */ InterfaceC0286z4 b() {
        return (V3) C(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0286z4
    public final int c() {
        int iK;
        if (x()) {
            iK = k(null);
            if (iK < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + iK);
            }
        } else {
            iK = this.zzd & Integer.MAX_VALUE;
            if (iK == Integer.MAX_VALUE) {
                iK = k(null);
                if (iK < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + iK);
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iK;
            }
        }
        return iK;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0286z4
    public final /* synthetic */ InterfaceC0279y4 d() {
        return (T3) C(5, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return H4.a().b(getClass()).d(this, (V3) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0167i3
    final int g(K4 k4) {
        if (x()) {
            int iK = k(k4);
            if (iK >= 0) {
                return iK;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iK);
        }
        int i2 = this.zzd & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int iK2 = k(k4);
        if (iK2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iK2;
            return iK2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iK2);
    }

    public final int hashCode() {
        if (x()) {
            return y();
        }
        int i2 = this.zzb;
        if (i2 != 0) {
            return i2;
        }
        int iY = y();
        this.zzb = iY;
        return iY;
    }

    final V3 l() {
        return (V3) C(4, null, null);
    }

    protected final void t() {
        H4.a().b(getClass()).a(this);
        u();
    }

    public final String toString() {
        return B4.a(this, super.toString());
    }

    final void u() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void w(int i2) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean x() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    final int y() {
        return H4.a().b(getClass()).i(this);
    }

    protected final T3 z() {
        return (T3) C(5, null, null);
    }
}
