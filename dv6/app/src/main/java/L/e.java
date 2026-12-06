package L;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f400b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f401a = null;

    public static d a(Context context) {
        return f400b.b(context);
    }

    public final synchronized d b(Context context) {
        try {
            if (this.f401a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f401a = new d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f401a;
    }
}
