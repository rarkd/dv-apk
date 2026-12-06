package com.google.firebase.messaging;

import Z.AbstractC0091i;
import Z.InterfaceC0086d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f2797a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f2798b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Y.a f2799c;

    private static void b(Context context) {
        if (f2799c == null) {
            Y.a aVar = new Y.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f2799c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f2798b) {
            try {
                if (f2799c != null && d(intent)) {
                    g(intent, false);
                    f2799c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void f(Context context, m0 m0Var, final Intent intent) {
        synchronized (f2798b) {
            try {
                b(context);
                boolean zD = d(intent);
                g(intent, true);
                if (!zD) {
                    f2799c.a(f2797a);
                }
                m0Var.c(intent).b(new InterfaceC0086d() { // from class: com.google.firebase.messaging.g0
                    @Override // Z.InterfaceC0086d
                    public final void a(AbstractC0091i abstractC0091i) {
                        h0.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void g(Intent intent, boolean z2) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z2);
    }

    static ComponentName h(Context context, Intent intent) {
        synchronized (f2798b) {
            try {
                b(context);
                boolean zD = d(intent);
                g(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f2799c.a(f2797a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
