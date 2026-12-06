package J;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f375a = new g();

    private g() {
    }

    public static d d() {
        return f375a;
    }

    @Override // J.d
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // J.d
    public final long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // J.d
    public final long c() {
        return System.nanoTime();
    }
}
