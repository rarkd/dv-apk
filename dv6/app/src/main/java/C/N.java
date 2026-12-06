package C;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class N {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final N f98e = new N(true, 3, 1, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f99a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Throwable f101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f102d;

    private N(boolean z2, int i2, int i3, String str, Throwable th) {
        this.f99a = z2;
        this.f102d = i2;
        this.f100b = str;
        this.f101c = th;
    }

    static N b() {
        return f98e;
    }

    static N c(String str) {
        return new N(false, 1, 5, str, null);
    }

    static N d(String str, Throwable th) {
        return new N(false, 1, 5, str, th);
    }

    static N f(int i2) {
        return new N(true, i2, 1, null, null);
    }

    static N g(int i2, int i3, String str, Throwable th) {
        return new N(false, i2, i3, str, th);
    }

    String a() {
        return this.f100b;
    }

    final void e() {
        if (this.f99a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f101c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.f101c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
