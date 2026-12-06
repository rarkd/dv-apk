package com.appsflyer.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import com.adjust.sdk.Constants;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1nSDK implements AFg1qSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long afErrorLog = 690806083636696051L;
    private static int afRDLog = 0;
    private static int afWarnLog = 1;
    private final AFb1zSDK AFInAppEventParameterName;
    private final AFi1fSDK AFInAppEventType;
    private final AFd1vSDK AFKeystoreWrapper;
    private final AFg1zSDK AFLogger;
    private final AFb1gSDK afInfoLog;
    private final Lazy afVerboseLog;
    private final AFg1bSDK d;
    private final AFd1xSDK e;
    private final Lazy force;
    private final AFd1lSDK i;
    private final AFh1gSDK registerClient;
    private final AFd1rSDK unregisterClient;
    private final AFd1sSDK v;
    private final Context valueOf;
    private final AFi1xSDK values;
    private final AFg1sSDK w;

    public AFg1nSDK(Context context, AFi1xSDK aFi1xSDK, AFd1vSDK aFd1vSDK, AFi1fSDK aFi1fSDK, AFb1zSDK aFb1zSDK, AFg1bSDK aFg1bSDK, AFd1xSDK aFd1xSDK, AFd1rSDK aFd1rSDK, AFh1gSDK aFh1gSDK, AFg1zSDK aFg1zSDK, AFb1gSDK aFb1gSDK, AFd1lSDK aFd1lSDK, AFg1sSDK aFg1sSDK, AFd1sSDK aFd1sSDK) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1xSDK, "");
        Intrinsics.checkNotNullParameter(aFd1vSDK, "");
        Intrinsics.checkNotNullParameter(aFi1fSDK, "");
        Intrinsics.checkNotNullParameter(aFb1zSDK, "");
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(aFd1xSDK, "");
        Intrinsics.checkNotNullParameter(aFd1rSDK, "");
        Intrinsics.checkNotNullParameter(aFh1gSDK, "");
        Intrinsics.checkNotNullParameter(aFg1zSDK, "");
        Intrinsics.checkNotNullParameter(aFb1gSDK, "");
        Intrinsics.checkNotNullParameter(aFd1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1sSDK, "");
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
        this.valueOf = context;
        this.values = aFi1xSDK;
        this.AFKeystoreWrapper = aFd1vSDK;
        this.AFInAppEventType = aFi1fSDK;
        this.AFInAppEventParameterName = aFb1zSDK;
        this.d = aFg1bSDK;
        this.e = aFd1xSDK;
        this.unregisterClient = aFd1rSDK;
        this.registerClient = aFh1gSDK;
        this.AFLogger = aFg1zSDK;
        this.afInfoLog = aFb1gSDK;
        this.i = aFd1lSDK;
        this.w = aFg1sSDK;
        this.v = aFd1sSDK;
        this.force = LazyKt.lazy(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1nSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.afVerboseLog = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1nSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private final AppsFlyerProperties AFInAppEventType() {
        int i = afRDLog + 15;
        afWarnLog = i % 128;
        int i2 = i % 2;
        AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) this.force.getValue();
        int i3 = afRDLog + 61;
        afWarnLog = i3 % 128;
        if ((i3 % 2 == 0 ? 'C' : 'G') == 'G') {
            return appsFlyerProperties;
        }
        int i4 = 53 / 0;
        return appsFlyerProperties;
    }

    private final SimpleDateFormat AFInAppEventParameterName() {
        int i = afRDLog + 47;
        afWarnLog = i % 128;
        int i2 = i % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.afVerboseLog.getValue();
        int i3 = afWarnLog + 37;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
        return simpleDateFormat;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[PHI: r0
  0x003d: PHI (r0v6 java.util.Map<java.lang.String, java.lang.Object>) = (r0v5 java.util.Map<java.lang.String, java.lang.Object>), (r0v10 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:19:0x003b, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[PHI: r0
  0x004e: PHI (r0v9 java.util.Map<java.lang.String, java.lang.Object>) = (r0v5 java.util.Map<java.lang.String, java.lang.Object>), (r0v10 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:19:0x003b, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFInAppEventParameterName(AFa1pSDK aFa1pSDK) {
        Map<String, Object> mapAFInAppEventType;
        int i = afWarnLog + 91;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '!' : (char) 23) != 23) {
            Intrinsics.checkNotNullParameter(aFa1pSDK, "");
            mapAFInAppEventType = aFa1pSDK.AFInAppEventType();
            int i2 = 59 / 0;
            if (!(aFa1pSDK.valueOf() ? false : true)) {
                Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
                values(mapAFInAppEventType, aFa1pSDK.e, this.v.AFInAppEventParameterName, this.v.AFInAppEventType);
            } else {
                Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
                String str = aFa1pSDK.AFLogger;
                Intrinsics.checkNotNullExpressionValue(str, "");
                AFInAppEventType(mapAFInAppEventType, str);
            }
        } else {
            Intrinsics.checkNotNullParameter(aFa1pSDK, "");
            mapAFInAppEventType = aFa1pSDK.AFInAppEventType();
            if (aFa1pSDK.valueOf()) {
                Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
                values(mapAFInAppEventType, aFa1pSDK.e, this.v.AFInAppEventParameterName, this.v.AFInAppEventType);
            } else {
                Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
                String str2 = aFa1pSDK.AFLogger;
                Intrinsics.checkNotNullExpressionValue(str2, "");
                AFInAppEventType(mapAFInAppEventType, str2);
            }
        }
        getLevel(mapAFInAppEventType);
        afVerboseLog(mapAFInAppEventType);
        afErrorLog(mapAFInAppEventType);
        afWarnLog(mapAFInAppEventType);
        AFVersionDeclaration(mapAFInAppEventType);
        AFKeystoreWrapper(mapAFInAppEventType, aFa1pSDK.valueOf());
        AFLogger$LogLevel(mapAFInAppEventType);
        afLogForce(mapAFInAppEventType);
        valueOf(mapAFInAppEventType, aFa1pSDK);
        mapAFInAppEventType.put("af_events_api", "1");
        int i3 = afRDLog + 73;
        afWarnLog = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFKeystoreWrapper(Map<String, Object> map, boolean z, Function0<String> function0) {
        int i = afWarnLog + 33;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'K' : '1') != 'K') {
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(function0, "");
            AFInAppEventParameterName(map);
            registerClient(map);
            afRDLog(map);
            AFInAppEventType(map, z);
            AFInAppEventParameterName(map, function0);
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(function0, "");
            AFInAppEventParameterName(map);
            registerClient(map);
            afRDLog(map);
            AFInAppEventType(map, z);
            AFInAppEventParameterName(map, function0);
            int i2 = 71 / 0;
        }
        int i3 = afRDLog + 5;
        afWarnLog = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void AFInAppEventParameterName(Map<String, Object> map) {
        try {
            long j = this.valueOf.getPackageManager().getPackageInfo(this.valueOf.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j)));
            int i = afRDLog + 61;
            afWarnLog = i % 128;
            if ((i % 2 == 0 ? '6' : 'G') != '6') {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e);
        }
    }

    private final void registerClient(Map<String, Object> map) {
        PackageInfo packageInfo;
        int i = afWarnLog + 93;
        afRDLog = i % 128;
        try {
            if (i % 2 != 0) {
                packageInfo = this.valueOf.getPackageManager().getPackageInfo(this.valueOf.getPackageName(), 1);
                if ((packageInfo.versionCode > this.e.valueOf("versionCode", 1) ? Typography.amp : '0') != '0') {
                    this.e.AFInAppEventParameterName("versionCode", packageInfo.versionCode);
                    int i2 = afRDLog + 29;
                    afWarnLog = i2 % 128;
                    int i3 = i2 % 2;
                }
            } else {
                packageInfo = this.valueOf.getPackageManager().getPackageInfo(this.valueOf.getPackageName(), 0);
                if (packageInfo.versionCode > this.e.valueOf("versionCode", 0)) {
                    this.e.AFInAppEventParameterName("versionCode", packageInfo.versionCode);
                    int i4 = afRDLog + 29;
                    afWarnLog = i4 % 128;
                    int i5 = i4 % 2;
                }
            }
            map.put("app_version_code", String.valueOf(packageInfo.versionCode));
            AFd1rSDK aFd1rSDK = this.unregisterClient;
            map.put("app_version_name", AFb1qSDK.AFKeystoreWrapper(aFd1rSDK.AFKeystoreWrapper.AFInAppEventParameterName, aFd1rSDK.AFKeystoreWrapper.AFInAppEventParameterName.getPackageName()));
            map.put("targetSDKver", Integer.valueOf(this.unregisterClient.AFKeystoreWrapper.AFInAppEventParameterName.getApplicationInfo().targetSdkVersion));
            long j = packageInfo.firstInstallTime;
            long j2 = packageInfo.lastUpdateTime;
            map.put("date1", AFInAppEventParameterName().format(new Date(j)));
            map.put("date2", AFInAppEventParameterName().format(new Date(j2)));
            Object[] objArr = new Object[1];
            a("ᯫᮍ搹蜬けற墜羁ꐛ⒘잻烓撍\ue53bؾ녮┆ꖨ䚷", 1 - Color.argb(0, 0, 0, 0), objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat simpleDateFormatAFInAppEventParameterName = AFInAppEventParameterName();
            Intrinsics.checkNotNullExpressionValue(simpleDateFormatAFInAppEventParameterName, "");
            map.put(strIntern, AFKeystoreWrapper(simpleDateFormatAFInAppEventParameterName));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void values(AFa1pSDK aFa1pSDK) {
        int i = afWarnLog + 9;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Map<String, Object> mapAFInAppEventType = aFa1pSDK.AFInAppEventType();
        Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
        AFInAppEventParameterName(mapAFInAppEventType, aFa1pSDK.valueOf());
        AFInAppEventType(aFa1pSDK);
        AFLogger(mapAFInAppEventType);
        afDebugLog(mapAFInAppEventType);
        values(mapAFInAppEventType);
        valueOf(mapAFInAppEventType, this.v.valueOf);
        afErrorLogForExcManagerOnly(mapAFInAppEventType);
        mapAFInAppEventType.put("cell", MapsKt.mapOf(TuplesKt.to("mcc", Integer.valueOf(this.valueOf.getResources().getConfiguration().mcc)), TuplesKt.to("mnc", Integer.valueOf(this.valueOf.getResources().getConfiguration().mnc))));
        mapAFInAppEventType.put("sig", values());
        mapAFInAppEventType.put("last_boot_time", Long.valueOf(valueOf()));
        mapAFInAppEventType.put("disk", registerClient());
        int i3 = afRDLog + 7;
        afWarnLog = i3 % 128;
        if ((i3 % 2 == 0 ? '^' : 'W') != '^') {
            return;
        }
        int i4 = 47 / 0;
    }

    private final void AFInAppEventType(AFa1pSDK aFa1pSDK) {
        int i = afRDLog + 67;
        afWarnLog = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            if (!aFa1pSDK.valueOf()) {
                try {
                    aFa1pSDK.AFInAppEventType().putAll(this.AFInAppEventType.AFKeystoreWrapper());
                    return;
                } catch (Exception e) {
                    AFLogger.afErrorLogForExcManagerOnly("error while getting sensors data", e);
                    StringBuilder sb = new StringBuilder("Unexpected exception from AFSensorManager: ");
                    sb.append(e.getMessage());
                    AFLogger.afRDLog(sb.toString());
                }
            }
            int i2 = afRDLog + 49;
            afWarnLog = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        aFa1pSDK.valueOf();
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFInAppEventType(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFInAppEventType().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = AFInAppEventType().getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb.append(string2);
                sb.append("' is not a legal value.");
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                AFLogger.afWarnLog(string3);
            }
            map.put(FirebaseAnalytics.Param.CURRENCY, string2);
        }
        String string4 = AFInAppEventType().getString(AppsFlyerProperties.IS_UPDATE);
        if (string4 != null) {
            map.put("isUpdate", string4);
        }
        String string5 = AFInAppEventType().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        Object obj = null;
        if (string5 != null) {
            int i = afRDLog + 53;
            afWarnLog = i % 128;
            if (i % 2 == 0) {
                map.put("customData", string5);
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            map.put("customData", string5);
        }
        String string6 = AFInAppEventType().getString(AppsFlyerProperties.APP_USER_ID);
        if ((string6 != null ? 'H' : 'T') == 'H') {
            map.put("appUserId", string6);
        }
        String string7 = AFInAppEventType().getString(AppsFlyerProperties.USER_EMAILS);
        if ((string7 != null ? '\n' : (char) 18) == '\n') {
            int i2 = afRDLog + 43;
            afWarnLog = i2 % 128;
            char c = i2 % 2 != 0 ? '(' : '+';
            map.put("user_emails", string7);
            if (c != '(') {
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AFc1aSDK aFc1aSDK = this.v.AFKeystoreWrapper;
        if ((aFc1aSDK != null ? '9' : ')') != ')') {
            int i3 = afRDLog + 91;
            afWarnLog = i3 % 128;
            int i4 = i3 % 2;
            String[] strArr = aFc1aSDK.AFKeystoreWrapper;
            if ((strArr != null ? '0' : (char) 7) != '0') {
                return;
            }
            int i5 = afRDLog + 13;
            afWarnLog = i5 % 128;
            if (i5 % 2 != 0) {
                map.put("sharing_filter", strArr);
            } else {
                map.put("sharing_filter", strArr);
                int i6 = 32 / 0;
            }
        }
    }

    private String values() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        int i = afWarnLog + 99;
        afRDLog = i % 128;
        int i2 = i % 2;
        String strAFInAppEventParameterName = AFb1qSDK.AFInAppEventParameterName(this.valueOf.getApplicationContext().getPackageManager(), this.valueOf.getApplicationContext().getPackageName());
        int i3 = afRDLog + 69;
        afWarnLog = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strAFInAppEventParameterName;
        }
        throw null;
    }

    private static long valueOf() {
        int i = afRDLog + 63;
        afWarnLog = i % 128;
        long jCurrentTimeMillis = !(i % 2 != 0) ? System.currentTimeMillis() + SystemClock.elapsedRealtime() : System.currentTimeMillis() - SystemClock.elapsedRealtime();
        int i2 = afRDLog + 37;
        afWarnLog = i2 % 128;
        int i3 = i2 % 2;
        return jCurrentTimeMillis;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final long AFKeystoreWrapper() {
        int i = afWarnLog + 57;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '1' : 'F') != '1') {
            return System.currentTimeMillis();
        }
        System.currentTimeMillis();
        throw null;
    }

    private static String registerClient() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        int i = afRDLog + 89;
        afWarnLog = i % 128;
        int i2 = i % 2;
        double dPow = Math.pow(2.0d, 20.0d);
        StringBuilder sb = new StringBuilder();
        sb.append((long) (availableBlocksLong / dPow));
        sb.append('/');
        sb.append((long) (blockCountLong / dPow));
        String string = sb.toString();
        int i3 = afWarnLog + 83;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    private void AFKeystoreWrapper(Map<String, Object> map, boolean z) {
        int i = afRDLog + 21;
        afWarnLog = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("platformextension", this.afInfoLog.AFInAppEventType());
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.afInfoLog.AFInAppEventType());
        if (z) {
            map.put("platform_extension_v2", this.values.AFInAppEventType());
        }
        int i2 = afRDLog + 11;
        afWarnLog = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    private void AFInAppEventParameterName(Map<String, Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "");
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", AFInAppEventType("ro.product.cpu.abi"));
        map2.put("cpu_abi2", AFInAppEventType("ro.product.cpu.abi2"));
        map2.put("arch", AFInAppEventType("os.arch"));
        map2.put("build_display_id", AFInAppEventType("ro.build.display.id"));
        if (z) {
            int i = afRDLog + 99;
            afWarnLog = i % 128;
            if (!(i % 2 != 0)) {
                unregisterClient(map2);
                if (this.unregisterClient.AFInAppEventParameterName.valueOf("appsFlyerCount", 0) <= 2) {
                    map2.putAll(this.AFInAppEventType.AFInAppEventType());
                    int i2 = afWarnLog + 125;
                    afRDLog = i2 % 128;
                    int i3 = i2 % 2;
                }
            } else {
                unregisterClient(map2);
                if ((this.unregisterClient.AFInAppEventParameterName.valueOf("appsFlyerCount", 0) <= 2 ? '!' : (char) 15) != 15) {
                    map2.putAll(this.AFInAppEventType.AFInAppEventType());
                    int i4 = afWarnLog + 125;
                    afRDLog = i4 % 128;
                    int i5 = i4 % 2;
                }
            }
        }
        map2.put("dim", this.AFInAppEventParameterName.AFKeystoreWrapper(this.valueOf));
        map.put("deviceData", map2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007b A[PHI: r1
  0x007b: PHI (r1v16 java.lang.String) = (r1v15 java.lang.String), (r1v18 java.lang.String) binds: [B:38:0x0079, B:33:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.internal.AFg1qSDK
    public final void values(Map<String, Object> map) {
        AFh1eSDK aFh1eSDKAFInAppEventParameterName;
        String str;
        Intrinsics.checkNotNullParameter(map, "");
        AFh1cSDK aFh1cSDK = this.registerClient.AFKeystoreWrapper;
        Object obj = null;
        if ((aFh1cSDK != null ? '3' : '9') != '9') {
            int i = afRDLog + 3;
            afWarnLog = i % 128;
            if (i % 2 == 0) {
                aFh1cSDK.AFInAppEventParameterName();
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aFh1eSDKAFInAppEventParameterName = aFh1cSDK.AFInAppEventParameterName();
        } else {
            aFh1eSDKAFInAppEventParameterName = null;
        }
        if (aFh1eSDKAFInAppEventParameterName != null) {
            map.put("network", aFh1eSDKAFInAppEventParameterName.values);
            map.put("ivc", Boolean.valueOf(aFh1eSDKAFInAppEventParameterName.AFInAppEventType()));
            if (!(!AFInAppEventType().getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false))) {
                return;
            }
            int i2 = afWarnLog + 31;
            afRDLog = i2 % 128;
            if (!(i2 % 2 == 0)) {
                str = aFh1eSDKAFInAppEventParameterName.AFKeystoreWrapper;
                int i3 = 60 / 0;
                if (str != null) {
                    map.put("operator", str);
                }
            } else {
                str = aFh1eSDKAFInAppEventParameterName.AFKeystoreWrapper;
                if (str != null) {
                    map.put("operator", str);
                }
            }
            String str2 = aFh1eSDKAFInAppEventParameterName.valueOf;
            if (str2 != null) {
                map.put("carrier", str2);
                int i4 = afRDLog + 11;
                afWarnLog = i4 % 128;
                if ((i4 % 2 == 0 ? 'N' : '\n') != 'N') {
                    return;
                }
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFKeystoreWrapper(Map<String, Object> map) {
        int i = afWarnLog + 117;
        afRDLog = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFInAppEventType().getString("advertiserId");
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        Intrinsics.checkNotNullParameter(map, "");
        boolean z = false;
        if (!(AFInAppEventType().getString("advertiserId") == null)) {
            return;
        }
        int i2 = afWarnLog + 83;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        AFb1tSDK.valueOf(this.valueOf, map);
        if (AFInAppEventType().getString("advertiserId") != null) {
            int i4 = afRDLog + 23;
            afWarnLog = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        }
        map.put("GAID_retry", String.valueOf(z));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void valueOf(Map<String, Object> map, int i, int i2) {
        boolean z;
        int i3 = afWarnLog + 19;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i));
        map.put("iaecounter", String.valueOf(i2));
        if ((!AFLogger() ? (char) 5 : 'Z') != 5) {
            z = false;
        } else {
            int i5 = afRDLog + 15;
            afWarnLog = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        }
        map.put("isFirstCall", String.valueOf(z));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void valueOf(Map<String, Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "");
        if (this.v.values == null) {
            return;
        }
        int i = afWarnLog + 57;
        afRDLog = i % 128;
        int i2 = i % 2;
        if (map.get("af_deeplink") == null) {
            JSONObject jSONObject = new JSONObject(this.v.values);
            jSONObject.put("isPush", "true");
            map.put("af_deeplink", jSONObject.toString());
        } else {
            int i3 = afWarnLog + 113;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    @Override // com.appsflyer.internal.AFg1qSDK
    public final void valueOf(AFa1pSDK aFa1pSDK) {
        boolean z;
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Map<String, Object> mapAFInAppEventType = aFa1pSDK.AFInAppEventType();
        Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
        mapAFInAppEventType.put("open_referrer", aFa1pSDK.AFInAppEventType);
        String str = aFa1pSDK.d;
        if (!(str == null)) {
            int i = afRDLog + 43;
            afWarnLog = i % 128;
            if (!(i % 2 == 0)) {
                if (StringsKt.isBlank(str)) {
                    int i2 = afWarnLog + 33;
                    afRDLog = i2 % 128;
                    int i3 = i2 % 2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                StringsKt.isBlank(str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } else {
            int i4 = afWarnLog + 33;
            afRDLog = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        }
        if (z ? false : true) {
            int i6 = afWarnLog + 83;
            afRDLog = i6 % 128;
            int i7 = i6 % 2;
            mapAFInAppEventType.put("af_web_referrer", aFa1pSDK.d);
        }
        int i8 = afRDLog + 35;
        afWarnLog = i8 % 128;
        int i9 = i8 % 2;
    }

    private final void unregisterClient(Map<String, Object> map) {
        AFd1vSDK.AFa1ySDK aFa1ySDKAFInAppEventParameterName = this.AFKeystoreWrapper.AFInAppEventParameterName(this.valueOf);
        float f = aFa1ySDKAFInAppEventParameterName.values;
        String str = aFa1ySDKAFInAppEventParameterName.AFKeystoreWrapper;
        map.put("btl", String.valueOf(f));
        if ((str != null ? '/' : (char) 21) == '/') {
            int i = afWarnLog + 13;
            afRDLog = i % 128;
            boolean z = i % 2 != 0;
            map.put("btch", str);
            if (z) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i2 = afRDLog + 39;
        afWarnLog = i2 % 128;
        int i3 = i2 % 2;
    }

    private void e(Map<String, Object> map) {
        int i = afRDLog + 87;
        afWarnLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFInAppEventType().getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = AFInAppEventType().getString(AppsFlyerProperties.ONELINK_VERSION);
        Object obj = null;
        if (string != null) {
            int i3 = afWarnLog + 121;
            afRDLog = i3 % 128;
            char c = i3 % 2 != 0 ? '=' : '@';
            map.put("onelink_id", string);
            if (c != '@') {
                throw null;
            }
        }
        if (string2 != null) {
            int i4 = afRDLog + 123;
            afWarnLog = i4 % 128;
            if ((i4 % 2 == 0 ? Typography.greater : '5') == '>') {
                map.put("onelink_ver", string2);
                obj.hashCode();
                throw null;
            }
            map.put("onelink_ver", string2);
        }
        int i5 = afRDLog + 119;
        afWarnLog = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    private void d(Map<String, ? extends Object> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "");
        AFg1bSDK aFg1bSDK = this.d;
        HashMap map2 = new HashMap(aFg1bSDK.AFInAppEventType);
        aFg1bSDK.AFInAppEventType.clear();
        this.d.AFKeystoreWrapper.AFKeystoreWrapper("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if ((!map2.isEmpty() ? '1' : 'J') != 'J') {
            int i = afRDLog + 55;
            afWarnLog = i % 128;
            if ((i % 2 == 0 ? '\t' : '_') != '_') {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (!(z)) {
            return;
        }
        int i2 = afRDLog + 21;
        afWarnLog = i2 % 128;
        int i3 = i2 % 2;
        Map<String, Object> mapAFInAppEventType = AFb1vSDK.AFInAppEventType(map);
        Intrinsics.checkNotNullExpressionValue(mapAFInAppEventType, "");
        mapAFInAppEventType.put("gcd", map2);
    }

    private void AFInAppEventType(Map<String, Object> map, String str) {
        int i = afWarnLog + 99;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String strValueOf = this.e.valueOf("prev_event_name", (String) null);
            if (strValueOf != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", this.e.AFInAppEventType("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", strValueOf);
                map.put("prev_event", jSONObject);
            }
            this.e.values("prev_event_name", str);
            this.e.AFInAppEventParameterName("prev_event_timestamp", System.currentTimeMillis());
            int i3 = afRDLog + 3;
            afWarnLog = i3 % 128;
            if ((i3 % 2 == 0 ? 'R' : '^') != '^') {
                int i4 = 5 / 0;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("Error while processing previous event.", e);
        }
    }

    private String e() {
        int i = afRDLog + 33;
        afWarnLog = i % 128;
        String strD = null;
        if (i % 2 != 0) {
            if (!this.e.AFInAppEventParameterName("INSTALL_STORE")) {
                strD = unregisterClient() ? d() : null;
                this.e.values("INSTALL_STORE", strD);
                return strD;
            }
            int i2 = afWarnLog + 113;
            afRDLog = i2 % 128;
            if (i2 % 2 == 0) {
                return this.e.valueOf("INSTALL_STORE", (String) null);
            }
            this.e.valueOf("INSTALL_STORE", (String) null);
            strD.hashCode();
            throw null;
        }
        this.e.AFInAppEventParameterName("INSTALL_STORE");
        strD.hashCode();
        throw null;
    }

    private String d() {
        String string = AFInAppEventType().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (!(string != null)) {
            int i = afRDLog + 97;
            afWarnLog = i % 128;
            int i2 = i % 2;
            string = valueOf("AF_STORE");
        }
        int i3 = afWarnLog + 85;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? Typography.greater : (char) 6) != '>') {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String AFKeystoreWrapper(SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        String strValueOf = this.e.valueOf("appsFlyerFirstInstall", (String) null);
        if ((strValueOf == null ? 'Q' : 'X') != 'X') {
            int i = afRDLog + 73;
            afWarnLog = i % 128;
            if ((i % 2 == 0 ? '@' : (char) 23) == 23) {
                if (!unregisterClient()) {
                    int i2 = afWarnLog + 9;
                    afRDLog = i2 % 128;
                    int i3 = i2 % 2;
                    strValueOf = "";
                } else {
                    AFLogger.afDebugLog("AppsFlyer: first launch detected");
                    strValueOf = simpleDateFormat.format(new Date());
                }
                this.e.values("appsFlyerFirstInstall", strValueOf);
            } else {
                unregisterClient();
                throw null;
            }
        }
        AFg1mSDK.i$default(AFLogger.INSTANCE, AFg1hSDK.GENERAL, "AppsFlyer: first launch date: ".concat(String.valueOf(strValueOf)), false, 4, null);
        Intrinsics.checkNotNullExpressionValue(strValueOf, "");
        return strValueOf;
    }

    private boolean unregisterClient() {
        int i = afRDLog + 111;
        afWarnLog = i % 128;
        int i2 = i % 2;
        if ((!this.e.AFInAppEventParameterName("appsFlyerCount") ? '(' : '\n') == '(') {
            int i3 = afRDLog + 31;
            afWarnLog = i3 % 128;
            return (i3 % 2 == 0 ? (char) 23 : ';') != 23;
        }
        int i4 = afRDLog + 95;
        afWarnLog = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        try {
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean AFLogger() {
        int i = afWarnLog + 87;
        afRDLog = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            Boolean.parseBoolean(this.e.valueOf("sentSuccessfully", (String) null));
            throw null;
        }
        boolean z = Boolean.parseBoolean(this.e.valueOf("sentSuccessfully", (String) null));
        int i2 = afWarnLog + 123;
        afRDLog = i2 % 128;
        if ((i2 % 2 != 0 ? '=' : 'A') != '=') {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    private String i() {
        int i = afRDLog + 53;
        afWarnLog = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            AFInAppEventType().getString("preInstallName");
            throw null;
        }
        String string = AFInAppEventType().getString("preInstallName");
        if ((string != null ? (char) 15 : '4') != '4') {
            int i2 = afRDLog + 87;
            afWarnLog = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            obj.hashCode();
            throw null;
        }
        if (this.e.AFInAppEventParameterName("preInstallName")) {
            int i3 = afWarnLog + 113;
            afRDLog = i3 % 128;
            if (!(i3 % 2 == 0)) {
                this.e.valueOf("preInstallName", (String) null);
                throw null;
            }
            string = this.e.valueOf("preInstallName", (String) null);
        } else {
            if (unregisterClient()) {
                int i4 = afRDLog + 97;
                afWarnLog = i4 % 128;
                int i5 = i4 % 2;
                string = w();
                if ((string == null ? '2' : 'G') != 'G') {
                    int i6 = afRDLog + 71;
                    afWarnLog = i6 % 128;
                    int i7 = i6 % 2;
                    string = valueOf("AF_PRE_INSTALL_NAME");
                }
            }
            if (string != null) {
                int i8 = afRDLog + 115;
                afWarnLog = i8 % 128;
                if (!(i8 % 2 == 0)) {
                    this.e.values("preInstallName", string);
                } else {
                    this.e.values("preInstallName", string);
                    int i9 = 92 / 0;
                }
            }
        }
        if (string != null) {
            AFInAppEventType().set("preInstallName", string);
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    private void valueOf(Map<String, Object> map, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "");
        if (AFInAppEventType().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i = afWarnLog + 83;
            afRDLog = i % 128;
            if (i % 2 == 0) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                return;
            }
            map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objValueOf = this.AFLogger.valueOf(this.e);
        String str2 = (CharSequence) objValueOf;
        if (str2 != null) {
            z = str2.length() == 0;
        }
        if ((!z ? '!' : (char) 7) == '!') {
            int i2 = afRDLog + 37;
            afWarnLog = i2 % 128;
            char c = i2 % 2 == 0 ? Typography.amp : (char) 15;
            map.put("imei", objValueOf);
            if (c != 15) {
                try {
                    throw null;
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                int i3 = afWarnLog + 119;
                afRDLog = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        String strAFInAppEventParameterName = AFInAppEventParameterName(str);
        if ((strAFInAppEventParameterName != null ? '\n' : ';') != ';') {
            this.e.values("androidIdCached", strAFInAppEventParameterName);
            map.put("android_id", strAFInAppEventParameterName);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFa1aSDK aFa1aSDKAFInAppEventParameterName = AFb1tSDK.AFInAppEventParameterName(this.valueOf);
        if (aFa1aSDKAFInAppEventParameterName != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = aFa1aSDKAFInAppEventParameterName.values;
            Intrinsics.checkNotNullExpressionValue(bool, "");
            linkedHashMap.put("isManual", bool);
            String str3 = aFa1aSDKAFInAppEventParameterName.valueOf;
            Intrinsics.checkNotNullExpressionValue(str3, "");
            linkedHashMap.put("val", str3);
            Boolean bool2 = aFa1aSDKAFInAppEventParameterName.AFInAppEventType;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    private final String AFInAppEventParameterName(String str) {
        int i;
        if ((AFInAppEventType().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false) ? ';' : '#') == ';') {
            String str2 = str;
            boolean z = true;
            if (str2 != null) {
                int i2 = afWarnLog + 85;
                afRDLog = i2 % 128;
                int i3 = i2 % 2;
                if (str2.length() != 0) {
                    z = false;
                }
            }
            if (z) {
                int i4 = afRDLog + 99;
                afWarnLog = i4 % 128;
                int i5 = i4 % 2;
                if (force()) {
                    return v();
                }
            } else if (str != null) {
                i = afRDLog + 85;
                afWarnLog = i % 128;
                if (i % 2 == 0) {
                    return str;
                }
                int i6 = 82 / 0;
                return str;
            }
        } else if (str != null) {
            i = afRDLog + 85;
            afWarnLog = i % 128;
            if (i % 2 == 0) {
                return str;
            }
            int i7 = 82 / 0;
            return str;
        }
        return null;
    }

    private final String v() {
        String strValueOf = this.e.valueOf("androidIdCached", (String) null);
        try {
            String string = Settings.Secure.getString(this.valueOf.getContentResolver(), "android_id");
            if (string != null) {
                int i = afWarnLog + 17;
                afRDLog = i % 128;
                int i2 = i % 2;
                return string;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog(e.getMessage(), e);
        }
        if ((strValueOf != null ? (char) 14 : '%') != 14) {
            return null;
        }
        int i3 = afRDLog + 119;
        afWarnLog = i3 % 128;
        int i4 = i3 % 2;
        AFLogger.afDebugLog("use cached AndroidId: ".concat(String.valueOf(strValueOf)));
        return strValueOf;
    }

    private static void AFLogger(Map<String, Object> map) {
        int i = afWarnLog + 17;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        a("ᐕᑷ勀\udb91뇐㵓в\ufe1d꯵", Color.argb(0, 0, 0, 0) + 1, objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i3 = afWarnLog + 43;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
    }

    private void values(Map<String, Object> map, String str, String str2, AFc1bSDK aFc1bSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        if ((unregisterClient() ? '@' : (char) 17) == '@') {
            int i = afRDLog + 123;
            afWarnLog = i % 128;
            if (i % 2 != 0) {
                afInfoLog(map);
                i(map);
                v(map);
                AFc1vSDK.AFKeystoreWrapper(this.i, this.e);
            } else {
                afInfoLog(map);
                i(map);
                v(map);
                AFc1vSDK.AFKeystoreWrapper(this.i, this.e);
                int i2 = 20 / 0;
            }
        }
        w(map);
        e(map);
        d(map);
        AFInAppEventParameterName(map, str2);
        AFKeystoreWrapper(map, str);
        force(map);
        if (aFc1bSDK == null) {
            return;
        }
        int i3 = afRDLog + 7;
        afWarnLog = i3 % 128;
        int i4 = i3 % 2;
        aFc1bSDK.values(map);
        int i5 = afRDLog + 95;
        afWarnLog = i5 % 128;
        if ((i5 % 2 == 0 ? '8' : 'C') == 'C') {
        } else {
            throw null;
        }
    }

    private final void afInfoLog(Map<String, Object> map) {
        int i = afWarnLog + 3;
        afRDLog = i % 128;
        int i2 = i % 2;
        if ((!AFInAppEventType().isOtherSdkStringDisabled() ? '8' : (char) 6) != '8') {
            return;
        }
        int i3 = afWarnLog + 79;
        afRDLog = i3 % 128;
        if ((i3 % 2 != 0 ? 'D' : 'H') != 'D') {
            map.put("batteryLevel", String.valueOf(this.AFKeystoreWrapper.AFInAppEventParameterName(this.valueOf).values));
        } else {
            map.put("batteryLevel", String.valueOf(this.AFKeystoreWrapper.AFInAppEventParameterName(this.valueOf).values));
            int i4 = 62 / 0;
        }
    }

    private final void i(Map<String, Object> map) {
        UiModeManager uiModeManager;
        if ((Build.VERSION.SDK_INT >= 23 ? 'G' : 'M') == 'G') {
            uiModeManager = (UiModeManager) this.valueOf.getSystemService(UiModeManager.class);
        } else {
            Object systemService = this.valueOf.getSystemService("uimode");
            if (systemService instanceof UiModeManager) {
                uiModeManager = (UiModeManager) systemService;
            } else {
                int i = afRDLog + 1;
                afWarnLog = i % 128;
                int i2 = i % 2;
                uiModeManager = null;
            }
        }
        if ((uiModeManager != null ? (char) 28 : '6') != '6' && uiModeManager.getCurrentModeType() == 4) {
            int i3 = afWarnLog + 37;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            map.put("tv", Boolean.TRUE);
        }
        int i5 = afRDLog + 27;
        afWarnLog = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
    }

    private final void v(Map<String, Object> map) {
        if ((AFg1iSDK.AFKeystoreWrapper(this.valueOf) ? 'D' : (char) 14) != 14) {
            int i = afWarnLog + ModuleDescriptor.MODULE_VERSION;
            afRDLog = i % 128;
            int i2 = i % 2;
            map.put("inst_app", Boolean.TRUE);
            int i3 = afWarnLog + 39;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[PHI: r7 r9
  0x0054: PHI (r7v2 long) = (r7v1 long), (r7v3 long) binds: [B:15:0x004f, B:9:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0054: PHI (r9v1 long) = (r9v0 long), (r9v3 long) binds: [B:15:0x004f, B:9:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    private void w(Map<String, Object> map) {
        long jAFInAppEventType;
        long jCurrentTimeMillis;
        long seconds;
        int i = afRDLog + 57;
        afWarnLog = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            jAFInAppEventType = this.e.AFInAppEventType("AppsFlyerTimePassedSincePrevLaunch", 0L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.e.AFInAppEventParameterName("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if (jAFInAppEventType > 0) {
                seconds = TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - jAFInAppEventType);
                int i2 = afWarnLog + 93;
                afRDLog = i2 % 128;
                int i3 = i2 % 2;
            } else {
                seconds = -1;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            jAFInAppEventType = this.e.AFInAppEventType("AppsFlyerTimePassedSincePrevLaunch", 1L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.e.AFInAppEventParameterName("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if ((jAFInAppEventType > 0 ? '.' : (char) 22) != '.') {
                seconds = -1;
            } else {
                seconds = TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - jAFInAppEventType);
                int i4 = afWarnLog + 93;
                afRDLog = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        map.put("timepassedsincelastlaunch", String.valueOf(seconds));
        int i6 = afRDLog + 39;
        afWarnLog = i6 % 128;
        if (i6 % 2 != 0) {
        } else {
            throw null;
        }
    }

    private static void AFInAppEventParameterName(Map<String, Object> map, String str) {
        int i = afWarnLog + 7;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        if (str != null) {
            map.put("phone", str);
            int i3 = afWarnLog + 61;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = afRDLog + 123;
        afWarnLog = i5 % 128;
        if (!(i5 % 2 == 0)) {
            return;
        }
        int i6 = 70 / 0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    private void AFKeystoreWrapper(Map<String, Object> map, String str) {
        boolean z;
        int i = afRDLog + 55;
        afWarnLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String str2 = str;
        if (!((str2 == null) || str2.length() == 0)) {
            map.put(Constants.REFERRER, str);
        }
        String strValueOf = this.e.valueOf("extraReferrers", (String) null);
        if (strValueOf != null) {
            map.put("extraReferrers", strValueOf);
            int i3 = afWarnLog + 41;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
        }
        String referrer = AFInAppEventType().getReferrer(this.e);
        String str3 = referrer;
        if (str3 != null) {
            int i5 = afRDLog + 93;
            afWarnLog = i5 % 128;
            int i6 = i5 % 2;
            z = str3.length() == 0;
        }
        if (z) {
            return;
        }
        int i7 = afWarnLog + 7;
        afRDLog = i7 % 128;
        if (i7 % 2 == 0) {
            if (map.get(Constants.REFERRER) == null) {
                map.put(Constants.REFERRER, referrer);
            }
        } else {
            map.get(Constants.REFERRER);
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void force(Map<String, Object> map) {
        long j;
        int i = afWarnLog + 99;
        afRDLog = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            j = this.d.i;
            if (!(j != 0)) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            j = this.d.i;
            if (!(j != 0)) {
                return;
            }
        }
        map.put("prev_session_dur", Long.valueOf(j));
        int i2 = afRDLog + 71;
        afWarnLog = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void afVerboseLog(Map<String, Object> map) {
        int i = afRDLog + 53;
        afWarnLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFc1vSDK aFc1vSDK = AFc1vSDK.INSTANCE;
        Object objAFInAppEventParameterName = AFc1vSDK.AFInAppEventParameterName();
        AFc1vSDK aFc1vSDK2 = AFc1vSDK.INSTANCE;
        String strAFKeystoreWrapper = AFc1vSDK.AFKeystoreWrapper();
        if (objAFInAppEventParameterName != null) {
            int i3 = afWarnLog + 67;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            if (strAFKeystoreWrapper == null) {
                return;
            }
            if ((Integer.parseInt(strAFKeystoreWrapper) > 0 ? (char) 23 : Typography.amp) != '&') {
                int i5 = afRDLog + 95;
                afWarnLog = i5 % 128;
                if (i5 % 2 != 0) {
                    map.put("reinstallCounter", strAFKeystoreWrapper);
                    map.put("originalAppsflyerId", objAFInAppEventParameterName);
                    return;
                }
                map.put("reinstallCounter", strAFKeystoreWrapper);
                map.put("originalAppsflyerId", objAFInAppEventParameterName);
                Object obj = null;
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void afErrorLog(Map<String, Object> map) {
        int i = afWarnLog + 39;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        map.putAll(this.w.AFInAppEventParameterName());
        int i3 = afRDLog + 81;
        afWarnLog = i3 % 128;
        if (!(i3 % 2 != 0)) {
            int i4 = 87 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    private void afWarnLog(Map<String, Object> map) {
        boolean z;
        int i = afRDLog + 25;
        afWarnLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFInAppEventType().getString(AppsFlyerProperties.EXTENSION);
        String str = string;
        if (!(str == null)) {
            z = str.length() == 0;
        }
        if (z) {
            return;
        }
        int i3 = afWarnLog + 115;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
        map.put(AppsFlyerProperties.EXTENSION, string);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    private void afRDLog(Map<String, Object> map) {
        boolean z;
        int i = afWarnLog + 47;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String strValues = this.unregisterClient.values();
        String strValueOf = valueOf(this.e, strValues);
        boolean z2 = (strValueOf == null || Intrinsics.areEqual(strValueOf, strValues)) ? false : true;
        if (strValueOf != null) {
            z = false;
        } else {
            int i3 = afWarnLog + 87;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            if ((strValues != null ? '8' : '\r') != '\r') {
                z = true;
            } else {
                z = false;
            }
        }
        if (!(z2)) {
            int i5 = afWarnLog + 27;
            afRDLog = i5 % 128;
            int i6 = i5 % 2;
            if (z) {
                map.put("af_latestchannel", strValues);
            }
        } else {
            map.put("af_latestchannel", strValues);
        }
        String strE = e();
        if (strE != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "");
            Object lowerCase = strE.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            map.put("af_installstore", lowerCase);
        }
        String strI = i();
        if ((strI != null ? 'N' : (char) 23) != 23) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "");
            Object lowerCase2 = strI.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            map.put("af_preinstall_name", lowerCase2);
        }
        String strD = d();
        if (!(strD != null)) {
            return;
        }
        int i7 = afRDLog + 125;
        afWarnLog = i7 % 128;
        int i8 = i7 % 2;
        Locale locale3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale3, "");
        Object lowerCase3 = strD.toLowerCase(locale3);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
        map.put("af_currentstore", lowerCase3);
    }

    private static void AFInAppEventType(Map<String, Object> map, boolean z) {
        int i = afWarnLog + 63;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? 'a' : '\t') != 'a') {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(z));
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(z));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static void afDebugLog(Map<String, Object> map) {
        int i = afWarnLog + 3;
        afRDLog = i % 128;
        try {
            if (i % 2 != 0) {
                Intrinsics.checkNotNullParameter(map, "");
                map.put("lang", Locale.getDefault().getDisplayLanguage());
                throw null;
            }
            Intrinsics.checkNotNullParameter(map, "");
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            try {
                map.put("lang_code", Locale.getDefault().getLanguage());
                int i2 = afWarnLog + 29;
                afRDLog = i2 % 128;
                int i3 = i2 % 2;
            } catch (Exception e) {
                AFLogger.afErrorLog("Exception while collecting display language code. ", e);
            }
            try {
                map.put("country", Locale.getDefault().getCountry());
            } catch (Exception e2) {
                AFLogger.afErrorLog("Exception while collecting country name. ", e2);
            }
        } catch (Exception e3) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e3);
        }
    }

    private void AFVersionDeclaration(Map<String, Object> map) {
        int i = afWarnLog + 79;
        afRDLog = i % 128;
        try {
            if (!(i % 2 == 0)) {
                Intrinsics.checkNotNullParameter(map, "");
                AFb1lSDK.values(this.i, this.e);
                throw null;
            }
            Intrinsics.checkNotNullParameter(map, "");
            String strValues = AFb1lSDK.values(this.i, this.e);
            if (!(strValues == null)) {
                int i2 = afRDLog + 81;
                afWarnLog = i2 % 128;
                if (i2 % 2 != 0) {
                    map.put("uid", strValues);
                    return;
                } else {
                    map.put("uid", strValues);
                    int i3 = 29 / 0;
                    return;
                }
            }
            int i4 = afWarnLog + 21;
            afRDLog = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("ERROR: could not get uid ");
            sb.append(th.getMessage());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            AFLogger.afErrorLog(string, th);
        }
    }

    private void AFLogger$LogLevel(Map<String, Object> map) {
        int i = afRDLog + 101;
        afWarnLog = i % 128;
        if (!(i % 2 != 0)) {
            Intrinsics.checkNotNullParameter(map, "");
            AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(AFg1tSDK.valueOf(this.valueOf))));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        boolean zValueOf = AFg1tSDK.valueOf(this.valueOf);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(zValueOf)));
        if ((!zValueOf ? (char) 28 : 'C') == 28) {
            map.put("tokenRefreshConfigured", Boolean.FALSE);
            int i2 = afRDLog + 81;
            afWarnLog = i2 % 128;
            int i3 = i2 % 2;
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1tSDK.values(this.e)));
    }

    private void afErrorLogForExcManagerOnly(Map<String, Object> map) {
        int i = afWarnLog + 33;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFa1aSDK aFa1aSDKAFInAppEventType = AFb1tSDK.AFInAppEventType(this.valueOf.getContentResolver());
        if ((aFa1aSDKAFInAppEventType != null ? '^' : '!') != '!') {
            int i3 = afRDLog + 49;
            afWarnLog = i3 % 128;
            int i4 = i3 % 2;
            map.put("amazon_aid", aFa1aSDKAFInAppEventType.valueOf);
            map.put("amazon_aid_limit", String.valueOf(aFa1aSDKAFInAppEventType.AFInAppEventType));
            int i5 = afRDLog + 9;
            afWarnLog = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private void afLogForce(Map<String, Object> map) {
        int i = afWarnLog + ModuleDescriptor.MODULE_VERSION;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        if ((this.e.AFInAppEventParameterName("is_stop_tracking_used") ? (char) 6 : 'S') != 'S') {
            int i3 = afWarnLog + 19;
            afRDLog = i3 % 128;
            if ((i3 % 2 != 0 ? Typography.quote : '^') != '\"') {
                map.put("istu", String.valueOf(this.e.valueOf("is_stop_tracking_used")));
            } else {
                map.put("istu", String.valueOf(this.e.valueOf("is_stop_tracking_used")));
                int i4 = 30 / 0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    private void getLevel(Map<String, Object> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "");
        String str = this.AFLogger.registerClient;
        String str2 = str;
        Object obj = null;
        if (str2 != null) {
            int i = afWarnLog + 87;
            afRDLog = i % 128;
            if (i % 2 != 0) {
                str2.length();
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            z = str2.length() == 0;
        }
        if (z) {
            return;
        }
        int i2 = afWarnLog + 83;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        map.put("appsflyerKey", str);
        if (i3 != 0) {
            try {
                throw null;
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            int i4 = afRDLog + 125;
            afWarnLog = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private void AFInAppEventParameterName(Map<String, Object> map, Function0<String> function0) {
        String str;
        String strInvoke;
        int i = afWarnLog + 99;
        afRDLog = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Object obj = null;
        if (AFInAppEventType().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
            int i3 = afRDLog + ModuleDescriptor.MODULE_VERSION;
            afWarnLog = i3 % 128;
            try {
                if ((i3 % 2 == 0 ? '#' : 'Y') != '#') {
                    this.valueOf.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                    strInvoke = function0.invoke();
                } else {
                    this.valueOf.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                    strInvoke = function0.invoke();
                }
                str = strInvoke;
            } catch (PackageManager.NameNotFoundException e) {
                AFLogger.afErrorLogForExcManagerOnly("com.facebook.katana not found", e, true);
                AFLogger.afWarnLog("Exception while collecting facebook's attribution ID. ");
                str = null;
            } catch (Throwable th) {
                AFLogger.afErrorLog("Exception while collecting facebook's attribution ID. ", th);
                str = null;
            }
            if (str != null) {
                int i4 = afRDLog + 65;
                afWarnLog = i4 % 128;
                boolean z = i4 % 2 == 0;
                map.put("fb", str);
                if (z) {
                    throw null;
                }
            }
        }
        int i5 = afWarnLog + 63;
        afRDLog = i5 % 128;
        if ((i5 % 2 != 0 ? 'G' : 'C') != 'G') {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static String valueOf(AFd1xSDK aFd1xSDK, String str) {
        int i = afRDLog + 75;
        afWarnLog = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            String strValueOf = aFd1xSDK.valueOf("CACHED_CHANNEL", (String) null);
            if ((strValueOf != null ? '^' : '(') != '(') {
                int i2 = afWarnLog + 1;
                afRDLog = i2 % 128;
                int i3 = i2 % 2;
                return strValueOf;
            }
            aFd1xSDK.values("CACHED_CHANNEL", str);
            int i4 = afWarnLog + 57;
            afRDLog = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }
        aFd1xSDK.valueOf("CACHED_CHANNEL", (String) null);
        obj.hashCode();
        throw null;
    }

    private static String AFInAppEventType(String str) {
        int i = afWarnLog + 19;
        afRDLog = i % 128;
        int i2 = i % 2;
        Object obj = null;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (objInvoke != null) {
                String str2 = (String) objInvoke;
                int i3 = afRDLog + 49;
                afWarnLog = i3 % 128;
                if (!(i3 % 2 == 0)) {
                    return str2;
                }
                obj.hashCode();
                throw null;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    private final String valueOf(String str) {
        int i = afWarnLog + 93;
        afRDLog = i % 128;
        int i2 = i % 2;
        String strValues = this.unregisterClient.values(str);
        int i3 = afWarnLog + 99;
        afRDLog = i3 % 128;
        int i4 = i3 % 2;
        return strValues;
    }

    private final String w() {
        File fileValues = values(AFInAppEventType("ro.appsflyer.preinstall.path"));
        Object obj = null;
        if (values(fileValues)) {
            int i = afRDLog + 27;
            afWarnLog = i % 128;
            if (i % 2 == 0) {
                values(valueOf("AF_PRE_INSTALL_PATH"));
                obj.hashCode();
                throw null;
            }
            fileValues = values(valueOf("AF_PRE_INSTALL_PATH"));
        }
        if (values(fileValues)) {
            fileValues = values("/data/local/tmp/pre_install.appsflyer");
        }
        if (values(fileValues)) {
            fileValues = values("/etc/pre_install.appsflyer");
        }
        if (!(values(fileValues) ? false : true)) {
            int i2 = afRDLog + 33;
            afWarnLog = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        String packageName = this.valueOf.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        String strAFInAppEventType = AFInAppEventType(fileValues, packageName);
        int i4 = afWarnLog + 103;
        afRDLog = i4 % 128;
        int i5 = i4 % 2;
        return strAFInAppEventType;
    }

    private static File values(String str) {
        int i = afWarnLog + 43;
        afRDLog = i % 128;
        try {
            if (i % 2 == 0) {
                if (str != null) {
                    if (StringsKt.trim((CharSequence) str).toString().length() > 0) {
                        return new File(StringsKt.trim((CharSequence) str).toString());
                    }
                }
                int i2 = afRDLog + 103;
                afWarnLog = i2 % 128;
                if ((i2 % 2 == 0 ? (char) 6 : ':') != 6) {
                    return null;
                }
                throw null;
            }
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
        }
    }

    private static boolean values(File file) {
        int i = afWarnLog;
        int i2 = i + 61;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        if (file != null) {
            int i4 = i + 19;
            afRDLog = i4 % 128;
            if ((i4 % 2 != 0 ? (char) 22 : (char) 6) == 22) {
                file.exists();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!(!file.exists())) {
                return false;
            }
        }
        return true;
    }

    private static String AFInAppEventType(File file, String str) {
        InputStreamReader inputStreamReader;
        int i = afRDLog + 113;
        afWarnLog = i % 128;
        Object obj = null;
        if ((i % 2 == 0 ? '\b' : (char) 2) != 2) {
            obj.hashCode();
            throw null;
        }
        try {
            try {
                if (file == null) {
                    return null;
                }
                try {
                    Properties properties = new Properties();
                    inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                    try {
                        properties.load(inputStreamReader);
                        AFLogger.afInfoLog("Found PreInstall property!");
                        String property = properties.getProperty(str);
                        try {
                            inputStreamReader.close();
                        } catch (Throwable th) {
                            AFLogger.afErrorLog(th.getMessage(), th);
                        }
                        return property;
                    } catch (FileNotFoundException unused) {
                        StringBuilder sb = new StringBuilder("PreInstall file wasn't found: ");
                        sb.append(file.getAbsolutePath());
                        AFLogger.afDebugLog(sb.toString());
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                            int i2 = afRDLog + 59;
                            afWarnLog = i2 % 128;
                            int i3 = i2 % 2;
                        }
                        int i4 = afRDLog + 69;
                        afWarnLog = i4 % 128;
                        int i5 = i4 % 2;
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        AFLogger.afErrorLog(th.getMessage(), th);
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        int i6 = afRDLog + 69;
                        afWarnLog = i6 % 128;
                        int i7 = i6 % 2;
                        return null;
                    }
                } catch (FileNotFoundException unused2) {
                    inputStreamReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamReader = null;
                }
            } catch (Throwable th4) {
                if (inputStreamReader == null) {
                    int i8 = afWarnLog + 93;
                    afRDLog = i8 % 128;
                    int i9 = i8 % 2;
                } else {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th5) {
                        AFLogger.afErrorLog(th5.getMessage(), th5);
                    }
                }
                throw th4;
            }
        } catch (Throwable th6) {
            AFLogger.afErrorLog(th6.getMessage(), th6);
        }
        int i10 = afRDLog + 69;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    private final boolean force() {
        boolean z;
        if ((!AFInAppEventType().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) ? '\r' : '7') == '7') {
            int i = afRDLog + 73;
            afWarnLog = i % 128;
            int i2 = i % 2;
            z = true;
        } else {
            if (!AFInAppEventType().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                z = false;
            } else {
                int i3 = afRDLog + 73;
                afWarnLog = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            }
        }
        if (!z) {
            int i5 = afWarnLog + 103;
            afRDLog = i5 % 128;
            char c = i5 % 2 != 0 ? (char) 31 : '4';
            AFb1vSDK.valueOf();
            if (c == 31) {
                AFb1vSDK.values(this.valueOf);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (AFb1vSDK.values(this.valueOf)) {
                int i6 = afRDLog + 3;
                afWarnLog = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
        }
        return true;
    }

    private static void valueOf(Map<String, Object> map, AFa1pSDK aFa1pSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        String str = aFa1pSDK.AFLogger;
        if (str != null) {
            map.put("eventName", str);
            map.put("eventValue", new JSONObject(aFa1pSDK.AFInAppEventParameterName == null ? new HashMap() : aFa1pSDK.AFInAppEventParameterName).toString());
        }
    }

    private static void a(String str, int i, Object[] objArr) {
        char c = str != null ? '!' : 'b';
        Object charArray = str;
        if (c != 'b') {
            int i2 = $10 + 83;
            $11 = i2 % 128;
            if ((i2 % 2 == 0 ? 'N' : 'S') != 'S') {
                int i3 = 62 / 0;
                charArray = str.toCharArray();
            } else {
                charArray = str.toCharArray();
            }
        }
        AFj1oSDK aFj1oSDK = new AFj1oSDK();
        char[] cArrValues = AFj1oSDK.values(afErrorLog ^ 8631014522124598290L, (char[]) charArray, i);
        aFj1oSDK.AFKeystoreWrapper = 4;
        while (aFj1oSDK.AFKeystoreWrapper < cArrValues.length) {
            int i4 = $11 + 65;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            aFj1oSDK.AFInAppEventParameterName = aFj1oSDK.AFKeystoreWrapper - 4;
            cArrValues[aFj1oSDK.AFKeystoreWrapper] = (char) (((long) (cArrValues[aFj1oSDK.AFKeystoreWrapper] ^ cArrValues[aFj1oSDK.AFKeystoreWrapper % 4])) ^ (((long) aFj1oSDK.AFInAppEventParameterName) * (afErrorLog ^ 8631014522124598290L)));
            aFj1oSDK.AFKeystoreWrapper++;
        }
        objArr[0] = new String(cArrValues, 4, cArrValues.length - 4);
    }
}
