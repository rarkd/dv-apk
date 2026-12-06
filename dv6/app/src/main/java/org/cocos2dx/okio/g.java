package org.cocos2dx.okio;

/* JADX INFO: loaded from: classes.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static f f3773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f3774b;

    static void a(f fVar) {
        if (fVar.f3771f != null || fVar.f3772g != null) {
            throw new IllegalArgumentException();
        }
        if (fVar.f3769d) {
            return;
        }
        synchronized (g.class) {
            try {
                long j2 = f3774b;
                if (j2 + 8192 > 65536) {
                    return;
                }
                f3774b = j2 + 8192;
                fVar.f3771f = f3773a;
                fVar.f3768c = 0;
                fVar.f3767b = 0;
                f3773a = fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static f b() {
        synchronized (g.class) {
            try {
                f fVar = f3773a;
                if (fVar == null) {
                    return new f();
                }
                f3773a = fVar.f3771f;
                fVar.f3771f = null;
                f3774b -= 8192;
                return fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
