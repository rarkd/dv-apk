package R;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f421a;

    static {
        f421a = Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
    }
}
