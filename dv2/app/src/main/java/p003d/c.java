package p003d;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f2841a = new Object();

    public static int a(Context context, String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    public static Context b(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext();
        }
        return null;
    }

    public static int c(Context context, int i2) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColor(i2) : context.getResources().getColor(i2);
    }

    public static File[] d(Context context) {
        return context.getExternalCacheDirs();
    }

    public static File[] e(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    public static File f(Context context) {
        return context.getNoBackupFilesDir();
    }
}
