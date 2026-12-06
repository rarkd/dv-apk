package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1jSDK extends AFf1pSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int afDebugLog = 1;
    private static int[] afErrorLog = {-1572071332, 560507912, 743536130, 1394283202, 345505320, -1767483084, 145582697, 903005446, 1125114585, 785216193, -531383726, -1297414986, 254878222, 173739860, 1520982176, -35091883, -21326854, -635172834};
    private static int afVerboseLog;
    private final String afInfoLog;
    private final AFg1qSDK afWarnLog;
    private final AFd1rSDK force;
    private final AFd1lSDK v;

    @Override // com.appsflyer.internal.AFf1pSDK
    protected final void AFInAppEventParameterName(AFa1pSDK aFa1pSDK) {
        int i = afDebugLog + 55;
        afVerboseLog = i % 128;
        int i2 = i % 2;
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    protected final void values(AFa1pSDK aFa1pSDK) {
        int i = afVerboseLog + 29;
        afDebugLog = i % 128;
        if ((i % 2 == 0 ? (char) 28 : (char) 2) != 28) {
            return;
        }
        int i2 = 66 / 0;
    }

    public AFf1jSDK(String str, AFd1nSDK aFd1nSDK) {
        super(new AFg1pSDK(aFd1nSDK.v().AFInAppEventParameterName), aFd1nSDK, str);
        this.force = aFd1nSDK.AFInAppEventType();
        this.v = aFd1nSDK.v();
        this.afInfoLog = str;
        this.afWarnLog = aFd1nSDK.d();
    }

    @Override // com.appsflyer.internal.AFf1tSDK, com.appsflyer.internal.AFe1fSDK
    public final void valueOf() {
        super.valueOf();
        ResponseNetwork responseNetwork = this.AFLogger;
        if (responseNetwork == null) {
            return;
        }
        int i = afDebugLog + 125;
        afVerboseLog = i % 128;
        if (i % 2 != 0) {
            responseNetwork.isSuccessful();
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!(responseNetwork.isSuccessful())) {
            return;
        }
        int i2 = afVerboseLog + 79;
        afDebugLog = i2 % 128;
        int i3 = i2 % 2;
        afInfoLog();
        if (i3 != 0) {
            return;
        }
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    protected final void AFInAppEventType(AFa1pSDK aFa1pSDK) throws Throwable {
        super.AFInAppEventType(aFa1pSDK);
        Context context = this.v.AFInAppEventParameterName;
        AFb1vSDK aFb1vSDKValueOf = AFb1vSDK.valueOf();
        if (context == null) {
            throw new IllegalStateException("Context is not provided, can't send register request");
        }
        if (aFb1vSDKValueOf.values()) {
            AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
            throw new IllegalStateException("CustomerUserId not set, register is not sent");
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            aFa1pSDK.AFKeystoreWrapper("app_version_code", Integer.toString(packageInfo.versionCode));
            aFa1pSDK.AFKeystoreWrapper("app_version_name", packageInfo.versionName);
            aFa1pSDK.AFKeystoreWrapper("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
            aFa1pSDK.AFKeystoreWrapper("installDate", AFb1vSDK.valueOf(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting application version info.", th);
        }
        this.afWarnLog.values(aFa1pSDK.AFInAppEventType());
        aFa1pSDK.AFInAppEventType().remove("ivc");
        String strAFInAppEventParameterName = AFb1vSDK.AFInAppEventParameterName();
        if (strAFInAppEventParameterName != null) {
            int i = afVerboseLog + 71;
            afDebugLog = i % 128;
            int i2 = i % 2;
            aFa1pSDK.AFKeystoreWrapper("appUserId", strAFInAppEventParameterName);
        }
        try {
            aFa1pSDK.AFKeystoreWrapper("model", Build.MODEL);
            Object[] objArr = new Object[1];
            a(new int[]{-1828101053, 2076585132, -1354017630, -1192853309}, Color.argb(0, 0, 0, 0) + 5, objArr);
            aFa1pSDK.AFKeystoreWrapper(((String) objArr[0]).intern(), Build.BRAND);
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting device brand and model.", th2);
        }
        if ((AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false) ? ' ' : '!') == ' ') {
            int i3 = afVerboseLog + 97;
            afDebugLog = i3 % 128;
            int i4 = i3 % 2;
            aFa1pSDK.AFKeystoreWrapper(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        }
        AFa1aSDK aFa1aSDKAFInAppEventType = AFb1tSDK.AFInAppEventType(context.getContentResolver());
        if (aFa1aSDKAFInAppEventType != null) {
            int i5 = afDebugLog + 37;
            afVerboseLog = i5 % 128;
            int i6 = i5 % 2;
            aFa1pSDK.AFKeystoreWrapper("amazon_aid", aFa1aSDKAFInAppEventType.valueOf);
            aFa1pSDK.AFKeystoreWrapper("amazon_aid_limit", String.valueOf(aFa1aSDKAFInAppEventType.AFInAppEventType));
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        Object obj = null;
        if ((string == null ? '?' : '!') != '?') {
            int i7 = afVerboseLog + 3;
            afDebugLog = i7 % 128;
            char c = i7 % 2 == 0 ? '4' : '\f';
            aFa1pSDK.AFKeystoreWrapper("advertiserId", string);
            if (c == '4') {
                obj.hashCode();
                throw null;
            }
        }
        aFa1pSDK.AFKeystoreWrapper("devkey", ((AFf1tSDK) this).unregisterClient.registerClient);
        aFa1pSDK.AFKeystoreWrapper("uid", AFb1lSDK.values(this.v, this.w));
        aFa1pSDK.AFKeystoreWrapper("af_gcm_token", this.afInfoLog);
        aFa1pSDK.AFKeystoreWrapper("launch_counter", Integer.toString(this.w.valueOf("appsFlyerCount", 0)));
        aFa1pSDK.AFKeystoreWrapper("sdk", Integer.toString(Build.VERSION.SDK_INT));
        String strValues = this.force.values();
        if (strValues != null) {
            aFa1pSDK.AFKeystoreWrapper(AppsFlyerProperties.CHANNEL, strValues);
        }
        int i8 = afVerboseLog + 59;
        afDebugLog = i8 % 128;
        if (i8 % 2 != 0) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFf1pSDK, com.appsflyer.internal.AFf1tSDK
    protected final boolean unregisterClient() {
        int i = afDebugLog + 33;
        int i2 = i % 128;
        afVerboseLog = i2;
        int i3 = i % 2;
        int i4 = i2 + 53;
        afDebugLog = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 27 : 'H') == 'H') {
            return false;
        }
        int i5 = 23 / 0;
        return false;
    }

    private void afInfoLog() {
        int i = afDebugLog + 35;
        afVerboseLog = i % 128;
        if (i % 2 != 0) {
        }
        this.w.AFInAppEventParameterName("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        int i2 = afDebugLog + 65;
        afVerboseLog = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void a(int[] iArr, int i, Object[] objArr) {
        AFj1tSDK aFj1tSDK = new AFj1tSDK();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = afErrorLog;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i2 = 0;
            while (i2 < length) {
                int i3 = $10 + 41;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    iArr3[i2] = (int) (((long) iArr2[i2]) / (-1493661266463317515L));
                    i2 *= 1;
                } else {
                    iArr3[i2] = (int) (((long) iArr2[i2]) ^ (-1493661266463317515L));
                    i2++;
                }
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = afErrorLog;
        if ((iArr5 != null ? ']' : ':') == ']') {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i4 = $10 + 119;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            for (int i6 = 0; i6 < length3; i6++) {
                iArr6[i6] = (int) (((long) iArr5[i6]) ^ (-1493661266463317515L));
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        aFj1tSDK.AFInAppEventType = 0;
        while (true) {
            if (aFj1tSDK.AFInAppEventType >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            cArr[0] = (char) (iArr[aFj1tSDK.AFInAppEventType] >> 16);
            cArr[1] = (char) iArr[aFj1tSDK.AFInAppEventType];
            cArr[2] = (char) (iArr[aFj1tSDK.AFInAppEventType + 1] >> 16);
            cArr[3] = (char) iArr[aFj1tSDK.AFInAppEventType + 1];
            aFj1tSDK.valueOf = (cArr[0] << 16) + cArr[1];
            aFj1tSDK.AFKeystoreWrapper = (cArr[2] << 16) + cArr[3];
            AFj1tSDK.AFKeystoreWrapper(iArr4);
            for (int i7 = 0; i7 < 16; i7++) {
                aFj1tSDK.valueOf ^= iArr4[i7];
                aFj1tSDK.AFKeystoreWrapper = AFj1tSDK.values(aFj1tSDK.valueOf) ^ aFj1tSDK.AFKeystoreWrapper;
                int i8 = aFj1tSDK.valueOf;
                aFj1tSDK.valueOf = aFj1tSDK.AFKeystoreWrapper;
                aFj1tSDK.AFKeystoreWrapper = i8;
            }
            int i9 = aFj1tSDK.valueOf;
            aFj1tSDK.valueOf = aFj1tSDK.AFKeystoreWrapper;
            aFj1tSDK.AFKeystoreWrapper = i9;
            aFj1tSDK.AFKeystoreWrapper ^= iArr4[16];
            aFj1tSDK.valueOf ^= iArr4[17];
            int i10 = aFj1tSDK.valueOf;
            int i11 = aFj1tSDK.AFKeystoreWrapper;
            cArr[0] = (char) (aFj1tSDK.valueOf >>> 16);
            cArr[1] = (char) aFj1tSDK.valueOf;
            cArr[2] = (char) (aFj1tSDK.AFKeystoreWrapper >>> 16);
            cArr[3] = (char) aFj1tSDK.AFKeystoreWrapper;
            AFj1tSDK.AFKeystoreWrapper(iArr4);
            cArr2[aFj1tSDK.AFInAppEventType * 2] = cArr[0];
            cArr2[(aFj1tSDK.AFInAppEventType * 2) + 1] = cArr[1];
            cArr2[(aFj1tSDK.AFInAppEventType * 2) + 2] = cArr[2];
            cArr2[(aFj1tSDK.AFInAppEventType * 2) + 3] = cArr[3];
            aFj1tSDK.AFInAppEventType += 2;
            int i12 = $11 + 17;
            $10 = i12 % 128;
            int i13 = i12 % 2;
        }
    }
}
