package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0225q5 implements InterfaceC0218p5 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final V2 f1498A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final V2 f1499B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final V2 f1500C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final V2 f1501D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final V2 f1502E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final V2 f1503F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final V2 f1504G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final V2 f1505H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final V2 f1506I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final V2 f1507J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final V2 f1508K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final V2 f1509L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final V2 f1510M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V2 f1516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V2 f1517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V2 f1518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V2 f1519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V2 f1520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V2 f1521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final V2 f1522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final V2 f1523m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final V2 f1524n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final V2 f1525o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final V2 f1526p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final V2 f1527q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final V2 f1528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final V2 f1529s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final V2 f1530t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final V2 f1531u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final V2 f1532v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final V2 f1533w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final V2 f1534x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final V2 f1535y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final V2 f1536z;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1511a = r2A.d("measurement.ad_id_cache_time", 10000L);
        f1512b = r2A.d("measurement.max_bundles_per_iteration", 100L);
        f1513c = r2A.d("measurement.config.cache_time", 86400000L);
        f1514d = r2A.e("measurement.log_tag", "FA");
        f1515e = r2A.e("measurement.config.url_authority", "app-measurement.com");
        f1516f = r2A.e("measurement.config.url_scheme", "https");
        f1517g = r2A.d("measurement.upload.debug_upload_interval", 1000L);
        f1518h = r2A.d("measurement.lifetimevalue.max_currency_tracked", 4L);
        f1519i = r2A.d("measurement.store.max_stored_events_per_app", 100000L);
        f1520j = r2A.d("measurement.experiment.max_ids", 50L);
        f1521k = r2A.d("measurement.audience.filter_result_max_count", 200L);
        f1522l = r2A.d("measurement.alarm_manager.minimum_interval", 60000L);
        f1523m = r2A.d("measurement.upload.minimum_delay", 500L);
        f1524n = r2A.d("measurement.monitoring.sample_period_millis", 86400000L);
        f1525o = r2A.d("measurement.upload.realtime_upload_interval", 10000L);
        f1526p = r2A.d("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        f1527q = r2A.d("measurement.config.cache_time.service", 3600000L);
        f1528r = r2A.d("measurement.service_client.idle_disconnect_millis", 5000L);
        f1529s = r2A.e("measurement.log_tag.service", "FA-SVC");
        f1530t = r2A.d("measurement.upload.stale_data_deletion_interval", 86400000L);
        f1531u = r2A.d("measurement.sdk.attribution.cache.ttl", 604800000L);
        f1532v = r2A.d("measurement.redaction.app_instance_id.ttl", 7200000L);
        f1533w = r2A.d("measurement.upload.backoff_period", 43200000L);
        f1534x = r2A.d("measurement.upload.initial_upload_delay_time", 15000L);
        f1535y = r2A.d("measurement.upload.interval", 3600000L);
        f1536z = r2A.d("measurement.upload.max_bundle_size", 65536L);
        f1498A = r2A.d("measurement.upload.max_bundles", 100L);
        f1499B = r2A.d("measurement.upload.max_conversions_per_day", 500L);
        f1500C = r2A.d("measurement.upload.max_error_events_per_day", 1000L);
        f1501D = r2A.d("measurement.upload.max_events_per_bundle", 1000L);
        f1502E = r2A.d("measurement.upload.max_events_per_day", 100000L);
        f1503F = r2A.d("measurement.upload.max_public_events_per_day", 50000L);
        f1504G = r2A.d("measurement.upload.max_queue_time", 2419200000L);
        f1505H = r2A.d("measurement.upload.max_realtime_events_per_day", 10L);
        f1506I = r2A.d("measurement.upload.max_batch_size", 65536L);
        f1507J = r2A.d("measurement.upload.retry_count", 6L);
        f1508K = r2A.d("measurement.upload.retry_time", 1800000L);
        f1509L = r2A.e("measurement.upload.url", "https://app-measurement.com/a");
        f1510M = r2A.d("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final String A() {
        return (String) f1516f.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long B() {
        return ((Long) f1526p.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long C() {
        return ((Long) f1498A.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long D() {
        return ((Long) f1507J.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long E() {
        return ((Long) f1500C.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long F() {
        return ((Long) f1510M.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long G() {
        return ((Long) f1503F.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long H() {
        return ((Long) f1533w.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long I() {
        return ((Long) f1505H.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long J() {
        return ((Long) f1535y.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long a() {
        return ((Long) f1511a.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long b() {
        return ((Long) f1512b.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long c() {
        return ((Long) f1513c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long d() {
        return ((Long) f1517g.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long e() {
        return ((Long) f1518h.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long f() {
        return ((Long) f1521k.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long g() {
        return ((Long) f1522l.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long h() {
        return ((Long) f1525o.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long i() {
        return ((Long) f1523m.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long j() {
        return ((Long) f1524n.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long k() {
        return ((Long) f1520j.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long l() {
        return ((Long) f1528r.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long m() {
        return ((Long) f1531u.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final String n() {
        return (String) f1509L.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long o() {
        return ((Long) f1499B.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long p() {
        return ((Long) f1508K.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long q() {
        return ((Long) f1519i.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long r() {
        return ((Long) f1501D.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final String s() {
        return (String) f1515e.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long t() {
        return ((Long) f1504G.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long u() {
        return ((Long) f1534x.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long v() {
        return ((Long) f1536z.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long w() {
        return ((Long) f1506I.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long x() {
        return ((Long) f1530t.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long y() {
        return ((Long) f1532v.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0218p5
    public final long z() {
        return ((Long) f1502E.b()).longValue();
    }
}
