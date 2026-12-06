package com.google.android.gms.common.api.internal;

import C.C0038b;
import C.C0046j;
import F.AbstractC0060h;
import F.AbstractC0070s;
import F.C0064l;
import F.C0067o;
import F.C0068p;
import F.E;
import F.InterfaceC0071t;
import Z.AbstractC0091i;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public class b implements Handler.Callback {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Status f867r = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Status f868s = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f869t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static b f870u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private F.r f875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC0071t f876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0046j f878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final E f879i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Handler f886p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f887q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f871a = 5000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f872b = 120000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f873c = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f874d = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicInteger f880j = new AtomicInteger(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f881k = new AtomicInteger(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f882l = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f883m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f884n = new p000a.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f885o = new p000a.b();

    private b(Context context, Looper looper, C0046j c0046j) {
        this.f887q = true;
        this.f877g = context;
        P.i iVar = new P.i(looper, this);
        this.f886p = iVar;
        this.f878h = c0046j;
        this.f879i = new E(c0046j);
        if (J.h.a(context)) {
            this.f887q = false;
        }
        iVar.sendMessage(iVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status h(E.b bVar, C0038b c0038b) {
        return new Status(c0038b, "API: " + bVar.b() + " is not available on this device. Connection failed with: " + String.valueOf(c0038b));
    }

    private final l i(D.d dVar) {
        E.b bVarD = dVar.d();
        l lVar = (l) this.f882l.get(bVarD);
        if (lVar == null) {
            lVar = new l(this, dVar);
            this.f882l.put(bVarD, lVar);
        }
        if (lVar.L()) {
            this.f885o.add(bVarD);
        }
        lVar.D();
        return lVar;
    }

    private final InterfaceC0071t j() {
        if (this.f876f == null) {
            this.f876f = AbstractC0070s.a(this.f877g);
        }
        return this.f876f;
    }

    private final void k() {
        F.r rVar = this.f875e;
        if (rVar != null) {
            if (rVar.d() > 0 || f()) {
                j().a(rVar);
            }
            this.f875e = null;
        }
    }

    private final void l(Z.j jVar, int i2, D.d dVar) {
        q qVarB;
        if (i2 == 0 || (qVarB = q.b(this, i2, dVar.d())) == null) {
            return;
        }
        AbstractC0091i abstractC0091iA = jVar.a();
        final Handler handler = this.f886p;
        handler.getClass();
        abstractC0091iA.c(new Executor() { // from class: E.l
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, qVarB);
    }

    public static b x(Context context) {
        b bVar;
        synchronized (f869t) {
            try {
                if (f870u == null) {
                    f870u = new b(context.getApplicationContext(), AbstractC0060h.c().getLooper(), C0046j.n());
                }
                bVar = f870u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final void D(D.d dVar, int i2, c cVar, Z.j jVar, E.j jVar2) {
        l(jVar, cVar.d(), dVar);
        u uVar = new u(i2, cVar, jVar, jVar2);
        Handler handler = this.f886p;
        handler.sendMessage(handler.obtainMessage(4, new E.r(uVar, this.f881k.get(), dVar)));
    }

    final void E(C0064l c0064l, int i2, long j2, int i3) {
        Handler handler = this.f886p;
        handler.sendMessage(handler.obtainMessage(18, new r(c0064l, i2, j2, i3)));
    }

    public final void F(C0038b c0038b, int i2) {
        if (g(c0038b, i2)) {
            return;
        }
        Handler handler = this.f886p;
        handler.sendMessage(handler.obtainMessage(5, i2, 0, c0038b));
    }

    public final void a() {
        Handler handler = this.f886p;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void b(D.d dVar) {
        Handler handler = this.f886p;
        handler.sendMessage(handler.obtainMessage(7, dVar));
    }

    public final void c(f fVar) {
        synchronized (f869t) {
            try {
                if (this.f883m != fVar) {
                    this.f883m = fVar;
                    this.f884n.clear();
                }
                this.f884n.addAll(fVar.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void d(f fVar) {
        synchronized (f869t) {
            try {
                if (this.f883m == fVar) {
                    this.f883m = null;
                    this.f884n.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean f() {
        if (this.f874d) {
            return false;
        }
        C0068p c0068pA = C0067o.b().a();
        if (c0068pA != null && !c0068pA.h()) {
            return false;
        }
        int iA = this.f879i.a(this.f877g, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean g(C0038b c0038b, int i2) {
        return this.f878h.y(this.f877g, c0038b, i2);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ff, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        l lVar = null;
        switch (i2) {
            case 1:
                this.f873c = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f886p.removeMessages(12);
                for (E.b bVar : this.f882l.keySet()) {
                    Handler handler = this.f886p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar), this.f873c);
                }
                return true;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                p012m.b.a(message.obj);
                throw null;
            case 3:
                for (l lVar2 : this.f882l.values()) {
                    lVar2.C();
                    lVar2.D();
                }
                return true;
            case Platform.INFO /* 4 */:
            case 8:
            case 13:
                E.r rVar = (E.r) message.obj;
                l lVarI = (l) this.f882l.get(rVar.f173c.d());
                if (lVarI == null) {
                    lVarI = i(rVar.f173c);
                }
                if (!lVarI.L() || this.f881k.get() == rVar.f172b) {
                    lVarI.E(rVar.f171a);
                } else {
                    rVar.f171a.a(f867r);
                    lVarI.J();
                }
                return true;
            case Platform.WARN /* 5 */:
                int i3 = message.arg1;
                C0038b c0038b = (C0038b) message.obj;
                for (l lVar3 : this.f882l.values()) {
                    if (lVar3.r() == i3) {
                        lVar = lVar3;
                        if (lVar != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i3 + " while trying to fail enqueued calls.", new Exception());
                        } else if (c0038b.d() == 13) {
                            lVar.g(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f878h.e(c0038b.d()) + ": " + c0038b.g()));
                        } else {
                            lVar.g(h(lVar.f909c, c0038b));
                        }
                        return true;
                    }
                }
                if (lVar != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i3 + " while trying to fail enqueued calls.", new Exception());
                } else if (c0038b.d() == 13) {
                    lVar.g(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f878h.e(c0038b.d()) + ": " + c0038b.g()));
                } else {
                    lVar.g(h(lVar.f909c, c0038b));
                }
                return true;
            case 6:
                if (this.f877g.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C0101a.c((Application) this.f877g.getApplicationContext());
                    ComponentCallbacks2C0101a.b().a(new g(this));
                    if (!ComponentCallbacks2C0101a.b().e(true)) {
                        this.f873c = 300000L;
                    }
                }
                return true;
            case 7:
                i((D.d) message.obj);
                return true;
            case 9:
                if (this.f882l.containsKey(message.obj)) {
                    ((l) this.f882l.get(message.obj)).I();
                }
                return true;
            case 10:
                Iterator it = this.f885o.iterator();
                while (it.hasNext()) {
                    l lVar4 = (l) this.f882l.remove((E.b) it.next());
                    if (lVar4 != null) {
                        lVar4.J();
                    }
                }
                this.f885o.clear();
                return true;
            case 11:
                if (this.f882l.containsKey(message.obj)) {
                    ((l) this.f882l.get(message.obj)).K();
                }
                return true;
            case 12:
                if (this.f882l.containsKey(message.obj)) {
                    ((l) this.f882l.get(message.obj)).b();
                }
                return true;
            case 14:
                p012m.b.a(message.obj);
                throw null;
            case 15:
                m mVar = (m) message.obj;
                if (this.f882l.containsKey(mVar.f920a)) {
                    l.A((l) this.f882l.get(mVar.f920a), mVar);
                }
                return true;
            case 16:
                m mVar2 = (m) message.obj;
                if (this.f882l.containsKey(mVar2.f920a)) {
                    l.B((l) this.f882l.get(mVar2.f920a), mVar2);
                }
                return true;
            case 17:
                k();
                return true;
            case 18:
                r rVar2 = (r) message.obj;
                if (rVar2.f938c == 0) {
                    j().a(new F.r(rVar2.f937b, Arrays.asList(rVar2.f936a)));
                } else {
                    F.r rVar3 = this.f875e;
                    if (rVar3 != null) {
                        List listG = rVar3.g();
                        if (rVar3.d() != rVar2.f937b || (listG != null && listG.size() >= rVar2.f939d)) {
                            this.f886p.removeMessages(17);
                            k();
                        } else {
                            this.f875e.h(rVar2.f936a);
                        }
                    }
                    if (this.f875e == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(rVar2.f936a);
                        this.f875e = new F.r(rVar2.f937b, arrayList);
                        Handler handler2 = this.f886p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), rVar2.f938c);
                    }
                }
                return true;
            case 19:
                this.f874d = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i2);
                return false;
        }
    }

    public final int m() {
        return this.f880j.getAndIncrement();
    }

    final l w(E.b bVar) {
        return (l) this.f882l.get(bVar);
    }
}
