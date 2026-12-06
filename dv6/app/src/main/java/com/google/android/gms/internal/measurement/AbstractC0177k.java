package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0177k implements r, InterfaceC0198n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final String f1449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final Map f1450j = new HashMap();

    public AbstractC0177k(String str) {
        this.f1449i = str;
    }

    public abstract r a(R1 r1, List list);

    public final String b() {
        return this.f1449i;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public r d() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0177k)) {
            return false;
        }
        AbstractC0177k abstractC0177k = (AbstractC0177k) obj;
        String str = this.f1449i;
        if (str != null) {
            return str.equals(abstractC0177k.f1449i);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        return this.f1449i;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return AbstractC0184l.b(this.f1450j);
    }

    public final int hashCode() {
        String str = this.f1449i;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final boolean j(String str) {
        return this.f1450j.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        return "toString".equals(str) ? new C0253v(this.f1449i) : AbstractC0184l.a(this, new C0253v(str), r1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final r p(String str) {
        return this.f1450j.containsKey(str) ? (r) this.f1450j.get(str) : r.f1537a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final void r(String str, r rVar) {
        if (rVar == null) {
            this.f1450j.remove(str);
        } else {
            this.f1450j.put(str, rVar);
        }
    }
}
