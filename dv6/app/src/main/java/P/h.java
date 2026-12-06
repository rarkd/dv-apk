package P;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f414a;

    static {
        f414a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
