package com.google.firebase.messaging;

import F.AbstractC0066n;
import Z.AbstractC0091i;
import Z.InterfaceC0088f;
import Z.InterfaceC0090h;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f2643n = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Z f2644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static p010k.g f2645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static ScheduledExecutorService f2646q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f2647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0.e f2648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f2649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D f2650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final U f2651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f2652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f2653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f2654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f2655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC0091i f2656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final I f2657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f2659m;

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j0.d f2660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j0.b f2662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f2663d;

        a(j0.d dVar) {
            this.f2660a = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(j0.a aVar) {
            if (c()) {
                FirebaseMessaging.this.G();
            }
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextJ = FirebaseMessaging.this.f2647a.j();
            SharedPreferences sharedPreferences = contextJ.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextJ.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextJ.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f2661b) {
                    return;
                }
                Boolean boolE = e();
                this.f2663d = boolE;
                if (boolE == null) {
                    j0.b bVar = new j0.b() { // from class: com.google.firebase.messaging.A
                        @Override // j0.b
                        public final void a(j0.a aVar) {
                            this.f2630a.d(aVar);
                        }
                    };
                    this.f2662c = bVar;
                    this.f2660a.a(a0.a.class, bVar);
                }
                this.f2661b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f2663d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f2647a.s();
        }
    }

    FirebaseMessaging(a0.d dVar, l0.a aVar, m0.b bVar, m0.b bVar2, n0.e eVar, p010k.g gVar, j0.d dVar2) {
        this(dVar, aVar, bVar, bVar2, eVar, gVar, dVar2, new I(dVar.j()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(e0 e0Var) {
        if (u()) {
            e0Var.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        O.c(this.f2649c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC0091i C(String str, e0 e0Var) {
        return e0Var.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC0091i D(String str, e0 e0Var) {
        return e0Var.u(str);
    }

    private synchronized void F() {
        if (!this.f2658l) {
            I(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (J(r())) {
            F();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(a0.d dVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) dVar.i(FirebaseMessaging.class);
        AbstractC0066n.j(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static synchronized FirebaseMessaging n() {
        return getInstance(a0.d.k());
    }

    private static synchronized Z o(Context context) {
        try {
            if (f2644o == null) {
                f2644o = new Z(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2644o;
    }

    private String p() {
        return "[DEFAULT]".equals(this.f2647a.l()) ? "" : this.f2647a.n();
    }

    public static p010k.g s() {
        return f2645p;
    }

    private void t(String str) {
        if ("[DEFAULT]".equals(this.f2647a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f2647a.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C0430n(this.f2649c).i(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC0091i w(final String str, final Z.a aVar) {
        return this.f2650d.e().o(this.f2655i, new InterfaceC0090h() { // from class: com.google.firebase.messaging.z
            @Override // Z.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return this.f2838a.x(str, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC0091i x(String str, Z.a aVar, String str2) {
        o(this.f2649c).f(p(), str, str2, this.f2657k.a());
        if (aVar == null || !str2.equals(aVar.f2723a)) {
            t(str2);
        }
        return Z.l.e(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(Z.j jVar) {
        try {
            jVar.c(k());
        } catch (Exception e2) {
            jVar.b(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (u()) {
            G();
        }
    }

    synchronized void E(boolean z2) {
        this.f2658l = z2;
    }

    public AbstractC0091i H(final String str) {
        return this.f2656j.n(new InterfaceC0090h() { // from class: com.google.firebase.messaging.r
            @Override // Z.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return FirebaseMessaging.C(str, (e0) obj);
            }
        });
    }

    synchronized void I(long j2) {
        l(new a0(this, Math.min(Math.max(30L, 2 * j2), f2643n)), j2);
        this.f2658l = true;
    }

    boolean J(Z.a aVar) {
        return aVar == null || aVar.b(this.f2657k.a());
    }

    public AbstractC0091i K(final String str) {
        return this.f2656j.n(new InterfaceC0090h() { // from class: com.google.firebase.messaging.x
            @Override // Z.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return FirebaseMessaging.D(str, (e0) obj);
            }
        });
    }

    String k() throws IOException {
        final Z.a aVarR = r();
        if (!J(aVarR)) {
            return aVarR.f2723a;
        }
        final String strC = I.c(this.f2647a);
        try {
            return (String) Z.l.a(this.f2651e.b(strC, new U.a() { // from class: com.google.firebase.messaging.y
                @Override // com.google.firebase.messaging.U.a
                public final AbstractC0091i a() {
                    return this.f2835a.w(strC, aVarR);
                }
            }));
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    void l(Runnable runnable, long j2) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f2646q == null) {
                    f2646q = new ScheduledThreadPoolExecutor(1, new K.a("TAG"));
                }
                f2646q.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context m() {
        return this.f2649c;
    }

    public AbstractC0091i q() {
        final Z.j jVar = new Z.j();
        this.f2653g.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f2832i.y(jVar);
            }
        });
        return jVar.a();
    }

    Z.a r() {
        return o(this.f2649c).d(p(), I.c(this.f2647a));
    }

    public boolean u() {
        return this.f2652f.c();
    }

    boolean v() {
        return this.f2657k.g();
    }

    FirebaseMessaging(a0.d dVar, l0.a aVar, m0.b bVar, m0.b bVar2, n0.e eVar, p010k.g gVar, j0.d dVar2, I i2) {
        this(dVar, aVar, eVar, gVar, dVar2, i2, new D(dVar, i2, bVar, bVar2, eVar), AbstractC0431o.f(), AbstractC0431o.c(), AbstractC0431o.b());
    }

    FirebaseMessaging(a0.d dVar, l0.a aVar, n0.e eVar, p010k.g gVar, j0.d dVar2, I i2, D d2, Executor executor, Executor executor2, Executor executor3) {
        this.f2658l = false;
        f2645p = gVar;
        this.f2647a = dVar;
        this.f2648b = eVar;
        this.f2652f = new a(dVar2);
        Context contextJ = dVar.j();
        this.f2649c = contextJ;
        C0433q c0433q = new C0433q();
        this.f2659m = c0433q;
        this.f2657k = i2;
        this.f2654h = executor;
        this.f2650d = d2;
        this.f2651e = new U(executor);
        this.f2653g = executor2;
        this.f2655i = executor3;
        Context contextJ2 = dVar.j();
        if (contextJ2 instanceof Application) {
            ((Application) contextJ2).registerActivityLifecycleCallbacks(c0433q);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextJ2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.a(new l0.a.InterfaceC0014a() { // from class: com.google.firebase.messaging.s
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f2829i.z();
            }
        });
        AbstractC0091i abstractC0091iF = e0.f(this, i2, d2, contextJ, AbstractC0431o.g());
        this.f2656j = abstractC0091iF;
        abstractC0091iF.e(executor2, new InterfaceC0088f() { // from class: com.google.firebase.messaging.u
            @Override // Z.InterfaceC0088f
            public final void d(Object obj) {
                this.f2830a.A((e0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f2831i.B();
            }
        });
    }
}
