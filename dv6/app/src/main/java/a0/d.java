package a0;

import F.AbstractC0065m;
import F.AbstractC0066n;
import J.l;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import c0.C0099d;
import c0.o;
import c0.x;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0101a;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p005f.m;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f603k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Executor f604l = new ExecutorC0006d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Map f605m = new p000a.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f609d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final m0.b f613h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f610e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f611f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f614i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f615j = new CopyOnWriteArrayList();

    public interface b {
        void a(boolean z2);
    }

    private static class c implements ComponentCallbacks2C0101a.InterfaceC0007a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference f616a = new AtomicReference();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (J.k.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f616a.get() == null) {
                    c cVar = new c();
                    if (E.x.a(f616a, null, cVar)) {
                        ComponentCallbacks2C0101a.c(application);
                        ComponentCallbacks2C0101a.b().a(cVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C0101a.InterfaceC0007a
        public void a(boolean z2) {
            synchronized (d.f603k) {
                try {
                    for (d dVar : new ArrayList(d.f605m.values())) {
                        if (dVar.f610e.get()) {
                            dVar.x(z2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a0.d$d, reason: collision with other inner class name */
    private static class ExecutorC0006d implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Handler f617a = new Handler(Looper.getMainLooper());

        private ExecutorC0006d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f617a.post(runnable);
        }
    }

    private static class e extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference f618b = new AtomicReference();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f619a;

        public e(Context context) {
            this.f619a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f618b.get() == null) {
                e eVar = new e(context);
                if (E.x.a(f618b, null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f619a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (d.f603k) {
                try {
                    Iterator it = d.f605m.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected d(final Context context, String str, k kVar) {
        this.f606a = (Context) AbstractC0066n.i(context);
        this.f607b = AbstractC0066n.e(str);
        this.f608c = (k) AbstractC0066n.i(kVar);
        v0.c.b("Firebase");
        v0.c.b("ComponentDiscovery");
        List listB = c0.g.c(context, ComponentDiscoveryService.class).b();
        v0.c.a();
        v0.c.b("Runtime");
        o oVarE = o.h(f604l).d(listB).c(new FirebaseCommonRegistrar()).b(C0099d.q(context, Context.class, new Class[0])).b(C0099d.q(this, d.class, new Class[0])).b(C0099d.q(kVar, k.class, new Class[0])).g(new v0.b()).e();
        this.f609d = oVarE;
        v0.c.a();
        this.f612g = new x(new m0.b() { // from class: a0.b
            @Override // m0.b
            public final Object get() {
                return this.f600a.u(context);
            }
        });
        this.f613h = oVarE.b(k0.g.class);
        g(new b() { // from class: a0.c
            @Override // a0.d.b
            public final void a(boolean z2) {
                this.f602a.v(z2);
            }
        });
        v0.c.a();
    }

    private void h() {
        AbstractC0066n.m(!this.f611f.get(), "FirebaseApp was deleted");
    }

    public static d k() {
        d dVar;
        synchronized (f603k) {
            try {
                dVar = (d) f605m.get("[DEFAULT]");
                if (dVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + l.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!m.a(this.f606a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            e.b(this.f606a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.f609d.k(t());
        ((k0.g) this.f613h.get()).n();
    }

    public static d p(Context context) {
        synchronized (f603k) {
            try {
                if (f605m.containsKey("[DEFAULT]")) {
                    return k();
                }
                k kVarA = k.a(context);
                if (kVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return q(context, kVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static d q(Context context, k kVar) {
        return r(context, kVar, "[DEFAULT]");
    }

    public static d r(Context context, k kVar, String str) {
        d dVar;
        c.c(context);
        String strW = w(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f603k) {
            Map map = f605m;
            AbstractC0066n.m(!map.containsKey(strW), "FirebaseApp name " + strW + " already exists!");
            AbstractC0066n.j(context, "Application context cannot be null.");
            dVar = new d(context, strW, kVar);
            map.put(strW, dVar);
        }
        dVar.o();
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ r0.a u(Context context) {
        return new r0.a(context, n(), (j0.c) this.f609d.a(j0.c.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(boolean z2) {
        if (z2) {
            return;
        }
        ((k0.g) this.f613h.get()).n();
    }

    private static String w(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(boolean z2) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f614i.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(z2);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f607b.equals(((d) obj).l());
        }
        return false;
    }

    public void g(b bVar) {
        h();
        if (this.f610e.get() && ComponentCallbacks2C0101a.b().d()) {
            bVar.a(true);
        }
        this.f614i.add(bVar);
    }

    public int hashCode() {
        return this.f607b.hashCode();
    }

    public Object i(Class cls) {
        h();
        return this.f609d.a(cls);
    }

    public Context j() {
        h();
        return this.f606a;
    }

    public String l() {
        h();
        return this.f607b;
    }

    public k m() {
        h();
        return this.f608c;
    }

    public String n() {
        return J.c.a(l().getBytes(Charset.defaultCharset())) + "+" + J.c.a(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return ((r0.a) this.f612g.get()).b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return AbstractC0065m.c(this).a("name", this.f607b).a("options", this.f608c).toString();
    }
}
