package J;

import C.AbstractC0050n;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f379d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f379d == null) {
            boolean z2 = false;
            if (k.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z2 = true;
            }
            f379d = Boolean.valueOf(z2);
        }
        return f379d.booleanValue();
    }

    public static boolean b() {
        int i2 = AbstractC0050n.f124a;
        return "user".equals(Build.TYPE);
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f376a == null) {
            boolean z2 = false;
            if (k.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z2 = true;
            }
            f376a = Boolean.valueOf(z2);
        }
        return f376a.booleanValue();
    }

    public static boolean d(Context context) {
        if (c(context) && !k.g()) {
            return true;
        }
        if (e(context)) {
            return !k.h() || k.k();
        }
        return false;
    }

    public static boolean e(Context context) {
        if (f377b == null) {
            boolean z2 = false;
            if (k.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z2 = true;
            }
            f377b = Boolean.valueOf(z2);
        }
        return f377b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f378c == null) {
            boolean z2 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z2 = false;
            }
            f378c = Boolean.valueOf(z2);
        }
        return f378c.booleanValue();
    }
}
