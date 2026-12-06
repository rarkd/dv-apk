package F;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class W extends L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractC0055c f219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f220b;

    public W(AbstractC0055c abstractC0055c, int i2) {
        this.f219a = abstractC0055c;
        this.f220b = i2;
    }

    @Override // F.InterfaceC0062j
    public final void E(int i2, IBinder iBinder, a0 a0Var) {
        AbstractC0055c abstractC0055c = this.f219a;
        AbstractC0066n.j(abstractC0055c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC0066n.i(a0Var);
        AbstractC0055c.c0(abstractC0055c, a0Var);
        I(i2, iBinder, a0Var.f226i);
    }

    @Override // F.InterfaceC0062j
    public final void I(int i2, IBinder iBinder, Bundle bundle) {
        AbstractC0066n.j(this.f219a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f219a.N(i2, iBinder, bundle, this.f220b);
        this.f219a = null;
    }

    @Override // F.InterfaceC0062j
    public final void k(int i2, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
