package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class W2 implements C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f1337a = new p000a.a();

    static W2 b(Context context, String str, Runnable runnable) {
        if (AbstractC0249u2.b()) {
            throw null;
        }
        synchronized (W2.class) {
            p012m.b.a(f1337a.get(null));
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                throw null;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        }
    }

    static synchronized void c() {
        Map map = f1337a;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            p012m.b.a(it.next());
            throw null;
        }
        map.clear();
    }
}
