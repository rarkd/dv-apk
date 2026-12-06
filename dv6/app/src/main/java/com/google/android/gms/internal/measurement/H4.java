package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class H4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final H4 f1058c = new H4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f1060b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4 f1059a = new C0237s4();

    private H4() {
    }

    public static H4 a() {
        return f1058c;
    }

    public final K4 b(Class cls) {
        AbstractC0123c4.f(cls, "messageType");
        K4 k4A = (K4) this.f1060b.get(cls);
        if (k4A == null) {
            k4A = this.f1059a.a(cls);
            AbstractC0123c4.f(cls, "messageType");
            AbstractC0123c4.f(k4A, "schema");
            K4 k4 = (K4) this.f1060b.putIfAbsent(cls, k4A);
            if (k4 != null) {
                return k4;
            }
        }
        return k4A;
    }
}
