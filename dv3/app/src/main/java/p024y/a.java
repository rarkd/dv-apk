package p024y;

import C.C0047k;
import C.C0048l;
import C.ServiceConnectionC0037a;
import F.AbstractC0066n;
import I.b;
import O.e;
import O.f;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ServiceConnectionC0037a f4110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f4111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f4112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f4113d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    c f4114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f4115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f4116g;

    /* JADX INFO: renamed from: y.a$a, reason: collision with other inner class name */
    public static final class C0032a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4118b;

        public C0032a(String str, boolean z2) {
            this.f4117a = str;
            this.f4118b = z2;
        }

        public String a() {
            return this.f4117a;
        }

        public boolean b() {
            return this.f4118b;
        }

        public String toString() {
            String str = this.f4117a;
            boolean z2 = this.f4118b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z2);
            return sb.toString();
        }
    }

    public a(Context context, long j2, boolean z2, boolean z3) {
        Context applicationContext;
        AbstractC0066n.i(context);
        if (z2 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f4115f = context;
        this.f4112c = false;
        this.f4116g = j2;
    }

    public static C0032a a(Context context) {
        a aVar = new a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.d(false);
            C0032a c0032aF = aVar.f(-1);
            aVar.e(c0032aF, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            aVar.c();
            return c0032aF;
        } catch (Throwable th) {
            try {
                aVar.e(null, true, 0.0f, -1L, "", th);
                throw th;
            } catch (Throwable th2) {
                aVar.c();
                throw th2;
            }
        }
    }

    private final C0032a f(int i2) {
        C0032a c0032a;
        AbstractC0066n.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f4112c) {
                    synchronized (this.f4113d) {
                        c cVar = this.f4114e;
                        if (cVar == null || !cVar.f4123l) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f4112c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e2) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e2);
                    }
                }
                AbstractC0066n.i(this.f4110a);
                AbstractC0066n.i(this.f4111b);
                try {
                    c0032a = new C0032a(this.f4111b.c(), this.f4111b.z(true));
                } catch (RemoteException e3) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e3);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return c0032a;
    }

    private final void g() {
        synchronized (this.f4113d) {
            c cVar = this.f4114e;
            if (cVar != null) {
                cVar.f4122k.countDown();
                try {
                    this.f4114e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j2 = this.f4116g;
            if (j2 > 0) {
                this.f4114e = new c(this, j2);
            }
        }
    }

    public final void c() {
        AbstractC0066n.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f4115f == null || this.f4110a == null) {
                    return;
                }
                try {
                    if (this.f4112c) {
                        b.b().c(this.f4115f, this.f4110a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f4112c = false;
                this.f4111b = null;
                this.f4110a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void d(boolean z2) {
        AbstractC0066n.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f4112c) {
                    c();
                }
                Context context = this.f4115f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iH = C0047k.f().h(context, 12451000);
                    if (iH != 0 && iH != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC0037a serviceConnectionC0037a = new ServiceConnectionC0037a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!b.b().a(context, intent, serviceConnectionC0037a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f4110a = serviceConnectionC0037a;
                        try {
                            this.f4111b = e.a(serviceConnectionC0037a.a(10000L, TimeUnit.MILLISECONDS));
                            this.f4112c = true;
                            if (z2) {
                                g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C0048l(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    final boolean e(C0032a c0032a, boolean z2, float f2, long j2, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (c0032a != null) {
            map.put("limit_ad_tracking", true != c0032a.b() ? "0" : "1");
            String strA = c0032a.a();
            if (strA != null) {
                map.put("ad_id_size", Integer.toString(strA.length()));
            }
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j2));
        new b(this, map).start();
        return true;
    }

    protected final void finalize() throws Throwable {
        c();
        super.finalize();
    }

    public static void b(boolean z2) {
    }
}
