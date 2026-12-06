package f0;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2854b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f2856b = null;

        b(String str) {
            this.f2855a = str;
        }

        public c a() {
            return new c(this.f2855a, this.f2856b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f2856b)));
        }

        public b b(Annotation annotation) {
            if (this.f2856b == null) {
                this.f2856b = new HashMap();
            }
            this.f2856b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static b a(String str) {
        return new b(str);
    }

    public static c d(String str) {
        return new c(str, Collections.emptyMap());
    }

    public String b() {
        return this.f2853a;
    }

    public Annotation c(Class cls) {
        return (Annotation) this.f2854b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2853a.equals(cVar.f2853a) && this.f2854b.equals(cVar.f2854b);
    }

    public int hashCode() {
        return (this.f2853a.hashCode() * 31) + this.f2854b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f2853a + ", properties=" + this.f2854b.values() + "}";
    }

    private c(String str, Map map) {
        this.f2853a = str;
        this.f2854b = map;
    }
}
