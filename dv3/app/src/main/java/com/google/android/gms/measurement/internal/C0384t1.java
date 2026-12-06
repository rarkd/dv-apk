package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;
import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0384t1 extends AbstractC0311e2 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Pair f2482y = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f2483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0374r1 f2484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0370q1 f2485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0370q1 f2486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0379s1 f2487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2490j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0370q1 f2491k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0360o1 f2492l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0379s1 f2493m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0360o1 f2494n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0370q1 f2495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0370q1 f2496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0360o1 f2498r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0360o1 f2499s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0370q1 f2500t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0379s1 f2501u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0379s1 f2502v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0370q1 f2503w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0365p1 f2504x;

    C0384t1(K1 k1) {
        super(k1);
        this.f2491k = new C0370q1(this, "session_timeout", 1800000L);
        this.f2492l = new C0360o1(this, "start_new_session", true);
        this.f2495o = new C0370q1(this, "last_pause_time", 0L);
        this.f2496p = new C0370q1(this, "session_id", 0L);
        this.f2493m = new C0379s1(this, "non_personalized_ads", null);
        this.f2494n = new C0360o1(this, "allow_remote_dynamite", false);
        this.f2485e = new C0370q1(this, "first_open_time", 0L);
        this.f2486f = new C0370q1(this, "app_install_time", 0L);
        this.f2487g = new C0379s1(this, "app_instance_id", null);
        this.f2498r = new C0360o1(this, "app_backgrounded", false);
        this.f2499s = new C0360o1(this, "deep_link_retrieval_complete", false);
        this.f2500t = new C0370q1(this, "deep_link_retrieval_attempts", 0L);
        this.f2501u = new C0379s1(this, "firebase_feature_rollouts", null);
        this.f2502v = new C0379s1(this, "deferred_attribution_cache", null);
        this.f2503w = new C0370q1(this, "deferred_attribution_cache_timestamp", 0L);
        this.f2504x = new C0365p1(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0311e2
    protected final void i() {
        SharedPreferences sharedPreferences = this.f2160a.d().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f2483c = sharedPreferences;
        boolean z2 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f2497q = z2;
        if (!z2) {
            SharedPreferences.Editor editorEdit = this.f2483c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f2160a.z();
        this.f2484d = new C0374r1(this, "health_monitor", Math.max(0L, ((Long) V0.f1958d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0311e2
    protected final boolean j() {
        return true;
    }

    protected final SharedPreferences o() {
        h();
        k();
        AbstractC0066n.i(this.f2483c);
        return this.f2483c;
    }

    final Pair p(String str) {
        h();
        long jB = this.f2160a.a().b();
        String str2 = this.f2488h;
        if (str2 != null && jB < this.f2490j) {
            return new Pair(str2, Boolean.valueOf(this.f2489i));
        }
        this.f2490j = jB + this.f2160a.z().r(str, V0.f1956c);
        p024y.a.b(true);
        try {
            p024y.a.C0032a c0032aA = p024y.a.a(this.f2160a.d());
            this.f2488h = "";
            String strA = c0032aA.a();
            if (strA != null) {
                this.f2488h = strA;
            }
            this.f2489i = c0032aA.b();
        } catch (Exception e2) {
            this.f2160a.f().q().b("Unable to get advertising id", e2);
            this.f2488h = "";
        }
        p024y.a.b(false);
        return new Pair(this.f2488h, Boolean.valueOf(this.f2489i));
    }

    final C0079b q() {
        h();
        return C0079b.b(o().getString("consent_settings", "G1"));
    }

    final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = o().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final void t(boolean z2) {
        h();
        this.f2160a.f().v().b("App measurement setting deferred collection", Boolean.valueOf(z2));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z2);
        editorEdit.apply();
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.f2483c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j2) {
        return j2 - this.f2491k.a() > this.f2495o.a();
    }

    final boolean w(int i2) {
        return C0079b.j(i2, o().getInt("consent_source", 100));
    }
}
