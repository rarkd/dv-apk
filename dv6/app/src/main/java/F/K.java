package F;

import C.C0038b;
import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
abstract class K extends V {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected K(AbstractC0055c abstractC0055c, int i2, Bundle bundle) {
        super(abstractC0055c, Boolean.TRUE);
        this.f209f = abstractC0055c;
        this.f207d = i2;
        this.f208e = bundle;
    }

    @Override // F.V
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f207d != 0) {
            this.f209f.i0(1, null);
            Bundle bundle = this.f208e;
            f(new C0038b(this.f207d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f209f.i0(1, null);
            f(new C0038b(8, null));
        }
    }

    protected abstract void f(C0038b c0038b);

    protected abstract boolean g();

    @Override // F.V
    protected final void b() {
    }
}
