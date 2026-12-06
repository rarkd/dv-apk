package F;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class g0 implements ServiceConnection, k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f308a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f309b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0 f312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ j0 f314g;

    public g0(j0 j0Var, e0 e0Var) {
        this.f314g = j0Var;
        this.f312e = e0Var;
    }

    public final int a() {
        return this.f309b;
    }

    public final ComponentName b() {
        return this.f313f;
    }

    public final IBinder c() {
        return this.f311d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f308a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f309b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (J.k.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            j0 j0Var = this.f314g;
            boolean zD = j0Var.f325j.d(j0Var.f322g, str, this.f312e.c(j0Var.f322g), this, this.f312e.a(), executor);
            this.f310c = zD;
            if (zD) {
                this.f314g.f323h.sendMessageDelayed(this.f314g.f323h.obtainMessage(1, this.f312e), this.f314g.f327l);
            } else {
                this.f309b = 2;
                try {
                    j0 j0Var2 = this.f314g;
                    j0Var2.f325j.c(j0Var2.f322g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f308a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f314g.f323h.removeMessages(1, this.f312e);
        j0 j0Var = this.f314g;
        j0Var.f325j.c(j0Var.f322g, this);
        this.f310c = false;
        this.f309b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f308a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f308a.isEmpty();
    }

    public final boolean j() {
        return this.f310c;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f314g.f321f) {
            try {
                this.f314g.f323h.removeMessages(1, this.f312e);
                this.f311d = iBinder;
                this.f313f = componentName;
                Iterator it = this.f308a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f309b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f314g.f321f) {
            try {
                this.f314g.f323h.removeMessages(1, this.f312e);
                this.f311d = null;
                this.f313f = componentName;
                Iterator it = this.f308a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f309b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
