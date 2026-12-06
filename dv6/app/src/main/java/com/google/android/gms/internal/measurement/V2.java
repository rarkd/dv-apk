package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class V2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile S2 f1319h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f1323l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final R2 f1324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f1326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f1327d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f1328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f1318g = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReference f1320i = new AtomicReference();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final X2 f1321j = new X2(M2.f1109a, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicInteger f1322k = new AtomicInteger();

    /* synthetic */ V2(R2 r2, String str, Object obj, boolean z2, U2 u2) {
        if (r2.f1273b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f1324a = r2;
        this.f1325b = str;
        this.f1326c = obj;
        this.f1329f = true;
    }

    public static void d() {
        f1322k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (f1319h == null) {
            Object obj = f1318g;
            synchronized (obj) {
                try {
                    if (f1319h == null) {
                        synchronized (obj) {
                            try {
                                S2 s2 = f1319h;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (s2 == null || s2.a() != context) {
                                    C0277y2.e();
                                    W2.c();
                                    F2.e();
                                    f1319h = new C0256v2(context, AbstractC0153g3.a(new InterfaceC0122c3() { // from class: com.google.android.gms.internal.measurement.L2
                                        @Override // com.google.android.gms.internal.measurement.InterfaceC0122c3
                                        public final Object a() {
                                            Context context2 = context;
                                            int i2 = V2.f1323l;
                                            return H2.a(context2);
                                        }
                                    }));
                                    f1322k.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    public final Object b() {
        C0277y2 c0277y2B;
        Object objA;
        String str;
        String strC;
        AbstractC0106a3 abstractC0106a3;
        String strA;
        Object objA2;
        if (!this.f1329f && this.f1325b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i2 = f1322k.get();
        if (this.f1327d < i2) {
            synchronized (this) {
                try {
                    if (this.f1327d < i2) {
                        S2 s2 = f1319h;
                        if (s2 == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        R2 r2 = this.f1324a;
                        boolean z2 = r2.f1277f;
                        if (r2.f1273b != null) {
                            if (I2.a(s2.a(), this.f1324a.f1273b)) {
                                boolean z3 = this.f1324a.f1279h;
                                c0277y2B = C0277y2.b(s2.a().getContentResolver(), this.f1324a.f1273b, new Runnable() { // from class: com.google.android.gms.internal.measurement.K2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        V2.d();
                                    }
                                });
                            }
                            if (c0277y2B != null || (objA2 = c0277y2B.a(c())) == null) {
                                objA = null;
                            } else {
                                objA = a(objA2);
                            }
                            if (objA == null) {
                                if (this.f1324a.f1276e) {
                                    objA = null;
                                } else {
                                    F2 f2B = F2.b(s2.a());
                                    if (this.f1324a.f1276e) {
                                        str = null;
                                    } else {
                                        str = this.f1325b;
                                    }
                                    strC = f2B.a(str);
                                    if (strC != null) {
                                        objA = a(strC);
                                    } else {
                                        objA = null;
                                    }
                                }
                                if (objA == null) {
                                    objA = this.f1326c;
                                }
                            }
                            abstractC0106a3 = (AbstractC0106a3) s2.b().a();
                            if (abstractC0106a3.b()) {
                                C0284z2 c0284z2 = (C0284z2) abstractC0106a3.a();
                                R2 r3 = this.f1324a;
                                strA = c0284z2.a(r3.f1273b, null, r3.f1275d, this.f1325b);
                                if (strA == null) {
                                    objA = this.f1326c;
                                } else {
                                    objA = a(strA);
                                }
                            }
                            this.f1328e = objA;
                            this.f1327d = i2;
                        } else {
                            Context contextA = s2.a();
                            String str2 = this.f1324a.f1272a;
                            W2.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.measurement.K2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    V2.d();
                                }
                            });
                        }
                        c0277y2B = null;
                        if (c0277y2B != null) {
                            objA = null;
                        } else {
                            objA = null;
                        }
                        if (objA == null) {
                            if (this.f1324a.f1276e) {
                                F2 f2B2 = F2.b(s2.a());
                                if (this.f1324a.f1276e) {
                                    str = null;
                                } else {
                                    str = this.f1325b;
                                }
                                strC = f2B2.a(str);
                                if (strC != null) {
                                    objA = a(strC);
                                } else {
                                    objA = null;
                                }
                            } else {
                                objA = null;
                            }
                            if (objA == null) {
                                objA = this.f1326c;
                            }
                        }
                        abstractC0106a3 = (AbstractC0106a3) s2.b().a();
                        if (abstractC0106a3.b()) {
                            C0284z2 c0284z3 = (C0284z2) abstractC0106a3.a();
                            R2 r4 = this.f1324a;
                            strA = c0284z3.a(r4.f1273b, null, r4.f1275d, this.f1325b);
                            if (strA == null) {
                                objA = this.f1326c;
                            } else {
                                objA = a(strA);
                            }
                        }
                        this.f1328e = objA;
                        this.f1327d = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1328e;
    }

    public final String c() {
        String str = this.f1324a.f1275d;
        return this.f1325b;
    }
}
