package F;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class j0 extends AbstractC0060h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f321f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Handler f323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i0 f324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final I.b f325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f327l;

    j0(Context context, Looper looper) {
        i0 i0Var = new i0(this, null);
        this.f324i = i0Var;
        this.f322g = context.getApplicationContext();
        this.f323h = new R.e(looper, i0Var);
        this.f325j = I.b.b();
        this.f326k = 5000L;
        this.f327l = 300000L;
    }

    @Override // F.AbstractC0060h
    protected final void d(e0 e0Var, ServiceConnection serviceConnection, String str) {
        AbstractC0066n.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f321f) {
            try {
                g0 g0Var = (g0) this.f321f.get(e0Var);
                if (g0Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + e0Var.toString());
                }
                if (!g0Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + e0Var.toString());
                }
                g0Var.f(serviceConnection, str);
                if (g0Var.i()) {
                    this.f323h.sendMessageDelayed(this.f323h.obtainMessage(0, e0Var), this.f326k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // F.AbstractC0060h
    protected final boolean f(e0 e0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        AbstractC0066n.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f321f) {
            try {
                g0 g0Var = (g0) this.f321f.get(e0Var);
                if (g0Var == null) {
                    g0Var = new g0(this, e0Var);
                    g0Var.d(serviceConnection, serviceConnection, str);
                    g0Var.e(str, executor);
                    this.f321f.put(e0Var, g0Var);
                } else {
                    this.f323h.removeMessages(0, e0Var);
                    if (g0Var.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + e0Var.toString());
                    }
                    g0Var.d(serviceConnection, serviceConnection, str);
                    int iA = g0Var.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(g0Var.b(), g0Var.c());
                    } else if (iA == 2) {
                        g0Var.e(str, executor);
                    }
                }
                zJ = g0Var.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
