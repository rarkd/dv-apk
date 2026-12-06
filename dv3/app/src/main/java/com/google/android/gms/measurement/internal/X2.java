package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0185l0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class X2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ o4 f2043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f2044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC0185l0 f2045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0401w3 f2046n;

    X2(C0401w3 c0401w3, String str, String str2, o4 o4Var, boolean z2, InterfaceC0185l0 interfaceC0185l0) {
        this.f2046n = c0401w3;
        this.f2041i = str;
        this.f2042j = str2;
        this.f2043k = o4Var;
        this.f2044l = z2;
        this.f2045m = interfaceC0185l0;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e2;
        Bundle bundle2 = new Bundle();
        try {
            try {
                C0401w3 c0401w3 = this.f2046n;
                V.f fVar = c0401w3.f2547d;
                if (fVar == null) {
                    c0401w3.f2160a.f().r().c("Failed to get user properties; not connected to service", this.f2041i, this.f2042j);
                    this.f2046n.f2160a.N().F(this.f2045m, bundle2);
                    return;
                }
                AbstractC0066n.i(this.f2043k);
                List<e4> listA = fVar.A(this.f2041i, this.f2042j, this.f2044l, this.f2043k);
                bundle = new Bundle();
                if (listA != null) {
                    for (e4 e4Var : listA) {
                        String str = e4Var.f2176m;
                        if (str != null) {
                            bundle.putString(e4Var.f2173j, str);
                        } else {
                            Long l2 = e4Var.f2175l;
                            if (l2 != null) {
                                bundle.putLong(e4Var.f2173j, l2.longValue());
                            } else {
                                Double d2 = e4Var.f2178o;
                                if (d2 != null) {
                                    bundle.putDouble(e4Var.f2173j, d2.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f2046n.E();
                    this.f2046n.f2160a.N().F(this.f2045m, bundle);
                } catch (RemoteException e3) {
                    e2 = e3;
                    this.f2046n.f2160a.f().r().c("Failed to get user properties; remote exception", this.f2041i, e2);
                    this.f2046n.f2160a.N().F(this.f2045m, bundle);
                }
            } catch (RemoteException e4) {
                bundle = bundle2;
                e2 = e4;
            } catch (Throwable th) {
                th = th;
                this.f2046n.f2160a.N().F(this.f2045m, bundle2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bundle2 = bundle;
            this.f2046n.f2160a.N().F(this.f2045m, bundle2);
            throw th;
        }
    }
}
