package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class B6 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0243t3 f987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Map f988l;

    public B6(C0243t3 c0243t3) {
        super("require");
        this.f988l = new HashMap();
        this.f987k = c0243t3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        r rVar;
        AbstractC0235s2.h("require", 1, list);
        String strG = r1.b((r) list.get(0)).g();
        if (this.f988l.containsKey(strG)) {
            return (r) this.f988l.get(strG);
        }
        C0243t3 c0243t3 = this.f987k;
        if (c0243t3.f1577a.containsKey(strG)) {
            try {
                rVar = (r) ((Callable) c0243t3.f1577a.get(strG)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strG)));
            }
        } else {
            rVar = r.f1537a;
        }
        if (rVar instanceof AbstractC0177k) {
            this.f988l.put(strG, (AbstractC0177k) rVar);
        }
        return rVar;
    }
}
