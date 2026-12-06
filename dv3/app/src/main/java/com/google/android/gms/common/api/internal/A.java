package com.google.android.gms.common.api.internal;

import C.C0038b;
import C.C0046j;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class A extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicReference f858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final C0046j f860e;

    A(E.e eVar, C0046j c0046j) {
        super(eVar);
        this.f858c = new AtomicReference(null);
        this.f859d = new P.i(Looper.getMainLooper());
        this.f860e = c0046j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C0038b c0038b, int i2) {
        this.f858c.set(null);
        m(c0038b, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f858c.set(null);
        n();
    }

    private static final int p(x xVar) {
        if (xVar == null) {
            return -1;
        }
        return xVar.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i2, int i3, Intent intent) {
        x xVar = (x) this.f858c.get();
        if (i2 != 1) {
            if (i2 == 2) {
                int iG = this.f860e.g(b());
                if (iG == 0) {
                    o();
                    return;
                } else {
                    if (xVar == null) {
                        return;
                    }
                    if (xVar.b().d() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i3 == -1) {
            o();
            return;
        } else if (i3 == 0) {
            if (xVar == null) {
                return;
            }
            l(new C0038b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, xVar.b().toString()), p(xVar));
            return;
        }
        if (xVar != null) {
            l(xVar.b(), xVar.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f858c.set(bundle.getBoolean("resolving_error", false) ? new x(new C0038b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        x xVar = (x) this.f858c.get();
        if (xVar == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", xVar.a());
        bundle.putInt("failed_status", xVar.b().d());
        bundle.putParcelable("failed_resolution", xVar.b().h());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f857b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f857b = false;
    }

    protected abstract void m(C0038b c0038b, int i2);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new C0038b(13, null), p((x) this.f858c.get()));
    }

    public final void s(C0038b c0038b, int i2) {
        x xVar = new x(c0038b, i2);
        AtomicReference atomicReference = this.f858c;
        while (!E.x.a(atomicReference, null, xVar)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        this.f859d.post(new z(this, xVar));
    }
}
