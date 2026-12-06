package J;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
