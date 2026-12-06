package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0108a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f1352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f1353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f1354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Z4 f1355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f1356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f1357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f1358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f1359h;

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    static {
        boolean z2;
        boolean z3;
        Z4 z4;
        Unsafe unsafeL = l();
        f1352a = unsafeL;
        f1353b = AbstractC0181k3.a();
        Class<?> cls = Long.TYPE;
        boolean zA = A(cls);
        f1354c = zA;
        boolean zA2 = A(Integer.TYPE);
        Z4 x4 = null;
        if (unsafeL != null) {
            if (zA) {
                x4 = new Y4(unsafeL);
            } else if (zA2) {
                x4 = new X4(unsafeL);
            }
        }
        f1355d = x4;
        if (x4 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls2 = x4.f1348a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (b() == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        f1356e = z2;
        Z4 z5 = f1355d;
        if (z5 == null) {
            z3 = false;
        } else {
            try {
                Class<?> cls3 = z5.f1348a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class<?> cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z3 = true;
            } catch (Throwable th2) {
                m(th2);
                z3 = false;
            }
        }
        f1357f = z3;
        f1358g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (z4 = f1355d) != null) {
            z4.l(fieldB);
        }
        f1359h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i2 = AbstractC0181k3.f1451a;
        try {
            Class cls2 = f1353b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean B(Object obj, long j2) {
        return f1355d.g(obj, j2);
    }

    static boolean C() {
        return f1357f;
    }

    static boolean D() {
        return f1356e;
    }

    private static int E(Class cls) {
        if (f1357f) {
            return f1355d.h(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f1357f) {
            return f1355d.i(cls);
        }
        return -1;
    }

    private static Field b() {
        int i2 = AbstractC0181k3.f1451a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        Z4 z4 = f1355d;
        int iJ = z4.j(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        z4.n(obj, j3, ((255 & b2) << i2) | (iJ & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        Z4 z4 = f1355d;
        int i2 = (((int) j2) & 3) << 3;
        z4.n(obj, j3, ((255 & b2) << i2) | (z4.j(obj, j3) & (~(255 << i2))));
    }

    static double f(Object obj, long j2) {
        return f1355d.a(obj, j2);
    }

    static float g(Object obj, long j2) {
        return f1355d.b(obj, j2);
    }

    static int h(Object obj, long j2) {
        return f1355d.j(obj, j2);
    }

    static long i(Object obj, long j2) {
        return f1355d.k(obj, j2);
    }

    static Object j(Class cls) {
        try {
            return f1352a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object k(Object obj, long j2) {
        return f1355d.m(obj, j2);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new W4());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(AbstractC0108a5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j2, boolean z2) {
        f1355d.c(obj, j2, z2);
    }

    static void s(byte[] bArr, long j2, byte b2) {
        f1355d.d(bArr, f1358g + j2, b2);
    }

    static void t(Object obj, long j2, double d2) {
        f1355d.e(obj, j2, d2);
    }

    static void u(Object obj, long j2, float f2) {
        f1355d.f(obj, j2, f2);
    }

    static void v(Object obj, long j2, int i2) {
        f1355d.n(obj, j2, i2);
    }

    static void w(Object obj, long j2, long j3) {
        f1355d.o(obj, j2, j3);
    }

    static void x(Object obj, long j2, Object obj2) {
        f1355d.p(obj, j2, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j2) {
        return ((byte) ((f1355d.j(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j2) {
        return ((byte) ((f1355d.j(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255)) != 0;
    }
}
