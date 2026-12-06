package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class a0 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f2747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PowerManager.WakeLock f2748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final FirebaseMessaging f2749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ExecutorService f2750l = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new K.a("firebase-iid-executor"));

    static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a0 f2751a;

        public a(a0 a0Var) {
            this.f2751a = a0Var;
        }

        public void a() {
            if (a0.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f2751a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            a0 a0Var = this.f2751a;
            if (a0Var != null && a0Var.d()) {
                if (a0.c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f2751a.f2749k.l(this.f2751a, 0L);
                this.f2751a.b().unregisterReceiver(this);
                this.f2751a = null;
            }
        }
    }

    public a0(FirebaseMessaging firebaseMessaging, long j2) {
        this.f2749k = firebaseMessaging;
        this.f2747i = j2;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f2748j = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    Context b() {
        return this.f2749k.m();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    boolean e() throws IOException {
        try {
            if (this.f2749k.k() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e2) {
            if (!D.g(e2.getMessage())) {
                if (e2.getMessage() != null) {
                    throw e2;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e2.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (W.b().e(b())) {
            this.f2748j.acquire();
        }
        try {
            this.f2749k.E(true);
            if (!this.f2749k.v()) {
                this.f2749k.E(false);
            } else if (W.b().d(b()) && !d()) {
                new a(this).a();
            } else {
                if (e()) {
                    this.f2749k.E(false);
                } else {
                    this.f2749k.I(this.f2747i);
                }
            }
        } catch (IOException e2) {
            Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e2.getMessage() + ". Won't retry the operation.");
            this.f2749k.E(false);
        } finally {
            if (W.b().e(b())) {
                this.f2748j.release();
            }
        }
    }
}
