package com.google.android.gms.common.api.internal;

import C.C0040d;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class u extends E.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Z.j f943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E.j f944d;

    public u(int i2, c cVar, Z.j jVar, E.j jVar2) {
        super(i2);
        this.f943c = jVar;
        this.f942b = cVar;
        this.f944d = jVar2;
        if (i2 == 2 && cVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void a(Status status) {
        this.f943c.d(this.f944d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void b(Exception exc) {
        this.f943c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void c(l lVar) throws DeadObjectException {
        try {
            this.f942b.b(lVar.u(), this.f943c);
        } catch (DeadObjectException e2) {
            throw e2;
        } catch (RemoteException e3) {
            a(w.e(e3));
        } catch (RuntimeException e4) {
            this.f943c.d(e4);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void d(e eVar, boolean z2) {
        eVar.b(this.f943c, z2);
    }

    @Override // E.q
    public final boolean f(l lVar) {
        return this.f942b.c();
    }

    @Override // E.q
    public final C0040d[] g(l lVar) {
        return this.f942b.e();
    }
}
