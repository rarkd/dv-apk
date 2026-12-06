package p015p;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p012m.m;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f3778e = new C0026a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3782d;

    /* JADX INFO: renamed from: p.a$a, reason: collision with other inner class name */
    public static final class C0026a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f3783a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f3784b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f3785c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3786d = "";

        C0026a() {
        }

        public C0026a a(d dVar) {
            this.f3784b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f3783a, Collections.unmodifiableList(this.f3784b), this.f3785c, this.f3786d);
        }

        public C0026a c(String str) {
            this.f3786d = str;
            return this;
        }

        public C0026a d(b bVar) {
            this.f3785c = bVar;
            return this;
        }

        public C0026a e(f fVar) {
            this.f3783a = fVar;
            return this;
        }
    }

    a(f fVar, List list, b bVar, String str) {
        this.f3779a = fVar;
        this.f3780b = list;
        this.f3781c = bVar;
        this.f3782d = str;
    }

    public static C0026a e() {
        return new C0026a();
    }

    public String a() {
        return this.f3782d;
    }

    public b b() {
        return this.f3781c;
    }

    public List c() {
        return this.f3780b;
    }

    public f d() {
        return this.f3779a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
