package com.google.android.gms.measurement.internal;

import V.AbstractC0081d;

/* JADX INFO: loaded from: classes.dex */
public final class U0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f1910h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S0 f1912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f1913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f1915e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f1916f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Object f1917g = null;

    /* synthetic */ U0(String str, Object obj, Object obj2, S0 s1, AbstractC0081d abstractC0081d) {
        this.f1911a = str;
        this.f1913c = obj;
        this.f1914d = obj2;
        this.f1912b = s1;
    }

    public final Object a(Object obj) {
        synchronized (this.f1915e) {
        }
        if (obj != null) {
            return obj;
        }
        if (T0.f1902a == null) {
            return this.f1913c;
        }
        synchronized (f1910h) {
            try {
                if (C0298c.a()) {
                    return this.f1917g == null ? this.f1913c : this.f1917g;
                }
                try {
                    for (U0 u1 : V0.f1952a) {
                        if (C0298c.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objA = null;
                        try {
                            S0 s1 = u1.f1912b;
                            if (s1 != null) {
                                objA = s1.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f1910h) {
                            u1.f1917g = objA;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                S0 s2 = this.f1912b;
                if (s2 == null) {
                    return this.f1913c;
                }
                try {
                    return s2.a();
                } catch (IllegalStateException unused3) {
                    return this.f1913c;
                } catch (SecurityException unused4) {
                    return this.f1913c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String b() {
        return this.f1911a;
    }
}
