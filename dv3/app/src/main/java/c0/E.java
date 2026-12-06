package c0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class E extends AbstractC0096a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC0100e f743g;

    private static class a implements j0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j0.c f745b;

        public a(Set set, j0.c cVar) {
            this.f744a = set;
            this.f745b = cVar;
        }
    }

    E(C0099d c0099d, InterfaceC0100e interfaceC0100e) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (r rVar : c0099d.e()) {
            if (rVar.d()) {
                if (rVar.f()) {
                    hashSet4.add(rVar.b());
                } else {
                    hashSet.add(rVar.b());
                }
            } else if (rVar.c()) {
                hashSet3.add(rVar.b());
            } else if (rVar.f()) {
                hashSet5.add(rVar.b());
            } else {
                hashSet2.add(rVar.b());
            }
        }
        if (!c0099d.i().isEmpty()) {
            hashSet.add(j0.c.class);
        }
        this.f737a = Collections.unmodifiableSet(hashSet);
        this.f738b = Collections.unmodifiableSet(hashSet2);
        this.f739c = Collections.unmodifiableSet(hashSet3);
        this.f740d = Collections.unmodifiableSet(hashSet4);
        this.f741e = Collections.unmodifiableSet(hashSet5);
        this.f742f = c0099d.i();
        this.f743g = interfaceC0100e;
    }

    @Override // c0.AbstractC0096a, c0.InterfaceC0100e
    public Object a(Class cls) {
        if (!this.f737a.contains(cls)) {
            throw new t(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objA = this.f743g.a(cls);
        return !cls.equals(j0.c.class) ? objA : new a(this.f742f, (j0.c) objA);
    }

    @Override // c0.InterfaceC0100e
    public m0.b b(Class cls) {
        if (this.f738b.contains(cls)) {
            return this.f743g.b(cls);
        }
        throw new t(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // c0.AbstractC0096a, c0.InterfaceC0100e
    public Set c(Class cls) {
        if (this.f740d.contains(cls)) {
            return this.f743g.c(cls);
        }
        throw new t(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // c0.InterfaceC0100e
    public m0.b d(Class cls) {
        if (this.f741e.contains(cls)) {
            return this.f743g.d(cls);
        }
        throw new t(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }
}
