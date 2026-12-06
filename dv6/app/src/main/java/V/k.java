package V;

import F.AbstractC0066n;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C0320g1;
import com.google.android.gms.measurement.internal.K1;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f434a;

    public k(j jVar) {
        AbstractC0066n.i(jVar);
        this.f434a = jVar;
    }

    public final void a(Context context, Intent intent) {
        K1 k1H = K1.H(context, null, null);
        C0320g1 c0320g1F = k1H.f();
        if (intent == null) {
            c0320g1F.w().a("Receiver called with null intent");
            return;
        }
        k1H.e();
        String action = intent.getAction();
        c0320g1F.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c0320g1F.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c0320g1F.v().a("Starting wakeful intent.");
            this.f434a.a(context, className);
        }
    }
}
