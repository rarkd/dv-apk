package p015p;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f3804c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3806b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3807a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f3808b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f3807a, Collections.unmodifiableList(this.f3808b));
        }

        public a b(List list) {
            this.f3808b = list;
            return this;
        }

        public a c(String str) {
            this.f3807a = str;
            return this;
        }
    }

    d(String str, List list) {
        this.f3805a = str;
        this.f3806b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f3806b;
    }

    public String b() {
        return this.f3805a;
    }
}
