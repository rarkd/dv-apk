package com.google.firebase.analytics;

import F.AbstractC0066n;
import V.w;
import Z.l;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.V0;
import com.google.firebase.installations.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile FirebaseAnalytics f2583b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V0 f2584a;

    public FirebaseAnalytics(V0 v1) {
        AbstractC0066n.i(v1);
        this.f2584a = v1;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f2583b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f2583b == null) {
                        f2583b = new FirebaseAnalytics(V0.q(context, null, null, null, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2583b;
    }

    @Keep
    public static w getScionFrontendApiImplementation(Context context, Bundle bundle) {
        V0 v0Q = V0.q(context, null, null, null, bundle);
        if (v0Q == null) {
            return null;
        }
        return new a(v0Q);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) l.b(c.q().a(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f2584a.c(activity, str, str2);
    }
}
