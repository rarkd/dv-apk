package p0;

import com.google.firebase.installations.i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f3843d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f3844e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f3845a = i.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3847c;

    e() {
    }

    private synchronized long a(int i2) {
        if (c(i2)) {
            return (long) Math.min(Math.pow(2.0d, this.f3847c) + this.f3845a.e(), f3844e);
        }
        return f3843d;
    }

    private static boolean c(int i2) {
        return i2 == 429 || (i2 >= 500 && i2 < 600);
    }

    private static boolean d(int i2) {
        return (i2 >= 200 && i2 < 300) || i2 == 401 || i2 == 404;
    }

    private synchronized void e() {
        this.f3847c = 0;
    }

    public synchronized boolean b() {
        return this.f3847c == 0 || this.f3845a.a() > this.f3846b;
    }

    public synchronized void f(int i2) {
        if (d(i2)) {
            e();
            return;
        }
        this.f3847c++;
        this.f3846b = this.f3845a.a() + a(i2);
    }
}
