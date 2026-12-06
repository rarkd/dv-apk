package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0138e3 implements InterfaceC0122c3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile InterfaceC0122c3 f1401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile boolean f1402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Object f1403k;

    C0138e3(InterfaceC0122c3 interfaceC0122c3) {
        interfaceC0122c3.getClass();
        this.f1401i = interfaceC0122c3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0122c3
    public final Object a() {
        if (!this.f1402j) {
            synchronized (this) {
                try {
                    if (!this.f1402j) {
                        InterfaceC0122c3 interfaceC0122c3 = this.f1401i;
                        interfaceC0122c3.getClass();
                        Object objA = interfaceC0122c3.a();
                        this.f1403k = objA;
                        this.f1402j = true;
                        this.f1401i = null;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1403k;
    }

    public final String toString() {
        Object obj = this.f1401i;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.f1403k + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
