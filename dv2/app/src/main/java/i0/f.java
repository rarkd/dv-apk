package i0;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class f implements f0.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f2887f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f0.c f2888g = f0.c.a("key").b(i0.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f0.c f2889h = f0.c.a("value").b(i0.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f0.d f2890i = new f0.d() { // from class: i0.e
        @Override // f0.d
        public final void a(Object obj, Object obj2) {
            f.t((Map.Entry) obj, (f0.e) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f2893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.d f2894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f2895e = new i(this);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2896a;

        static {
            int[] iArr = new int[d.a.values().length];
            f2896a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2896a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2896a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map map, Map map2, f0.d dVar) {
        this.f2891a = outputStream;
        this.f2892b = map;
        this.f2893c = map2;
        this.f2894d = dVar;
    }

    private static ByteBuffer m(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long n(f0.d dVar, Object obj) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f2891a;
            this.f2891a = bVar;
            try {
                dVar.a(obj, this);
                this.f2891a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.f2891a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private f o(f0.d dVar, f0.c cVar, Object obj, boolean z2) throws IOException {
        long jN = n(dVar, obj);
        if (z2 && jN == 0) {
            return this;
        }
        u((s(cVar) << 3) | 2);
        v(jN);
        dVar.a(obj, this);
        return this;
    }

    private f p(f0.f fVar, f0.c cVar, Object obj, boolean z2) {
        this.f2895e.d(cVar, z2);
        fVar.a(obj, this.f2895e);
        return this;
    }

    private static d r(f0.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new f0.b("Field has no @Protobuf config");
    }

    private static int s(f0.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new f0.b("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(Map.Entry entry, f0.e eVar) {
        eVar.d(f2888g, entry.getKey());
        eVar.d(f2889h, entry.getValue());
    }

    private void u(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.f2891a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.f2891a.write(i2 & 127);
    }

    private void v(long j2) throws IOException {
        while (((-128) & j2) != 0) {
            this.f2891a.write((((int) j2) & 127) | 128);
            j2 >>>= 7;
        }
        this.f2891a.write(((int) j2) & 127);
    }

    f0.e c(f0.c cVar, double d2, boolean z2) throws IOException {
        if (z2 && d2 == 0.0d) {
            return this;
        }
        u((s(cVar) << 3) | 1);
        this.f2891a.write(m(8).putDouble(d2).array());
        return this;
    }

    @Override // f0.e
    public f0.e d(f0.c cVar, Object obj) {
        return g(cVar, obj, true);
    }

    f0.e f(f0.c cVar, float f2, boolean z2) throws IOException {
        if (z2 && f2 == 0.0f) {
            return this;
        }
        u((s(cVar) << 3) | 5);
        this.f2891a.write(m(4).putFloat(f2).array());
        return this;
    }

    f0.e g(f0.c cVar, Object obj, boolean z2) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z2 && charSequence.length() == 0) {
                return this;
            }
            u((s(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f2887f);
            u(bytes.length);
            this.f2891a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                g(cVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                o(f2890i, cVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            return c(cVar, ((Double) obj).doubleValue(), z2);
        }
        if (obj instanceof Float) {
            return f(cVar, ((Float) obj).floatValue(), z2);
        }
        if (obj instanceof Number) {
            return k(cVar, ((Number) obj).longValue(), z2);
        }
        if (obj instanceof Boolean) {
            return l(cVar, ((Boolean) obj).booleanValue(), z2);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return this;
            }
            u((s(cVar) << 3) | 2);
            u(bArr.length);
            this.f2891a.write(bArr);
            return this;
        }
        f0.d dVar = (f0.d) this.f2892b.get(obj.getClass());
        if (dVar != null) {
            return o(dVar, cVar, obj, z2);
        }
        f0.f fVar = (f0.f) this.f2893c.get(obj.getClass());
        if (fVar != null) {
            return p(fVar, cVar, obj, z2);
        }
        if (obj instanceof c) {
            return a(cVar, ((c) obj).a());
        }
        return obj instanceof Enum ? a(cVar, ((Enum) obj).ordinal()) : o(this.f2894d, cVar, obj, z2);
    }

    @Override // f0.e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public f a(f0.c cVar, int i2) {
        return i(cVar, i2, true);
    }

    f i(f0.c cVar, int i2, boolean z2) throws IOException {
        if (z2 && i2 == 0) {
            return this;
        }
        d dVarR = r(cVar);
        int i3 = a.f2896a[dVarR.intEncoding().ordinal()];
        if (i3 == 1) {
            u(dVarR.tag() << 3);
            u(i2);
        } else if (i3 == 2) {
            u(dVarR.tag() << 3);
            u((i2 << 1) ^ (i2 >> 31));
        } else if (i3 == 3) {
            u((dVarR.tag() << 3) | 5);
            this.f2891a.write(m(4).putInt(i2).array());
        }
        return this;
    }

    @Override // f0.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f e(f0.c cVar, long j2) {
        return k(cVar, j2, true);
    }

    f k(f0.c cVar, long j2, boolean z2) throws IOException {
        if (z2 && j2 == 0) {
            return this;
        }
        d dVarR = r(cVar);
        int i2 = a.f2896a[dVarR.intEncoding().ordinal()];
        if (i2 == 1) {
            u(dVarR.tag() << 3);
            v(j2);
        } else if (i2 == 2) {
            u(dVarR.tag() << 3);
            v((j2 >> 63) ^ (j2 << 1));
        } else if (i2 == 3) {
            u((dVarR.tag() << 3) | 1);
            this.f2891a.write(m(8).putLong(j2).array());
        }
        return this;
    }

    f l(f0.c cVar, boolean z2, boolean z3) {
        return i(cVar, z2 ? 1 : 0, z3);
    }

    f q(Object obj) {
        if (obj == null) {
            return this;
        }
        f0.d dVar = (f0.d) this.f2892b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new f0.b("No encoder for " + obj.getClass());
    }
}
