package com.google.android.gms.internal.measurement;

import F.AbstractC0066n;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class V0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile V0 f1308j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final J.d f1310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ExecutorService f1311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final U.a f1312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f1313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f1316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile InterfaceC0164i0 f1317i;

    protected V0(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !k(str2, str3)) {
            this.f1309a = "FA";
        } else {
            this.f1309a = str;
        }
        this.f1310b = J.g.d();
        AbstractC0119c0.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new H0(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f1311c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f1312d = new U.a(this);
        this.f1313e = new ArrayList();
        try {
            if (V.x.b(context, "google_app_id", V.m.a(context)) != null && !g()) {
                this.f1316h = null;
                this.f1315g = true;
                Log.w(this.f1309a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (k(str2, str3)) {
            this.f1316h = str2;
        } else {
            this.f1316h = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.f1309a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f1309a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        j(new C0261w0(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f1309a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new U0(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Exception exc, boolean z2, boolean z3) {
        this.f1315g |= z2;
        if (z2) {
            Log.w(this.f1309a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z3) {
            a(5, "Error with data collection. Data lost.", exc, null, null);
        }
        Log.w(this.f1309a, "Error with data collection. Data lost.", exc);
    }

    private final void i(String str, String str2, Bundle bundle, boolean z2, boolean z3, Long l2) {
        j(new J0(this, l2, str, str2, bundle, z2, z3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(L0 l1) {
        this.f1311c.execute(l1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(String str, String str2) {
        return (str2 == null || str == null || g()) ? false : true;
    }

    public static V0 q(Context context, String str, String str2, String str3, Bundle bundle) {
        AbstractC0066n.i(context);
        if (f1308j == null) {
            synchronized (V0.class) {
                try {
                    if (f1308j == null) {
                        f1308j = new V0(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1308j;
    }

    public final void B(String str) {
        j(new C0268x0(this, str));
    }

    public final void C(String str, String str2, Bundle bundle) {
        j(new C0240t0(this, str, str2, bundle));
    }

    public final void D(String str) {
        j(new C0275y0(this, str));
    }

    public final void E(String str, String str2, Bundle bundle) {
        i(str, str2, bundle, true, true, null);
    }

    public final void a(int i2, String str, Object obj, Object obj2, Object obj3) {
        j(new G0(this, false, 5, str, obj, null, null));
    }

    public final void b(Bundle bundle) {
        j(new C0233s0(this, bundle));
    }

    public final void c(Activity activity, String str, String str2) {
        j(new C0254v0(this, activity, str, str2));
    }

    public final void d(String str, String str2, Object obj, boolean z2) {
        j(new K0(this, str, str2, obj, z2));
    }

    protected final boolean g() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, V0.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final int l(String str) {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new I0(this, str, binderC0135e0));
        Integer num = (Integer) BinderC0135e0.M(binderC0135e0.e(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long m() {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new C0(this, binderC0135e0));
        Long lF = binderC0135e0.f(500L);
        if (lF != null) {
            return lF.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f1310b.a()).nextLong();
        int i2 = this.f1314f + 1;
        this.f1314f = i2;
        return jNextLong + ((long) i2);
    }

    public final U.a n() {
        return this.f1312d;
    }

    protected final InterfaceC0164i0 p(Context context, boolean z2) {
        try {
            return AbstractBinderC0157h0.asInterface(DynamiteModule.d(context, DynamiteModule.f955e, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.a e2) {
            h(e2, true, false);
            return null;
        }
    }

    public final String s() {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new B0(this, binderC0135e0));
        return binderC0135e0.L(50L);
    }

    public final String t() {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new E0(this, binderC0135e0));
        return binderC0135e0.L(500L);
    }

    public final String u() {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new D0(this, binderC0135e0));
        return binderC0135e0.L(500L);
    }

    public final String v() {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new A0(this, binderC0135e0));
        return binderC0135e0.L(500L);
    }

    public final List w(String str, String str2) {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new C0247u0(this, str, str2, binderC0135e0));
        List list = (List) BinderC0135e0.M(binderC0135e0.e(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final Map x(String str, String str2, boolean z2) {
        BinderC0135e0 binderC0135e0 = new BinderC0135e0();
        j(new F0(this, str, str2, z2, binderC0135e0));
        Bundle bundleE = binderC0135e0.e(5000L);
        if (bundleE == null || bundleE.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleE.size());
        for (String str3 : bundleE.keySet()) {
            Object obj = bundleE.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }
}
