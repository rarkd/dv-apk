package h0;

import android.util.Base64;
import android.util.JsonWriter;
import f0.f;
import f0.g;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class e implements f0.e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f2871a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2872b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f2873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f2874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f2875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0.d f2876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f2877g;

    e(Writer writer, Map map, Map map2, f0.d dVar, boolean z2) {
        this.f2873c = new JsonWriter(writer);
        this.f2874d = map;
        this.f2875e = map2;
        this.f2876f = dVar;
        this.f2877g = z2;
    }

    private boolean o(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e r(String str, Object obj) throws IOException {
        t();
        this.f2873c.name(str);
        if (obj != null) {
            return h(obj, false);
        }
        this.f2873c.nullValue();
        return this;
    }

    private e s(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        t();
        this.f2873c.name(str);
        return h(obj, false);
    }

    private void t() throws IOException {
        if (!this.f2872b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f2871a;
        if (eVar != null) {
            eVar.t();
            this.f2871a.f2872b = false;
            this.f2871a = null;
            this.f2873c.endObject();
        }
    }

    @Override // f0.e
    public f0.e a(f0.c cVar, int i2) {
        return j(cVar.b(), i2);
    }

    @Override // f0.e
    public f0.e d(f0.c cVar, Object obj) {
        return l(cVar.b(), obj);
    }

    @Override // f0.e
    public f0.e e(f0.c cVar, long j2) {
        return k(cVar.b(), j2);
    }

    public e f(int i2) throws IOException {
        t();
        this.f2873c.value(i2);
        return this;
    }

    public e g(long j2) throws IOException {
        t();
        this.f2873c.value(j2);
        return this;
    }

    e h(Object obj, boolean z2) {
        int i2 = 0;
        if (z2 && o(obj)) {
            throw new f0.b(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f2873c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f2873c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f2873c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next(), false);
                }
                this.f2873c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f2873c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        l((String) key, entry.getValue());
                    } catch (ClassCastException e2) {
                        throw new f0.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e2);
                    }
                }
                this.f2873c.endObject();
                return this;
            }
            f0.d dVar = (f0.d) this.f2874d.get(obj.getClass());
            if (dVar != null) {
                return q(dVar, obj, z2);
            }
            f fVar = (f) this.f2875e.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return q(this.f2876f, obj, z2);
            }
            b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return n((byte[]) obj);
        }
        this.f2873c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i2 < length) {
                this.f2873c.value(iArr[i2]);
                i2++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i2 < length2) {
                g(jArr[i2]);
                i2++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i2 < length3) {
                this.f2873c.value(dArr[i2]);
                i2++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i2 < length4) {
                this.f2873c.value(zArr[i2]);
                i2++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                h(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                h(obj2, false);
            }
        }
        this.f2873c.endArray();
        return this;
    }

    @Override // f0.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e b(String str) throws IOException {
        t();
        this.f2873c.value(str);
        return this;
    }

    public e j(String str, int i2) throws IOException {
        t();
        this.f2873c.name(str);
        return f(i2);
    }

    public e k(String str, long j2) throws IOException {
        t();
        this.f2873c.name(str);
        return g(j2);
    }

    public e l(String str, Object obj) {
        return this.f2877g ? s(str, obj) : r(str, obj);
    }

    @Override // f0.g
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e c(boolean z2) throws IOException {
        t();
        this.f2873c.value(z2);
        return this;
    }

    public e n(byte[] bArr) throws IOException {
        t();
        if (bArr == null) {
            this.f2873c.nullValue();
        } else {
            this.f2873c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    void p() {
        t();
        this.f2873c.flush();
    }

    e q(f0.d dVar, Object obj, boolean z2) throws IOException {
        if (!z2) {
            this.f2873c.beginObject();
        }
        dVar.a(obj, this);
        if (!z2) {
            this.f2873c.endObject();
        }
        return this;
    }
}
