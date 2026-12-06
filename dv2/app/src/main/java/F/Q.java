package F;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f211a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f214d;

    public static int a(Context context) {
        b(context);
        return f214d;
    }

    private static void b(Context context) {
        synchronized (f211a) {
            try {
                if (f212b) {
                    return;
                }
                f212b = true;
                try {
                    Bundle bundle = L.e.a(context).c(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f213c = bundle.getString("com.google.app.id");
                    f214d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
