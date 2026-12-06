package com.google.android.gms.measurement;

import F.AbstractC0066n;
import V.p;
import V.w;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.C0220q0;
import com.google.android.gms.measurement.internal.K1;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile AppMeasurement f1644b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f1645a;

    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @Keep
        public String mExpiredEventName;

        @Keep
        public Bundle mExpiredEventParams;

        @Keep
        public String mName;

        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @Keep
        public String mTimedOutEventName;

        @Keep
        public Bundle mTimedOutEventParams;

        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @Keep
        public String mTriggeredEventName;

        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @Keep
        public Object mValue;

        ConditionalUserProperty(Bundle bundle) {
            AbstractC0066n.i(bundle);
            this.mAppId = (String) p.a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) p.a(bundle, "origin", String.class, null);
            this.mName = (String) p.a(bundle, "name", String.class, null);
            this.mValue = p.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) p.a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) p.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) p.a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) p.a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) p.a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) p.a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) p.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) p.a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) p.a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) p.a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) p.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) p.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(K1 k1) {
        this.f1645a = new a(k1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f1644b == null) {
            synchronized (AppMeasurement.class) {
                if (f1644b == null) {
                    w wVar = (w) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (wVar != null) {
                        f1644b = new AppMeasurement(wVar);
                    } else {
                        f1644b = new AppMeasurement(K1.H(context, new C0220q0(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return f1644b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.f1645a.k(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f1645a.o(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.f1645a.m(str);
    }

    @Keep
    public long generateEventId() {
        return this.f1645a.b();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f1645a.f();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listQ = this.f1645a.q(str, str2);
        ArrayList arrayList = new ArrayList(listQ == null ? 0 : listQ.size());
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.f1645a.g();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.f1645a.i();
    }

    @Keep
    public String getGmpAppId() {
        return this.f1645a.j();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.f1645a.h(str);
    }

    @Keep
    protected Map<String, Object> getUserProperties(String str, String str2, boolean z2) {
        return this.f1645a.l(str, str2, z2);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f1645a.p(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        AbstractC0066n.i(conditionalUserProperty);
        d dVar = this.f1645a;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            p.b(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        dVar.n(bundle);
    }

    public AppMeasurement(w wVar) {
        this.f1645a = new b(wVar);
    }
}
