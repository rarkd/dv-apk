package F;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class X implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f222b;

    public X(AbstractC0055c abstractC0055c, int i2) {
        this.f222b = abstractC0055c;
        this.f221a = i2;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0055c abstractC0055c = this.f222b;
        if (iBinder == null) {
            AbstractC0055c.d0(abstractC0055c, 16);
            return;
        }
        synchronized (abstractC0055c.f248n) {
            try {
                AbstractC0055c abstractC0055c2 = this.f222b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0055c2.f249o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0063k)) ? new M(iBinder) : (InterfaceC0063k) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f222b.e0(0, null, this.f221a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f222b.f248n) {
            this.f222b.f249o = null;
        }
        Handler handler = this.f222b.f246l;
        handler.sendMessage(handler.obtainMessage(6, this.f221a, 1));
    }
}
