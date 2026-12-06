package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC0157h0;
import com.google.android.gms.internal.measurement.C0220q0;
import com.google.android.gms.internal.measurement.InterfaceC0185l0;
import com.google.android.gms.internal.measurement.InterfaceC0199n0;
import com.google.android.gms.internal.measurement.InterfaceC0213p0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC0157h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    K1 f1661a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f1662b = new p000a.a();

    private final void e() {
        if (this.f1661a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void f(InterfaceC0185l0 interfaceC0185l0, String str) {
        e();
        this.f1661a.N().J(interfaceC0185l0, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void beginAdUnitExposure(String str, long j2) {
        e();
        this.f1661a.y().l(str, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        e();
        this.f1661a.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void clearMeasurementEnabled(long j2) {
        e();
        this.f1661a.I().I(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void endAdUnitExposure(String str, long j2) {
        e();
        this.f1661a.y().m(str, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void generateEventId(InterfaceC0185l0 interfaceC0185l0) {
        e();
        long jR0 = this.f1661a.N().r0();
        e();
        this.f1661a.N().I(interfaceC0185l0, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getAppInstanceId(InterfaceC0185l0 interfaceC0185l0) {
        e();
        this.f1661a.c().z(new L2(this, interfaceC0185l0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getCachedAppInstanceId(InterfaceC0185l0 interfaceC0185l0) {
        e();
        f(interfaceC0185l0, this.f1661a.I().V());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getConditionalUserProperties(String str, String str2, InterfaceC0185l0 interfaceC0185l0) {
        e();
        this.f1661a.c().z(new k4(this, interfaceC0185l0, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getCurrentScreenClass(InterfaceC0185l0 interfaceC0185l0) {
        e();
        f(interfaceC0185l0, this.f1661a.I().W());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getCurrentScreenName(InterfaceC0185l0 interfaceC0185l0) {
        e();
        f(interfaceC0185l0, this.f1661a.I().X());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getGmpAppId(InterfaceC0185l0 interfaceC0185l0) {
        String strB;
        e();
        J2 j2I = this.f1661a.I();
        if (j2I.f2160a.O() != null) {
            strB = j2I.f2160a.O();
        } else {
            try {
                strB = V.x.b(j2I.f2160a.d(), "google_app_id", j2I.f2160a.R());
            } catch (IllegalStateException e2) {
                j2I.f2160a.f().r().b("getGoogleAppId failed with exception", e2);
                strB = null;
            }
        }
        f(interfaceC0185l0, strB);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getMaxUserProperties(String str, InterfaceC0185l0 interfaceC0185l0) {
        e();
        this.f1661a.I().Q(str);
        e();
        this.f1661a.N().H(interfaceC0185l0, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getSessionId(InterfaceC0185l0 interfaceC0185l0) {
        e();
        J2 j2I = this.f1661a.I();
        j2I.f2160a.c().z(new RunnableC0405x2(j2I, interfaceC0185l0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getTestFlag(InterfaceC0185l0 interfaceC0185l0, int i2) {
        e();
        if (i2 == 0) {
            this.f1661a.N().J(interfaceC0185l0, this.f1661a.I().Y());
            return;
        }
        if (i2 == 1) {
            this.f1661a.N().I(interfaceC0185l0, this.f1661a.I().U().longValue());
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                this.f1661a.N().H(interfaceC0185l0, this.f1661a.I().T().intValue());
                return;
            } else {
                if (i2 != 4) {
                    return;
                }
                this.f1661a.N().D(interfaceC0185l0, this.f1661a.I().R().booleanValue());
                return;
            }
        }
        j4 j4VarN = this.f1661a.N();
        double dDoubleValue = this.f1661a.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            interfaceC0185l0.o(bundle);
        } catch (RemoteException e2) {
            j4VarN.f2160a.f().w().b("Error returning double value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void getUserProperties(String str, String str2, boolean z2, InterfaceC0185l0 interfaceC0185l0) {
        e();
        this.f1661a.c().z(new J3(this, interfaceC0185l0, str, str2, z2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void initForTests(Map map) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void initialize(M.a aVar, C0220q0 c0220q0, long j2) {
        K1 k1 = this.f1661a;
        if (k1 == null) {
            this.f1661a = K1.H((Context) AbstractC0066n.i((Context) M.b.f(aVar)), c0220q0, Long.valueOf(j2));
        } else {
            k1.f().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void isDataCollectionEnabled(InterfaceC0185l0 interfaceC0185l0) {
        e();
        this.f1661a.c().z(new l4(this, interfaceC0185l0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z3, long j2) {
        e();
        this.f1661a.I().s(str, str2, bundle, z2, z3, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC0185l0 interfaceC0185l0, long j2) {
        e();
        AbstractC0066n.e(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f1661a.c().z(new RunnableC0337j3(this, interfaceC0185l0, new C0392v(str2, new C0382t(bundle), "app", j2), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void logHealthData(int i2, String str, M.a aVar, M.a aVar2, M.a aVar3) {
        e();
        this.f1661a.f().F(i2, true, false, str, aVar == null ? null : M.b.f(aVar), aVar2 == null ? null : M.b.f(aVar2), aVar3 != null ? M.b.f(aVar3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivityCreated(M.a aVar, Bundle bundle, long j2) {
        e();
        I2 i2 = this.f1661a.I().f1761c;
        if (i2 != null) {
            this.f1661a.I().p();
            i2.onActivityCreated((Activity) M.b.f(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivityDestroyed(M.a aVar, long j2) {
        e();
        I2 i2 = this.f1661a.I().f1761c;
        if (i2 != null) {
            this.f1661a.I().p();
            i2.onActivityDestroyed((Activity) M.b.f(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivityPaused(M.a aVar, long j2) {
        e();
        I2 i2 = this.f1661a.I().f1761c;
        if (i2 != null) {
            this.f1661a.I().p();
            i2.onActivityPaused((Activity) M.b.f(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivityResumed(M.a aVar, long j2) {
        e();
        I2 i2 = this.f1661a.I().f1761c;
        if (i2 != null) {
            this.f1661a.I().p();
            i2.onActivityResumed((Activity) M.b.f(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivitySaveInstanceState(M.a aVar, InterfaceC0185l0 interfaceC0185l0, long j2) {
        e();
        I2 i2 = this.f1661a.I().f1761c;
        Bundle bundle = new Bundle();
        if (i2 != null) {
            this.f1661a.I().p();
            i2.onActivitySaveInstanceState((Activity) M.b.f(aVar), bundle);
        }
        try {
            interfaceC0185l0.o(bundle);
        } catch (RemoteException e2) {
            this.f1661a.f().w().b("Error returning bundle value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivityStarted(M.a aVar, long j2) {
        e();
        if (this.f1661a.I().f1761c != null) {
            this.f1661a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void onActivityStopped(M.a aVar, long j2) {
        e();
        if (this.f1661a.I().f1761c != null) {
            this.f1661a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void performAction(Bundle bundle, InterfaceC0185l0 interfaceC0185l0, long j2) {
        e();
        interfaceC0185l0.o(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void registerOnMeasurementEventListener(InterfaceC0199n0 interfaceC0199n0) {
        V.u n4Var;
        e();
        synchronized (this.f1662b) {
            try {
                n4Var = (V.u) this.f1662b.get(Integer.valueOf(interfaceC0199n0.d()));
                if (n4Var == null) {
                    n4Var = new n4(this, interfaceC0199n0);
                    this.f1662b.put(Integer.valueOf(interfaceC0199n0.d()), n4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1661a.I().x(n4Var);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void resetAnalyticsData(long j2) {
        e();
        this.f1661a.I().y(j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setConditionalUserProperty(Bundle bundle, long j2) {
        e();
        if (bundle == null) {
            this.f1661a.f().r().a("Conditional user property must not be null");
        } else {
            this.f1661a.I().E(bundle, j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setConsent(final Bundle bundle, final long j2) {
        e();
        final J2 j2I = this.f1661a.I();
        j2I.f2160a.c().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.i2
            @Override // java.lang.Runnable
            public final void run() {
                J2 j3 = j2I;
                Bundle bundle2 = bundle;
                long j4 = j2;
                if (TextUtils.isEmpty(j3.f2160a.B().t())) {
                    j3.F(bundle2, 0, j4);
                } else {
                    j3.f2160a.f().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setConsentThirdParty(Bundle bundle, long j2) {
        e();
        this.f1661a.I().F(bundle, -20, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setCurrentScreen(M.a aVar, String str, String str2, long j2) {
        e();
        this.f1661a.K().D((Activity) M.b.f(aVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setDataCollectionEnabled(boolean z2) {
        e();
        J2 j2I = this.f1661a.I();
        j2I.i();
        j2I.f2160a.c().z(new G2(j2I, z2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setDefaultEventParameters(Bundle bundle) {
        e();
        final J2 j2I = this.f1661a.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        j2I.f2160a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.j2
            @Override // java.lang.Runnable
            public final void run() {
                j2I.q(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setEventInterceptor(InterfaceC0199n0 interfaceC0199n0) {
        e();
        m4 m4Var = new m4(this, interfaceC0199n0);
        if (this.f1661a.c().C()) {
            this.f1661a.I().H(m4Var);
        } else {
            this.f1661a.c().z(new h4(this, m4Var));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setInstanceIdProvider(InterfaceC0213p0 interfaceC0213p0) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setMeasurementEnabled(boolean z2, long j2) {
        e();
        this.f1661a.I().I(Boolean.valueOf(z2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setMinimumSessionDuration(long j2) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setSessionTimeoutDuration(long j2) {
        e();
        J2 j2I = this.f1661a.I();
        j2I.f2160a.c().z(new RunnableC0361o2(j2I, j2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setUserId(final String str, long j2) {
        e();
        final J2 j2I = this.f1661a.I();
        if (str != null && TextUtils.isEmpty(str)) {
            j2I.f2160a.f().w().a("User ID must be non-empty or null");
        } else {
            j2I.f2160a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.k2
                @Override // java.lang.Runnable
                public final void run() {
                    J2 j3 = j2I;
                    if (j3.f2160a.B().w(str)) {
                        j3.f2160a.B().v();
                    }
                }
            });
            j2I.L(null, "_id", str, true, j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void setUserProperty(String str, String str2, M.a aVar, boolean z2, long j2) {
        e();
        this.f1661a.I().L(str, str2, M.b.f(aVar), z2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0164i0
    public void unregisterOnMeasurementEventListener(InterfaceC0199n0 interfaceC0199n0) {
        V.u n4Var;
        e();
        synchronized (this.f1662b) {
            n4Var = (V.u) this.f1662b.remove(Integer.valueOf(interfaceC0199n0.d()));
        }
        if (n4Var == null) {
            n4Var = new n4(this, interfaceC0199n0);
        }
        this.f1661a.I().N(n4Var);
    }
}
