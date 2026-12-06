package H;

import C.C0040d;
import E.h;
import F.AbstractC0059g;
import F.C0056d;
import F.C0072u;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0059g {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C0072u f370I;

    public e(Context context, Looper looper, C0056d c0056d, C0072u c0072u, E.c cVar, h hVar) {
        super(context, looper, 270, c0056d, cVar, hVar);
        this.f370I = c0072u;
    }

    @Override // F.AbstractC0055c
    protected final Bundle A() {
        return this.f370I.b();
    }

    @Override // F.AbstractC0055c
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // F.AbstractC0055c
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // F.AbstractC0055c
    protected final boolean I() {
        return true;
    }

    @Override // F.AbstractC0055c, D.a.f
    public final int p() {
        return 203400000;
    }

    @Override // F.AbstractC0055c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // F.AbstractC0055c
    public final C0040d[] v() {
        return P.d.f413b;
    }
}
