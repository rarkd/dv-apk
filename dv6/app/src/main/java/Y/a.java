package Y;

import F.AbstractC0066n;
import J.g;
import J.m;
import J.o;
import S.h;
import S.i;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f481r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f482s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f483t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f484u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future f488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    S.b f493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private J.d f494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkSource f495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicInteger f500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f501q;

    public a(Context context, int i2, String str) {
        String packageName = context.getPackageName();
        this.f485a = new Object();
        this.f487c = 0;
        this.f490f = new HashSet();
        this.f491g = true;
        this.f494j = g.d();
        this.f499o = new HashMap();
        this.f500p = new AtomicInteger(0);
        AbstractC0066n.j(context, "WakeLock: context must not be null");
        AbstractC0066n.f(str, "WakeLock: wakeLockName must not be empty");
        this.f498n = context.getApplicationContext();
        this.f497m = str;
        this.f493i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f496l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f496l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new i(sb.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i2, str);
        this.f486b = wakeLockNewWakeLock;
        if (o.c(context)) {
            WorkSource workSourceB = o.b(context, m.a(packageName) ? context.getPackageName() : packageName);
            this.f495k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f482s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f483t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f482s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f482s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f501q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f485a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f496l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f487c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f491g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f490f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f490f);
        this.f490f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        p012m.b.a(arrayList.get(0));
        throw null;
    }

    private final void h(int i2) {
        synchronized (this.f485a) {
            try {
                if (b()) {
                    if (this.f491g) {
                        int i3 = this.f487c - 1;
                        this.f487c = i3;
                        if (i3 > 0) {
                            return;
                        }
                    } else {
                        this.f487c = 0;
                    }
                    g();
                    Iterator it = this.f499o.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).f503a = 0;
                    }
                    this.f499o.clear();
                    Future future = this.f488d;
                    if (future != null) {
                        future.cancel(false);
                        this.f488d = null;
                        this.f489e = 0L;
                    }
                    this.f492h = 0;
                    if (this.f486b.isHeld()) {
                        try {
                            try {
                                this.f486b.release();
                                if (this.f493i != null) {
                                    this.f493i = null;
                                }
                            } catch (RuntimeException e2) {
                                if (!e2.getClass().equals(RuntimeException.class)) {
                                    throw e2;
                                }
                                Log.e("WakeLock", String.valueOf(this.f496l).concat(" failed to release!"), e2);
                                if (this.f493i != null) {
                                    this.f493i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f493i != null) {
                                this.f493i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f496l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e2) {
            Log.wtf("WakeLock", e2.toString());
        }
    }

    public void a(long j2) {
        this.f500p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f481r), 1L);
        if (j2 > 0) {
            jMax = Math.min(j2, jMax);
        }
        synchronized (this.f485a) {
            try {
                if (!b()) {
                    this.f493i = S.b.a(false, null);
                    this.f486b.acquire();
                    this.f494j.b();
                }
                this.f487c++;
                this.f492h++;
                f(null);
                d dVar = (d) this.f499o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f499o.put(null, dVar);
                }
                dVar.f503a++;
                long jB = this.f494j.b();
                long j3 = Long.MAX_VALUE - jB > jMax ? jB + jMax : Long.MAX_VALUE;
                if (j3 > this.f489e) {
                    this.f489e = j3;
                    Future future = this.f488d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f488d = this.f501q.schedule(new Runnable() { // from class: Y.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f502i);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z2;
        synchronized (this.f485a) {
            z2 = this.f487c > 0;
        }
        return z2;
    }

    public void c() {
        if (this.f500p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f496l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f485a) {
            try {
                f(null);
                if (this.f499o.containsKey(null)) {
                    d dVar = (d) this.f499o.get(null);
                    if (dVar != null) {
                        int i2 = dVar.f503a - 1;
                        dVar.f503a = i2;
                        if (i2 == 0) {
                            this.f499o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f496l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z2) {
        synchronized (this.f485a) {
            this.f491g = z2;
        }
    }
}
