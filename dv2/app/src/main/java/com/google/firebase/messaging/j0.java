package com.google.firebase.messaging;

import Z.AbstractC0091i;
import Z.InterfaceC0086d;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class j0 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2805a;

    interface a {
        AbstractC0091i a(Intent intent);
    }

    j0(a aVar) {
        this.f2805a = aVar;
    }

    void c(final m0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f2805a.a(aVar.f2818a).c(new ExecutorC0423g(), new InterfaceC0086d() { // from class: com.google.firebase.messaging.i0
            @Override // Z.InterfaceC0086d
            public final void a(AbstractC0091i abstractC0091i) {
                aVar.d();
            }
        });
    }
}
