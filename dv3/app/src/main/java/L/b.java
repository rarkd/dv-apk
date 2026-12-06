package L;

import J.k;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f398b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f397a;
        if (context2 != null && (bool = f398b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f398b = null;
        if (k.h()) {
            f398b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f398b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f398b = Boolean.FALSE;
            }
        }
        f397a = applicationContext;
        return f398b.booleanValue();
    }
}
