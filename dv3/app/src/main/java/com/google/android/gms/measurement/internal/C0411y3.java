package com.google.android.gms.measurement.internal;

import V.C0079b;
import V.EnumC0078a;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0411y3 extends R3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f2568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0370q1 f2569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0370q1 f2570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0370q1 f2571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0370q1 f2572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0370q1 f2573i;

    C0411y3(b4 b4Var) {
        super(b4Var);
        this.f2568d = new HashMap();
        C0384t1 c0384t1F = this.f2160a.F();
        c0384t1F.getClass();
        this.f2569e = new C0370q1(c0384t1F, "last_delete_stale", 0L);
        C0384t1 c0384t1F2 = this.f2160a.F();
        c0384t1F2.getClass();
        this.f2570f = new C0370q1(c0384t1F2, "backoff", 0L);
        C0384t1 c0384t1F3 = this.f2160a.F();
        c0384t1F3.getClass();
        this.f2571g = new C0370q1(c0384t1F3, "last_upload", 0L);
        C0384t1 c0384t1F4 = this.f2160a.F();
        c0384t1F4.getClass();
        this.f2572h = new C0370q1(c0384t1F4, "last_upload_attempt", 0L);
        C0384t1 c0384t1F5 = this.f2160a.F();
        c0384t1F5.getClass();
        this.f2573i = new C0370q1(c0384t1F5, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    final Pair m(String str) {
        C0406x3 c0406x3;
        h();
        long jB = this.f2160a.a().b();
        C0406x3 c0406x4 = (C0406x3) this.f2568d.get(str);
        if (c0406x4 != null && jB < c0406x4.f2560c) {
            return new Pair(c0406x4.f2558a, Boolean.valueOf(c0406x4.f2559b));
        }
        p024y.a.b(true);
        long jR = jB + this.f2160a.z().r(str, V0.f1956c);
        try {
            p024y.a.C0032a c0032aA = p024y.a.a(this.f2160a.d());
            if (c0032aA == null) {
                return new Pair("", Boolean.FALSE);
            }
            String strA = c0032aA.a();
            c0406x3 = strA != null ? new C0406x3(strA, c0032aA.b(), jR) : new C0406x3("", c0032aA.b(), jR);
            this.f2568d.put(str, c0406x3);
            p024y.a.b(false);
            return new Pair(c0406x3.f2558a, Boolean.valueOf(c0406x3.f2559b));
        } catch (Exception e2) {
            this.f2160a.f().q().b("Unable to get advertising id", e2);
            c0406x3 = new C0406x3("", false, jR);
        }
    }

    final Pair n(String str, C0079b c0079b) {
        return c0079b.i(EnumC0078a.AD_STORAGE) ? m(str) : new Pair("", Boolean.FALSE);
    }

    final String o(String str, boolean z2) {
        h();
        String str2 = z2 ? (String) m(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestT = j4.t();
        if (messageDigestT == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT.digest(str2.getBytes())));
    }
}
