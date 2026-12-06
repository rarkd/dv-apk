package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0130d3 implements Serializable, InterfaceC0122c3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final InterfaceC0122c3 f1392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile transient boolean f1393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    transient Object f1394k;

    C0130d3(InterfaceC0122c3 interfaceC0122c3) {
        interfaceC0122c3.getClass();
        this.f1392i = interfaceC0122c3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0122c3
    public final Object a() {
        if (!this.f1393j) {
            synchronized (this) {
                try {
                    if (!this.f1393j) {
                        Object objA = this.f1392i.a();
                        this.f1394k = objA;
                        this.f1393j = true;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1394k;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (this.f1393j) {
            obj = "<supplier that returned " + this.f1394k + ">";
        } else {
            obj = this.f1392i;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
