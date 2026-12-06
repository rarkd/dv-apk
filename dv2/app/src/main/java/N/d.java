package N;

import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ClassLoader f403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Thread f404b;

    public static synchronized ClassLoader a() {
        try {
            if (f403a == null) {
                f403a = b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f403a;
    }

    private static synchronized ClassLoader b() {
        ClassLoader contextClassLoader = null;
        if (f404b == null) {
            f404b = c();
            if (f404b == null) {
                return null;
            }
        }
        synchronized (f404b) {
            try {
                contextClassLoader = f404b.getContextClassLoader();
            } catch (SecurityException e2) {
                Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e2.getMessage());
            }
        }
        return contextClassLoader;
    }

    private static synchronized Thread c() {
        SecurityException e2;
        Thread cVar;
        Thread thread;
        ThreadGroup threadGroup;
        ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup2 == null) {
            return null;
        }
        synchronized (Void.class) {
            try {
                try {
                    int iActiveGroupCount = threadGroup2.activeGroupCount();
                    ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                    threadGroup2.enumerate(threadGroupArr);
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= iActiveGroupCount) {
                            threadGroup = null;
                            break;
                        }
                        threadGroup = threadGroupArr[i3];
                        if ("dynamiteLoader".equals(threadGroup.getName())) {
                            break;
                        }
                        i3++;
                    }
                    if (threadGroup == null) {
                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                    }
                    int iActiveCount = threadGroup.activeCount();
                    Thread[] threadArr = new Thread[iActiveCount];
                    threadGroup.enumerate(threadArr);
                    while (true) {
                        if (i2 >= iActiveCount) {
                            thread = null;
                            break;
                        }
                        thread = threadArr[i2];
                        if ("GmsDynamite".equals(thread.getName())) {
                            break;
                        }
                        i2++;
                    }
                    if (thread == null) {
                        try {
                            cVar = new c(threadGroup, "GmsDynamite");
                            try {
                                cVar.setContextClassLoader(null);
                                cVar.start();
                            } catch (SecurityException e3) {
                                e2 = e3;
                                Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e2.getMessage());
                            }
                        } catch (SecurityException e4) {
                            e2 = e4;
                            cVar = thread;
                        }
                        thread = cVar;
                    }
                } catch (SecurityException e5) {
                    e2 = e5;
                    cVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return thread;
    }
}
