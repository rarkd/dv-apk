package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
abstract class t extends E.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Z.j f941b;

    public t(int i2, Z.j jVar) {
        super(i2);
        this.f941b = jVar;
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void a(Status status) {
        this.f941b.d(new D.b(status));
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void b(Exception exc) {
        this.f941b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void c(l lVar) throws DeadObjectException {
        try {
            h(lVar);
        } catch (DeadObjectException e2) {
            a(w.e(e2));
            throw e2;
        } catch (RemoteException e3) {
            a(w.e(e3));
        } catch (RuntimeException e4) {
            this.f941b.d(e4);
        }
    }

    protected abstract void h(l lVar);
}
