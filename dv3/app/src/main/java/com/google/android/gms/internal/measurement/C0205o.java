package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0205o implements r, InterfaceC0198n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Map f1467i = new HashMap();

    public final List a() {
        return new ArrayList(this.f1467i.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        C0205o c0205o = new C0205o();
        for (Map.Entry entry : this.f1467i.entrySet()) {
            if (entry.getValue() instanceof InterfaceC0198n) {
                c0205o.f1467i.put((String) entry.getKey(), (r) entry.getValue());
            } else {
                c0205o.f1467i.put((String) entry.getKey(), ((r) entry.getValue()).d());
            }
        }
        return c0205o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0205o) {
            return this.f1467i.equals(((C0205o) obj).f1467i);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return AbstractC0184l.b(this.f1467i);
    }

    public final int hashCode() {
        return this.f1467i.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final boolean j(String str) {
        return this.f1467i.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public r l(String str, R1 r1, List list) {
        return "toString".equals(str) ? new C0253v(toString()) : AbstractC0184l.a(this, new C0253v(str), r1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final r p(String str) {
        return this.f1467i.containsKey(str) ? (r) this.f1467i.get(str) : r.f1537a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final void r(String str, r rVar) {
        if (rVar == null) {
            this.f1467i.remove(str);
        } else {
            this.f1467i.put(str, rVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.f1467i.isEmpty()) {
            for (String str : this.f1467i.keySet()) {
                sb.append(String.format("%s: %s,", str, this.f1467i.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
