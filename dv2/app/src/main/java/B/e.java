package B;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
final class e extends Q.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0035c f35a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(C0035c c0035c, Looper looper) {
        super(looper);
        this.f35a = c0035c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C0035c.d(this.f35a, message);
    }
}
