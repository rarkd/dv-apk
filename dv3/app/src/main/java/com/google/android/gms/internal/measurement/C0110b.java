package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0110b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f1362c;

    public C0110b(String str, long j2, Map map) {
        this.f1360a = str;
        this.f1361b = j2;
        HashMap map2 = new HashMap();
        this.f1362c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public final long a() {
        return this.f1361b;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0110b clone() {
        return new C0110b(this.f1360a, this.f1361b, new HashMap(this.f1362c));
    }

    public final Object c(String str) {
        if (this.f1362c.containsKey(str)) {
            return this.f1362c.get(str);
        }
        return null;
    }

    public final String d() {
        return this.f1360a;
    }

    public final Map e() {
        return this.f1362c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0110b)) {
            return false;
        }
        C0110b c0110b = (C0110b) obj;
        if (this.f1361b == c0110b.f1361b && this.f1360a.equals(c0110b.f1360a)) {
            return this.f1362c.equals(c0110b.f1362c);
        }
        return false;
    }

    public final void f(String str) {
        this.f1360a = str;
    }

    public final void g(String str, Object obj) {
        if (obj == null) {
            this.f1362c.remove(str);
        } else {
            this.f1362c.put(str, obj);
        }
    }

    public final int hashCode() {
        int iHashCode = this.f1360a.hashCode();
        long j2 = this.f1361b;
        return (((iHashCode * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f1362c.hashCode();
    }

    public final String toString() {
        return "Event{name='" + this.f1360a + "', timestamp=" + this.f1361b + ", params=" + this.f1362c.toString() + "}";
    }
}
