package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0249u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UserManager f1590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f1591b = !b();

    /* JADX WARN: Code duplicated, block: B:33:0x0054 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x002b, B:35:0x0058, B:36:0x005a, B:24:0x0031, B:26:0x0037, B:33:0x0054, B:31:0x0046), top: B:42:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0058 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x002b, B:35:0x0058, B:36:0x005a, B:24:0x0031, B:26:0x0037, B:33:0x0054, B:31:0x0046), top: B:42:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x005d A[RETURN] */
    public static boolean a(Context context) {
        boolean z2;
        if (b() && !f1591b) {
            synchronized (AbstractC0249u2.class) {
                try {
                    if (!f1591b) {
                        int i2 = 1;
                        while (true) {
                            if (i2 <= 2) {
                                if (f1590a == null) {
                                    f1590a = (UserManager) context.getSystemService(UserManager.class);
                                }
                                UserManager userManager = f1590a;
                                if (userManager == null) {
                                    z2 = true;
                                } else {
                                    try {
                                        z2 = userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle());
                                        if (z2) {
                                            f1590a = null;
                                        }
                                    } catch (NullPointerException e2) {
                                        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e2);
                                        f1590a = null;
                                        i2++;
                                    }
                                }
                                if (z2) {
                                    f1591b = true;
                                }
                                if (!z2) {
                                    return true;
                                }
                            }
                            if (z2) {
                                f1590a = null;
                            }
                            if (z2) {
                                f1591b = true;
                            }
                            if (!z2) {
                                return true;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return false;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
