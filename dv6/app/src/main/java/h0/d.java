package h0;

import f0.f;
import f0.g;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g0.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f0.d f2861e = new f0.d() { // from class: h0.a
        @Override // f0.d
        public final void a(Object obj, Object obj2) {
            d.l(obj, (f0.e) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f2862f = new f() { // from class: h0.b
        @Override // f0.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).b((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f2863g = new f() { // from class: h0.c
        @Override // f0.f
        public final void a(Object obj, Object obj2) {
            d.n((Boolean) obj, (g) obj2);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f2864h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2865a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2866b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0.d f2867c = f2861e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2868d = false;

    class a implements f0.a {
        a() {
        }

        @Override // f0.a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f2865a, d.this.f2866b, d.this.f2867c, d.this.f2868d);
            eVar.h(obj, false);
            eVar.p();
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f2870a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f2870a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // f0.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, g gVar) {
            gVar.b(f2870a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        p(String.class, f2862f);
        p(Boolean.class, f2863g);
        p(Date.class, f2864h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Object obj, f0.e eVar) {
        throw new f0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Boolean bool, g gVar) {
        gVar.c(bool.booleanValue());
    }

    public f0.a i() {
        return new a();
    }

    public d j(g0.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z2) {
        this.f2868d = z2;
        return this;
    }

    @Override // g0.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public d a(Class cls, f0.d dVar) {
        this.f2865a.put(cls, dVar);
        this.f2866b.remove(cls);
        return this;
    }

    public d p(Class cls, f fVar) {
        this.f2866b.put(cls, fVar);
        this.f2865a.remove(cls);
        return this;
    }
}
