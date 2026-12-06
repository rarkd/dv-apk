package p000a;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a extends f implements Map {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    e f554p;

    /* JADX INFO: renamed from: a.a$a, reason: collision with other inner class name */
    class C0004a extends e {
        C0004a() {
        }

        @Override // p000a.e
        protected void a() {
            a.this.clear();
        }

        @Override // p000a.e
        protected Object b(int i2, int i3) {
            return a.this.f598j[(i2 << 1) + i3];
        }

        @Override // p000a.e
        protected Map c() {
            return a.this;
        }

        @Override // p000a.e
        protected int d() {
            return a.this.f599k;
        }

        @Override // p000a.e
        protected int e(Object obj) {
            return a.this.f(obj);
        }

        @Override // p000a.e
        protected int f(Object obj) {
            return a.this.h(obj);
        }

        @Override // p000a.e
        protected void g(Object obj, Object obj2) {
            a.this.put(obj, obj2);
        }

        @Override // p000a.e
        protected void h(int i2) {
            a.this.j(i2);
        }

        @Override // p000a.e
        protected Object i(int i2, Object obj) {
            return a.this.k(i2, obj);
        }
    }

    public a() {
    }

    private e m() {
        if (this.f554p == null) {
            this.f554p = new C0004a();
        }
        return this.f554p;
    }

    @Override // java.util.Map
    public Set entrySet() {
        return m().l();
    }

    @Override // java.util.Map
    public Set keySet() {
        return m().m();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        c(this.f599k + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection values() {
        return m().n();
    }

    public a(int i2) {
        super(i2);
    }
}
