package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0133d6;
import com.google.android.gms.internal.measurement.C0169i5;
import com.google.android.gms.internal.measurement.C0190l5;
import com.google.android.gms.internal.measurement.C0211o5;
import com.google.android.gms.internal.measurement.C0231r5;
import com.google.android.gms.internal.measurement.C0252u5;
import com.google.android.gms.internal.measurement.C0273x5;
import com.google.android.gms.internal.measurement.C0277y2;
import com.google.android.gms.internal.measurement.E5;
import com.google.android.gms.internal.measurement.H5;
import com.google.android.gms.internal.measurement.K5;
import com.google.android.gms.internal.measurement.N5;
import com.google.android.gms.internal.measurement.Q5;
import com.google.android.gms.internal.measurement.T5;
import com.google.android.gms.internal.measurement.V2;
import com.google.android.gms.internal.measurement.W5;
import com.google.android.gms.internal.measurement.Z5;
import com.google.android.gms.internal.measurement.g6;
import com.google.android.gms.internal.measurement.j6;
import com.google.android.gms.internal.measurement.m6;
import com.google.android.gms.internal.measurement.p6;
import com.google.android.gms.internal.measurement.s6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class V0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final U0 f1937L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final U0 f1938M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final U0 f1939N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final U0 f1940O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final U0 f1941P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final U0 f1942Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final U0 f1943R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final U0 f1944S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final U0 f1945T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final U0 f1946U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final U0 f1947V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final U0 f1948W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final U0 f1949X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final U0 f1950Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final U0 f1951Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final U0 f1953a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final U0 f1955b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final U0 f1957c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final U0 f1959d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final U0 f1961e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final U0 f1963f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final U0 f1965g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final U0 f1967h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final U0 f1969i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final U0 f1971j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final U0 f1973k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final U0 f1975l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final U0 f1977m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final U0 f1979n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final U0 f1981o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final U0 f1983p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final U0 f1985q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final U0 f1987r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final U0 f1989s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final U0 f1991t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final U0 f1993u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final U0 f1995v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final U0 f1997w0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f1952a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f1954b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U0 f1956c = a("measurement.ad_id_cache_time", 10000L, 10000L, new S0() { // from class: com.google.android.gms.measurement.internal.I
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.n());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final U0 f1958d = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new S0() { // from class: com.google.android.gms.measurement.internal.A
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.x());
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final U0 f1960e = a("measurement.config.cache_time", 86400000L, 3600000L, new S0() { // from class: com.google.android.gms.measurement.internal.M
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.p());
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final U0 f1962f = a("measurement.config.url_scheme", "https", "https", new S0() { // from class: com.google.android.gms.measurement.internal.Z
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return C0211o5.l();
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final U0 f1964g = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new S0() { // from class: com.google.android.gms.measurement.internal.m0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return C0211o5.k();
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final U0 f1966h = a("measurement.upload.max_bundles", 100, 100, new S0() { // from class: com.google.android.gms.measurement.internal.y0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.I());
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final U0 f1968i = a("measurement.upload.max_batch_size", 65536, 65536, new S0() { // from class: com.google.android.gms.measurement.internal.K0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.f());
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final U0 f1970j = a("measurement.upload.max_bundle_size", 65536, 65536, new S0() { // from class: com.google.android.gms.measurement.internal.L0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.H());
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final U0 f1972k = a("measurement.upload.max_events_per_bundle", 1000, 1000, new S0() { // from class: com.google.android.gms.measurement.internal.M0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.L());
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final U0 f1974l = a("measurement.upload.max_events_per_day", 100000, 100000, new S0() { // from class: com.google.android.gms.measurement.internal.N0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.b());
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final U0 f1976m = a("measurement.upload.max_error_events_per_day", 1000, 1000, new S0() { // from class: com.google.android.gms.measurement.internal.U
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.K());
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final U0 f1978n = a("measurement.upload.max_public_events_per_day", 50000, 50000, new S0() { // from class: com.google.android.gms.measurement.internal.g0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.c());
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final U0 f1980o = a("measurement.upload.max_conversions_per_day", 10000, 10000, new S0() { // from class: com.google.android.gms.measurement.internal.r0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.J());
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final U0 f1982p = a("measurement.upload.max_realtime_events_per_day", 10, 10, new S0() { // from class: com.google.android.gms.measurement.internal.D0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.e());
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final U0 f1984q = a("measurement.store.max_stored_events_per_app", 100000, 100000, new S0() { // from class: com.google.android.gms.measurement.internal.O0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.s());
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final U0 f1986r = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new S0() { // from class: com.google.android.gms.measurement.internal.P0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return C0211o5.m();
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final U0 f1988s = a("measurement.upload.backoff_period", 43200000L, 43200000L, new S0() { // from class: com.google.android.gms.measurement.internal.Q0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.E());
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final U0 f1990t = a("measurement.upload.window_interval", 3600000L, 3600000L, new S0() { // from class: com.google.android.gms.measurement.internal.R0
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.i());
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final U0 f1992u = a("measurement.upload.interval", 3600000L, 3600000L, new S0() { // from class: com.google.android.gms.measurement.internal.x
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.G());
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final U0 f1994v = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new S0() { // from class: com.google.android.gms.measurement.internal.z
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.y());
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final U0 f1996w = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new S0() { // from class: com.google.android.gms.measurement.internal.B
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.q());
        }
    });

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final U0 f1998x = a("measurement.upload.minimum_delay", 500L, 500L, new S0() { // from class: com.google.android.gms.measurement.internal.C
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.w());
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final U0 f1999y = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new S0() { // from class: com.google.android.gms.measurement.internal.D
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.v());
        }
    });

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final U0 f2000z = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new S0() { // from class: com.google.android.gms.measurement.internal.E
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.B());
        }
    });

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final U0 f1926A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new S0() { // from class: com.google.android.gms.measurement.internal.F
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.z());
        }
    });

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final U0 f1927B = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new S0() { // from class: com.google.android.gms.measurement.internal.G
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.F());
        }
    });

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final U0 f1928C = a("measurement.upload.retry_time", 1800000L, 1800000L, new S0() { // from class: com.google.android.gms.measurement.internal.H
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.h());
        }
    });

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final U0 f1929D = a("measurement.upload.retry_count", 6, 6, new S0() { // from class: com.google.android.gms.measurement.internal.J
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.g());
        }
    });

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final U0 f1930E = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new S0() { // from class: com.google.android.gms.measurement.internal.K
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.d());
        }
    });

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final U0 f1931F = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new S0() { // from class: com.google.android.gms.measurement.internal.L
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.r());
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final U0 f1932G = a("measurement.audience.filter_result_max_count", 200, 200, new S0() { // from class: com.google.android.gms.measurement.internal.N
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Integer.valueOf((int) C0211o5.u());
        }
    });

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final U0 f1933H = a("measurement.upload.max_public_user_properties", 25, 25, null);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final U0 f1934I = a("measurement.upload.max_event_name_cardinality", 500, 500, null);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final U0 f1935J = a("measurement.upload.max_public_event_params", 25, 25, null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final U0 f1936K = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new S0() { // from class: com.google.android.gms.measurement.internal.O
        @Override // com.google.android.gms.measurement.internal.S0
        public final Object a() {
            U0 u1 = V0.f1956c;
            return Long.valueOf(C0211o5.A());
        }
    });

    static {
        Boolean bool = Boolean.FALSE;
        f1937L = a("measurement.test.boolean_flag", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.P
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(T5.g());
            }
        });
        f1938M = a("measurement.test.string_flag", "---", "---", new S0() { // from class: com.google.android.gms.measurement.internal.Q
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return T5.f();
            }
        });
        f1939N = a("measurement.test.long_flag", -1L, -1L, new S0() { // from class: com.google.android.gms.measurement.internal.S
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Long.valueOf(T5.d());
            }
        });
        f1940O = a("measurement.test.int_flag", -2, -2, new S0() { // from class: com.google.android.gms.measurement.internal.T
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Integer.valueOf((int) T5.c());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        f1941P = a("measurement.test.double_flag", dValueOf, dValueOf, new S0() { // from class: com.google.android.gms.measurement.internal.V
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Double.valueOf(T5.b());
            }
        });
        f1942Q = a("measurement.experiment.max_ids", 50, 50, new S0() { // from class: com.google.android.gms.measurement.internal.W
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Integer.valueOf((int) C0211o5.t());
            }
        });
        f1943R = a("measurement.max_bundles_per_iteration", 100, 100, new S0() { // from class: com.google.android.gms.measurement.internal.X
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Integer.valueOf((int) C0211o5.o());
            }
        });
        f1944S = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new S0() { // from class: com.google.android.gms.measurement.internal.Y
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Long.valueOf(C0211o5.C());
            }
        });
        f1945T = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new S0() { // from class: com.google.android.gms.measurement.internal.b0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Long.valueOf(C0211o5.D());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        f1946U = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.c0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(W5.c());
            }
        });
        f1947V = a("measurement.quality.checksum", bool, bool, null);
        f1948W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.d0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(A5.e());
            }
        });
        f1949X = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.e0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(A5.d());
            }
        });
        f1950Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.f0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(A5.f());
            }
        });
        f1951Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.h0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(p6.c());
            }
        });
        f1953a0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.i0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(N5.c());
            }
        });
        f1955b0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.j0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(Q5.c());
            }
        });
        f1957c0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.k0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(m6.d());
            }
        });
        f1959d0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.l0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(s6.c());
            }
        });
        f1961e0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.n0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(C0273x5.d());
            }
        });
        f1963f0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.o0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(H5.d());
            }
        });
        f1965g0 = a("measurement.collection.synthetic_data_mitigation", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.p0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(j6.c());
            }
        });
        f1967h0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new S0() { // from class: com.google.android.gms.measurement.internal.q0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Integer.valueOf((int) C0231r5.b());
            }
        });
        f1969i0 = a("measurement.client.click_identifier_control.dev", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.s0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(C0169i5.c());
            }
        });
        f1971j0 = a("measurement.service.click_identifier_control", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.t0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(C0190l5.c());
            }
        });
        f1973k0 = a("measurement.service.store_null_safelist", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.u0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(C0252u5.d());
            }
        });
        f1975l0 = a("measurement.service.store_safelist", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.v0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(C0252u5.e());
            }
        });
        f1977m0 = a("measurement.collection.enable_session_stitching_token.service", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.w0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(g6.f());
            }
        });
        f1979n0 = a("measurement.collection.enable_session_stitching_token.service_new", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.x0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(g6.g());
            }
        });
        f1981o0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.z0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(g6.d());
            }
        });
        f1983p0 = a("measurement.session_stitching_token_enabled", bool, bool, new S0() { // from class: com.google.android.gms.measurement.internal.A0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(g6.e());
            }
        });
        f1985q0 = a("measurement.redaction.e_tag", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.C0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(Z5.e());
            }
        });
        f1987r0 = a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.E0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(Z5.d());
            }
        });
        f1989s0 = a("measurement.redaction.retain_major_os_version", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.F0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(Z5.f());
            }
        });
        f1991t0 = a("measurement.redaction.scion_payload_generator", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.G0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(Z5.g());
            }
        });
        f1993u0 = a("measurement.audience.dynamic_filters.oob_fix", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.H0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(E5.d());
            }
        });
        f1995v0 = a("measurement.service.clear_global_params_on_uninstall", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.I0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(K5.d());
            }
        });
        f1997w0 = a("measurement.sessionid.enable_client_session_id", bool2, bool2, new S0() { // from class: com.google.android.gms.measurement.internal.J0
            @Override // com.google.android.gms.measurement.internal.S0
            public final Object a() {
                U0 u1 = V0.f1956c;
                return Boolean.valueOf(C0133d6.d());
            }
        });
    }

    static U0 a(String str, Object obj, Object obj2, S0 s1) {
        U0 u1 = new U0(str, obj, obj2, s1, null);
        f1952a.add(u1);
        return u1;
    }

    public static Map c(Context context) {
        C0277y2 c0277y2B = C0277y2.b(context.getContentResolver(), com.google.android.gms.internal.measurement.J2.a("com.google.android.gms.measurement"), new Runnable() { // from class: V.c
            @Override // java.lang.Runnable
            public final void run() {
                V2.d();
            }
        });
        return c0277y2B == null ? Collections.emptyMap() : c0277y2B.c();
    }
}
