package F;

import C.C0038b;
import C.C0040d;
import C.C0047k;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: F.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0055c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f232A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile a0 f233B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected AtomicInteger f234C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    m0 f241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC0060h f244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0047k f245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC0063k f249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected InterfaceC0002c f250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IInterface f251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private X f253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f259y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C0038b f260z;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final C0040d[] f231E = new C0040d[0];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String[] f230D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: F.c$a */
    public interface a {
        void a(int i2);

        void f(Bundle bundle);
    }

    /* JADX INFO: renamed from: F.c$b */
    public interface b {
        void e(C0038b c0038b);
    }

    /* JADX INFO: renamed from: F.c$c, reason: collision with other inner class name */
    public interface InterfaceC0002c {
        void b(C0038b c0038b);
    }

    /* JADX INFO: renamed from: F.c$d */
    protected class d implements InterfaceC0002c {
        public d() {
        }

        @Override // F.AbstractC0055c.InterfaceC0002c
        public final void b(C0038b c0038b) {
            if (c0038b.k()) {
                AbstractC0055c abstractC0055c = AbstractC0055c.this;
                abstractC0055c.l(null, abstractC0055c.C());
            } else if (AbstractC0055c.this.f256v != null) {
                AbstractC0055c.this.f256v.e(c0038b);
            }
        }
    }

    /* JADX INFO: renamed from: F.c$e */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractC0055c(Context context, Looper looper, int i2, a aVar, b bVar, String str) {
        AbstractC0060h abstractC0060hB = AbstractC0060h.b(context);
        C0047k c0047kF = C0047k.f();
        AbstractC0066n.i(aVar);
        AbstractC0066n.i(bVar);
        this(context, looper, abstractC0060hB, c0047kF, i2, aVar, bVar, str);
    }

    static /* bridge */ /* synthetic */ void c0(AbstractC0055c abstractC0055c, a0 a0Var) {
        abstractC0055c.f233B = a0Var;
        if (abstractC0055c.S()) {
            C0057e c0057e = a0Var.f229l;
            C0067o.b().c(c0057e == null ? null : c0057e.l());
        }
    }

    static /* bridge */ /* synthetic */ void d0(AbstractC0055c abstractC0055c, int i2) {
        int i3;
        int i4;
        synchronized (abstractC0055c.f247m) {
            i3 = abstractC0055c.f254t;
        }
        if (i3 == 3) {
            abstractC0055c.f232A = true;
            i4 = 5;
        } else {
            i4 = 4;
        }
        Handler handler = abstractC0055c.f246l;
        handler.sendMessage(handler.obtainMessage(i4, abstractC0055c.f234C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean g0(AbstractC0055c abstractC0055c, int i2, int i3, IInterface iInterface) {
        synchronized (abstractC0055c.f247m) {
            try {
                if (abstractC0055c.f254t != i2) {
                    return false;
                }
                abstractC0055c.i0(i3, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean h0(AbstractC0055c abstractC0055c) {
        if (abstractC0055c.f232A || TextUtils.isEmpty(abstractC0055c.E()) || TextUtils.isEmpty(abstractC0055c.B())) {
            return false;
        }
        try {
            Class.forName(abstractC0055c.E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(int i2, IInterface iInterface) {
        m0 m0Var;
        AbstractC0066n.a((i2 == 4) == (iInterface != null));
        synchronized (this.f247m) {
            try {
                this.f254t = i2;
                this.f251q = iInterface;
                if (i2 == 1) {
                    X x2 = this.f253s;
                    if (x2 != null) {
                        AbstractC0060h abstractC0060h = this.f244j;
                        String strC = this.f241g.c();
                        AbstractC0066n.i(strC);
                        abstractC0060h.e(strC, this.f241g.b(), this.f241g.a(), x2, X(), this.f241g.d());
                        this.f253s = null;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    X x3 = this.f253s;
                    if (x3 != null && (m0Var = this.f241g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + m0Var.c() + " on " + m0Var.b());
                        AbstractC0060h abstractC0060h2 = this.f244j;
                        String strC2 = this.f241g.c();
                        AbstractC0066n.i(strC2);
                        abstractC0060h2.e(strC2, this.f241g.b(), this.f241g.a(), x3, X(), this.f241g.d());
                        this.f234C.incrementAndGet();
                    }
                    X x4 = new X(this, this.f234C.get());
                    this.f253s = x4;
                    m0 m0Var2 = (this.f254t != 3 || B() == null) ? new m0(G(), F(), false, AbstractC0060h.a(), I()) : new m0(y().getPackageName(), B(), true, AbstractC0060h.a(), false);
                    this.f241g = m0Var2;
                    if (m0Var2.d() && p() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f241g.c())));
                    }
                    AbstractC0060h abstractC0060h3 = this.f244j;
                    String strC3 = this.f241g.c();
                    AbstractC0066n.i(strC3);
                    if (!abstractC0060h3.f(new e0(strC3, this.f241g.b(), this.f241g.a(), this.f241g.d()), x4, X(), w())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f241g.c() + " on " + this.f241g.b());
                        e0(16, null, this.f234C.get());
                    }
                } else if (i2 == 4) {
                    AbstractC0066n.i(iInterface);
                    K(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected Bundle A() {
        return new Bundle();
    }

    protected String B() {
        return null;
    }

    protected Set C() {
        return Collections.emptySet();
    }

    public final IInterface D() {
        IInterface iInterface;
        synchronized (this.f247m) {
            try {
                if (this.f254t == 5) {
                    throw new DeadObjectException();
                }
                r();
                iInterface = this.f251q;
                AbstractC0066n.j(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public C0057e H() {
        a0 a0Var = this.f233B;
        if (a0Var == null) {
            return null;
        }
        return a0Var.f229l;
    }

    protected boolean I() {
        return p() >= 211700000;
    }

    public boolean J() {
        return this.f233B != null;
    }

    protected void K(IInterface iInterface) {
        this.f237c = System.currentTimeMillis();
    }

    protected void L(C0038b c0038b) {
        this.f238d = c0038b.d();
        this.f239e = System.currentTimeMillis();
    }

    protected void M(int i2) {
        this.f235a = i2;
        this.f236b = System.currentTimeMillis();
    }

    protected void N(int i2, IBinder iBinder, Bundle bundle, int i3) {
        Handler handler = this.f246l;
        handler.sendMessage(handler.obtainMessage(1, i3, -1, new Y(this, i2, iBinder, bundle)));
    }

    public boolean O() {
        return false;
    }

    public void P(String str) {
        this.f259y = str;
    }

    public void Q(int i2) {
        Handler handler = this.f246l;
        handler.sendMessage(handler.obtainMessage(6, this.f234C.get(), i2));
    }

    protected void R(InterfaceC0002c interfaceC0002c, int i2, PendingIntent pendingIntent) {
        AbstractC0066n.j(interfaceC0002c, "Connection progress callbacks cannot be null.");
        this.f250p = interfaceC0002c;
        Handler handler = this.f246l;
        handler.sendMessage(handler.obtainMessage(3, this.f234C.get(), i2, pendingIntent));
    }

    public boolean S() {
        return false;
    }

    protected final String X() {
        String str = this.f258x;
        return str == null ? this.f242h.getClass().getName() : str;
    }

    public boolean a() {
        boolean z2;
        synchronized (this.f247m) {
            int i2 = this.f254t;
            z2 = true;
            if (i2 != 2 && i2 != 3) {
                z2 = false;
            }
        }
        return z2;
    }

    public final C0040d[] b() {
        a0 a0Var = this.f233B;
        if (a0Var == null) {
            return null;
        }
        return a0Var.f227j;
    }

    public boolean c() {
        boolean z2;
        synchronized (this.f247m) {
            z2 = this.f254t == 4;
        }
        return z2;
    }

    public String d() {
        m0 m0Var;
        if (!c() || (m0Var = this.f241g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return m0Var.b();
    }

    protected final void e0(int i2, Bundle bundle, int i3) {
        Handler handler = this.f246l;
        handler.sendMessage(handler.obtainMessage(7, i3, -1, new Z(this, i2, null)));
    }

    public void f(e eVar) {
        eVar.a();
    }

    public String g() {
        return this.f240f;
    }

    public void h(InterfaceC0002c interfaceC0002c) {
        AbstractC0066n.j(interfaceC0002c, "Connection progress callbacks cannot be null.");
        this.f250p = interfaceC0002c;
        i0(2, null);
    }

    public void j() {
        this.f234C.incrementAndGet();
        synchronized (this.f252r) {
            try {
                int size = this.f252r.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((V) this.f252r.get(i2)).d();
                }
                this.f252r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f248n) {
            this.f249o = null;
        }
        i0(1, null);
    }

    public void k(String str) {
        this.f240f = str;
        j();
    }

    public void l(InterfaceC0061i interfaceC0061i, Set set) {
        Bundle bundleA = A();
        int i2 = this.f257w;
        String str = this.f259y;
        int i3 = C0047k.f120a;
        Scope[] scopeArr = C0058f.f289w;
        Bundle bundle = new Bundle();
        C0040d[] c0040dArr = C0058f.f290x;
        C0058f c0058f = new C0058f(6, i2, i3, null, null, scopeArr, bundle, null, c0040dArr, c0040dArr, true, 0, false, str);
        c0058f.f294l = this.f242h.getPackageName();
        c0058f.f297o = bundleA;
        if (set != null) {
            c0058f.f296n = (Scope[]) set.toArray(new Scope[0]);
        }
        if (m()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            c0058f.f298p = accountU;
            if (interfaceC0061i != null) {
                c0058f.f295m = interfaceC0061i.asBinder();
            }
        } else if (O()) {
            c0058f.f298p = u();
        }
        c0058f.f299q = f231E;
        c0058f.f300r = v();
        if (S()) {
            c0058f.f303u = true;
        }
        try {
            synchronized (this.f248n) {
                try {
                    InterfaceC0063k interfaceC0063k = this.f249o;
                    if (interfaceC0063k != null) {
                        interfaceC0063k.q(new W(this, this.f234C.get()), c0058f);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            Q(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f234C.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f234C.get());
        }
    }

    public boolean m() {
        return false;
    }

    public boolean o() {
        return true;
    }

    public abstract int p();

    public void q() {
        int iH = this.f245k.h(this.f242h, p());
        if (iH == 0) {
            h(new d());
        } else {
            i0(1, null);
            R(new d(), iH, null);
        }
    }

    protected final void r() {
        if (!c()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract IInterface s(IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    public C0040d[] v() {
        return f231E;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.f242h;
    }

    public int z() {
        return this.f257w;
    }

    protected AbstractC0055c(Context context, Looper looper, AbstractC0060h abstractC0060h, C0047k c0047k, int i2, a aVar, b bVar, String str) {
        this.f240f = null;
        this.f247m = new Object();
        this.f248n = new Object();
        this.f252r = new ArrayList();
        this.f254t = 1;
        this.f260z = null;
        this.f232A = false;
        this.f233B = null;
        this.f234C = new AtomicInteger(0);
        AbstractC0066n.j(context, "Context must not be null");
        this.f242h = context;
        AbstractC0066n.j(looper, "Looper must not be null");
        this.f243i = looper;
        AbstractC0066n.j(abstractC0060h, "Supervisor must not be null");
        this.f244j = abstractC0060h;
        AbstractC0066n.j(c0047k, "API availability must not be null");
        this.f245k = c0047k;
        this.f246l = new U(this, looper);
        this.f257w = i2;
        this.f255u = aVar;
        this.f256v = bVar;
        this.f258x = str;
    }
}
