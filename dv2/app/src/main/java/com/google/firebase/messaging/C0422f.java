package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.firebase.messaging.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C0422f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f2781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f2783c;

    public C0422f(Context context, J j2, ExecutorService executorService) {
        this.f2781a = executorService;
        this.f2782b = context;
        this.f2783c = j2;
    }

    private boolean b() {
        if (((KeyguardManager) this.f2782b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!J.k.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f2782b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    private void c(AbstractC0420d.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f2782b.getSystemService("notification")).notify(aVar.f2764b, aVar.f2765c, aVar.f2763a.b());
    }

    private F d() {
        F fH = F.h(this.f2783c.p("gcm.n.image"));
        if (fH != null) {
            fH.p(this.f2781a);
        }
        return fH;
    }

    private void e(c.i.e eVar, F f2) {
        if (f2 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Z.l.b(f2.n(), 5L, TimeUnit.SECONDS);
            eVar.o(bitmap);
            eVar.w(new c.i.b().h(bitmap).g(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            f2.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            f2.close();
        }
    }

    boolean a() {
        if (this.f2783c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        F fD = d();
        AbstractC0420d.a aVarE = AbstractC0420d.e(this.f2782b, this.f2783c);
        e(aVarE.f2763a, fD);
        c(aVarE);
        return true;
    }
}
