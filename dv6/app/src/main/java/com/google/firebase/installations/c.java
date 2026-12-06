package com.google.firebase.installations;

import F.AbstractC0066n;
import Z.AbstractC0091i;
import Z.j;
import Z.l;
import android.text.TextUtils;
import c0.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class c implements n0.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f2601m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f2602n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f2603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.c f2604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0.c f2605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f2606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f2607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n0.g f2608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f2609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f2610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExecutorService f2611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f2613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f2614l;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f2615a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f2615a.getAndIncrement())));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2617b;

        static {
            int[] iArr = new int[p0.f.b.values().length];
            f2617b = iArr;
            try {
                iArr[p0.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2617b[p0.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2617b[p0.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[p0.d.b.values().length];
            f2616a = iArr2;
            try {
                iArr2[p0.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2616a[p0.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final a0.d dVar, m0.b bVar) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f2602n), dVar, new p0.c(dVar.j(), bVar), new o0.c(dVar), i.c(), new x(new m0.b() { // from class: n0.b
            @Override // m0.b
            public final Object get() {
                return com.google.firebase.installations.c.z(dVar);
            }
        }), new n0.g());
    }

    private void A() {
        AbstractC0066n.f(n(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.f(u(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.f(m(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.b(i.h(n()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.b(i.g(m()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String B(o0.d dVar) {
        if ((!this.f2603a.l().equals("CHIME_ANDROID_SDK") && !this.f2603a.t()) || !dVar.m()) {
            return this.f2608f.a();
        }
        String strF = p().f();
        return TextUtils.isEmpty(strF) ? this.f2608f.a() : strF;
    }

    private o0.d C(o0.d dVar) throws d {
        p0.d dVarD = this.f2604b.d(m(), dVar.d(), u(), n(), (dVar.d() == null || dVar.d().length() != 11) ? null : p().i());
        int i2 = b.f2616a[dVarD.e().ordinal()];
        if (i2 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f2606d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i2 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
    }

    private void D(Exception exc) {
        synchronized (this.f2609g) {
            try {
                Iterator it = this.f2614l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void E(o0.d dVar) {
        synchronized (this.f2609g) {
            try {
                Iterator it = this.f2614l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).b(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void F(String str) {
        this.f2612j = str;
    }

    private synchronized void G(o0.d dVar, o0.d dVar2) {
        if (this.f2613k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator it = this.f2613k.iterator();
            if (it.hasNext()) {
                p012m.b.a(it.next());
                dVar2.d();
                throw null;
            }
        }
    }

    private AbstractC0091i g() {
        j jVar = new j();
        i(new e(this.f2606d, jVar));
        return jVar.a();
    }

    private AbstractC0091i h() {
        j jVar = new j();
        i(new f(jVar));
        return jVar.a();
    }

    private void i(h hVar) {
        synchronized (this.f2609g) {
            this.f2614l.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void w(boolean z2) {
        o0.d dVarC;
        o0.d dVarS = s();
        try {
            if (dVarS.i() || dVarS.l()) {
                dVarC = C(dVarS);
            } else {
                if (!z2 && !this.f2606d.f(dVarS)) {
                    return;
                }
                dVarC = l(dVarS);
            }
            v(dVarC);
            G(dVarS, dVarC);
            if (dVarC.k()) {
                F(dVarC.d());
            }
            if (dVarC.i()) {
                D(new d(d.a.BAD_CONFIG));
            } else if (dVarC.j()) {
                D(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                E(dVarC);
            }
        } catch (d e2) {
            D(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void y(final boolean z2) {
        o0.d dVarT = t();
        if (z2) {
            dVarT = dVarT.p();
        }
        E(dVarT);
        this.f2611i.execute(new Runnable() { // from class: n0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f3225i.w(z2);
            }
        });
    }

    private o0.d l(o0.d dVar) throws d {
        p0.f fVarE = this.f2604b.e(m(), dVar.d(), u(), dVar.f());
        int i2 = b.f2617b[fVarE.b().ordinal()];
        if (i2 == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f2606d.b());
        }
        if (i2 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i2 != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        F(null);
        return dVar.r();
    }

    private synchronized String o() {
        return this.f2612j;
    }

    private o0.b p() {
        return (o0.b) this.f2607e.get();
    }

    public static c q() {
        return r(a0.d.k());
    }

    public static c r(a0.d dVar) {
        AbstractC0066n.b(dVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) dVar.i(n0.e.class);
    }

    private o0.d s() {
        o0.d dVarD;
        synchronized (f2601m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f2603a.j(), "generatefid.lock");
                try {
                    dVarD = this.f2605c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private o0.d t() {
        o0.d dVarD;
        synchronized (f2601m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f2603a.j(), "generatefid.lock");
                try {
                    dVarD = this.f2605c.d();
                    if (dVarD.j()) {
                        dVarD = this.f2605c.b(dVarD.t(B(dVarD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private void v(o0.d dVar) {
        synchronized (f2601m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f2603a.j(), "generatefid.lock");
                try {
                    this.f2605c.b(dVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        y(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o0.b z(a0.d dVar) {
        return new o0.b(dVar);
    }

    @Override // n0.e
    public AbstractC0091i a() {
        A();
        String strO = o();
        if (strO != null) {
            return l.e(strO);
        }
        AbstractC0091i abstractC0091iH = h();
        this.f2610h.execute(new Runnable() { // from class: n0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3223i.x();
            }
        });
        return abstractC0091iH;
    }

    @Override // n0.e
    public AbstractC0091i b(final boolean z2) {
        A();
        AbstractC0091i abstractC0091iG = g();
        this.f2610h.execute(new Runnable() { // from class: n0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f3227i.y(z2);
            }
        });
        return abstractC0091iG;
    }

    String m() {
        return this.f2603a.m().b();
    }

    String n() {
        return this.f2603a.m().c();
    }

    String u() {
        return this.f2603a.m().e();
    }

    c(ExecutorService executorService, a0.d dVar, p0.c cVar, o0.c cVar2, i iVar, x xVar, n0.g gVar) {
        this.f2609g = new Object();
        this.f2613k = new HashSet();
        this.f2614l = new ArrayList();
        this.f2603a = dVar;
        this.f2604b = cVar;
        this.f2605c = cVar2;
        this.f2606d = iVar;
        this.f2607e = xVar;
        this.f2608f = gVar;
        this.f2610h = executorService;
        this.f2611i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f2602n);
    }
}
