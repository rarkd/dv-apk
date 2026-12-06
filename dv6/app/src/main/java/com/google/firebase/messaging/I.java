package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2669e = 0;

    I(Context context) {
        this.f2665a = context;
    }

    static String c(a0.d dVar) {
        String strD = dVar.m().d();
        if (strD != null) {
            return strD;
        }
        String strC = dVar.m().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f2665a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("FirebaseMessaging", "Failed to find package " + e2);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f2665a.getPackageName());
        if (packageInfoF != null) {
            this.f2666b = Integer.toString(packageInfoF.versionCode);
            this.f2667c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f2666b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2666b;
    }

    synchronized String b() {
        try {
            if (this.f2667c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2667c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f2668d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f2668d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2668d;
    }

    synchronized int e() {
        int i2 = this.f2669e;
        if (i2 != 0) {
            return i2;
        }
        PackageManager packageManager = this.f2665a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!J.k.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f2669e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f2669e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (J.k.h()) {
            this.f2669e = 2;
        } else {
            this.f2669e = 1;
        }
        return this.f2669e;
    }

    boolean g() {
        return e() != 0;
    }
}
