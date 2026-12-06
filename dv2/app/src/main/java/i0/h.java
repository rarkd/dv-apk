package i0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0.d f2899c;

    public static final class a implements g0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final f0.d f2900d = new f0.d() { // from class: i0.g
            @Override // f0.d
            public final void a(Object obj, Object obj2) {
                h.a.e(obj, (f0.e) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f2901a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f2902b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f0.d f2903c = f2900d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Object obj, f0.e eVar) {
            throw new f0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f2901a), new HashMap(this.f2902b), this.f2903c);
        }

        public a d(g0.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // g0.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, f0.d dVar) {
            this.f2901a.put(cls, dVar);
            this.f2902b.remove(cls);
            return this;
        }
    }

    h(Map map, Map map2, f0.d dVar) {
        this.f2897a = map;
        this.f2898b = map2;
        this.f2899c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f2897a, this.f2898b, this.f2899c).q(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
