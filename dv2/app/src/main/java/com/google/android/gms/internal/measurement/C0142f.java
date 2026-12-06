package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0142f implements Iterable, r, InterfaceC0198n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final SortedMap f1404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Map f1405j;

    public C0142f() {
        this.f1404i = new TreeMap();
        this.f1405j = new TreeMap();
    }

    public final void A(int i2) {
        int iIntValue = ((Integer) this.f1404i.lastKey()).intValue();
        if (i2 > iIntValue || i2 < 0) {
            return;
        }
        this.f1404i.remove(Integer.valueOf(i2));
        if (i2 == iIntValue) {
            SortedMap sortedMap = this.f1404i;
            int i3 = i2 - 1;
            Integer numValueOf = Integer.valueOf(i3);
            if (sortedMap.containsKey(numValueOf) || i3 < 0) {
                return;
            }
            this.f1404i.put(numValueOf, r.f1537a);
            return;
        }
        while (true) {
            i2++;
            if (i2 > ((Integer) this.f1404i.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.f1404i;
            Integer numValueOf2 = Integer.valueOf(i2);
            r rVar = (r) sortedMap2.get(numValueOf2);
            if (rVar != null) {
                this.f1404i.put(Integer.valueOf(i2 - 1), rVar);
                this.f1404i.remove(numValueOf2);
            }
        }
    }

    public final void B(int i2, r rVar) {
        if (i2 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i2);
        }
        if (rVar == null) {
            this.f1404i.remove(Integer.valueOf(i2));
        } else {
            this.f1404i.put(Integer.valueOf(i2), rVar);
        }
    }

    public final boolean C(int i2) {
        if (i2 >= 0 && i2 <= ((Integer) this.f1404i.lastKey()).intValue()) {
            return this.f1404i.containsKey(Integer.valueOf(i2));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i2);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        C0142f c0142f = new C0142f();
        for (Map.Entry entry : this.f1404i.entrySet()) {
            if (entry.getValue() instanceof InterfaceC0198n) {
                c0142f.f1404i.put((Integer) entry.getKey(), (r) entry.getValue());
            } else {
                c0142f.f1404i.put((Integer) entry.getKey(), ((r) entry.getValue()).d());
            }
        }
        return c0142f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0142f)) {
            return false;
        }
        C0142f c0142f = (C0142f) obj;
        if (t() != c0142f.t()) {
            return false;
        }
        if (this.f1404i.isEmpty()) {
            return c0142f.f1404i.isEmpty();
        }
        for (int iIntValue = ((Integer) this.f1404i.firstKey()).intValue(); iIntValue <= ((Integer) this.f1404i.lastKey()).intValue(); iIntValue++) {
            if (!u(iIntValue).equals(c0142f.u(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        if (this.f1404i.size() == 1) {
            return u(0).f();
        }
        return this.f1404i.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        return v(",");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return new C0126d(this, this.f1404i.keySet().iterator(), this.f1405j.keySet().iterator());
    }

    public final int hashCode() {
        return this.f1404i.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0134e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final boolean j(String str) {
        return "length".equals(str) || this.f1405j.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? E.a(str, this, r1, list) : AbstractC0184l.a(this, new C0253v(str), r1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final r p(String str) {
        r rVar;
        if ("length".equals(str)) {
            return new C0170j(Double.valueOf(t()));
        }
        return (!j(str) || (rVar = (r) this.f1405j.get(str)) == null) ? r.f1537a : rVar;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0198n
    public final void r(String str, r rVar) {
        if (rVar == null) {
            this.f1405j.remove(str);
        } else {
            this.f1405j.put(str, rVar);
        }
    }

    public final int s() {
        return this.f1404i.size();
    }

    public final int t() {
        if (this.f1404i.isEmpty()) {
            return 0;
        }
        return ((Integer) this.f1404i.lastKey()).intValue() + 1;
    }

    public final String toString() {
        return v(",");
    }

    public final r u(int i2) {
        r rVar;
        if (i2 < t()) {
            return (!C(i2) || (rVar = (r) this.f1404i.get(Integer.valueOf(i2))) == null) ? r.f1537a : rVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String v(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.f1404i.isEmpty()) {
            for (int i2 = 0; i2 < t(); i2++) {
                r rVarU = u(i2);
                sb.append(str);
                if (!(rVarU instanceof C0260w) && !(rVarU instanceof C0212p)) {
                    sb.append(rVarU.g());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final Iterator w() {
        return this.f1404i.keySet().iterator();
    }

    public final List x() {
        ArrayList arrayList = new ArrayList(t());
        for (int i2 = 0; i2 < t(); i2++) {
            arrayList.add(u(i2));
        }
        return arrayList;
    }

    public final void y() {
        this.f1404i.clear();
    }

    public final void z(int i2, r rVar) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i2);
        }
        if (i2 >= t()) {
            B(i2, rVar);
            return;
        }
        for (int iIntValue = ((Integer) this.f1404i.lastKey()).intValue(); iIntValue >= i2; iIntValue--) {
            SortedMap sortedMap = this.f1404i;
            Integer numValueOf = Integer.valueOf(iIntValue);
            r rVar2 = (r) sortedMap.get(numValueOf);
            if (rVar2 != null) {
                B(iIntValue + 1, rVar2);
                this.f1404i.remove(numValueOf);
            }
        }
        B(i2, rVar);
    }

    public C0142f(List list) {
        this();
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                B(i2, (r) list.get(i2));
            }
        }
    }
}
