package F;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f217b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f218c;

    public V(AbstractC0055c abstractC0055c, Object obj) {
        this.f218c = abstractC0055c;
        this.f216a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f216a;
                if (this.f217b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f217b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f216a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f218c.f252r) {
            this.f218c.f252r.remove(this);
        }
    }
}
