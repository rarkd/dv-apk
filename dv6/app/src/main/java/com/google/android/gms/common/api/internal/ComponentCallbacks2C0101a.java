package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C0101a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ComponentCallbacks2C0101a f862e = new ComponentCallbacks2C0101a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f863a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f864b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f865c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f866d = false;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0007a {
        void a(boolean z2);
    }

    private ComponentCallbacks2C0101a() {
    }

    public static ComponentCallbacks2C0101a b() {
        return f862e;
    }

    public static void c(Application application) {
        ComponentCallbacks2C0101a componentCallbacks2C0101a = f862e;
        synchronized (componentCallbacks2C0101a) {
            try {
                if (!componentCallbacks2C0101a.f866d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0101a);
                    application.registerComponentCallbacks(componentCallbacks2C0101a);
                    componentCallbacks2C0101a.f866d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z2) {
        synchronized (f862e) {
            try {
                Iterator it = this.f865c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0007a) it.next()).a(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(InterfaceC0007a interfaceC0007a) {
        synchronized (f862e) {
            this.f865c.add(interfaceC0007a);
        }
    }

    public boolean d() {
        return this.f863a.get();
    }

    public boolean e(boolean z2) {
        if (!this.f864b.get()) {
            if (!J.k.b()) {
                return z2;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f864b.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f863a.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f863a.compareAndSet(true, false);
        this.f864b.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f863a.compareAndSet(true, false);
        this.f864b.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        if (i2 == 20 && this.f863a.compareAndSet(false, true)) {
            this.f864b.set(true);
            f(true);
        }
    }
}
