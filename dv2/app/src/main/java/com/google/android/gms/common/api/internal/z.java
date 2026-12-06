package com.google.android.gms.common.api.internal;

import C.C0038b;
import F.AbstractC0066n;
import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x f950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ A f951j;

    z(A a2, x xVar) {
        this.f951j = a2;
        this.f950i = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f951j.f857b) {
            C0038b c0038bB = this.f950i.b();
            if (c0038bB.j()) {
                A a2 = this.f951j;
                a2.f861a.startActivityForResult(GoogleApiActivity.a(a2.b(), (PendingIntent) AbstractC0066n.i(c0038bB.h()), this.f950i.a(), false), 1);
                return;
            }
            A a3 = this.f951j;
            if (a3.f860e.b(a3.b(), c0038bB.d(), null) != null) {
                A a4 = this.f951j;
                a4.f860e.x(a4.b(), this.f951j.f861a, c0038bB.d(), 2, this.f951j);
            } else {
                if (c0038bB.d() != 18) {
                    this.f951j.l(c0038bB, this.f950i.a());
                    return;
                }
                A a5 = this.f951j;
                Dialog dialogS = a5.f860e.s(a5.b(), this.f951j);
                A a6 = this.f951j;
                a6.f860e.t(a6.b().getApplicationContext(), new y(this, dialogS));
            }
        }
    }
}
