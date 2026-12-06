package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y6 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w6 f1638k;

    public y6(w6 w6Var) {
        super("internal.logger");
        this.f1638k = w6Var;
        this.f1450j.put("log", new x6(this, false, true));
        this.f1450j.put("silent", new C0125c6(this, "silent"));
        ((AbstractC0177k) this.f1450j.get("silent")).r("log", new x6(this, true, true));
        this.f1450j.put("unmonitored", new v6(this, "unmonitored"));
        ((AbstractC0177k) this.f1450j.get("unmonitored")).r("log", new x6(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        return r.f1537a;
    }
}
