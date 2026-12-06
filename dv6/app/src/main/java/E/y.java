package E;

import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ z f187k;

    y(z zVar, LifecycleCallback lifecycleCallback, String str) {
        this.f187k = zVar;
        this.f185i = lifecycleCallback;
        this.f186j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f187k;
        if (zVar.f190b > 0) {
            this.f185i.f(zVar.f191c != null ? zVar.f191c.getBundle(this.f186j) : null);
        }
        if (this.f187k.f190b >= 2) {
            this.f185i.j();
        }
        if (this.f187k.f190b >= 3) {
            this.f185i.h();
        }
        if (this.f187k.f190b >= 4) {
            this.f185i.k();
        }
        if (this.f187k.f190b >= 5) {
            this.f185i.g();
        }
    }
}
