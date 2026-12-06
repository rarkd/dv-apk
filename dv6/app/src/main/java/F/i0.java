package F;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class i0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j0 f320a;

    /* synthetic */ i0(j0 j0Var, h0 h0Var) {
        this.f320a = j0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 0) {
            synchronized (this.f320a.f321f) {
                try {
                    e0 e0Var = (e0) message.obj;
                    g0 g0Var = (g0) this.f320a.f321f.get(e0Var);
                    if (g0Var != null && g0Var.i()) {
                        if (g0Var.j()) {
                            g0Var.g("GmsClientSupervisor");
                        }
                        this.f320a.f321f.remove(e0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        synchronized (this.f320a.f321f) {
            try {
                e0 e0Var2 = (e0) message.obj;
                g0 g0Var2 = (g0) this.f320a.f321f.get(e0Var2);
                if (g0Var2 != null && g0Var2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(e0Var2), new Exception());
                    ComponentName componentNameB = g0Var2.b();
                    if (componentNameB == null) {
                        componentNameB = e0Var2.b();
                    }
                    if (componentNameB == null) {
                        String strD = e0Var2.d();
                        AbstractC0066n.i(strD);
                        componentNameB = new ComponentName(strD, "unknown");
                    }
                    g0Var2.onServiceDisconnected(componentNameB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
