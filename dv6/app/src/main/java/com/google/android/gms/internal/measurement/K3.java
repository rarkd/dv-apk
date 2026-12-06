package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class K3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile K3 f1096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final K3 f1097c = new K3(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f1098a = Collections.emptyMap();

    K3(boolean z2) {
    }

    public static K3 a() {
        K3 k3 = f1096b;
        if (k3 != null) {
            return k3;
        }
        synchronized (K3.class) {
            try {
                K3 k4 = f1096b;
                if (k4 != null) {
                    return k4;
                }
                K3 k3A = Q3.a(K3.class);
                f1096b = k3A;
                return k3A;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final U3 b(InterfaceC0286z4 interfaceC0286z4, int i2) {
        p012m.b.a(this.f1098a.get(new J3(interfaceC0286z4, i2)));
        return null;
    }
}
