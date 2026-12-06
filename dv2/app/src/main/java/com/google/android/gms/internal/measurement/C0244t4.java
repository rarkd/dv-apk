package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0244t4 extends LinkedHashMap {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C0244t4 f1578j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1579i;

    static {
        C0244t4 c0244t4 = new C0244t4();
        f1578j = c0244t4;
        c0244t4.f1579i = false;
    }

    private C0244t4() {
        this.f1579i = true;
    }

    public static C0244t4 a() {
        return f1578j;
    }

    private static int i(Object obj) {
        return obj instanceof byte[] ? AbstractC0123c4.b((byte[]) obj) : obj.hashCode();
    }

    private final void j() {
        if (!this.f1579i) {
            throw new UnsupportedOperationException();
        }
    }

    public final C0244t4 b() {
        return isEmpty() ? new C0244t4() : new C0244t4(this);
    }

    public final void c() {
        this.f1579i = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        j();
        super.clear();
    }

    public final void d(C0244t4 c0244t4) {
        j();
        if (c0244t4.isEmpty()) {
            return;
        }
        putAll(c0244t4);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        return this.f1579i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i2 += i(entry.getValue()) ^ i(entry.getKey());
        }
        return i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        j();
        AbstractC0123c4.e(obj);
        AbstractC0123c4.e(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        j();
        for (Object obj : map.keySet()) {
            AbstractC0123c4.e(obj);
            AbstractC0123c4.e(map.get(obj));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        j();
        return super.remove(obj);
    }

    private C0244t4(Map map) {
        super(map);
        this.f1579i = true;
    }
}
