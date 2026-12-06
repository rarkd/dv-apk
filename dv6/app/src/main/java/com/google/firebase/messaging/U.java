package com.google.firebase.messaging;

import Z.AbstractC0091i;
import Z.InterfaceC0083a;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2707b = new p000a.a();

    interface a {
        AbstractC0091i a();
    }

    U(Executor executor) {
        this.f2706a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC0091i c(String str, AbstractC0091i abstractC0091i) {
        synchronized (this) {
            this.f2707b.remove(str);
        }
        return abstractC0091i;
    }

    synchronized AbstractC0091i b(final String str, a aVar) {
        AbstractC0091i abstractC0091i = (AbstractC0091i) this.f2707b.get(str);
        if (abstractC0091i != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return abstractC0091i;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        AbstractC0091i abstractC0091iG = aVar.a().g(this.f2706a, new InterfaceC0083a() { // from class: com.google.firebase.messaging.T
            @Override // Z.InterfaceC0083a
            public final Object a(AbstractC0091i abstractC0091i2) {
                return this.f2704a.c(str, abstractC0091i2);
            }
        });
        this.f2707b.put(str, abstractC0091iG);
        return abstractC0091iG;
    }
}
