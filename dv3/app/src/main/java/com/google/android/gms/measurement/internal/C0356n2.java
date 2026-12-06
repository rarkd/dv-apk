package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0356n2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f2312A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f2313B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f2314C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f2315D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f2316E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f2317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f2328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2329m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f2330n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2331o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2332p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f2333q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f2334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f2335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f2336t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f2337u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f2338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f2339w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f2340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f2341y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f2342z;

    C0356n2(K1 k1, String str) {
        AbstractC0066n.i(k1);
        AbstractC0066n.e(str);
        this.f2317a = k1;
        this.f2318b = str;
        k1.c().h();
    }

    public final long A() {
        this.f2317a.c().h();
        return 0L;
    }

    public final void B(long j2) {
        AbstractC0066n.a(j2 >= 0);
        this.f2317a.c().h();
        this.f2314C |= this.f2323g != j2;
        this.f2323g = j2;
    }

    public final void C(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2324h != j2;
        this.f2324h = j2;
    }

    public final void D(boolean z2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2331o != z2;
        this.f2331o = z2;
    }

    public final void E(Boolean bool) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2334r, bool);
        this.f2334r = bool;
    }

    public final void F(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2321e, str);
        this.f2321e = str;
    }

    public final void G(List list) {
        this.f2317a.c().h();
        if (V.o.a(this.f2336t, list)) {
            return;
        }
        this.f2314C = true;
        this.f2336t = list != null ? new ArrayList(list) : null;
    }

    public final void H(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2337u, str);
        this.f2337u = str;
    }

    public final boolean I() {
        this.f2317a.c().h();
        return this.f2332p;
    }

    public final boolean J() {
        this.f2317a.c().h();
        return this.f2331o;
    }

    public final boolean K() {
        this.f2317a.c().h();
        return this.f2314C;
    }

    public final long L() {
        this.f2317a.c().h();
        return this.f2327k;
    }

    public final long M() {
        this.f2317a.c().h();
        return this.f2315D;
    }

    public final long N() {
        this.f2317a.c().h();
        return this.f2341y;
    }

    public final long O() {
        this.f2317a.c().h();
        return this.f2342z;
    }

    public final long P() {
        this.f2317a.c().h();
        return this.f2340x;
    }

    public final long Q() {
        this.f2317a.c().h();
        return this.f2339w;
    }

    public final long R() {
        this.f2317a.c().h();
        return this.f2312A;
    }

    public final long S() {
        this.f2317a.c().h();
        return this.f2338v;
    }

    public final long T() {
        this.f2317a.c().h();
        return this.f2330n;
    }

    public final long U() {
        this.f2317a.c().h();
        return this.f2335s;
    }

    public final long V() {
        this.f2317a.c().h();
        return this.f2316E;
    }

    public final long W() {
        this.f2317a.c().h();
        return this.f2329m;
    }

    public final long X() {
        this.f2317a.c().h();
        return this.f2325i;
    }

    public final long Y() {
        this.f2317a.c().h();
        return this.f2323g;
    }

    public final long Z() {
        this.f2317a.c().h();
        return this.f2324h;
    }

    public final String a() {
        this.f2317a.c().h();
        return this.f2321e;
    }

    public final Boolean a0() {
        this.f2317a.c().h();
        return this.f2334r;
    }

    public final String b() {
        this.f2317a.c().h();
        return this.f2337u;
    }

    public final String b0() {
        this.f2317a.c().h();
        return this.f2333q;
    }

    public final List c() {
        this.f2317a.c().h();
        return this.f2336t;
    }

    public final String c0() {
        this.f2317a.c().h();
        String str = this.f2313B;
        y(null);
        return str;
    }

    public final void d() {
        this.f2317a.c().h();
        this.f2314C = false;
    }

    public final String d0() {
        this.f2317a.c().h();
        return this.f2318b;
    }

    public final void e() {
        this.f2317a.c().h();
        long j2 = this.f2323g + 1;
        if (j2 > 2147483647L) {
            this.f2317a.f().w().b("Bundle index overflow. appId", C0320g1.z(this.f2318b));
            j2 = 0;
        }
        this.f2314C = true;
        this.f2323g = j2;
    }

    public final String e0() {
        this.f2317a.c().h();
        return this.f2319c;
    }

    public final void f(String str) {
        this.f2317a.c().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f2314C |= true ^ V.o.a(this.f2333q, str);
        this.f2333q = str;
    }

    public final String f0() {
        this.f2317a.c().h();
        return this.f2328l;
    }

    public final void g(boolean z2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2332p != z2;
        this.f2332p = z2;
    }

    public final String g0() {
        this.f2317a.c().h();
        return this.f2326j;
    }

    public final void h(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2319c, str);
        this.f2319c = str;
    }

    public final String h0() {
        this.f2317a.c().h();
        return this.f2322f;
    }

    public final void i(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2328l, str);
        this.f2328l = str;
    }

    public final String i0() {
        this.f2317a.c().h();
        return this.f2320d;
    }

    public final void j(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2326j, str);
        this.f2326j = str;
    }

    public final String j0() {
        this.f2317a.c().h();
        return this.f2313B;
    }

    public final void k(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2327k != j2;
        this.f2327k = j2;
    }

    public final void l(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2315D != j2;
        this.f2315D = j2;
    }

    public final void m(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2341y != j2;
        this.f2341y = j2;
    }

    public final void n(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2342z != j2;
        this.f2342z = j2;
    }

    public final void o(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2340x != j2;
        this.f2340x = j2;
    }

    public final void p(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2339w != j2;
        this.f2339w = j2;
    }

    public final void q(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2312A != j2;
        this.f2312A = j2;
    }

    public final void r(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2338v != j2;
        this.f2338v = j2;
    }

    public final void s(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2330n != j2;
        this.f2330n = j2;
    }

    public final void t(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2335s != j2;
        this.f2335s = j2;
    }

    public final void u(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2316E != j2;
        this.f2316E = j2;
    }

    public final void v(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2322f, str);
        this.f2322f = str;
    }

    public final void w(String str) {
        this.f2317a.c().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f2314C |= true ^ V.o.a(this.f2320d, str);
        this.f2320d = str;
    }

    public final void x(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2329m != j2;
        this.f2329m = j2;
    }

    public final void y(String str) {
        this.f2317a.c().h();
        this.f2314C |= !V.o.a(this.f2313B, str);
        this.f2313B = str;
    }

    public final void z(long j2) {
        this.f2317a.c().h();
        this.f2314C |= this.f2325i != j2;
        this.f2325i = j2;
    }
}
