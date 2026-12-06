package com.google.firebase.messaging;

import Z.AbstractC0091i;
import Z.InterfaceC0086d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class m0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f2813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f2814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue f2815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j0 f2816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2817f;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f2818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Z.j f2819b = new Z.j();

        a(Intent intent) {
            this.f2818a = intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + this.f2818a.getAction() + " Releasing WakeLock.");
            d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2808i.f();
                }
            }, (this.f2818a.getFlags() & 268435456) != 0 ? h0.f2797a : 9000L, TimeUnit.MILLISECONDS);
            e().c(scheduledExecutorService, new InterfaceC0086d() { // from class: com.google.firebase.messaging.l0
                @Override // Z.InterfaceC0086d
                public final void a(AbstractC0091i abstractC0091i) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f2819b.e(null);
        }

        AbstractC0091i e() {
            return this.f2819b.a();
        }
    }

    m0(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new K.a("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f2815d.isEmpty()) {
            ((a) this.f2815d.poll()).d();
        }
    }

    private synchronized void b() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f2815d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                j0 j0Var = this.f2816e;
                if (j0Var == null || !j0Var.isBinderAlive()) {
                    d();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f2816e.c((a) this.f2815d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void d() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("binder is dead. start connection? ");
            sb.append(!this.f2817f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f2817f) {
            return;
        }
        this.f2817f = true;
        try {
            if (I.b.b().a(this.f2812a, this.f2813b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e2) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e2);
        }
        this.f2817f = false;
        a();
    }

    synchronized AbstractC0091i c(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.c(this.f2814c);
            this.f2815d.add(aVar);
            b();
        } catch (Throwable th) {
            throw th;
        }
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f2817f = false;
            if (iBinder instanceof j0) {
                this.f2816e = (j0) iBinder;
                b();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        b();
    }

    m0(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f2815d = new ArrayDeque();
        this.f2817f = false;
        Context applicationContext = context.getApplicationContext();
        this.f2812a = applicationContext;
        this.f2813b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f2814c = scheduledExecutorService;
    }
}
