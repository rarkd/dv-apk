package F;

import C.C0038b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends K {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f224h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(AbstractC0055c abstractC0055c, int i2, IBinder iBinder, Bundle bundle) {
        super(abstractC0055c, i2, bundle);
        this.f224h = abstractC0055c;
        this.f223g = iBinder;
    }

    @Override // F.K
    protected final void f(C0038b c0038b) {
        if (this.f224h.f256v != null) {
            this.f224h.f256v.e(c0038b);
        }
        this.f224h.L(c0038b);
    }

    @Override // F.K
    protected final boolean g() {
        try {
            IBinder iBinder = this.f223g;
            AbstractC0066n.i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f224h.E().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f224h.E() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceS = this.f224h.s(this.f223g);
            if (iInterfaceS == null || !(AbstractC0055c.g0(this.f224h, 2, 4, iInterfaceS) || AbstractC0055c.g0(this.f224h, 3, 4, iInterfaceS))) {
                return false;
            }
            this.f224h.f260z = null;
            Bundle bundleX = this.f224h.x();
            AbstractC0055c abstractC0055c = this.f224h;
            if (abstractC0055c.f255u == null) {
                return true;
            }
            abstractC0055c.f255u.f(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
