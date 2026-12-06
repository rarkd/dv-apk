package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f897a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f898b = Collections.synchronizedMap(new WeakHashMap());

    private final void f(boolean z2, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f897a) {
            map = new HashMap(this.f897a);
        }
        synchronized (this.f898b) {
            map2 = new HashMap(this.f898b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z2 || ((Boolean) entry.getValue()).booleanValue()) {
                p012m.b.a(entry.getKey());
                throw null;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z2 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((Z.j) entry2.getKey()).d(new D.b(status));
            }
        }
    }

    final void b(Z.j jVar, boolean z2) {
        this.f898b.put(jVar, Boolean.valueOf(z2));
        jVar.a().b(new d(this, jVar));
    }

    final void c(int i2, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i2 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i2 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        f(true, new Status(20, sb.toString()));
    }

    public final void d() {
        f(false, b.f867r);
    }

    final boolean e() {
        return (this.f897a.isEmpty() && this.f898b.isEmpty()) ? false : true;
    }
}
