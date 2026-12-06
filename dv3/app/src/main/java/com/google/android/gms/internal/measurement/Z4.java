package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class Z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f1348a;

    Z4(Unsafe unsafe) {
        this.f1348a = unsafe;
    }

    public abstract double a(Object obj, long j2);

    public abstract float b(Object obj, long j2);

    public abstract void c(Object obj, long j2, boolean z2);

    public abstract void d(Object obj, long j2, byte b2);

    public abstract void e(Object obj, long j2, double d2);

    public abstract void f(Object obj, long j2, float f2);

    public abstract boolean g(Object obj, long j2);

    public final int h(Class cls) {
        return this.f1348a.arrayBaseOffset(cls);
    }

    public final int i(Class cls) {
        return this.f1348a.arrayIndexScale(cls);
    }

    public final int j(Object obj, long j2) {
        return this.f1348a.getInt(obj, j2);
    }

    public final long k(Object obj, long j2) {
        return this.f1348a.getLong(obj, j2);
    }

    public final long l(Field field) {
        return this.f1348a.objectFieldOffset(field);
    }

    public final Object m(Object obj, long j2) {
        return this.f1348a.getObject(obj, j2);
    }

    public final void n(Object obj, long j2, int i2) {
        this.f1348a.putInt(obj, j2, i2);
    }

    public final void o(Object obj, long j2, long j3) {
        this.f1348a.putLong(obj, j2, j3);
    }

    public final void p(Object obj, long j2, Object obj2) {
        this.f1348a.putObject(obj, j2, obj2);
    }
}
