package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends Z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f1664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f1665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f1666d;

    public B0(K1 k1) {
        super(k1);
        this.f1665c = new p000a.a();
        this.f1664b = new p000a.a();
    }

    static /* synthetic */ void i(B0 b1, String str, long j2) {
        b1.h();
        AbstractC0066n.e(str);
        if (b1.f1665c.isEmpty()) {
            b1.f1666d = j2;
        }
        Integer num = (Integer) b1.f1665c.get(str);
        if (num != null) {
            b1.f1665c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (b1.f1665c.size() >= 100) {
            b1.f2160a.f().w().a("Too many ads visible");
        } else {
            b1.f1665c.put(str, 1);
            b1.f1664b.put(str, Long.valueOf(j2));
        }
    }

    static /* synthetic */ void j(B0 b1, String str, long j2) {
        b1.h();
        AbstractC0066n.e(str);
        Integer num = (Integer) b1.f1665c.get(str);
        if (num == null) {
            b1.f2160a.f().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        P2 p2S = b1.f2160a.K().s(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            b1.f1665c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        b1.f1665c.remove(str);
        Long l2 = (Long) b1.f1664b.get(str);
        if (l2 == null) {
            b1.f2160a.f().r().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = l2.longValue();
            b1.f1664b.remove(str);
            b1.p(str, j2 - jLongValue, p2S);
        }
        if (b1.f1665c.isEmpty()) {
            long j3 = b1.f1666d;
            if (j3 == 0) {
                b1.f2160a.f().r().a("First ad exposure time was never set");
            } else {
                b1.o(j2 - j3, p2S);
                b1.f1666d = 0L;
            }
        }
    }

    private final void o(long j2, P2 p2) {
        if (p2 == null) {
            this.f2160a.f().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j2 < 1000) {
            this.f2160a.f().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j2));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j2);
        j4.y(p2, bundle, true);
        this.f2160a.I().u("am", "_xa", bundle);
    }

    private final void p(String str, long j2, P2 p2) {
        if (p2 == null) {
            this.f2160a.f().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j2 < 1000) {
            this.f2160a.f().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j2));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j2);
        j4.y(p2, bundle, true);
        this.f2160a.I().u("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j2) {
        Iterator it = this.f1664b.keySet().iterator();
        while (it.hasNext()) {
            this.f1664b.put((String) it.next(), Long.valueOf(j2));
        }
        if (this.f1664b.isEmpty()) {
            return;
        }
        this.f1666d = j2;
    }

    public final void l(String str, long j2) {
        if (str == null || str.length() == 0) {
            this.f2160a.f().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f2160a.c().z(new RunnableC0288a(this, str, j2));
        }
    }

    public final void m(String str, long j2) {
        if (str == null || str.length() == 0) {
            this.f2160a.f().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f2160a.c().z(new RunnableC0407y(this, str, j2));
        }
    }

    public final void n(long j2) {
        P2 p2S = this.f2160a.K().s(false);
        for (String str : this.f1664b.keySet()) {
            p(str, j2 - ((Long) this.f1664b.get(str)).longValue(), p2S);
        }
        if (!this.f1664b.isEmpty()) {
            o(j2 - this.f1666d, p2S);
        }
        q(j2);
    }
}
