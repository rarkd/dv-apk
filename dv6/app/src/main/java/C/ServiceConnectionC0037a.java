package C;

import F.AbstractC0066n;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: C.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC0037a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f103a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f104b = new LinkedBlockingQueue();

    public IBinder a(long j2, TimeUnit timeUnit) throws TimeoutException {
        AbstractC0066n.h("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f103a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f103a = true;
        IBinder iBinder = (IBinder) this.f104b.poll(j2, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f104b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
