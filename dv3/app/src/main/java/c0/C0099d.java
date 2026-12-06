package c0;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: c0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0099d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f754g;

    /* JADX INFO: renamed from: c0.d$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f758d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f759e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private h f760f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Set f761g;

        /* JADX INFO: Access modifiers changed from: private */
        public b g() {
            this.f759e = 1;
            return this;
        }

        private b i(int i2) {
            D.d(this.f758d == 0, "Instantiation type has already been set.");
            this.f758d = i2;
            return this;
        }

        private void j(Class cls) {
            D.a(!this.f756b.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(r rVar) {
            D.c(rVar, "Null dependency");
            j(rVar.b());
            this.f757c.add(rVar);
            return this;
        }

        public b c() {
            return i(1);
        }

        public C0099d d() {
            D.d(this.f760f != null, "Missing required property: factory.");
            return new C0099d(this.f755a, new HashSet(this.f756b), new HashSet(this.f757c), this.f758d, this.f759e, this.f760f, this.f761g);
        }

        public b e() {
            return i(2);
        }

        public b f(h hVar) {
            this.f760f = (h) D.c(hVar, "Null factory");
            return this;
        }

        public b h(String str) {
            this.f755a = str;
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.f755a = null;
            HashSet hashSet = new HashSet();
            this.f756b = hashSet;
            this.f757c = new HashSet();
            this.f758d = 0;
            this.f759e = 0;
            this.f761g = new HashSet();
            D.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                D.c(cls2, "Null interface");
            }
            Collections.addAll(this.f756b, clsArr);
        }
    }

    public static b c(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b d(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static C0099d j(final Object obj, Class cls) {
        return k(cls).f(new h() { // from class: c0.b
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return C0099d.o(obj, interfaceC0100e);
            }
        }).d();
    }

    public static b k(Class cls) {
        return c(cls).g();
    }

    public static C0099d q(final Object obj, Class cls, Class... clsArr) {
        return d(cls, clsArr).f(new h() { // from class: c0.c
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return C0099d.p(obj, interfaceC0100e);
            }
        }).d();
    }

    public Set e() {
        return this.f750c;
    }

    public h f() {
        return this.f753f;
    }

    public String g() {
        return this.f748a;
    }

    public Set h() {
        return this.f749b;
    }

    public Set i() {
        return this.f754g;
    }

    public boolean l() {
        return this.f751d == 1;
    }

    public boolean m() {
        return this.f751d == 2;
    }

    public boolean n() {
        return this.f752e == 0;
    }

    public C0099d r(h hVar) {
        return new C0099d(this.f748a, this.f749b, this.f750c, this.f751d, this.f752e, hVar, this.f754g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f749b.toArray()) + ">{" + this.f751d + ", type=" + this.f752e + ", deps=" + Arrays.toString(this.f750c.toArray()) + "}";
    }

    private C0099d(String str, Set set, Set set2, int i2, int i3, h hVar, Set set3) {
        this.f748a = str;
        this.f749b = Collections.unmodifiableSet(set);
        this.f750c = Collections.unmodifiableSet(set2);
        this.f751d = i2;
        this.f752e = i3;
        this.f753f = hVar;
        this.f754g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object o(Object obj, InterfaceC0100e interfaceC0100e) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p(Object obj, InterfaceC0100e interfaceC0100e) {
        return obj;
    }
}
