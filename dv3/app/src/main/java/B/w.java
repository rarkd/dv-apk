package B;

import Z.AbstractC0091i;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static w f62e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f64b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f65c = new q(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f66d = 1;

    w(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f64b = scheduledExecutorService;
        this.f63a = context.getApplicationContext();
    }

    public static synchronized w b(Context context) {
        try {
            if (f62e == null) {
                Q.e.a();
                f62e = new w(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new K.a("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f62e;
    }

    private final synchronized int f() {
        int i2;
        i2 = this.f66d;
        this.f66d = i2 + 1;
        return i2;
    }

    private final synchronized AbstractC0091i g(t tVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String strValueOf = String.valueOf(tVar);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 9);
                sb.append("Queueing ");
                sb.append(strValueOf);
                Log.d("MessengerIpcClient", sb.toString());
            }
            if (!this.f65c.g(tVar)) {
                q qVar = new q(this, null);
                this.f65c = qVar;
                qVar.g(tVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return tVar.f59b.a();
    }

    public final AbstractC0091i c(int i2, Bundle bundle) {
        return g(new s(f(), 2, bundle));
    }

    public final AbstractC0091i d(int i2, Bundle bundle) {
        return g(new v(f(), 1, bundle));
    }
}
