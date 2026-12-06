package P;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
abstract class e {
    static boolean a() {
        return Build.VERSION.SDK_INT >= 33 || Build.VERSION.CODENAME.charAt(0) == 'T';
    }
}
