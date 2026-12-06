package p012m;

import android.content.Context;
import p013n.j;
import p013n.l;
import p014o.c;
import p014o.d;
import p018s.g;
import p018s.i;
import p019t.s;
import p019t.w;
import p020u.C0448g;
import p020u.C0449h;
import p020u.C0450i;
import p020u.C0451j;
import p020u.InterfaceC0445d;
import p020u.N;
import p020u.V;

/* JADX INFO: loaded from: classes.dex */
final class f extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y0.a f3157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y0.a f3158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y0.a f3159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y0.a f3160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private y0.a f3161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y0.a f3162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private y0.a f3163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private y0.a f3164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private y0.a f3165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private y0.a f3166r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private y0.a f3167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private y0.a f3168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private y0.a f3169u;

    private static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f3170a;

        private b() {
        }

        @Override // m.v.a
        public v a() {
            d.a(this.f3170a, Context.class);
            return new f(this.f3170a);
        }

        @Override // m.v.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b(Context context) {
            this.f3170a = (Context) d.b(context);
            return this;
        }
    }

    public static v.a f() {
        return new b();
    }

    private void h(Context context) {
        this.f3157i = p014o.a.a(l.a());
        p014o.b bVarA = c.a(context);
        this.f3158j = bVarA;
        j jVarA = j.a(bVarA, p022w.c.a(), p022w.d.a());
        this.f3159k = jVarA;
        this.f3160l = p014o.a.a(l.a(this.f3158j, jVarA));
        this.f3161m = V.a(this.f3158j, C0448g.a(), C0450i.a());
        this.f3162n = p014o.a.a(C0449h.a(this.f3158j));
        this.f3163o = p014o.a.a(N.a(p022w.c.a(), p022w.d.a(), C0451j.a(), this.f3161m, this.f3162n));
        g gVarB = g.b(p022w.c.a());
        this.f3164p = gVarB;
        i iVarA = i.a(this.f3158j, this.f3163o, gVarB, p022w.d.a());
        this.f3165q = iVarA;
        y0.a aVar = this.f3157i;
        y0.a aVar2 = this.f3160l;
        y0.a aVar3 = this.f3163o;
        this.f3166r = p018s.d.a(aVar, aVar2, iVarA, aVar3, aVar3);
        y0.a aVar4 = this.f3158j;
        y0.a aVar5 = this.f3160l;
        y0.a aVar6 = this.f3163o;
        this.f3167s = s.a(aVar4, aVar5, aVar6, this.f3165q, this.f3157i, aVar6, p022w.c.a(), p022w.d.a(), this.f3163o);
        y0.a aVar7 = this.f3157i;
        y0.a aVar8 = this.f3163o;
        this.f3168t = w.a(aVar7, aVar8, this.f3165q, aVar8);
        this.f3169u = p014o.a.a(w.a(p022w.c.a(), p022w.d.a(), this.f3166r, this.f3167s, this.f3168t));
    }

    @Override // p012m.v
    InterfaceC0445d a() {
        return (InterfaceC0445d) this.f3163o.get();
    }

    @Override // p012m.v
    u e() {
        return (u) this.f3169u.get();
    }

    private f(Context context) {
        h(context);
    }
}
