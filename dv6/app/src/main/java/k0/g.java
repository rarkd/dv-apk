package k0;

import Z.AbstractC0091i;
import android.content.Context;
import android.util.Base64OutputStream;
import c0.C0099d;
import c0.InterfaceC0100e;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g implements j, k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadFactory f2935f = new ThreadFactory() { // from class: k0.c
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return g.m(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0.b f2936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m0.b f2938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f2939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f2940e;

    private g(final Context context, final String str, Set set, m0.b bVar) {
        this(new m0.b() { // from class: k0.d
            @Override // m0.b
            public final Object get() {
                return g.k(context, str);
            }
        }, set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f2935f), bVar, context);
    }

    public static C0099d h() {
        return C0099d.d(g.class, j.class, k.class).b(c0.r.i(Context.class)).b(c0.r.i(a0.d.class)).b(c0.r.k(h.class)).b(c0.r.j(u0.i.class)).f(new c0.h() { // from class: k0.b
            @Override // c0.h
            public final Object a(InterfaceC0100e interfaceC0100e) {
                return g.i(interfaceC0100e);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g i(InterfaceC0100e interfaceC0100e) {
        return new g((Context) interfaceC0100e.a(Context.class), ((a0.d) interfaceC0100e.a(a0.d.class)).n(), interfaceC0100e.c(h.class), interfaceC0100e.b(u0.i.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j() {
        String string;
        synchronized (this) {
            try {
                r rVar = (r) this.f2936a.get();
                List listC = rVar.c();
                rVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < listC.size(); i2++) {
                    s sVar = (s) listC.get(i2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", sVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) sVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r k(Context context, String str) {
        return new r(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void l() {
        synchronized (this) {
            ((r) this.f2936a.get()).k(System.currentTimeMillis(), ((u0.i) this.f2938c.get()).a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread m(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    @Override // k0.j
    public AbstractC0091i a() {
        return !p005f.m.a(this.f2937b) ? Z.l.e("") : Z.l.c(this.f2940e, new Callable() { // from class: k0.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f2933a.j();
            }
        });
    }

    @Override // k0.k
    public synchronized k.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r rVar = (r) this.f2936a.get();
        if (!rVar.i(jCurrentTimeMillis)) {
            return k.a.NONE;
        }
        rVar.g();
        return k.a.GLOBAL;
    }

    public AbstractC0091i n() {
        if (this.f2939d.size() <= 0) {
            return Z.l.e(null);
        }
        return !p005f.m.a(this.f2937b) ? Z.l.e(null) : Z.l.c(this.f2940e, new Callable() { // from class: k0.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f2934a.l();
            }
        });
    }

    g(m0.b bVar, Set set, Executor executor, m0.b bVar2, Context context) {
        this.f2936a = bVar;
        this.f2939d = set;
        this.f2940e = executor;
        this.f2938c = bVar2;
        this.f2937b = context;
    }
}
