package C;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class q extends P.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0046j f134b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C0046j c0046j, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f134b = c0046j;
        this.f133a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i2);
            return;
        }
        int iG = this.f134b.g(this.f133a);
        if (this.f134b.j(iG)) {
            this.f134b.q(this.f133a, iG);
        }
    }
}
