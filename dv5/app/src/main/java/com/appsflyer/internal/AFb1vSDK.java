package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.os.EnvironmentCompat;
import com.adjust.sdk.Constants;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1dSDK.AnonymousClass4;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1vSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    public static final String AFInAppEventParameterName;
    static final String AFInAppEventType;
    public static final String AFKeystoreWrapper;
    private static int afErrorLog = 1;
    private static int afRDLog;
    private static long afWarnLog;
    private static AFb1vSDK d;
    static AppsFlyerInAppPurchaseValidatorListener valueOf;
    private boolean afInfoLog;
    private AFf1iSDK afVerboseLog;
    private final AFd1kSDK force;
    private Application i;
    private Map<Long, String> registerClient;
    private SharedPreferences w;
    public volatile AppsFlyerConversionListener values = null;
    private long unregisterClient = -1;
    private long AFLogger = -1;
    private long e = TimeUnit.SECONDS.toMillis(5);
    private boolean v = false;

    static void AFKeystoreWrapper() {
        afWarnLog = -2108165172584900471L;
    }

    static /* synthetic */ Application AFInAppEventParameterName(AFb1vSDK aFb1vSDK) {
        int i = afErrorLog;
        int i2 = i + 45;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        Application application = aFb1vSDK.i;
        int i4 = i + 57;
        afRDLog = i4 % 128;
        if ((i4 % 2 != 0 ? '2' : '8') == '8') {
            return application;
        }
        throw null;
    }

    static /* synthetic */ void AFInAppEventParameterName(AFb1vSDK aFb1vSDK, AFa1pSDK aFa1pSDK) {
        int i = afErrorLog + 7;
        afRDLog = i % 128;
        int i2 = i % 2;
        aFb1vSDK.values(aFa1pSDK);
        int i3 = afRDLog + 93;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    static /* synthetic */ void AFKeystoreWrapper(AFb1vSDK aFb1vSDK) {
        int i = afErrorLog + 57;
        afRDLog = i % 128;
        int i2 = i % 2;
        aFb1vSDK.e();
        int i3 = afErrorLog + 9;
        afRDLog = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 64 / 0;
        }
    }

    static /* synthetic */ long valueOf(AFb1vSDK aFb1vSDK, long j) {
        int i = afErrorLog + 71;
        afRDLog = i % 128;
        char c = i % 2 != 0 ? ',' : '4';
        aFb1vSDK.AFLogger = j;
        if (c != ',') {
            return j;
        }
        throw null;
    }

    static /* synthetic */ boolean valueOf(AFb1vSDK aFb1vSDK, boolean z) {
        int i = afRDLog + 3;
        int i2 = i % 128;
        afErrorLog = i2;
        boolean z2 = i % 2 != 0;
        aFb1vSDK.v = z;
        if (!z2) {
            int i3 = 41 / 0;
        }
        int i4 = i2 + 41;
        afRDLog = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    static /* synthetic */ AFf1iSDK values(AFb1vSDK aFb1vSDK) {
        int i = afRDLog + 105;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFf1iSDK aFf1iSDKRegisterClient = aFb1vSDK.registerClient();
        int i3 = afErrorLog + 23;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? '\\' : '\f') != '\\') {
            return aFf1iSDKRegisterClient;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        AFKeystoreWrapper();
        AFInAppEventType = "281";
        AFInAppEventParameterName = "6.13";
        StringBuilder sb = new StringBuilder();
        sb.append("6.13");
        sb.append("/androidevent?buildnumber=6.13.0&app_id=");
        AFKeystoreWrapper = sb.toString();
        Object obj = null;
        valueOf = null;
        d = new AFb1vSDK();
        int i = afRDLog + ModuleDescriptor.MODULE_VERSION;
        afErrorLog = i % 128;
        if (!(i % 2 == 0)) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final AFd1nSDK AFInAppEventType() {
        int i = afRDLog + 125;
        afErrorLog = i % 128;
        if (!(i % 2 == 0)) {
            return this.force;
        }
        int i2 = 96 / 0;
        return this.force;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFKeystoreWrapper(AFf1lSDK aFf1lSDK) {
        int i = afRDLog + 119;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFd1nSDK aFd1nSDKAFInAppEventType = AFInAppEventType();
        if (aFf1lSDK == AFf1lSDK.SUCCESS) {
            int i3 = afRDLog + 47;
            afErrorLog = i3 % 128;
            if ((i3 % 2 == 0 ? '!' : (char) 25) != '!') {
                aFd1nSDKAFInAppEventType.init().AFKeystoreWrapper();
            } else {
                aFd1nSDKAFInAppEventType.init().AFKeystoreWrapper();
                int i4 = 87 / 0;
            }
        }
        if ((!aFd1nSDKAFInAppEventType.afInfoLog().AFInAppEventType() ? 'D' : '%') == '%') {
            aFd1nSDKAFInAppEventType.AFVersionDeclaration().valueOf();
            return;
        }
        aFd1nSDKAFInAppEventType.AFVersionDeclaration().values();
        int i5 = afErrorLog + 33;
        afRDLog = i5 % 128;
        int i6 = i5 % 2;
    }

    private synchronized AFf1iSDK registerClient() {
        int i = afErrorLog;
        int i2 = i + 63;
        afRDLog = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (!(this.afVerboseLog != null)) {
            int i3 = i + 55;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            this.afVerboseLog = new AFf1iSDK() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda2
                @Override // com.appsflyer.internal.AFf1iSDK
                public final void onRemoteConfigUpdateFinished(AFf1lSDK aFf1lSDK) {
                    this.f$0.AFKeystoreWrapper(aFf1lSDK);
                }
            };
            int i5 = afErrorLog + 121;
            afRDLog = i5 % 128;
            int i6 = i5 % 2;
        }
        return this.afVerboseLog;
    }

    public AFb1vSDK() {
        AFVersionDeclaration.init();
        this.force = new AFd1kSDK();
        AFInAppEventType().AFVersionDeclaration().valueOf();
        AFInAppEventType().AFVersionDeclaration().AFInAppEventType();
        AFe1dSDK aFe1dSDKW = AFInAppEventType().w();
        aFe1dSDKW.AFKeystoreWrapper.add(new AFa1tSDK(this, (byte) 0));
    }

    public static AFb1vSDK valueOf() {
        int i = afErrorLog + 59;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? (char) 27 : '^') != 27) {
            return d;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(Context context, URI uri) {
        int i = afErrorLog;
        int i2 = i + 47;
        afRDLog = i2 % 128;
        if ((i2 % 2 != 0 ? 'c' : ':') == 'c') {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if ((uri != null ? 'N' : 'H') != 'H') {
            int i3 = i + 65;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            if (!uri.toString().isEmpty()) {
                if (context != null) {
                    AFInAppEventType(context);
                    AFInAppEventType().afErrorLog().AFInAppEventParameterName(context, AFc1oSDK.values(AFInAppEventType().AppsFlyer2dXConversionCallback()), Uri.parse(uri.toString()));
                    return;
                }
                AFc1jSDK aFc1jSDKAfErrorLog = AFInAppEventType().afErrorLog();
                StringBuilder sb = new StringBuilder("Context is \"");
                sb.append(context);
                sb.append("\"");
                aFc1jSDKAfErrorLog.values(sb.toString(), DeepLinkResult.Error.NETWORK);
                int i5 = afErrorLog + 71;
                afRDLog = i5 % 128;
                int i6 = i5 % 2;
                return;
            }
        }
        AFc1jSDK aFc1jSDKAfErrorLog2 = AFInAppEventType().afErrorLog();
        StringBuilder sb2 = new StringBuilder("Link is \"");
        sb2.append(uri);
        sb2.append("\"");
        aFc1jSDKAfErrorLog2.values(sb2.toString(), DeepLinkResult.Error.NETWORK);
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(String... strArr) {
        int i = afErrorLog + 119;
        afRDLog = i % 128;
        int i2 = i % 2;
        setSharingFilterForPartners(strArr);
        int i3 = afRDLog + 73;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i = afRDLog + ModuleDescriptor.MODULE_VERSION;
        afErrorLog = i % 128;
        int i2 = i % 2;
        setSharingFilterForPartners("all");
        int i3 = afErrorLog + 43;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        AFInAppEventType().getLevel().AFKeystoreWrapper = new AFc1aSDK(strArr);
        int i = afErrorLog + 73;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? (char) 14 : '=') != 14) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        int i = afErrorLog + 89;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFc1jSDK aFc1jSDKAfErrorLog = AFInAppEventType().afErrorLog();
        aFc1jSDKAfErrorLog.values = str;
        aFc1jSDKAfErrorLog.AFInAppEventParameterName = map;
        int i3 = afRDLog + 123;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener) {
        int i = afErrorLog + 47;
        afRDLog = i % 128;
        int i2 = i % 2;
        subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        int i3 = afRDLog + 65;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(final Intent intent, Context context) {
        int i = afRDLog;
        int i2 = i + 61;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
        if (intent != null) {
            if (context == null) {
                AFInAppEventType().afErrorLog().values("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
                return;
            }
            final Context applicationContext = context.getApplicationContext();
            AFInAppEventType(applicationContext);
            AFInAppEventType().values().execute(new Runnable() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.AFInAppEventType(applicationContext, intent);
                }
            });
            return;
        }
        int i4 = i + 47;
        afErrorLog = i4 % 128;
        if ((i4 % 2 == 0 ? 'U' : 'X') != 'X') {
            AFInAppEventType().afErrorLog().values("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            int i5 = 4 / 0;
        } else {
            AFInAppEventType().afErrorLog().values("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        int i = afRDLog + 59;
        afErrorLog = i % 128;
        int i2 = i % 2;
        List<String> listAsList = Arrays.asList(strArr);
        List<List<String>> list = AFInAppEventType().afErrorLog().AFInAppEventType;
        if (!(!list.contains(listAsList))) {
            return;
        }
        int i3 = afErrorLog + 105;
        afRDLog = i3 % 128;
        boolean z = i3 % 2 != 0;
        list.add(listAsList);
        if (z) {
            int i4 = 14 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z) {
        boolean z2;
        int i = afErrorLog + 67;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z)));
        if ((!z ? 'P' : 'X') != 'X') {
            int i3 = afRDLog + 49;
            afErrorLog = i3 % 128;
            int i4 = i3 % 2;
            z2 = true;
        } else {
            z2 = false;
        }
        AFb1tSDK.AFInAppEventParameterName = Boolean.valueOf(z2);
        AppsFlyerProperties.getInstance().remove("advertiserIdEnabled");
        AppsFlyerProperties.getInstance().remove("advertiserId");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z) {
        int i = afErrorLog + 51;
        afRDLog = i % 128;
        if (i % 2 == 0) {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
            valueOf(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
        } else {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
            valueOf(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
            throw null;
        }
    }

    public final void values(Context context, Intent intent) {
        AFi1jSDK aFi1jSDK = new AFi1jSDK(intent);
        if ((aFi1jSDK.AFKeystoreWrapper("appsflyer_preinstall") != null ? (char) 29 : (char) 0) == 29) {
            e(aFi1jSDK.AFKeystoreWrapper("appsflyer_preinstall"));
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String strAFKeystoreWrapper = aFi1jSDK.AFKeystoreWrapper(Constants.REFERRER);
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(strAFKeystoreWrapper)));
        if ((strAFKeystoreWrapper != null ? '=' : 'J') != '=') {
            return;
        }
        int i = afRDLog + 59;
        afErrorLog = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            valueOf(context).values(Constants.REFERRER, strAFKeystoreWrapper);
            AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
            appsFlyerProperties.set("AF_REFERRER", strAFKeystoreWrapper);
            appsFlyerProperties.AFKeystoreWrapper = strAFKeystoreWrapper;
            AppsFlyerProperties.getInstance().AFInAppEventType();
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        valueOf(context).values(Constants.REFERRER, strAFKeystoreWrapper);
        AppsFlyerProperties appsFlyerProperties2 = AppsFlyerProperties.getInstance();
        appsFlyerProperties2.set("AF_REFERRER", strAFKeystoreWrapper);
        appsFlyerProperties2.AFKeystoreWrapper = strAFKeystoreWrapper;
        if (AppsFlyerProperties.getInstance().AFInAppEventType()) {
            int i2 = afErrorLog + 115;
            afRDLog = i2 % 128;
            if (i2 % 2 == 0) {
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                AFKeystoreWrapper(context, AFh1ySDK.onReceive);
                AFInAppEventType(strAFKeystoreWrapper);
            } else {
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                AFKeystoreWrapper(context, AFh1ySDK.onReceive);
                AFInAppEventType(strAFKeystoreWrapper);
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private static void values(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (true) {
            if (!itKeys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(itKeys.next()));
                int i = afErrorLog + 17;
                afRDLog = i % 128;
                int i2 = i % 2;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList.add(Long.valueOf(jSONArray.getLong(i3)));
                }
            } catch (JSONException e) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> itKeys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (true) {
                if (!itKeys2.hasNext() || str != null) {
                    break loop2;
                }
                String next = itKeys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    int i4 = afErrorLog + 111;
                    afRDLog = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = 0;
                    while (i6 < jSONArray2.length()) {
                        if (jSONArray2.getLong(i6) == ((Long) arrayList.get(0)).longValue()) {
                            break;
                        }
                        int i7 = afErrorLog + 91;
                        afRDLog = i7 % 128;
                        int i8 = i7 % 2;
                        if (!(jSONArray2.getLong(i6) != ((Long) arrayList.get(1)).longValue())) {
                            break;
                        }
                        int i9 = afRDLog + 103;
                        afErrorLog = i9 % 128;
                        if (!(i9 % 2 != 0)) {
                            if (jSONArray2.getLong(i6) == ((Long) arrayList.get(arrayList.size() + 1)).longValue()) {
                                break;
                            }
                            i6++;
                            str = next;
                        } else {
                            if (jSONArray2.getLong(i6) == ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                                break;
                            }
                            i6++;
                            str = next;
                        }
                    }
                } catch (JSONException e2) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e2);
                }
            }
        }
        if ((str != null ? (char) 17 : 'a') != 17) {
            return;
        }
        int i10 = afErrorLog + 85;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        jSONObject.remove(str);
    }

    public final void values(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = null;
            String strValueOf = valueOf(context).valueOf("extraReferrers", (String) null);
            if (strValueOf == null) {
                jSONObject = new JSONObject();
                jSONArray2 = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(strValueOf);
                if (jSONObject2.has(str)) {
                    jSONArray = new JSONArray((String) jSONObject2.get(str));
                } else {
                    jSONArray = new JSONArray();
                }
                jSONArray2 = jSONArray;
                jSONObject = jSONObject2;
            }
            if ((((long) jSONArray2.length()) < 5 ? 'Y' : '3') != '3') {
                int i = afRDLog + 15;
                afErrorLog = i % 128;
                if (!(i % 2 != 0)) {
                    jSONArray2.put(jCurrentTimeMillis);
                    obj.hashCode();
                    throw null;
                }
                jSONArray2.put(jCurrentTimeMillis);
            }
            if (jSONObject.length() >= 4) {
                int i2 = afRDLog + 69;
                afErrorLog = i2 % 128;
                int i3 = i2 % 2;
                values(jSONObject);
            }
            jSONObject.put(str, jSONArray2.toString());
            valueOf(context).values("extraReferrers", jSONObject.toString());
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Couldn't save referrer - ");
            sb.append(str);
            sb.append(": ");
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void AFInAppEventParameterName(AFd1nSDK aFd1nSDK) {
        int i = afRDLog + 85;
        afErrorLog = i % 128;
        boolean z = i % 2 != 0;
        aFd1nSDK.afRDLog().AFInAppEventParameterName();
        if (!z) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i2 = afRDLog + 71;
        afErrorLog = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 23 : '[') != 23) {
            return;
        }
        int i3 = 51 / 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f A[PHI: r6
  0x004f: PHI (r6v2 com.appsflyer.internal.AFd1nSDK) = (r6v1 com.appsflyer.internal.AFd1nSDK), (r6v6 com.appsflyer.internal.AFd1nSDK) binds: [B:14:0x004d, B:6:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z, Context context) {
        final AFd1nSDK aFd1nSDKAFInAppEventType;
        int i = afRDLog + 41;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
            AFInAppEventType(context);
            aFd1nSDKAFInAppEventType = AFInAppEventType();
            aFd1nSDKAFInAppEventType.i().d = z;
            aFd1nSDKAFInAppEventType.values().submit(new Runnable() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AFb1vSDK.AFInAppEventParameterName(aFd1nSDKAFInAppEventType);
                }
            });
            int i2 = 21 / 0;
            if (z) {
                int i3 = afErrorLog + 97;
                afRDLog = i3 % 128;
                int i4 = i3 % 2;
                aFd1nSDKAFInAppEventType.AFKeystoreWrapper().AFInAppEventParameterName("is_stop_tracking_used", true);
                int i5 = afErrorLog + 103;
                afRDLog = i5 % 128;
                int i6 = i5 % 2;
            }
        } else {
            AFInAppEventType(context);
            aFd1nSDKAFInAppEventType = AFInAppEventType();
            aFd1nSDKAFInAppEventType.i().d = z;
            aFd1nSDKAFInAppEventType.values().submit(new Runnable() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AFb1vSDK.AFInAppEventParameterName(aFd1nSDKAFInAppEventType);
                }
            });
            if (z) {
                int i7 = afErrorLog + 97;
                afRDLog = i7 % 128;
                int i8 = i7 % 2;
                aFd1nSDKAFInAppEventType.AFKeystoreWrapper().AFInAppEventParameterName("is_stop_tracking_used", true);
                int i9 = afErrorLog + 103;
                afRDLog = i9 % 128;
                int i10 = i9 % 2;
            }
        }
        int i11 = afRDLog + 21;
        afErrorLog = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 3 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        int i = afErrorLog + 59;
        afRDLog = i % 128;
        if (i % 2 == 0) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("getSdkVersion", new String[0]);
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("getSdkVersion", new String[0]);
        }
        return AFd1rSDK.AFKeystoreWrapper();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableTCFDataCollection(boolean z) {
        int i = afRDLog + 51;
        afErrorLog = i % 128;
        char c = i % 2 == 0 ? 'T' : 'a';
        AFInAppEventType(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z));
        if (c != 'a') {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i2 = afErrorLog + 65;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        int i = afErrorLog + 17;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afLogForce().AFKeystoreWrapper();
        int i3 = afErrorLog + 1;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? 'O' : 'F') != 'O') {
            return;
        }
        int i4 = 41 / 0;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        AFInAppEventType(context);
        AFg1tSDK aFg1tSDK = new AFg1tSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.INSTANCE.w(AFg1hSDK.UNINSTALL, "Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.INSTANCE.i(AFg1hSDK.UNINSTALL, "Firebase Refreshed Token = ".concat(String.valueOf(str)));
        AFg1uSDK aFg1uSDKAFInAppEventType = aFg1tSDK.AFInAppEventType();
        if (aFg1uSDKAFInAppEventType == null || !str.equals(aFg1uSDKAFInAppEventType.values)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = aFg1uSDKAFInAppEventType == null || jCurrentTimeMillis - aFg1uSDKAFInAppEventType.valueOf > TimeUnit.SECONDS.toMillis(2L);
            AFg1uSDK aFg1uSDK = new AFg1uSDK(str, jCurrentTimeMillis, !z);
            aFg1tSDK.AFKeystoreWrapper.values("afUninstallToken", aFg1uSDK.values);
            aFg1tSDK.AFKeystoreWrapper.AFInAppEventParameterName("afUninstallToken_received_time", aFg1uSDK.valueOf);
            aFg1tSDK.AFKeystoreWrapper.AFInAppEventParameterName("afUninstallToken_queued", aFg1uSDK.values());
            if (z) {
                AFg1tSDK.valueOf(str);
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z) {
        AFLogger.LogLevel logLevel;
        int i = afErrorLog + 79;
        afRDLog = i % 128;
        int i2 = i % 2;
        if ((z ? 'N' : 'B') != 'N') {
            logLevel = AFLogger.LogLevel.NONE;
            int i3 = afErrorLog + 17;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
        } else {
            logLevel = AFLogger.LogLevel.DEBUG;
        }
        setLogLevel(logLevel);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        int i = afErrorLog + 49;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? Typography.less : ')') != ')') {
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            String[] strArr = new String[1];
            strArr[1] = str;
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("setOaidData", strArr);
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setOaidData", str);
        }
        AFb1tSDK.AFKeystoreWrapper = str;
    }

    private static void AFInAppEventType(String str, String str2) {
        int i = afErrorLog + 113;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '6' : '=') == '=') {
            AppsFlyerProperties.getInstance().set(str, str2);
            return;
        }
        AppsFlyerProperties.getInstance().set(str, str2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void valueOf(String str, boolean z) {
        int i = afErrorLog + 97;
        afRDLog = i % 128;
        if (!(i % 2 == 0)) {
            AppsFlyerProperties.getInstance().set(str, z);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AppsFlyerProperties.getInstance().set(str, z);
        int i2 = afErrorLog + 87;
        afRDLog = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        int i3 = 28 / 0;
    }

    private static String values(String str) {
        int i = afErrorLog + 103;
        afRDLog = i % 128;
        if (!(i % 2 == 0)) {
            AppsFlyerProperties.getInstance().getString(str);
            throw null;
        }
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i2 = afErrorLog + 55;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private static boolean AFInAppEventParameterName(String str) {
        int i = afRDLog + 27;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
        }
        return AppsFlyerProperties.getInstance().getBoolean(str, false);
    }

    public final boolean values() {
        int i = afRDLog + 105;
        afErrorLog = i % 128;
        int i2 = i % 2;
        if ((AFInAppEventParameterName(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID) ? (char) 6 : (char) 25) != 25) {
            int i3 = afRDLog + 111;
            afErrorLog = i3 % 128;
            int i4 = i3 % 2;
            if (!(AFInAppEventParameterName() != null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z) {
        String strConcat;
        boolean z2 = true;
        int i = afRDLog + 1;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? '+' : '9') != '+') {
            strConcat = "initAfterCustomerUserID: ".concat(String.valueOf(z));
        } else {
            strConcat = "initAfterCustomerUserID: ".concat(String.valueOf(z));
            z2 = false;
        }
        AFLogger.afInfoLog(strConcat, z2);
        valueOf(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, Context context) {
        if (context != null) {
            int i = afErrorLog + 39;
            afRDLog = i % 128;
            if (i % 2 == 0) {
                if (values()) {
                    setCustomerUserId(str);
                    StringBuilder sb = new StringBuilder("CustomerUserId set: ");
                    sb.append(str);
                    sb.append(" - Initializing AppsFlyer Tacking");
                    AFLogger.afInfoLog(sb.toString(), true);
                    String referrer = AppsFlyerProperties.getInstance().getReferrer(AFInAppEventType().AFKeystoreWrapper());
                    AFKeystoreWrapper(context, AFh1ySDK.setCustomerIdAndLogSession);
                    String str2 = AFInAppEventType().i().registerClient;
                    if (referrer == null) {
                        int i2 = afErrorLog + 115;
                        afRDLog = i2 % 128;
                        int i3 = i2 % 2;
                        referrer = "";
                    }
                    if ((context instanceof Activity ? (char) 11 : '/') == 11) {
                        ((Activity) context).getIntent();
                    }
                    valueOf(context, referrer);
                    return;
                }
                setCustomerUserId(str);
                AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
                return;
            }
            values();
            Object obj = null;
            try {
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if ((string != null ? (char) 18 : (char) 16) == 16) {
            String strAFInAppEventType = AFInAppEventType(context, "AF_STORE");
            Object obj = null;
            if (!(strAFInAppEventType != null)) {
                AFLogger.afInfoLog("No out-of-store value set");
                return null;
            }
            int i = afRDLog + 7;
            afErrorLog = i % 128;
            if (i % 2 != 0) {
                return strAFInAppEventType;
            }
            obj.hashCode();
            throw null;
        }
        int i2 = afRDLog + 21;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if ((r4 == null) != true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        if (r4 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001f, code lost:
    
        r4 = r4.toLowerCase(java.util.Locale.getDefault());
        com.appsflyer.AppsFlyerProperties.getInstance().set(com.appsflyer.AppsFlyerProperties.AF_STORE_FROM_API, r4);
        com.appsflyer.AFLogger.afInfoLog("Store API set with value: ".concat(java.lang.String.valueOf(r4)), true);
        r4 = com.appsflyer.internal.AFb1vSDK.afRDLog + 1;
        com.appsflyer.internal.AFb1vSDK.afErrorLog = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        com.appsflyer.AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setOutOfStore(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFb1vSDK.afErrorLog
            int r0 = r0 + 89
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1vSDK.afRDLog = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == r2) goto L1a
            if (r4 == 0) goto L16
            goto L17
        L16:
            r1 = 1
        L17:
            if (r1 == r2) goto L47
            goto L1f
        L1a:
            r0 = 62
            int r0 = r0 / r1
            if (r4 == 0) goto L47
        L1f:
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r4 = r4.toLowerCase(r0)
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = "api_store_value"
            r0.set(r1, r4)
            java.lang.String r0 = "Store API set with value: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = r0.concat(r4)
            com.appsflyer.AFLogger.afInfoLog(r4, r2)
            int r4 = com.appsflyer.internal.AFb1vSDK.afRDLog
            int r4 = r4 + r2
            int r0 = r4 % 128
            com.appsflyer.internal.AFb1vSDK.afErrorLog = r0
            int r4 = r4 % 2
            return
        L47:
            java.lang.String r4 = "Cannot set setOutOfStore with null"
            com.appsflyer.AFLogger.afWarnLog(r4, r2)
            return
        L4d:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1vSDK.setOutOfStore(java.lang.String):void");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppInviteOneLink(String str) {
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setAppInviteOneLink", str);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if (str == null) {
            AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
            AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
            AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
            int i = afRDLog + 5;
            afErrorLog = i % 128;
            int i2 = i % 2;
        } else {
            int i3 = afRDLog + 109;
            afErrorLog = i3 % 128;
            if (i3 % 2 != 0) {
                if ((!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID)) ? ';' : 'b') != 'b') {
                    AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
                    AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
                    AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
                    int i4 = afRDLog + 5;
                    afErrorLog = i4 % 128;
                    int i5 = i4 % 2;
                }
            } else {
                str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        AFInAppEventType(AppsFlyerProperties.ONELINK_ID, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        int i = afRDLog + 9;
        afErrorLog = i % 128;
        int i2 = i % 2;
        if (map != null) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
        }
        int i3 = afErrorLog + 11;
        afRDLog = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPushNotificationData(Activity activity) {
        long jLongValue;
        if (activity != null && activity.getIntent() != null) {
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            StringBuilder sb = new StringBuilder("activity_intent_");
            sb.append(activity.getIntent().toString());
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("sendPushNotificationData", activity.getLocalClassName(), sb.toString());
        } else if (activity != null) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("sendPushNotificationData", "activity_null");
        }
        AFd1sSDK level = AFInAppEventType().getLevel();
        level.values = values(activity);
        if (level.values != null) {
            int i = afErrorLog + 85;
            afRDLog = i % 128;
            if ((i % 2 != 0 ? ']' : 'F') != 'F') {
                System.currentTimeMillis();
                Object obj = null;
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.registerClient == null) {
                AFLogger.afInfoLog("pushes: initializing pushes history..");
                this.registerClient = new ConcurrentHashMap();
                jLongValue = jCurrentTimeMillis;
            } else {
                try {
                    long j = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                    Iterator<Long> it = this.registerClient.keySet().iterator();
                    jLongValue = jCurrentTimeMillis;
                    while (it.hasNext()) {
                        try {
                            Long next = it.next();
                            JSONObject jSONObject = new JSONObject(level.values);
                            JSONObject jSONObject2 = new JSONObject(this.registerClient.get(next));
                            Iterator<Long> it2 = it;
                            if (jSONObject.opt("pid").equals(jSONObject2.opt("pid")) && jSONObject.opt("c").equals(jSONObject2.opt("c"))) {
                                StringBuilder sb2 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                sb2.append(jSONObject2);
                                sb2.append(", new: ");
                                sb2.append(jSONObject);
                                sb2.append(")");
                                AFLogger.afInfoLog(sb2.toString());
                                level.values = null;
                                return;
                            }
                            if ((jCurrentTimeMillis - next.longValue() > j ? (char) 30 : 'S') == 30) {
                                int i2 = afErrorLog + 35;
                                afRDLog = i2 % 128;
                                int i3 = i2 % 2;
                                this.registerClient.remove(next);
                            }
                            if ((next.longValue() <= jLongValue ? '4' : (char) 20) != 20) {
                                int i4 = afRDLog + 103;
                                afErrorLog = i4 % 128;
                                int i5 = i4 % 2;
                                jLongValue = next.longValue();
                            }
                            it = it2;
                        } catch (Throwable th2) {
                            th = th2;
                            StringBuilder sb3 = new StringBuilder("Error while handling push notification measurement: ");
                            sb3.append(th.getClass().getSimpleName());
                            AFLogger.afErrorLog(sb3.toString(), th);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    jLongValue = jCurrentTimeMillis;
                }
            }
            if (this.registerClient.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                StringBuilder sb4 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                sb4.append(jLongValue);
                sb4.append(")");
                AFLogger.afInfoLog(sb4.toString());
                this.registerClient.remove(Long.valueOf(jLongValue));
            }
            this.registerClient.put(Long.valueOf(jCurrentTimeMillis), level.values);
            start(activity);
            int i6 = afRDLog + 43;
            afErrorLog = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        int i = afErrorLog + 69;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'M' : (char) 3) == 3) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setUserEmails", strArr);
            setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
            int i2 = afRDLog + 15;
            afErrorLog = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0089 A[PHI: r6
  0x0089: PHI (r6v8 java.lang.String) = (r6v7 java.lang.String), (r6v14 java.lang.String) binds: [B:17:0x0087, B:13:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0093 A[PHI: r6
  0x0093: PHI (r6v12 java.lang.String) = (r6v7 java.lang.String), (r6v14 java.lang.String) binds: [B:17:0x0087, B:13:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        String str;
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        int i = afRDLog + 61;
        afErrorLog = i % 128;
        int i2 = i % 2;
        String str2 = null;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                map.put(str2, arrayList2);
                AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(map).toString());
                return;
            }
            int i4 = afRDLog + 123;
            afErrorLog = i4 % 128;
            if ((i4 % 2 == 0 ? Typography.dollar : (char) 31) != '$') {
                str = strArr[i3];
                if (AnonymousClass2.values[emailsCryptType.ordinal()] != 2) {
                    arrayList2.add(AFb1mSDK.AFInAppEventType(str));
                    str2 = "sha256_el_arr";
                } else {
                    arrayList2.add(str);
                    str2 = "plain_el_arr";
                }
            } else {
                str = strArr[i3];
                int i5 = 55 / 0;
                if (AnonymousClass2.values[emailsCryptType.ordinal()] != 2) {
                    arrayList2.add(AFb1mSDK.AFInAppEventType(str));
                    str2 = "sha256_el_arr";
                } else {
                    arrayList2.add(str);
                    str2 = "plain_el_arr";
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFb1vSDK$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] values;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            values = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                values[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z) {
        int i = afRDLog + 43;
        afErrorLog = i % 128;
        if (!(i % 2 == 0)) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setCollectAndroidID", String.valueOf(z));
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setCollectAndroidID", String.valueOf(z));
        }
        AFInAppEventType(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z));
        AFInAppEventType(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z));
        int i2 = afRDLog + 77;
        afErrorLog = i2 % 128;
        if ((i2 % 2 == 0 ? '?' : '=') != '=') {
            int i3 = 94 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z) {
        int i = afErrorLog + 75;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '(' : 'c') != 'c') {
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            String[] strArr = new String[0];
            strArr[0] = String.valueOf(z);
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("setCollectIMEI", strArr);
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setCollectIMEI", String.valueOf(z));
        }
        AFInAppEventType(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z));
        AFInAppEventType(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z));
        int i2 = afErrorLog + 47;
        afRDLog = i2 % 128;
        if ((i2 % 2 != 0 ? ':' : '\r') != '\r') {
            int i3 = 14 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z) {
        int i = afErrorLog + 53;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setCollectOaid", String.valueOf(z));
        AFInAppEventType(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z));
        int i3 = afErrorLog + 15;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? 'b' : (char) 27) != 'b') {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(String str, AppsFlyerConversionListener appsFlyerConversionListener, Context context) {
        long j;
        if (!(this.afInfoLog)) {
            this.afInfoLog = true;
            AFInAppEventType().i().registerClient = str;
            AFb1bSDK.AFInAppEventParameterName(str);
            if (context != null) {
                AFInAppEventType(context);
                Application applicationValues = AFb1qSDK.values(context);
                if (applicationValues == null) {
                    return this;
                }
                int i = afErrorLog + 73;
                afRDLog = i % 128;
                int i2 = i % 2;
                this.i = applicationValues;
                AFInAppEventType().afRDLog().values();
                AFInAppEventType().unregisterClient().valueOf = System.currentTimeMillis();
                AFh1gSDK aFh1gSDKAFLogger$LogLevel = AFInAppEventType().AFLogger$LogLevel();
                aFh1gSDKAFLogger$LogLevel.AFKeystoreWrapper = Build.VERSION.SDK_INT >= 31 ? new AFh1bSDK(aFh1gSDKAFLogger$LogLevel.AFInAppEventParameterName) : new AFi1zSDK(aFh1gSDKAFLogger$LogLevel.AFInAppEventParameterName);
                AFInAppEventType().init().valueOf(new AFd1iSDK.AFa1zSDK() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda4
                    @Override // com.appsflyer.internal.AFd1iSDK.AFa1zSDK
                    public final void onConfigurationChanged(boolean z) {
                        this.f$0.AFKeystoreWrapper(z);
                    }
                });
                AFInAppEventType().e().values(registerClient());
                AFi1kSDK aFi1kSDKForce = AFInAppEventType().force();
                Runnable runnable = new Runnable() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.d();
                    }
                };
                AFi1pSDK aFi1pSDKAFInAppEventParameterName = aFi1kSDKForce.AFInAppEventParameterName(runnable);
                Runnable runnableAFInAppEventType = aFi1kSDKForce.AFInAppEventType(aFi1pSDKAFInAppEventParameterName, runnable);
                aFi1kSDKForce.AFKeystoreWrapper(aFi1pSDKAFInAppEventParameterName);
                aFi1kSDKForce.AFKeystoreWrapper(new AFi1lSDK(aFi1kSDKForce.AFKeystoreWrapper.AFInAppEventType(), runnableAFInAppEventType));
                aFi1kSDKForce.AFKeystoreWrapper(new AFi1sSDK(runnableAFInAppEventType, aFi1kSDKForce.AFKeystoreWrapper));
                aFi1kSDKForce.AFKeystoreWrapper(new AFi1oSDK(runnableAFInAppEventType, aFi1kSDKForce.AFKeystoreWrapper));
                aFi1kSDKForce.values(runnableAFInAppEventType);
                if (!aFi1kSDKForce.AFInAppEventParameterName()) {
                    Context context2 = aFi1kSDKForce.AFKeystoreWrapper.v().AFInAppEventParameterName;
                    AFd1nSDK aFd1nSDK = aFi1kSDKForce.AFKeystoreWrapper;
                    List<ResolveInfo> listQueryIntentContentProviders = context2.getPackageManager().queryIntentContentProviders(new Intent("com.appsflyer.referrer.INSTALL_PROVIDER"), 0);
                    if (listQueryIntentContentProviders != null) {
                        int i3 = afErrorLog + 81;
                        afRDLog = i3 % 128;
                        if (i3 % 2 != 0) {
                            listQueryIntentContentProviders.isEmpty();
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        if (!listQueryIntentContentProviders.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<ResolveInfo> it = listQueryIntentContentProviders.iterator();
                            while (it.hasNext()) {
                                ProviderInfo providerInfo = it.next().providerInfo;
                                if (providerInfo != null) {
                                    arrayList.add(new AFi1mSDK(providerInfo, runnableAFInAppEventType, aFd1nSDK));
                                } else {
                                    AFLogger.INSTANCE.w(AFg1hSDK.PREINSTALL, "com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                aFi1kSDKForce.AFInAppEventType.addAll(arrayList);
                                AFLogger aFLogger = AFLogger.INSTANCE;
                                AFg1hSDK aFg1hSDK = AFg1hSDK.PREINSTALL;
                                StringBuilder sb = new StringBuilder("Detected ");
                                sb.append(arrayList.size());
                                sb.append(" valid preinstall provider(s)");
                                aFLogger.d(aFg1hSDK, sb.toString());
                            }
                        }
                    }
                }
                for (AFi1nSDK aFi1nSDK : aFi1kSDKForce.AFInAppEventType()) {
                    int i4 = afRDLog + 57;
                    afErrorLog = i4 % 128;
                    int i5 = i4 % 2;
                    aFi1nSDK.values(aFi1kSDKForce.AFKeystoreWrapper.v().AFInAppEventParameterName);
                }
                final AFg1zSDK aFg1zSDKI = this.force.i();
                AFd1rSDK aFd1rSDKAFInAppEventType = AFInAppEventType().AFInAppEventType();
                aFg1zSDKI.valueOf = System.currentTimeMillis();
                AFf1bSDK aFf1bSDK = aFg1zSDKI.values;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AFb1lSDK.values(aFd1rSDKAFInAppEventType.AFKeystoreWrapper, aFd1rSDKAFInAppEventType.AFInAppEventParameterName));
                sb2.append(aFg1zSDKI.valueOf);
                byte[] bArrValueOf = AFb1mSDK.valueOf(sb2.toString());
                if (bArrValueOf == null || bArrValueOf.length <= 0) {
                    j = -1;
                } else {
                    int i6 = afErrorLog + 123;
                    afRDLog = i6 % 128;
                    int i7 = i6 % 2;
                    if (bArrValueOf.length > 8) {
                        bArrValueOf = Arrays.copyOfRange(bArrValueOf, 0, 8);
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    byteBufferAllocate.put(bArrValueOf);
                    byteBufferAllocate.flip();
                    j = byteBufferAllocate.getLong();
                }
                aFg1zSDKI.AFInAppEventParameterName = aFf1bSDK.AFKeystoreWrapper(j, aFg1zSDKI.AFKeystoreWrapper.AFInAppEventParameterName, new AFf1bSDK.AFa1uSDK() { // from class: com.appsflyer.internal.AFg1zSDK.5
                    public AnonymousClass5() {
                    }

                    @Override // com.appsflyer.internal.AFf1bSDK.AFa1uSDK
                    public final void AFKeystoreWrapper(String str2, String str3) {
                        AFg1zSDK.this.AFInAppEventType = new ConcurrentHashMap();
                        AFg1zSDK.this.AFInAppEventType.put("signedData", str2);
                        AFg1zSDK.this.AFInAppEventType.put("signature", str3);
                        AFg1zSDK.this.AFInAppEventParameterName();
                        AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
                    }

                    @Override // com.appsflyer.internal.AFf1bSDK.AFa1uSDK
                    public final void AFInAppEventParameterName(String str2, Exception exc) {
                        AFg1zSDK.this.AFInAppEventType = new ConcurrentHashMap();
                        String message = exc.getMessage();
                        if (message == null) {
                            message = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        AFg1zSDK.this.AFInAppEventParameterName();
                        AFg1zSDK.this.AFInAppEventType.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, message);
                        AFLogger.afErrorLog(str2, exc, true, true, false);
                    }
                });
            } else {
                AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "context is null, Google Install Referrer will be not initialized");
                int i8 = afErrorLog + 41;
                afRDLog = i8 % 128;
                int i9 = i8 % 2;
            }
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            String[] strArr = new String[2];
            strArr[0] = str;
            strArr[1] = appsFlyerConversionListener != null ? "conversionDataListener" : "null";
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("init", strArr);
            AFLogger.INSTANCE.force(AFg1hSDK.GENERAL, String.format("Initializing AppsFlyer SDK: (v%s.%s)", "6.13.0", AFInAppEventType));
            this.values = appsFlyerConversionListener;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFKeystoreWrapper(boolean z) {
        int i = afRDLog + 45;
        afErrorLog = i % 128;
        int i2 = i % 2;
        if ((z ? ',' : ';') != ';') {
            AFInAppEventType().AFVersionDeclaration().AFInAppEventParameterName();
            return;
        }
        AFInAppEventType().AFVersionDeclaration().AFKeystoreWrapper();
        int i3 = afErrorLog + 35;
        afRDLog = i3 % 128;
        if (!(i3 % 2 != 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        values(new AFh1wSDK());
        int i = afErrorLog + 33;
        afRDLog = i % 128;
        int i2 = i % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z) {
        int i = afRDLog + 89;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afDebugLog().valueOf(z);
        int i3 = afErrorLog + 55;
        afRDLog = i3 % 128;
        if (!(i3 % 2 == 0)) {
            int i4 = 93 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context) {
        int i = afRDLog + 77;
        afErrorLog = i % 128;
        int i2 = i % 2;
        start(context, null);
        int i3 = afErrorLog + 33;
        afRDLog = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str) {
        int i = afErrorLog + 11;
        afRDLog = i % 128;
        int i2 = i % 2;
        start(context, str, null);
        int i3 = afErrorLog + 125;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) {
        Application applicationValues;
        int i = afErrorLog + 117;
        afRDLog = i % 128;
        if (!(i % 2 == 0)) {
            AFInAppEventType().afLogForce().valueOf();
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (AFInAppEventType().afLogForce().valueOf()) {
            return;
        }
        if ((!this.afInfoLog ? '\f' : '4') == '\f') {
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
            if (!(str != null)) {
                if (appsFlyerRequestListener != null) {
                    int i2 = afErrorLog + 43;
                    afRDLog = i2 % 128;
                    if (i2 % 2 != 0) {
                        appsFlyerRequestListener.onError(8, "No dev key");
                        return;
                    } else {
                        appsFlyerRequestListener.onError(41, "No dev key");
                        return;
                    }
                }
                return;
            }
        }
        AFInAppEventType(context);
        final AFg1bSDK aFg1bSDKUnregisterClient = AFInAppEventType().unregisterClient();
        aFg1bSDKUnregisterClient.AFInAppEventParameterName(AFa1oSDK.AFKeystoreWrapper(context));
        if (!(this.i != null)) {
            int i3 = afErrorLog + 47;
            afRDLog = i3 % 128;
            if (i3 % 2 != 0) {
                applicationValues = AFb1qSDK.values(context);
                int i4 = 68 / 0;
                if ((applicationValues != null ? '8' : (char) 0) != '8') {
                    return;
                }
            } else {
                applicationValues = AFb1qSDK.values(context);
                if (applicationValues == null) {
                    return;
                }
            }
            this.i = applicationValues;
        }
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1hSDK aFg1hSDK = AFg1hSDK.GENERAL;
        String str2 = AFInAppEventType;
        aFLogger.i(aFg1hSDK, String.format("Starting AppsFlyer: (v%s.%s)", "6.13.0", str2));
        AFLogger aFLogger2 = AFLogger.INSTANCE;
        AFg1hSDK aFg1hSDK2 = AFg1hSDK.GENERAL;
        StringBuilder sb = new StringBuilder("Build Number: ");
        sb.append(str2);
        aFLogger2.i(aFg1hSDK2, sb.toString());
        AppsFlyerProperties.getInstance().loadProperties(AFInAppEventType().AFKeystoreWrapper());
        if ((!TextUtils.isEmpty(str) ? '\n' : '*') != '*') {
            int i5 = afErrorLog + 105;
            afRDLog = i5 % 128;
            int i6 = i5 % 2;
            AFInAppEventType().i().registerClient = str;
            AFb1bSDK.AFInAppEventParameterName(str);
        } else if (TextUtils.isEmpty(AFInAppEventType().i().registerClient)) {
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        AFInAppEventType().e().values(registerClient());
        e();
        AFKeystoreWrapper(this.i.getBaseContext());
        AFInAppEventType().afDebugLog().AFKeystoreWrapper();
        this.force.afLogForce().AFKeystoreWrapper(context, new AFd1ySDK.AFa1ySDK() { // from class: com.appsflyer.internal.AFb1vSDK.5
            @Override // com.appsflyer.internal.AFd1ySDK.AFa1ySDK
            public final void valueOf(AFh1zSDK aFh1zSDK) {
                aFg1bSDKUnregisterClient.AFInAppEventParameterName();
                AFd1nSDK aFd1nSDKAFInAppEventType = AFb1vSDK.this.AFInAppEventType();
                aFd1nSDKAFInAppEventType.e().values(AFb1vSDK.values(AFb1vSDK.this));
                AFb1vSDK.AFKeystoreWrapper(AFb1vSDK.this);
                int iValueOf = aFd1nSDKAFInAppEventType.AFInAppEventType().AFInAppEventParameterName.valueOf("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (iValueOf < 2) {
                    AFb1vSDK.this.AFInAppEventType().AFLogger().valueOf();
                }
                AFh1sSDK aFh1sSDK = new AFh1sSDK();
                if (aFh1zSDK != null) {
                    AFb1vSDK.this.AFInAppEventType().afErrorLog().AFInAppEventType(AFc1oSDK.valueOf(aFh1sSDK), aFh1zSDK.valueOf, aFd1nSDKAFInAppEventType.v().AFInAppEventParameterName);
                }
                AFb1vSDK aFb1vSDK = AFb1vSDK.this;
                aFh1sSDK.valueOf = appsFlyerRequestListener;
                aFb1vSDK.AFInAppEventType(aFh1sSDK, aFh1zSDK);
            }

            @Override // com.appsflyer.internal.AFd1ySDK.AFa1ySDK
            public final void AFInAppEventParameterName() {
                Context context2 = AFb1vSDK.this.AFInAppEventType().v().AFInAppEventParameterName;
                AFLogger.afInfoLog("onBecameBackground");
                AFg1bSDK aFg1bSDK = aFg1bSDKUnregisterClient;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (aFg1bSDK.unregisterClient != 0) {
                    long j = jCurrentTimeMillis - aFg1bSDK.unregisterClient;
                    if (j > 0 && j < 1000) {
                        j = 1000;
                    }
                    aFg1bSDK.i = TimeUnit.MILLISECONDS.toSeconds(j);
                    aFg1bSDK.AFKeystoreWrapper.AFInAppEventParameterName("prev_session_dur", aFg1bSDK.i);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFb1vSDK.this.AFInAppEventType().init().values();
                AFb1cSDK aFb1cSDKAfInfoLog = AFb1vSDK.this.AFInAppEventType().afInfoLog();
                if (aFb1cSDKAfInfoLog.e()) {
                    aFb1cSDKAfInfoLog.valueOf();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        aFb1cSDKAfInfoLog.AFKeystoreWrapper(context2.getPackageName(), context2.getPackageManager());
                    }
                    aFb1cSDKAfInfoLog.values();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFb1vSDK.this.AFInAppEventType().AFLogger().AFInAppEventParameterName();
                AFb1vSDK.this.AFInAppEventType().AppsFlyer2dXConversionCallback().AFInAppEventParameterName();
            }
        });
    }

    private static void AFKeystoreWrapper(Context context) {
        int i = afRDLog + 65;
        afErrorLog = i % 128;
        try {
            if ((i % 2 == 0 ? ':' : 'b') != 'b') {
                if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) == 0) {
                    return;
                }
            } else {
                if (!((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) != 0)) {
                    return;
                }
            }
            if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                AFLogger.INSTANCE.i(AFg1hSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                int i2 = afErrorLog + 19;
                afRDLog = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            AFLogger.INSTANCE.w(AFg1hSDK.GENERAL, "'allowBackup' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules", true);
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1hSDK.GENERAL, "checkBackupRules Exception", e, false, false);
            AFLogger.INSTANCE.v(AFg1hSDK.GENERAL, "checkBackupRules Exception: ".concat(String.valueOf(e)));
        }
    }

    public static String AFInAppEventParameterName() {
        int i = afErrorLog + 83;
        afRDLog = i % 128;
        Object obj = null;
        if ((i % 2 != 0 ? '\b' : (char) 23) == '\b') {
            values(AppsFlyerProperties.APP_USER_ID);
            throw null;
        }
        String strValues = values(AppsFlyerProperties.APP_USER_ID);
        int i2 = afRDLog + 111;
        afErrorLog = i2 % 128;
        if ((i2 % 2 == 0 ? '+' : '*') != '+') {
            return strValues;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        int i = afRDLog + 63;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        AFInAppEventType(AppsFlyerProperties.APP_USER_ID, str);
        valueOf(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i3 = afErrorLog + 51;
        afRDLog = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        int i4 = 89 / 0;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        int i = afRDLog + 63;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            String[] strArr = new String[0];
            strArr[1] = str;
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("setAppId", strArr);
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setAppId", str);
        }
        AFInAppEventType(AppsFlyerProperties.APP_ID, str);
        int i2 = afRDLog + 121;
        afErrorLog = i2 % 128;
        if (!(i2 % 2 == 0)) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i = afErrorLog + 55;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '@' : 'Y') != '@') {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setExtension", str);
        } else {
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            String[] strArr = new String[0];
            strArr[0] = str;
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("setExtension", strArr);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z) {
        int i = afErrorLog + 91;
        afRDLog = i % 128;
        if (i % 2 != 0) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setIsUpdate", String.valueOf(z));
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("setIsUpdate", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        int i = afErrorLog + 49;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setCurrencyCode", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i3 = afErrorLog + 71;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d2, double d3) {
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("logLocation", String.valueOf(d2), String.valueOf(d3));
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d3));
        map.put(AFInAppEventParameterName.LATITUDE, Double.toString(d2));
        values(context, AFInAppEventType.LOCATION_COORDINATES, map);
        int i = afRDLog + 89;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? 'K' : 'Q') != 'K') {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        int i = afRDLog + 27;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("logSession", new String[0]);
        AFInAppEventType().afInfoLog().AFInAppEventParameterName();
        AFKeystoreWrapper(context, AFh1ySDK.logSession);
        Object obj = null;
        values(context, null, null);
        int i3 = afErrorLog + 123;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? 'c' : 'N') == 'N') {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void AFKeystoreWrapper(Context context, AFh1ySDK aFh1ySDK) {
        int i = afErrorLog + 35;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        AFg1bSDK aFg1bSDKUnregisterClient = AFInAppEventType().unregisterClient();
        AFg1fSDK aFg1fSDKAFKeystoreWrapper = AFa1oSDK.AFKeystoreWrapper(context);
        if ((aFg1bSDKUnregisterClient.values() ? '?' : (char) 0) == '?') {
            int i3 = afErrorLog + 23;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            aFg1bSDKUnregisterClient.AFInAppEventParameterName.put("api_name", aFh1ySDK.toString());
            aFg1bSDKUnregisterClient.AFInAppEventParameterName(aFg1fSDKAFKeystoreWrapper);
            int i5 = afRDLog + ModuleDescriptor.MODULE_VERSION;
            afErrorLog = i5 % 128;
            int i6 = i5 % 2;
        }
        aFg1bSDKUnregisterClient.AFInAppEventParameterName();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdRevenue(Context context, Map<String, Object> map) {
        int iValues = values(valueOf(context));
        HashMap map2 = new HashMap();
        map2.put("ad_network", map);
        map2.put("adrevenue_counter", Integer.valueOf(iValues));
        AFInAppEventType(context, map2, new AFg1aSDK());
        int i = afErrorLog + 85;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? Typography.dollar : '\'') == '\'') {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdImpression(Context context, Map<String, Object> map) {
        int iAFKeystoreWrapper = AFKeystoreWrapper(valueOf(context));
        HashMap map2 = new HashMap();
        map2.put("ad_network", map);
        map2.put("adimpression_counter", Integer.valueOf(iAFKeystoreWrapper));
        AFInAppEventType(context, map2, new AFg1cSDK());
        int i = afErrorLog + 43;
        afRDLog = i % 128;
        int i2 = i % 2;
    }

    private void AFInAppEventType(Context context, Map<String, Object> map, AFa1pSDK aFa1pSDK) {
        int i = afRDLog + 85;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        aFa1pSDK.AFInAppEventType((Map<String, ?>) map);
        AFInAppEventType(aFa1pSDK, e(context));
        int i3 = afRDLog + 75;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        int i = afRDLog + 123;
        afErrorLog = i % 128;
        char c = i % 2 == 0 ? '@' : (char) 28;
        logEvent(context, str, map, null);
        if (c != 28) {
            int i2 = 92 / 0;
        }
        int i3 = afRDLog + 93;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    private AFh1zSDK e(Context context) {
        int i = afRDLog;
        int i2 = i + 43;
        afErrorLog = i2 % 128;
        Object obj = null;
        if ((i2 % 2 == 0 ? '6' : '2') == '2') {
            if (context instanceof Activity) {
                return new AFh1zSDK((Activity) context, AFInAppEventType().afErrorLogForExcManagerOnly());
            }
            int i3 = i + 47;
            afErrorLog = i3 % 128;
            if (!(i3 % 2 == 0)) {
                return null;
            }
            throw null;
        }
        boolean z = context instanceof Activity;
        obj.hashCode();
        throw null;
    }

    private void values(Context context, String str, Map<String, Object> map) {
        AFh1uSDK aFh1uSDK = new AFh1uSDK();
        aFh1uSDK.AFLogger = str;
        aFh1uSDK.AFInAppEventParameterName = map;
        AFInAppEventType(aFh1uSDK, e(context));
        int i = afRDLog + 5;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
            int i2 = 65 / 0;
        }
    }

    final void AFInAppEventType(AFa1pSDK aFa1pSDK, AFh1zSDK aFh1zSDK) {
        int i = afErrorLog + 27;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'a' : '`') != 'a') {
            AFInAppEventParameterName(aFa1pSDK, aFh1zSDK);
            if (AFInAppEventType().i().registerClient == null) {
                AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
                AppsFlyerRequestListener appsFlyerRequestListener = aFa1pSDK.valueOf;
                if (appsFlyerRequestListener != null) {
                    int i2 = afErrorLog + 59;
                    afRDLog = i2 % 128;
                    appsFlyerRequestListener.onError(i2 % 2 != 0 ? 116 : 41, "No dev key");
                    return;
                }
                return;
            }
            String referrer = AppsFlyerProperties.getInstance().getReferrer(AFInAppEventType().AFKeystoreWrapper());
            if (referrer == null) {
                int i3 = afRDLog + 121;
                afErrorLog = i3 % 128;
                int i4 = i3 % 2;
                referrer = "";
            }
            aFa1pSDK.e = referrer;
            AFInAppEventType(aFa1pSDK);
            return;
        }
        AFInAppEventParameterName(aFa1pSDK, aFh1zSDK);
        String str = AFInAppEventType().i().registerClient;
        Object obj = null;
        try {
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z) {
        int i = afErrorLog + 67;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '_' : (char) 25) != 25) {
            AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFb1cSDKAfInfoLog.AFKeystoreWrapper("anonymizeUser", strArr);
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("anonymizeUser", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
        int i2 = afRDLog + 103;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = afErrorLog + 101;
        afRDLog = i % 128;
        if (i % 2 == 0) {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("registerConversionListener", new String[0]);
        } else {
            AFInAppEventType().afInfoLog().AFKeystoreWrapper("registerConversionListener", new String[1]);
        }
        AFKeystoreWrapper(appsFlyerConversionListener);
    }

    private void AFKeystoreWrapper(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = afErrorLog + 13;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'O' : 'a') == 'O') {
            throw null;
        }
        if (appsFlyerConversionListener == null) {
            return;
        }
        this.values = appsFlyerConversionListener;
        int i2 = afRDLog + 43;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int i = afErrorLog + 43;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("unregisterConversionListener", new String[0]);
        this.values = null;
        int i3 = afErrorLog + 81;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if ((appsFlyerInAppPurchaseValidatorListener == null ? 'I' : (char) 0) != 0) {
            int i = afRDLog + 109;
            afErrorLog = i % 128;
            int i2 = i % 2;
            AFLogger.afDebugLog("registerValidatorListener null listener");
            return;
        }
        valueOf = appsFlyerInAppPurchaseValidatorListener;
        int i3 = afRDLog + 7;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    public static String valueOf(SimpleDateFormat simpleDateFormat, long j) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date(j));
        int i = afErrorLog + 125;
        afRDLog = i % 128;
        int i2 = i % 2;
        return str;
    }

    private void valueOf(Context context, String str) {
        AFh1sSDK aFh1sSDK = new AFh1sSDK();
        AFInAppEventType(context);
        Object obj = null;
        aFh1sSDK.AFLogger = null;
        aFh1sSDK.AFInAppEventParameterName = null;
        aFh1sSDK.e = str;
        aFh1sSDK.AFInAppEventType = null;
        AFInAppEventType(aFh1sSDK);
        int i = afErrorLog + 97;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? (char) 0 : 'O') == 'O') {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private boolean AFLogger() {
        int i = afErrorLog + 91;
        afRDLog = i % 128;
        int i2 = i % 2;
        if (this.unregisterClient > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.unregisterClient;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", Locale.US);
            String strValueOf = valueOf(simpleDateFormat, this.unregisterClient);
            String strValueOf2 = valueOf(simpleDateFormat, this.AFLogger);
            if (jCurrentTimeMillis < this.e) {
                int i3 = afErrorLog + 95;
                afRDLog = i3 % 128;
                int i4 = i3 % 2;
                if (!isStopped()) {
                    AFLogger.afInfoLog(String.format(Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", strValueOf, strValueOf2, Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.e)));
                    return true;
                }
            }
            if (!isStopped()) {
                int i5 = afErrorLog + 109;
                afRDLog = i5 % 128;
                int i6 = i5 % 2;
                AFLogger.afInfoLog(String.format(Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", strValueOf, strValueOf2, Long.valueOf(jCurrentTimeMillis)));
            }
        } else {
            if (!isStopped()) {
                int i7 = afRDLog + ModuleDescriptor.MODULE_VERSION;
                afErrorLog = i7 % 128;
                int i8 = i7 % 2;
                AFLogger.afInfoLog("Sending first launch for this session!");
            }
        }
        int i9 = afRDLog + 75;
        afErrorLog = i9 % 128;
        if ((i9 % 2 == 0 ? Typography.less : (char) 15) == 15) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void AFInAppEventType(String str) {
        byte b = 0;
        AFa1pSDK aFa1pSDKAFInAppEventType = new AFh1xSDK().AFInAppEventType(AFInAppEventType().AFInAppEventType().AFInAppEventParameterName.valueOf("appsFlyerCount", 0));
        aFa1pSDKAFInAppEventType.e = str;
        if ((str != null ? (char) 15 : '6') != '6') {
            int i = afErrorLog + 89;
            afRDLog = i % 128;
            int i2 = i % 2;
            if ((str.length() > 5) && AFInAppEventType().force().AFInAppEventParameterName(aFa1pSDKAFInAppEventType)) {
                AFi1bSDK.AFInAppEventType(AFInAppEventType().valueOf(), new AFa1uSDK(this, aFa1pSDKAFInAppEventType, b), 5L, TimeUnit.MILLISECONDS);
                int i3 = afErrorLog + 29;
                afRDLog = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        int i5 = afErrorLog + 111;
        afRDLog = i5 % 128;
        if ((i5 % 2 != 0 ? 'J' : '6') != 'J') {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void values(AFa1pSDK aFa1pSDK) {
        String strAFInAppEventParameterName;
        boolean z;
        Context context = AFInAppEventType().v().AFInAppEventParameterName;
        if (context == null) {
            AFLogger.afDebugLog("sendWithEvent - got null context. skipping event/launch.");
            return;
        }
        String str = AFInAppEventType().i().registerClient;
        if (!(str != null) || str.length() == 0) {
            AFLogger.afInfoLog("AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ");
            AFLogger.afInfoLog("AppsFlyer will not track this event.");
            return;
        }
        AFd1xSDK aFd1xSDKValueOf = valueOf(context);
        AppsFlyerProperties.getInstance().saveProperties(aFd1xSDKValueOf);
        if (!AFInAppEventType().i().valueOf()) {
            StringBuilder sb = new StringBuilder("sendWithEvent from activity: ");
            sb.append(context.getClass().getName());
            AFLogger.afInfoLog(sb.toString());
        }
        boolean zValueOf = aFa1pSDK.valueOf();
        Map<String, ?> mapAFKeystoreWrapper = AFKeystoreWrapper(aFa1pSDK);
        AppsFlyerRequestListener appsFlyerRequestListener = aFa1pSDK.valueOf;
        String str2 = (String) mapAFKeystoreWrapper.get("appsflyerKey");
        if ((str2 != null ? 'B' : 'F') == 'B') {
            if ((str2.length() == 0 ? (char) 29 : '[') == '[') {
                if (!isStopped()) {
                    AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
                }
                int iAFInAppEventType = AFInAppEventType(aFd1xSDKValueOf, false);
                AFi1cSDK aFi1cSDK = new AFi1cSDK(AFInAppEventType().AFInAppEventType());
                Intrinsics.checkNotNullParameter(aFa1pSDK, "");
                boolean zValueOf2 = aFa1pSDK.valueOf();
                boolean z2 = aFa1pSDK instanceof AFg1aSDK;
                boolean z3 = aFa1pSDK instanceof AFg1cSDK;
                boolean z4 = aFa1pSDK instanceof AFh1xSDK;
                if ((!(aFa1pSDK instanceof AFh1wSDK) ? '4' : '\r') == '\r' || z4) {
                    strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.AFInAppEventParameterName);
                } else if (z3) {
                    strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.AFInAppEventType);
                } else if (z2) {
                    int i = afErrorLog + 1;
                    afRDLog = i % 128;
                    if (i % 2 != 0) {
                        strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.AFKeystoreWrapper);
                        int i2 = 92 / 0;
                    } else {
                        strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.AFKeystoreWrapper);
                    }
                } else if ((zValueOf2 ? '8' : Typography.less) == '<') {
                    strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.registerClient);
                } else if (aFi1cSDK.valueOf.AFInAppEventParameterName.valueOf("appsFlyerCount", 0) < 2) {
                    int i3 = afRDLog + 39;
                    afErrorLog = i3 % 128;
                    int i4 = i3 % 2;
                    strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.AFLogger);
                } else {
                    strAFInAppEventParameterName = aFi1cSDK.values.AFInAppEventParameterName(AFi1cSDK.e);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strAFInAppEventParameterName);
                sb2.append(aFi1cSDK.valueOf.AFKeystoreWrapper.AFInAppEventParameterName.getPackageName());
                String strValueOf = aFi1cSDK.valueOf(AFi1cSDK.valueOf(sb2.toString(), z2));
                AFInAppEventParameterName(mapAFKeystoreWrapper);
                AFc1tSDK aFc1tSDK = new AFc1tSDK(AFInAppEventType(), aFa1pSDK.AFKeystoreWrapper(strValueOf).AFInAppEventType(mapAFKeystoreWrapper).AFInAppEventType(iAFInAppEventType), AFInAppEventType().afDebugLog().valueOf());
                if (zValueOf) {
                    int i5 = afRDLog + 19;
                    afErrorLog = i5 % 128;
                    int i6 = i5 % 2;
                    z = false;
                    for (AFi1nSDK aFi1nSDK : unregisterClient()) {
                        int i7 = afErrorLog + 75;
                        afRDLog = i7 % 128;
                        int i8 = i7 % 2;
                        if (aFi1nSDK.unregisterClient == AFi1nSDK.AFa1uSDK.STARTED) {
                            StringBuilder sb3 = new StringBuilder("Failed to get ");
                            sb3.append(aFi1nSDK.AFInAppEventParameterName);
                            sb3.append(" referrer, wait ...");
                            AFLogger.afDebugLog(sb3.toString());
                            z = true;
                        }
                    }
                    if (AFInAppEventType().afDebugLog().AFInAppEventType()) {
                        AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
                        z = true;
                    }
                    if (AFInAppEventType().i().AFKeystoreWrapper()) {
                        z = true;
                    }
                } else {
                    z = false;
                }
                AFi1bSDK.AFInAppEventType(AFInAppEventType().valueOf(), aFc1tSDK, !(z) ? 0L : 500L, TimeUnit.MILLISECONDS);
                return;
            }
        }
        AFLogger.afDebugLog("Not sending data yet, waiting for dev key");
        if (appsFlyerRequestListener != null) {
            appsFlyerRequestListener.onError(41, "No dev key");
        }
        int i9 = afRDLog + 117;
        afErrorLog = i9 % 128;
        int i10 = i9 % 2;
    }

    private void AFInAppEventParameterName(Map<String, Object> map) {
        boolean z = true;
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i = afErrorLog + 37;
            afRDLog = i % 128;
            int i2 = i % 2;
            if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        int i3 = afErrorLog + 71;
        afRDLog = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 88 / 0;
            if (map.get("advertiserId") == null) {
                return;
            }
        } else {
            if ((map.get("advertiserId") != null ? ';' : (char) 6) == 6) {
                return;
            }
        }
        try {
            if (AFc1rSDK.AFInAppEventType(AFInAppEventType().getLevel().valueOf)) {
                int i5 = afErrorLog + 85;
                afRDLog = i5 % 128;
                int i6 = i5 % 2;
                if ((map.remove("android_id") != null ? (char) 3 : '^') == 3) {
                    AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
                }
            }
            if (AFc1rSDK.AFInAppEventType(AFInAppEventType().i().unregisterClient)) {
                if ((map.remove("imei") != null ? 'S' : (char) 17) != 17) {
                    AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                }
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String d(Context context) {
        int i = afErrorLog + 125;
        afRDLog = i % 128;
        int i2 = i % 2;
        String attributionId = getAttributionId(context);
        int i3 = afRDLog + 83;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
        return attributionId;
    }

    final Map<String, Object> AFKeystoreWrapper(AFa1pSDK aFa1pSDK) {
        int i;
        int i2 = afRDLog + 43;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
        final Context context = AFInAppEventType().v().AFInAppEventParameterName;
        AFd1xSDK aFd1xSDKValueOf = valueOf(context);
        AFg1qSDK aFg1qSDKD = AFInAppEventType().d();
        AFd1sSDK level = AFInAppEventType().getLevel();
        boolean zValueOf = aFa1pSDK.valueOf();
        Map<String, Object> map = aFa1pSDK.AFKeystoreWrapper;
        AFb1tSDK.valueOf(context, map);
        Boolean bool = AFb1tSDK.AFInAppEventParameterName;
        if (bool != null) {
            if ((!bool.booleanValue() ? 'H' : 'L') == 'H') {
                AFInAppEventType(map).put("ad_ids_disabled", Boolean.TRUE);
            }
        }
        long time = new Date().getTime();
        boolean z = false;
        Object[] objArr = new Object[1];
        a("咄\ue195哥㢗Ԛ蕨\uf1fe⢿욁\u16ff捐암瀨梇훴埃", View.resolveSizeAndState(0, 0, 0) + 1, objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (isStopped()) {
                AFLogger.afInfoLog("Reporting has been stopped");
                i = afRDLog + 7;
                afErrorLog = i % 128;
            } else {
                StringBuilder sb = new StringBuilder("******* sendTrackingWithEvent: ");
                sb.append(!(zValueOf) ? aFa1pSDK.AFLogger : "Launch");
                AFLogger.afInfoLog(sb.toString());
                i = afErrorLog + 51;
                afRDLog = i % 128;
            }
            int i4 = i % 2;
            AFLogger(context);
            aFg1qSDKD.AFInAppEventParameterName(aFa1pSDK);
            aFg1qSDKD.AFKeystoreWrapper(map, isPreInstalledApp(context), new Function0() { // from class: com.appsflyer.internal.AFb1vSDK$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f$0.d(context);
                }
            });
            if (zValueOf) {
                aFg1qSDKD.valueOf(map);
                level.values = null;
            }
            aFg1qSDKD.AFKeystoreWrapper(map);
            int iAFInAppEventType = AFInAppEventType(aFd1xSDKValueOf, zValueOf);
            if ((aFa1pSDK.AFLogger != null ? '=' : 'L') == '=') {
                z = true;
            }
            int iAFInAppEventParameterName = AFInAppEventParameterName(aFd1xSDKValueOf, z);
            if ((zValueOf ? (char) 1 : (char) 17) != 17 && iAFInAppEventType == 1) {
                int i5 = afRDLog + 89;
                afErrorLog = i5 % 128;
                int i6 = i5 % 2;
                AppsFlyerProperties.getInstance().AFInAppEventType = true;
            }
            aFg1qSDKD.valueOf(map, iAFInAppEventType, iAFInAppEventParameterName);
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getLocalizedMessage(), th, true);
        }
        return map;
    }

    private static void AFLogger(Context context) {
        try {
            List listAsList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
            if (!listAsList.contains("android.permission.INTERNET")) {
                AFLogger.INSTANCE.w(AFg1hSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
            }
            if (!listAsList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                int i = afErrorLog + 33;
                afRDLog = i % 128;
                if (i % 2 != 0) {
                    AFLogger.INSTANCE.w(AFg1hSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                AFLogger.INSTANCE.w(AFg1hSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
            }
            if (!(Build.VERSION.SDK_INT <= 32) && !listAsList.contains("com.google.android.gms.permission.AD_ID")) {
                AFLogger.INSTANCE.w(AFg1hSDK.GENERAL, "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                int i2 = afRDLog + 125;
                afErrorLog = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = afRDLog + 91;
            afErrorLog = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 16 / 0;
            }
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1hSDK.GENERAL, "Exception while validation permissions. ", e);
        }
    }

    public static Map<String, Object> AFInAppEventType(Map<String, Object> map) {
        int i = afErrorLog + 103;
        afRDLog = i % 128;
        int i2 = i % 2;
        if ((map.containsKey(Constants.REFERRER_API_META) ? 'D' : (char) 7) == 'D') {
            int i3 = afRDLog + 79;
            afErrorLog = i3 % 128;
            int i4 = i3 % 2;
            return (Map) map.get(Constants.REFERRER_API_META);
        }
        HashMap map2 = new HashMap();
        map.put(Constants.REFERRER_API_META, map2);
        int i5 = afErrorLog + 5;
        afRDLog = i5 % 128;
        int i6 = i5 % 2;
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[Catch: all -> 0x006b, PHI: r0
  0x0045: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v6 java.lang.String) binds: [B:25:0x0043, B:22:0x003c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x006b, blocks: (B:10:0x0013, B:18:0x0030, B:26:0x0045, B:24:0x003f), top: B:31:0x0013 }] */
    private static String values(Activity activity) {
        String string = null;
        if (activity != null) {
            Intent intent = activity.getIntent();
            if ((intent != null ? (char) 23 : 'M') == 23) {
                try {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        int i = afRDLog + 27;
                        afErrorLog = i % 128;
                        if ((i % 2 == 0 ? '@' : '2') != '2') {
                            string = extras.getString("af");
                            boolean z = false;
                            int i2 = 42 / 0;
                            if (string == null) {
                                z = true;
                            }
                            if (!z) {
                                AFLogger.INSTANCE.w(AFg1hSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(String.valueOf(string)));
                                extras.remove("af");
                                activity.setIntent(intent.putExtras(extras));
                            }
                        } else {
                            string = extras.getString("af");
                            if (string != null) {
                                AFLogger.INSTANCE.w(AFg1hSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(String.valueOf(string)));
                                extras.remove("af");
                                activity.setIntent(intent.putExtras(extras));
                            }
                        }
                    }
                    int i3 = afErrorLog + 81;
                    afRDLog = i3 % 128;
                    int i4 = i3 % 2;
                } catch (Throwable th) {
                    AFLogger.INSTANCE.e(AFg1hSDK.ENGAGEMENT, th.getMessage(), th);
                }
            }
        }
        return string;
    }

    private static int values(AFd1xSDK aFd1xSDK) {
        int i = afRDLog + 77;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
        }
        int iValueOf = valueOf(aFd1xSDK, "appsFlyerAdRevenueCount", true);
        int i2 = afRDLog + 125;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
        return iValueOf;
    }

    private static int AFKeystoreWrapper(AFd1xSDK aFd1xSDK) {
        int i = afRDLog + 21;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
        }
        return valueOf(aFd1xSDK, "appsFlyerAdImpressionCount", true);
    }

    public final void values(Context context, AFc1oSDK aFc1oSDK, Uri uri, Uri uri2) {
        AFInAppEventType(context);
        if (!aFc1oSDK.AFInAppEventParameterName("af_deeplink")) {
            String strValueOf = valueOf(uri.toString());
            AFc1jSDK aFc1jSDKAfErrorLog = AFInAppEventType().afErrorLog();
            if (aFc1jSDKAfErrorLog.values != null && aFc1jSDKAfErrorLog.AFInAppEventParameterName != null) {
                if ((strValueOf.contains(aFc1jSDKAfErrorLog.values) ? 'R' : '!') == 'R') {
                    Uri.Builder builderBuildUpon = Uri.parse(strValueOf).buildUpon();
                    Uri.Builder builderBuildUpon2 = Uri.EMPTY.buildUpon();
                    Iterator<Map.Entry<String, String>> it = aFc1jSDKAfErrorLog.AFInAppEventParameterName.entrySet().iterator();
                    while (true) {
                        if (!(it.hasNext())) {
                            break;
                        }
                        int i = afErrorLog + 115;
                        afRDLog = i % 128;
                        int i2 = i % 2;
                        Map.Entry<String, String> next = it.next();
                        builderBuildUpon.appendQueryParameter(next.getKey(), next.getValue());
                        builderBuildUpon2.appendQueryParameter(next.getKey(), next.getValue());
                    }
                    strValueOf = builderBuildUpon.build().toString();
                    String encodedQuery = builderBuildUpon2.build().getEncodedQuery();
                    Intrinsics.checkNotNullParameter("appended_query_params", "");
                    aFc1oSDK.AFKeystoreWrapper.put("appended_query_params", encodedQuery);
                    AFc1kSDK aFc1kSDK = aFc1oSDK.values;
                    if (aFc1kSDK != null) {
                        aFc1kSDK.valueOf(aFc1oSDK.AFKeystoreWrapper);
                    }
                }
            }
            Intrinsics.checkNotNullParameter("af_deeplink", "");
            aFc1oSDK.AFKeystoreWrapper.put("af_deeplink", strValueOf);
            AFc1kSDK aFc1kSDK2 = aFc1oSDK.values;
            if ((aFc1kSDK2 != null ? 'J' : '4') == 'J') {
                aFc1kSDK2.valueOf(aFc1oSDK.AFKeystoreWrapper);
                int i3 = afRDLog + 111;
                afErrorLog = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        HashMap map = new HashMap();
        map.put("link", uri.toString());
        if (uri2 != null) {
            map.put("original_link", uri2.toString());
        }
        AFb1qSDK.AFInAppEventParameterName(context, map, uri);
        AFf1mSDK aFf1mSDK = new AFf1mSDK(AFInAppEventType(), UUID.randomUUID(), uri);
        if (!(!aFf1mSDK.afInfoLog())) {
            int i5 = afRDLog + 53;
            afErrorLog = i5 % 128;
            if (i5 % 2 == 0) {
                Boolean bool = Boolean.TRUE;
                Intrinsics.checkNotNullParameter("isBrandedDomain", "");
                aFc1oSDK.AFKeystoreWrapper.put("isBrandedDomain", bool);
                AFc1kSDK aFc1kSDK3 = aFc1oSDK.values;
                throw null;
            }
            Boolean bool2 = Boolean.TRUE;
            Intrinsics.checkNotNullParameter("isBrandedDomain", "");
            aFc1oSDK.AFKeystoreWrapper.put("isBrandedDomain", bool2);
            AFc1kSDK aFc1kSDK4 = aFc1oSDK.values;
            if (aFc1kSDK4 != null) {
                aFc1kSDK4.valueOf(aFc1oSDK.AFKeystoreWrapper);
            } else {
                int i6 = afErrorLog + 13;
                afRDLog = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        if (!aFf1mSDK.w()) {
            AFInAppEventType().afErrorLog().AFKeystoreWrapper(map);
            return;
        }
        aFf1mSDK.registerClient = valueOf(map);
        AFe1dSDK aFe1dSDKW = AFInAppEventType().w();
        aFe1dSDKW.values.execute(aFe1dSDKW.new AnonymousClass4(aFf1mSDK));
    }

    private static String valueOf(String str) {
        Object obj = null;
        if (str == null) {
            int i = afErrorLog + 67;
            afRDLog = i % 128;
            int i2 = i % 2;
            return null;
        }
        if (!str.matches("fb\\d*?://authorize.*")) {
            return str;
        }
        int i3 = afRDLog + 67;
        afErrorLog = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
            if ((str.contains("access_token") ? (char) 16 : 'Q') == 'Q') {
                return str;
            }
        } else if (!str.contains("access_token")) {
            return str;
        }
        String strAFKeystoreWrapper = AFKeystoreWrapper(str);
        if (strAFKeystoreWrapper.length() == 0) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        if (strAFKeystoreWrapper.contains("&")) {
            arrayList = new ArrayList(Arrays.asList(strAFKeystoreWrapper.split("&")));
        } else {
            arrayList.add(strAFKeystoreWrapper);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (true) {
            if ((it.hasNext() ? (char) 16 : 'Q') == 'Q') {
                return str.replace(strAFKeystoreWrapper, sb.toString());
            }
            int i5 = afErrorLog + 65;
            afRDLog = i5 % 128;
            if (i5 % 2 != 0) {
                ((String) it.next()).contains("access_token");
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            String str2 = (String) it.next();
            if (str2.contains("access_token")) {
                it.remove();
            } else {
                if ((sb.length() != 0 ? '\b' : '^') != '^') {
                    int i6 = afRDLog + 81;
                    afErrorLog = i6 % 128;
                    int i7 = i6 % 2;
                    sb.append("&");
                } else if (!str2.startsWith("?")) {
                    sb.append("?");
                    int i8 = afErrorLog + 81;
                    afRDLog = i8 % 128;
                    int i9 = i8 % 2;
                }
                sb.append(str2);
            }
        }
    }

    private static String AFKeystoreWrapper(String str) {
        int iIndexOf = str.indexOf(63);
        if ((iIndexOf == -1 ? (char) 22 : '2') != 22) {
            String strSubstring = str.substring(iIndexOf);
            int i = afRDLog + 11;
            afErrorLog = i % 128;
            if ((i % 2 == 0 ? '0' : (char) 26) != '0') {
                return strSubstring;
            }
            throw null;
        }
        int i2 = afRDLog;
        int i3 = i2 + 91;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 61;
        afErrorLog = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    private AFf1mSDK.AFa1vSDK valueOf(final Map<String, String> map) {
        AFf1mSDK.AFa1vSDK aFa1vSDK = new AFf1mSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFb1vSDK.3
            @Override // com.appsflyer.internal.AFf1mSDK.AFa1vSDK
            public final void AFInAppEventType(String str) {
                AFb1vSDK.this.AFInAppEventType().afErrorLog().values(str, DeepLinkResult.Error.NETWORK);
            }

            @Override // com.appsflyer.internal.AFf1mSDK.AFa1vSDK
            public final void AFInAppEventType(Map<String, String> map2) {
                for (String str : map2.keySet()) {
                    map.put(str, map2.get(str));
                }
                AFb1vSDK.this.AFInAppEventType().afErrorLog().AFKeystoreWrapper(map);
            }
        };
        int i = afRDLog + 69;
        afErrorLog = i % 128;
        int i2 = i % 2;
        return aFa1vSDK;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (com.google.android.gms.common.GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(r4) == 0) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004b -> B:26:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean values(android.content.Context r4) {
        /*
            int r0 = com.appsflyer.internal.AFb1vSDK.afErrorLog
            int r0 = r0 + 7
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1vSDK.afRDLog = r1
            int r0 = r0 % 2
            r1 = 14
            if (r0 == 0) goto L11
            r0 = 85
            goto L13
        L11:
            r0 = 14
        L13:
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L2a
            com.google.android.gms.common.GoogleApiAvailability r0 = com.google.android.gms.common.GoogleApiAvailability.getInstance()     // Catch: java.lang.Throwable -> L4a
            int r0 = r0.isGooglePlayServicesAvailable(r4)     // Catch: java.lang.Throwable -> L4a
            r1 = 59
            int r1 = r1 / r3
            if (r0 != 0) goto L26
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            if (r0 == 0) goto L3f
            goto L34
        L2a:
            com.google.android.gms.common.GoogleApiAvailability r0 = com.google.android.gms.common.GoogleApiAvailability.getInstance()     // Catch: java.lang.Throwable -> L4a
            int r0 = r0.isGooglePlayServicesAvailable(r4)     // Catch: java.lang.Throwable -> L4a
            if (r0 != 0) goto L3f
        L34:
            int r4 = com.appsflyer.internal.AFb1vSDK.afRDLog
            int r4 = r4 + 23
            int r0 = r4 % 128
            com.appsflyer.internal.AFb1vSDK.afErrorLog = r0
            int r4 = r4 % 2
            return r2
        L3f:
            int r0 = com.appsflyer.internal.AFb1vSDK.afErrorLog
            int r0 = r0 + 79
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1vSDK.afRDLog = r1
            int r0 = r0 % 2
            goto L50
        L4a:
            r0 = move-exception
            java.lang.String r1 = "WARNING:  Google play services is unavailable. "
            com.appsflyer.AFLogger.afErrorLog(r1, r0)
        L50:
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5a
            java.lang.String r0 = "com.google.android.gms"
            r4.getPackageInfo(r0, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5a
            return r2
        L5a:
            r4 = move-exception
            com.appsflyer.AFLogger r0 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1hSDK r1 = com.appsflyer.internal.AFg1hSDK.GENERAL
            java.lang.String r2 = "WARNING:  Google Play Services is unavailable. "
            r0.e(r1, r2, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1vSDK.values(android.content.Context):boolean");
    }

    private String AFInAppEventType(Context context, String str) {
        if ((context == null ? (char) 5 : (char) 3) == 3) {
            AFInAppEventType(context);
            String strValues = AFInAppEventType().AFInAppEventType().values(str);
            int i = afErrorLog + 29;
            afRDLog = i % 128;
            if ((i % 2 != 0 ? (char) 23 : (char) 6) == 6) {
                return strValues;
            }
            int i2 = 57 / 0;
            return strValues;
        }
        int i3 = afErrorLog + 19;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[Catch: JSONException -> 0x001c, TRY_LEAVE, TryCatch #1 {JSONException -> 0x001c, blocks: (B:4:0x000e, B:10:0x002a, B:16:0x003a), top: B:34:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        char c;
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("pid", str);
                int i = afRDLog + 61;
                afErrorLog = i % 128;
                int i2 = i % 2;
                if (str2 != null) {
                    int i3 = afRDLog + 97;
                    afErrorLog = i3 % 128;
                    int i4 = i3 % 2;
                    jSONObject.put("c", str2);
                }
                if (str3 != null) {
                    c = 28;
                } else {
                    c = 'M';
                }
                if (c != 'M') {
                    jSONObject.put("af_siteid", str3);
                }
            } catch (JSONException e) {
                AFLogger.afErrorLog(e.getMessage(), e);
            }
        } else {
            if (str2 != null) {
                int i5 = afRDLog + 97;
                afErrorLog = i5 % 128;
                int i6 = i5 % 2;
                jSONObject.put("c", str2);
            }
            if (str3 != null) {
                c = 28;
            } else {
                c = 'M';
            }
            if (c != 'M') {
                jSONObject.put("af_siteid", str3);
            }
        }
        if (!jSONObject.has("pid")) {
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            return;
        }
        int i7 = afErrorLog + 25;
        afRDLog = i7 % 128;
        if (i7 % 2 == 0) {
            AFInAppEventType("preInstallName", jSONObject.toString());
        } else {
            AFInAppEventType("preInstallName", jSONObject.toString());
            int i8 = 6 / 0;
        }
    }

    private static void e(String str) {
        try {
            if ((new JSONObject(str).has("pid") ? '+' : '[') == '[') {
                AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
                return;
            }
            int i = afRDLog + 65;
            afErrorLog = i % 128;
            int i2 = i % 2;
            AFInAppEventType("preInstallName", str);
            int i3 = afRDLog + 21;
            afErrorLog = i3 % 128;
            if (i3 % 2 != 0) {
            } else {
                throw null;
            }
        } catch (JSONException e) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context context) {
        try {
            if (((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0 ? '@' : 'H') != 'H') {
                int i = afRDLog + 119;
                afErrorLog = i % 128;
                return (i % 2 == 0 ? '_' : Typography.less) != '_';
            }
        } catch (PackageManager.NameNotFoundException e) {
            AFLogger.afErrorLog("Could not check if app is pre installed", e);
        }
        int i2 = afRDLog + 9;
        afErrorLog = i2 % 128;
        if (i2 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static String AFInAppEventType(AFd1xSDK aFd1xSDK, String str) {
        Object obj = null;
        String strValueOf = aFd1xSDK.valueOf("CACHED_CHANNEL", (String) null);
        if ((strValueOf != null ? (char) 29 : '\n') != 29) {
            aFd1xSDK.values("CACHED_CHANNEL", str);
            return str;
        }
        int i = afErrorLog + 53;
        int i2 = i % 128;
        afRDLog = i2;
        int i3 = i % 2;
        int i4 = i2 + 29;
        afErrorLog = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return strValueOf;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        Object obj = null;
        try {
            String strAFKeystoreWrapper = new AFb1jSDK(context, AFInAppEventType()).AFKeystoreWrapper();
            int i = afRDLog + 89;
            afErrorLog = i % 128;
            if ((i % 2 == 0 ? '3' : Typography.amp) != '3') {
                return strAFKeystoreWrapper;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Could not collect facebook attribution id. ", th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    public static synchronized SharedPreferences AFInAppEventParameterName(Context context) {
        SharedPreferences sharedPreferences;
        int i = afErrorLog + 111;
        afRDLog = i % 128;
        int i2 = i % 2;
        if ((valueOf().w == null ? (char) 4 : 'Z') != 'Z') {
            int i3 = afErrorLog + 25;
            afRDLog = i3 % 128;
            ?? r1 = i3 % 2 != 0 ? 0 : 1;
            try {
                if (r1 != 1) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    valueOf().w = context.getApplicationContext().getSharedPreferences("appsflyer-data", 1);
                    r1 = threadPolicyAllowThreadDiskReads;
                } else {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                    valueOf().w = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    r1 = threadPolicyAllowThreadDiskReads2;
                }
                StrictMode.setThreadPolicy(r1);
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(r1);
                throw th;
            }
        }
        sharedPreferences = valueOf().w;
        int i4 = afRDLog + 83;
        afErrorLog = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferences;
    }

    public final AFd1xSDK valueOf(Context context) {
        int i = afRDLog + 67;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        AFd1xSDK aFd1xSDKAFKeystoreWrapper = AFInAppEventType().AFKeystoreWrapper();
        int i3 = afRDLog + 17;
        afErrorLog = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return aFd1xSDKAFKeystoreWrapper;
        }
        int i4 = 92 / 0;
        return aFd1xSDKAFKeystoreWrapper;
    }

    public static int AFInAppEventType(AFd1xSDK aFd1xSDK, boolean z) {
        int i = afErrorLog + 49;
        afRDLog = i % 128;
        int i2 = i % 2;
        int iValueOf = valueOf(aFd1xSDK, "appsFlyerCount", z);
        int i3 = afRDLog + 71;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
        return iValueOf;
    }

    private static int AFInAppEventParameterName(AFd1xSDK aFd1xSDK, boolean z) {
        int i = afErrorLog + 91;
        afRDLog = i % 128;
        if (!(i % 2 != 0)) {
            return valueOf(aFd1xSDK, "appsFlyerInAppEventCount", z);
        }
        valueOf(aFd1xSDK, "appsFlyerInAppEventCount", z);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[PHI: r0
  0x0028: PHI (r0v4 int) = (r0v3 int), (r0v7 int) binds: [B:13:0x0025, B:8:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    private static int valueOf(AFd1xSDK aFd1xSDK, String str, boolean z) {
        int iValueOf;
        int i = afRDLog + 63;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
            iValueOf = aFd1xSDK.valueOf(str, 0);
            if ((z ? '(' : 'K') != 'K') {
                iValueOf++;
                aFd1xSDK.AFInAppEventParameterName(str, iValueOf);
            }
        } else {
            iValueOf = aFd1xSDK.valueOf(str, 0);
            if (z) {
                iValueOf++;
                aFd1xSDK.AFInAppEventParameterName(str, iValueOf);
            }
        }
        int i2 = afErrorLog + 103;
        afRDLog = i2 % 128;
        if (i2 % 2 == 0) {
            return iValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAppsFlyerUID(Context context) {
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("getAppsFlyerUID", new String[0]);
        if ((context == null ? (char) 0 : 'V') == 'V') {
            AFInAppEventType(context);
            AFd1rSDK aFd1rSDKAFInAppEventType = AFInAppEventType().AFInAppEventType();
            String strValues = AFb1lSDK.values(aFd1rSDKAFInAppEventType.AFKeystoreWrapper, aFd1rSDKAFInAppEventType.AFInAppEventParameterName);
            int i = afRDLog + 9;
            afErrorLog = i % 128;
            int i2 = i % 2;
            return strValues;
        }
        int i3 = afErrorLog + 95;
        afRDLog = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        int i4 = 94 / 0;
        return null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        String string;
        AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
        String[] strArr = new String[6];
        strArr[0] = str;
        strArr[1] = str2;
        strArr[2] = str3;
        strArr[3] = str4;
        strArr[4] = str5;
        if (map == null) {
            int i = afErrorLog + 17;
            afRDLog = i % 128;
            if ((i % 2 != 0 ? '\r' : 'B') == '\r') {
                Object obj = null;
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            string = "";
        } else {
            string = map.toString();
        }
        strArr[5] = string;
        aFb1cSDKAfInfoLog.AFKeystoreWrapper("validateAndTrackInAppPurchase", strArr);
        if (!isStopped()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1hSDK aFg1hSDK = AFg1hSDK.PURCHASE_VALIDATION;
            StringBuilder sb = new StringBuilder("Validate in app called with parameters: ");
            sb.append(str3);
            sb.append(" ");
            sb.append(str4);
            sb.append(" ");
            sb.append(str5);
            aFLogger.i(aFg1hSDK, sb.toString());
        }
        if (str != null && str4 != null) {
            if (str2 != null) {
                int i2 = afErrorLog + 35;
                afRDLog = i2 % 128;
                int i3 = i2 % 2;
                if (str5 != null && str3 != null) {
                    new Thread(new AFa1cSDK(context.getApplicationContext(), AFInAppEventType().i().registerClient, AFInAppEventType().AFInAppEventType(), str, str2, str3, str4, str5, map)).start();
                    return;
                }
            }
        }
        AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = valueOf;
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
            int i4 = afRDLog + 117;
            afErrorLog = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 57 / 0;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        int i = afRDLog + 71;
        afErrorLog = i % 128;
        int i2 = i % 2;
        boolean zValueOf = AFInAppEventType().i().valueOf();
        int i3 = afErrorLog + 49;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 4 : '6') == '6') {
            return zValueOf;
        }
        int i4 = 89 / 0;
        return zValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #7 {all -> 0x00dd, blocks: (B:56:0x00d9, B:64:0x00ea), top: B:81:0x00d9 }] */
    @Deprecated
    public static String AFInAppEventType(HttpURLConnection httpURLConnection) {
        InputStreamReader inputStreamReader;
        char c;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        boolean z = true;
        try {
            try {
                InputStream errorStream = httpURLConnection.getErrorStream();
                if (errorStream == null) {
                    int i = afErrorLog + 75;
                    afRDLog = i % 128;
                    if (i % 2 != 0) {
                        errorStream = httpURLConnection.getInputStream();
                        int i2 = 29 / 0;
                    } else {
                        errorStream = httpURLConnection.getInputStream();
                    }
                }
                inputStreamReader = new InputStreamReader(errorStream, Charset.defaultCharset());
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    boolean z2 = false;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            int i3 = afErrorLog + 71;
                            afRDLog = i3 % 128;
                            int i4 = i3 % 2;
                            sb.append(z2 ? '\n' : "");
                            sb.append(line);
                            z2 = true;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            try {
                                StringBuilder sb2 = new StringBuilder("Could not read connection response from: ");
                                sb2.append(httpURLConnection.getURL().toString());
                                AFLogger.afErrorLog(sb2.toString(), th);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader == null) {
                                    z = false;
                                }
                                if (z) {
                                    inputStreamReader.close();
                                }
                            } catch (Throwable th2) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                        if (inputStreamReader != null) {
                                            c = '[';
                                        } else {
                                            c = '4';
                                        }
                                        if (c != '4') {
                                            inputStreamReader.close();
                                        }
                                    } catch (Throwable th3) {
                                        AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th3);
                                        throw th2;
                                    }
                                } else {
                                    if (inputStreamReader != null) {
                                        c = '[';
                                    } else {
                                        c = '4';
                                    }
                                    if (c != '4') {
                                        inputStreamReader.close();
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    bufferedReader2.close();
                    inputStreamReader.close();
                    int i5 = afRDLog + 17;
                    afErrorLog = i5 % 128;
                    int i6 = i5 % 2;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStreamReader = null;
            }
        } catch (Throwable th6) {
            AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th6);
        }
        String string = sb.toString();
        try {
            new JSONObject(string);
            return string;
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("error while parsing readServerResponse", e);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("string_response", string);
                return jSONObject.toString();
            } catch (JSONException e2) {
                AFLogger.afErrorLogForExcManagerOnly("RESPONSE_NOT_JSON error", e2);
                return new JSONObject().toString();
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(AFLogger.LogLevel logLevel) {
        boolean z;
        if (logLevel.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String() > AFLogger.LogLevel.NONE.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String()) {
            z = true;
        } else {
            int i = afRDLog + 101;
            afErrorLog = i % 128;
            int i2 = i % 2;
            z = false;
        }
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("log", String.valueOf(z));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String());
        if (!(z)) {
            int i3 = afErrorLog + 69;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            AFInAppEventType().AFVersionDeclaration().AFInAppEventType();
            int i5 = afRDLog + 97;
            afErrorLog = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        AFInAppEventType().AFVersionDeclaration().AFLogger();
        int i7 = afErrorLog + 59;
        afRDLog = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, String str2) {
        String strTrim;
        if ((!AFc1rSDK.AFKeystoreWrapper(str2) ? ')' : '\n') != '\n') {
            int i = afRDLog + 39;
            int i2 = i % 128;
            afErrorLog = i2;
            int i3 = i % 2;
            if ((str != null ? '`' : 'T') != '`') {
                strTrim = "";
            } else {
                int i4 = i2 + 47;
                afRDLog = i4 % 128;
                int i5 = i4 % 2;
                strTrim = str.trim();
            }
            AFe1jSDK.AFInAppEventParameterName(new AFe1gSDK(strTrim, str2.trim()));
            return;
        }
        AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        int i = afRDLog + 49;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? '0' : '?') == '?') {
            return AFInAppEventType().afVerboseLog().valueOf();
        }
        AFInAppEventType().afVerboseLog().valueOf();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        int i = afRDLog + 87;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? (char) 11 : '!') == '!') {
            return AFInAppEventType().afVerboseLog().AFInAppEventType();
        }
        AFInAppEventType().afVerboseLog().AFInAppEventType();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i) {
        int i2 = afErrorLog + 95;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        this.e = TimeUnit.SECONDS.toMillis(i);
        int i4 = afErrorLog + 81;
        afRDLog = i4 % 128;
        int i5 = i4 % 2;
    }

    private AFi1nSDK[] unregisterClient() {
        int i = afErrorLog + 1;
        afRDLog = i % 128;
        if (i % 2 == 0) {
            return AFInAppEventType().force().AFInAppEventType();
        }
        AFInAppEventType().force().AFInAppEventType();
        throw null;
    }

    class AFa1uSDK implements Runnable {
        private final AFa1pSDK valueOf;

        /* synthetic */ AFa1uSDK(AFb1vSDK aFb1vSDK, AFa1pSDK aFa1pSDK, byte b) {
            this(aFa1pSDK);
        }

        private AFa1uSDK(AFa1pSDK aFa1pSDK) {
            this.valueOf = aFa1pSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFb1vSDK.AFInAppEventParameterName(AFb1vSDK.this, this.valueOf);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(PluginInfo pluginInfo) {
        int i = afErrorLog + 43;
        afRDLog = i % 128;
        Object obj = null;
        if ((i % 2 != 0 ? '2' : (char) 31) != '2') {
            Objects.requireNonNull(pluginInfo);
            AFInAppEventType().afWarnLog().values(pluginInfo);
            int i2 = afErrorLog + 113;
            afRDLog = i2 % 128;
            if ((i2 % 2 != 0 ? '\b' : (char) 29) != '\b') {
                return;
            }
            obj.hashCode();
            throw null;
        }
        Objects.requireNonNull(pluginInfo);
        AFInAppEventType().afWarnLog().values(pluginInfo);
        throw null;
    }

    class AFa1tSDK implements AFe1eSDK {
        @Override // com.appsflyer.internal.AFe1eSDK
        public final void AFKeystoreWrapper(AFe1fSDK<?> aFe1fSDK) {
        }

        private AFa1tSDK() {
        }

        /* synthetic */ AFa1tSDK(AFb1vSDK aFb1vSDK, byte b) {
            this();
        }

        @Override // com.appsflyer.internal.AFe1eSDK
        public final void values(AFe1fSDK<?> aFe1fSDK) {
            if (aFe1fSDK instanceof AFf1kSDK) {
                AFb1vSDK.this.AFInAppEventType().unregisterClient().AFInAppEventParameterName(((AFf1pSDK) aFe1fSDK).registerClient.registerClient);
            }
        }

        @Override // com.appsflyer.internal.AFe1eSDK
        public final void AFKeystoreWrapper(AFe1fSDK<?> aFe1fSDK, AFe1cSDK aFe1cSDK) {
            JSONObject jSONObjectAFInAppEventType;
            AFg1uSDK aFg1uSDKAFInAppEventType;
            if (aFe1fSDK instanceof AFf1pSDK) {
                AFf1pSDK aFf1pSDK = (AFf1pSDK) aFe1fSDK;
                boolean z = aFe1fSDK instanceof AFf1kSDK;
                if (z && values()) {
                    AFf1kSDK aFf1kSDK = (AFf1kSDK) aFe1fSDK;
                    boolean z2 = true;
                    if (aFf1kSDK.AFKeystoreWrapper != AFe1cSDK.SUCCESS && aFf1kSDK.values != 1) {
                        z2 = false;
                    }
                    if (z2) {
                        AFg1kSDK aFg1kSDK = new AFg1kSDK(aFf1kSDK, AFb1vSDK.this.AFInAppEventType().AFKeystoreWrapper());
                        AFe1dSDK aFe1dSDKW = AFb1vSDK.this.AFInAppEventType().w();
                        aFe1dSDKW.values.execute(aFe1dSDKW.new AnonymousClass4(aFg1kSDK));
                    }
                }
                if (aFe1cSDK == AFe1cSDK.SUCCESS) {
                    AFb1vSDK aFb1vSDK = AFb1vSDK.this;
                    aFb1vSDK.valueOf(AFb1vSDK.AFInAppEventParameterName(aFb1vSDK)).values("sentSuccessfully", "true");
                    if (!(aFe1fSDK instanceof AFf1jSDK) && (aFg1uSDKAFInAppEventType = new AFg1tSDK(AFb1vSDK.AFInAppEventParameterName(AFb1vSDK.this)).AFInAppEventType()) != null && aFg1uSDKAFInAppEventType.values()) {
                        String str = aFg1uSDKAFInAppEventType.values;
                        AFLogger.INSTANCE.d(AFg1hSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        AFg1tSDK.valueOf(str);
                    }
                    ResponseNetwork responseNetwork = aFf1pSDK.AFLogger;
                    if (responseNetwork != null && (jSONObjectAFInAppEventType = AFc1sSDK.AFInAppEventType((String) responseNetwork.getBody())) != null) {
                        AFb1vSDK.valueOf(AFb1vSDK.this, jSONObjectAFInAppEventType.optBoolean("send_background", false));
                    }
                    if (z) {
                        AFb1vSDK.valueOf(AFb1vSDK.this, System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(aFe1fSDK instanceof AFg1kSDK) || aFe1cSDK == AFe1cSDK.SUCCESS) {
                return;
            }
            AFg1oSDK aFg1oSDK = new AFg1oSDK(AFb1vSDK.this.AFInAppEventType());
            AFe1dSDK aFe1dSDKW2 = AFb1vSDK.this.AFInAppEventType().w();
            aFe1dSDKW2.values.execute(aFe1dSDKW2.new AnonymousClass4(aFg1oSDK));
        }

        private boolean values() {
            return AFb1vSDK.this.values != null;
        }
    }

    public final void AFInAppEventType(Context context) {
        int i = afErrorLog + 59;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'H' : (char) 15) != 15) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AFd1kSDK aFd1kSDK = this.force;
        if ((context != null ? (char) 26 : 'Z') != 'Z') {
            AFd1lSDK aFd1lSDK = aFd1kSDK.AFInAppEventParameterName;
            if (context != null) {
                aFd1lSDK.AFInAppEventParameterName = context.getApplicationContext();
            }
        }
        int i2 = afRDLog + 87;
        afErrorLog = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040 A[PHI: r5
  0x0040: PHI (r5v3 com.appsflyer.PurchaseHandler) = (r5v2 com.appsflyer.PurchaseHandler), (r5v12 com.appsflyer.PurchaseHandler) binds: [B:12:0x003e, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        PurchaseHandler purchaseHandlerRegisterClient;
        int i = afRDLog + 7;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
            AFInAppEventType(context);
            purchaseHandlerRegisterClient = AFInAppEventType().registerClient();
            String[] strArr = new String[0];
            strArr[1] = "subscriptions";
            if (purchaseHandlerRegisterClient.valueOf(map, purchaseValidationCallback, strArr)) {
                AFf1xSDK aFf1xSDK = new AFf1xSDK(map, purchaseValidationCallback, purchaseHandlerRegisterClient.valueOf);
                AFe1dSDK aFe1dSDK = purchaseHandlerRegisterClient.AFKeystoreWrapper;
                aFe1dSDK.values.execute(aFe1dSDK.new AnonymousClass4(aFf1xSDK));
                int i2 = afRDLog + 81;
                afErrorLog = i2 % 128;
                int i3 = i2 % 2;
            }
        } else {
            AFInAppEventType(context);
            purchaseHandlerRegisterClient = AFInAppEventType().registerClient();
            if (purchaseHandlerRegisterClient.valueOf(map, purchaseValidationCallback, "subscriptions")) {
                AFf1xSDK aFf1xSDK2 = new AFf1xSDK(map, purchaseValidationCallback, purchaseHandlerRegisterClient.valueOf);
                AFe1dSDK aFe1dSDK2 = purchaseHandlerRegisterClient.AFKeystoreWrapper;
                aFe1dSDK2.values.execute(aFe1dSDK2.new AnonymousClass4(aFf1xSDK2));
                int i4 = afRDLog + 81;
                afErrorLog = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        int i6 = afErrorLog + 99;
        afRDLog = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        int i = afErrorLog + 59;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        PurchaseHandler purchaseHandlerRegisterClient = AFInAppEventType().registerClient();
        if (purchaseHandlerRegisterClient.valueOf(map, purchaseValidationCallback, "purchases")) {
            AFf1rSDK aFf1rSDK = new AFf1rSDK(map, purchaseValidationCallback, purchaseHandlerRegisterClient.valueOf);
            AFe1dSDK aFe1dSDK = purchaseHandlerRegisterClient.AFKeystoreWrapper;
            aFe1dSDK.values.execute(aFe1dSDK.new AnonymousClass4(aFf1rSDK));
            int i3 = afErrorLog + 23;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = afRDLog + 85;
        afErrorLog = i5 % 128;
        if (i5 % 2 != 0) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener, long j) {
        int i = afErrorLog + 35;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afErrorLog().valueOf = deepLinkListener;
        AFInAppEventType().afErrorLog().AFLogger = j;
        int i3 = afRDLog + 113;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(String str, Map<String, Object> map) {
        String strConcat;
        int i = afRDLog + 25;
        afErrorLog = i % 128;
        if (i % 2 == 0) {
            AFc1bSDK aFc1bSDK = AFInAppEventType().getLevel().AFInAppEventType;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AFd1sSDK level = AFInAppEventType().getLevel();
        if (level.AFInAppEventType == null) {
            level.AFInAppEventType = new AFc1bSDK();
        }
        AFc1bSDK aFc1bSDK2 = level.AFInAppEventType;
        if (str != null) {
            int i2 = afRDLog + 21;
            afErrorLog = i2 % 128;
            int i3 = i2 % 2;
            if (!str.isEmpty()) {
                if ((map != null ? 'N' : 'V') == 'V' || map.isEmpty()) {
                    if (!(aFc1bSDK2.values.remove(str) == null)) {
                        strConcat = "Cleared partner data for ".concat(String.valueOf(str));
                    } else {
                        int i4 = afErrorLog + 101;
                        afRDLog = i4 % 128;
                        int i5 = i4 % 2;
                        strConcat = "Partner data is missing or `null`";
                    }
                    AFLogger.afWarnLog(strConcat);
                    return;
                }
                StringBuilder sb = new StringBuilder("Setting partner data for ");
                sb.append(str);
                sb.append(": ");
                sb.append(map);
                AFLogger.afDebugLog(sb.toString());
                int length = new JSONObject(map).toString().length();
                if (length <= 1000) {
                    aFc1bSDK2.values.put(str, map);
                    aFc1bSDK2.AFKeystoreWrapper.remove(str);
                    return;
                } else {
                    AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
                    HashMap map2 = new HashMap();
                    map2.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "limit exceeded: ".concat(String.valueOf(length)));
                    aFc1bSDK2.AFKeystoreWrapper.put(str, map2);
                    return;
                }
            }
        }
        AFLogger.afWarnLog("Partner ID is missing or `null`");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        int i = afRDLog + 47;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setImeiData", str);
        AFInAppEventType().i().unregisterClient = str;
        int i3 = afRDLog + 75;
        afErrorLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        int i = afRDLog + 121;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().afInfoLog().AFKeystoreWrapper("setAndroidIdData", str);
        AFInAppEventType().getLevel().valueOf = str;
        int i3 = afErrorLog + 25;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        int i = afErrorLog + 9;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        AFc1jSDK aFc1jSDKAfErrorLog = AFInAppEventType().afErrorLog();
        aFc1jSDKAfErrorLog.d.clear();
        aFc1jSDKAfErrorLog.d.addAll(Arrays.asList(strArr));
        int i3 = afErrorLog + 23;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        String str;
        int i = afErrorLog + 77;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'G' : 'V') != 'V') {
            Object[] objArr = new Object[0];
            objArr[0] = Arrays.toString(strArr);
            str = String.format("setOneLinkCustomDomain %s", objArr);
        } else {
            str = String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr));
        }
        AFLogger.afDebugLog(str);
        AFInAppEventType().afErrorLog().unregisterClient = strArr;
        int i2 = afErrorLog + 101;
        afRDLog = i2 % 128;
        if (i2 % 2 == 0) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i = afErrorLog + 97;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType().getLevel().AFInAppEventParameterName = AFb1mSDK.AFInAppEventType(str);
        int i3 = afErrorLog + 43;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap map2 = map == null ? null : new HashMap(map);
        AFInAppEventType(context);
        AFh1uSDK aFh1uSDK = new AFh1uSDK();
        aFh1uSDK.AFLogger = str;
        aFh1uSDK.valueOf = appsFlyerRequestListener;
        if (map2 != null && map2.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap map3 = new HashMap();
            Object obj = map2.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap map4 = new HashMap();
                map4.put("x", Float.valueOf(motionEvent.getX()));
                map4.put("y", Float.valueOf(motionEvent.getY()));
                map3.put("loc", map4);
                map3.put("pf", Float.valueOf(motionEvent.getPressure()));
                map3.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                map3.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.w(AFg1hSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> mapSingletonMap = Collections.singletonMap("tch_data", map3);
            map2.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1uSDK.AFInAppEventType(mapSingletonMap);
        }
        aFh1uSDK.AFInAppEventParameterName = map2;
        AFb1cSDK aFb1cSDKAfInfoLog = AFInAppEventType().afInfoLog();
        String[] strArr = new String[2];
        strArr[0] = str;
        strArr[1] = new JSONObject(aFh1uSDK.AFInAppEventParameterName == null ? new HashMap() : aFh1uSDK.AFInAppEventParameterName).toString();
        aFb1cSDKAfInfoLog.AFKeystoreWrapper("logEvent", strArr);
        if (str == null) {
            AFKeystoreWrapper(context, AFh1ySDK.logEvent);
        }
        AFInAppEventType(aFh1uSDK, e(context));
    }

    private static void AFInAppEventParameterName(AFa1pSDK aFa1pSDK, AFh1zSDK aFh1zSDK) {
        int i = afRDLog + 35;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? 'U' : '/') == 'U') {
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        } else if (aFh1zSDK != null) {
            aFa1pSDK.AFInAppEventType = aFh1zSDK.values;
            aFa1pSDK.d = aFh1zSDK.AFKeystoreWrapper;
            int i2 = afErrorLog + 5;
            afRDLog = i2 % 128;
            int i3 = i2 % 2;
        }
    }

    private void AFInAppEventType(AFa1pSDK aFa1pSDK) {
        boolean z;
        byte b = 0;
        if (aFa1pSDK.AFLogger == null) {
            int i = afErrorLog;
            int i2 = i + 101;
            afRDLog = i2 % 128;
            z = i2 % 2 == 0;
            int i3 = i + 85;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
        } else {
            z = false;
        }
        if (!(!values())) {
            AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
            return;
        }
        if (z) {
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                int i5 = afRDLog + 57;
                afErrorLog = i5 % 128;
                int i6 = i5 % 2;
                if (AFLogger()) {
                    AppsFlyerRequestListener appsFlyerRequestListener = aFa1pSDK.valueOf;
                    if ((appsFlyerRequestListener != null ? '7' : '8') == '7') {
                        appsFlyerRequestListener.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
                    }
                    int i7 = afRDLog + 35;
                    afErrorLog = i7 % 128;
                    int i8 = i7 % 2;
                    return;
                }
            } else {
                AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
            }
            this.unregisterClient = System.currentTimeMillis();
        }
        AFi1bSDK.AFInAppEventType(AFInAppEventType().valueOf(), new AFa1uSDK(this, aFa1pSDK, b), 0L, TimeUnit.MILLISECONDS);
    }

    private void e() {
        int i = afRDLog + 3;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? (char) 28 : (char) 14) != 14) {
            AFf1vSDK.unregisterClient();
            throw null;
        }
        if (!AFf1vSDK.unregisterClient()) {
            AFd1nSDK aFd1nSDKAFInAppEventType = AFInAppEventType();
            AFe1dSDK aFe1dSDKW = aFd1nSDKAFInAppEventType.w();
            aFe1dSDKW.values.execute(aFe1dSDKW.new AnonymousClass4(new AFf1vSDK(aFd1nSDKAFInAppEventType)));
        } else {
            int i2 = afErrorLog + 55;
            afRDLog = i2 % 128;
            if (i2 % 2 == 0) {
            } else {
                throw null;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setConsentData(AppsFlyerConsent appsFlyerConsent) {
        int i = afRDLog + 9;
        afErrorLog = i % 128;
        if (!(i % 2 == 0)) {
            Objects.requireNonNull(appsFlyerConsent);
            AFInAppEventType().getLevel().registerClient = appsFlyerConsent;
        } else {
            Objects.requireNonNull(appsFlyerConsent);
            AFInAppEventType().getLevel().registerClient = appsFlyerConsent;
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    public /* synthetic */ void AFInAppEventType(Context context, Intent intent) {
        Uri data;
        boolean z;
        int i = afErrorLog + 103;
        afRDLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        AFc1jSDK aFc1jSDKAfErrorLog = AFInAppEventType().afErrorLog();
        AFd1xSDK aFd1xSDKAFKeystoreWrapper = AFInAppEventType().AFKeystoreWrapper();
        if (intent != null) {
            int i3 = afRDLog + 7;
            afErrorLog = i3 % 128;
            if ((i3 % 2 == 0 ? '\\' : '.') != '.') {
                int i4 = 97 / 0;
                if (("android.intent.action.VIEW".equals(intent.getAction()) ? 'a' : (char) 27) != 'a') {
                    data = null;
                } else {
                    data = intent.getData();
                    int i5 = afErrorLog + 53;
                    afRDLog = i5 % 128;
                    int i6 = i5 % 2;
                }
            } else if ("android.intent.action.VIEW".equals(intent.getAction())) {
                data = intent.getData();
                int i7 = afErrorLog + 53;
                afRDLog = i7 % 128;
                int i8 = i7 % 2;
            } else {
                data = null;
            }
        } else {
            data = null;
        }
        if (data == null) {
            z = false;
        } else {
            if ((!data.toString().isEmpty() ? '[' : (char) 2) != 2) {
                int i9 = afRDLog + 11;
                afErrorLog = i9 % 128;
                int i10 = i9 % 2;
                z = true;
            } else {
                z = false;
            }
        }
        if (aFd1xSDKAFKeystoreWrapper.valueOf("ddl_sent")) {
            if ((!z ? (char) 6 : (char) 28) != 28) {
                aFc1jSDKAfErrorLog.values("No direct deep link", null);
                return;
            }
        }
        aFc1jSDKAfErrorLog.AFInAppEventType(AFc1oSDK.values(aFc1jSDKAfErrorLog.e.AppsFlyer2dXConversionCallback()), intent, context);
        int i11 = afErrorLog + 83;
        afRDLog = i11 % 128;
        int i12 = i11 % 2;
    }

    private static void a(String str, int i, Object[] objArr) {
        Object charArray = str;
        if (str != null) {
            int i2 = $10 + 57;
            $11 = i2 % 128;
            if ((i2 % 2 == 0 ? 'C' : '\\') != '\\') {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        }
        AFj1oSDK aFj1oSDK = new AFj1oSDK();
        char[] cArrValues = AFj1oSDK.values(afWarnLog ^ 8631014522124598290L, (char[]) charArray, i);
        aFj1oSDK.AFKeystoreWrapper = 4;
        while (true) {
            if (aFj1oSDK.AFKeystoreWrapper >= cArrValues.length) {
                objArr[0] = new String(cArrValues, 4, cArrValues.length - 4);
                return;
            }
            int i3 = $11 + 109;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            aFj1oSDK.AFInAppEventParameterName = aFj1oSDK.AFKeystoreWrapper - 4;
            cArrValues[aFj1oSDK.AFKeystoreWrapper] = (char) (((long) (cArrValues[aFj1oSDK.AFKeystoreWrapper] ^ cArrValues[aFj1oSDK.AFKeystoreWrapper % 4])) ^ (((long) aFj1oSDK.AFInAppEventParameterName) * (afWarnLog ^ 8631014522124598290L)));
            aFj1oSDK.AFKeystoreWrapper++;
        }
    }
}
