package p019t;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p012m.i;
import p012m.j;
import p012m.p;
import p013n.e;
import p013n.f;
import p013n.g;
import p013n.m;
import p015p.c;
import p020u.AbstractC0452k;
import p020u.InterfaceC0444c;
import p020u.InterfaceC0445d;
import p021v.b;
import p022w.a;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f3976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0445d f3977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f3978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f3979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f3980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f3981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f3982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0444c f3983i;

    public r(Context context, e eVar, InterfaceC0445d interfaceC0445d, x xVar, Executor executor, b bVar, a aVar, a aVar2, InterfaceC0444c interfaceC0444c) {
        this.f3975a = context;
        this.f3976b = eVar;
        this.f3977c = interfaceC0445d;
        this.f3978d = xVar;
        this.f3979e = executor;
        this.f3980f = bVar;
        this.f3981g = aVar;
        this.f3982h = aVar2;
        this.f3983i = interfaceC0444c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(p pVar) {
        return Boolean.valueOf(this.f3977c.c(pVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable m(p pVar) {
        return this.f3977c.l(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, p pVar, long j2) {
        this.f3977c.i(iterable);
        this.f3977c.g(pVar, this.f3981g.a() + j2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.f3977c.d(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.f3983i.e();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f3983i.f(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(p pVar, long j2) {
        this.f3977c.g(pVar, this.f3981g.a() + j2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(p pVar, int i2) {
        this.f3978d.a(pVar, i2 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(final p pVar, final int i2, Runnable runnable) {
        try {
            try {
                b bVar = this.f3980f;
                final InterfaceC0445d interfaceC0445d = this.f3977c;
                Objects.requireNonNull(interfaceC0445d);
                bVar.a(new b.a() { // from class: t.i
                    @Override // v.b.a
                    public final Object execute() {
                        return Integer.valueOf(interfaceC0445d.b());
                    }
                });
                if (k()) {
                    u(pVar, i2);
                } else {
                    this.f3980f.a(new b.a() { // from class: t.j
                        @Override // v.b.a
                        public final Object execute() {
                            return this.f3956a.s(pVar, i2);
                        }
                    });
                }
            } catch (p021v.a unused) {
                this.f3978d.a(pVar, i2 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    public j j(m mVar) {
        b bVar = this.f3980f;
        final InterfaceC0444c interfaceC0444c = this.f3983i;
        Objects.requireNonNull(interfaceC0444c);
        return mVar.a(j.a().i(this.f3981g.a()).k(this.f3982h.a()).j("GDT_CLIENT_METRICS").h(new i(p010k.b.b("proto"), ((p015p.a) bVar.a(new b.a() { // from class: t.h
            @Override // v.b.a
            public final Object execute() {
                return interfaceC0444c.h();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f3975a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public g u(final p pVar, int i2) {
        g gVarB;
        m mVarA = this.f3976b.a(pVar.b());
        long jMax = 0;
        g gVarE = g.e(0L);
        while (true) {
            final long j2 = jMax;
            while (true) {
                if (!((Boolean) this.f3980f.a(new b.a() { // from class: t.k
                    @Override // v.b.a
                    public final Object execute() {
                        return this.f3959a.l(pVar);
                    }
                })).booleanValue()) {
                    this.f3980f.a(new b.a() { // from class: t.q
                        @Override // v.b.a
                        public final Object execute() {
                            return this.f3972a.r(pVar, j2);
                        }
                    });
                    return gVarE;
                }
                final Iterable iterable = (Iterable) this.f3980f.a(new b.a() { // from class: t.l
                    @Override // v.b.a
                    public final Object execute() {
                        return this.f3961a.m(pVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return gVarE;
                }
                if (mVarA == null) {
                    p016q.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                    gVarB = g.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AbstractC0452k) it.next()).b());
                    }
                    if (pVar.e()) {
                        arrayList.add(j(mVarA));
                    }
                    gVarB = mVarA.b(f.a().b(arrayList).c(pVar.c()).a());
                }
                gVarE = gVarB;
                if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                    this.f3980f.a(new b.a() { // from class: t.m
                        @Override // v.b.a
                        public final Object execute() {
                            return this.f3963a.n(iterable, pVar, j2);
                        }
                    });
                    this.f3978d.b(pVar, i2 + 1, true);
                    return gVarE;
                }
                this.f3980f.a(new b.a() { // from class: t.n
                    @Override // v.b.a
                    public final Object execute() {
                        return this.f3967a.o(iterable);
                    }
                });
                if (gVarE.c() == g.a.OK) {
                    break;
                }
                if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strJ = ((AbstractC0452k) it2.next()).b().j();
                        if (map.containsKey(strJ)) {
                            map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                        } else {
                            map.put(strJ, 1);
                        }
                    }
                    this.f3980f.a(new b.a() { // from class: t.p
                        @Override // v.b.a
                        public final Object execute() {
                            return this.f3970a.q(map);
                        }
                    });
                }
            }
            jMax = Math.max(j2, gVarE.b());
            if (pVar.e()) {
                this.f3980f.a(new b.a() { // from class: t.o
                    @Override // v.b.a
                    public final Object execute() {
                        return this.f3969a.p();
                    }
                });
            }
        }
    }

    public void v(final p pVar, final int i2, final Runnable runnable) {
        this.f3979e.execute(new Runnable() { // from class: t.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f3950i.t(pVar, i2, runnable);
            }
        });
    }
}
