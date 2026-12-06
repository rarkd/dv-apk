package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.graphics.ImageFormat;
import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.base.Ascii;
import com.google.firebase.messaging.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1hSDK implements AFb1cSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static final int AFInAppEventParameterName;
    private static byte[] afInfoLog = null;
    private static int d = 0;
    private static int e = 0;
    private static short[] force = null;
    private static int i = 0;
    private static int v = 0;
    private static int w = 1;
    private final AFd1nSDK registerClient;
    private List<String> AFInAppEventType = new ArrayList();
    private boolean valueOf = true;
    private final Map<String, Object> AFKeystoreWrapper = new HashMap();
    private boolean unregisterClient = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int values = 0;
    private boolean AFLogger = false;

    static void AFLogger() {
        e = -1485430999;
        d = 1099409260;
        v = 1492877720;
        afInfoLog = new byte[]{114, -99, 123, -104, Ascii.SO};
    }

    static {
        AFLogger();
        AFInAppEventParameterName = 98166;
        int i2 = w + 95;
        i = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 17 : '\'') != '\'') {
            int i3 = 42 / 0;
        }
    }

    public AFb1hSDK(AFd1nSDK aFd1nSDK) {
        this.registerClient = aFd1nSDK;
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final boolean AFInAppEventType() {
        int i2 = i + 109;
        w = i2 % 128;
        int i3 = i2 % 2;
        boolean zAFInAppEventType = AFInAppEventType(valueOf(this.registerClient.e().valueOf.AFInAppEventType), valueOf(this.registerClient.e().valueOf.AFInAppEventParameterName));
        if (!zAFInAppEventType) {
            AFKeystoreWrapper();
            valueOf();
        } else {
            int i4 = i + 49;
            w = i4 % 128;
            int i5 = i4 % 2;
            d();
        }
        return zAFInAppEventType;
    }

    private synchronized void d() {
        int i2 = w;
        int i3 = i2 + 29;
        i = i3 % 128;
        int i4 = i3 % 2;
        if (!this.AFLogger) {
            this.AFLogger = true;
            AFKeystoreWrapper("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        } else {
            int i5 = i2 + 125;
            i = i5 % 128;
            if (!(i5 % 2 != 0)) {
            } else {
                throw null;
            }
        }
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final synchronized void valueOf() {
        int i2 = w + 109;
        int i3 = i2 % 128;
        i = i3;
        int i4 = i2 % 2;
        if ((!this.AFLogger ? (char) 19 : '\t') == '\t' || this.valueOf) {
            AFKeystoreWrapper("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            this.AFLogger = false;
            this.valueOf = false;
            int i5 = w + 63;
            i = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        int i7 = i3 + 101;
        w = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        int i8 = 75 / 0;
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final synchronized void values() {
        int i2 = i + 57;
        w = i2 % 128;
        int i3 = i2 % 2;
        this.AFKeystoreWrapper.clear();
        this.AFInAppEventType.clear();
        this.values = 0;
        int i4 = w + 95;
        i = i4 % 128;
        if ((i4 % 2 != 0 ? 'T' : ' ') != 'T') {
            return;
        }
        int i5 = 69 / 0;
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final void AFKeystoreWrapper(String str, PackageManager packageManager) {
        int i2 = i + 33;
        w = i2 % 128;
        int i3 = i2 % 2;
        try {
            final AFe1ySDK aFe1ySDKAFKeystoreWrapper = this.registerClient.AFInAppEventParameterName().AFKeystoreWrapper(AFInAppEventParameterName(str, packageManager), this.registerClient.i().registerClient);
            if (aFe1ySDKAFKeystoreWrapper == null) {
                AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
                return;
            }
            ExecutorService executorServiceValues = this.registerClient.values();
            Objects.requireNonNull(aFe1ySDKAFKeystoreWrapper);
            executorServiceValues.execute(new Runnable() { // from class: com.appsflyer.internal.AFb1hSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    aFe1ySDKAFKeystoreWrapper.AFInAppEventParameterName();
                }
            });
            int i4 = i + 13;
            w = i4 % 128;
            if (!(i4 % 2 != 0)) {
                int i5 = 61 / 0;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
        }
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final void AFKeystoreWrapper(String str, String... strArr) {
        int i2 = i + 25;
        w = i2 % 128;
        boolean z = i2 % 2 == 0;
        AFKeystoreWrapper("public_api_call", str, strArr);
        if (z) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[PHI: r0 r1
  0x0037: PHI (r0v6 java.lang.Throwable) = (r0v5 java.lang.Throwable), (r0v21 java.lang.Throwable) binds: [B:14:0x0035, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x0037: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v8 java.lang.String) binds: [B:14:0x0035, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0046 A[PHI: r0 r1
  0x0046: PHI (r0v20 java.lang.Throwable) = (r0v5 java.lang.Throwable), (r0v21 java.lang.Throwable) binds: [B:14:0x0035, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x0046: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v8 java.lang.String) binds: [B:14:0x0035, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.internal.AFb1cSDK
    public final void AFInAppEventParameterName(Throwable th) {
        Throwable cause;
        String simpleName;
        String message;
        StackTraceElement[] stackTrace;
        int i2 = w + 11;
        i = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 5 : '@') != '@') {
            cause = th.getCause();
            simpleName = th.getClass().getSimpleName();
            int i3 = 79 / 0;
            if (cause == null) {
                int i4 = i + 11;
                w = i4 % 128;
                int i5 = i4 % 2;
                message = th.getMessage();
            } else {
                message = cause.getMessage();
            }
        } else {
            cause = th.getCause();
            simpleName = th.getClass().getSimpleName();
            if (cause == null) {
                int i6 = i + 11;
                w = i6 % 128;
                int i7 = i6 % 2;
                message = th.getMessage();
            } else {
                message = cause.getMessage();
            }
        }
        if (cause == null) {
            int i8 = i + 115;
            w = i8 % 128;
            if ((i8 % 2 == 0 ? '1' : ';') != ';') {
                stackTrace = th.getStackTrace();
                int i9 = 63 / 0;
            } else {
                stackTrace = th.getStackTrace();
            }
        } else {
            stackTrace = cause.getStackTrace();
            int i10 = i + 93;
            w = i10 % 128;
            int i11 = i10 % 2;
        }
        AFKeystoreWrapper("exception", simpleName, AFInAppEventParameterName(message, stackTrace));
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final void AFKeystoreWrapper(String str, String str2) {
        int i2 = w + 113;
        i = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 27 : 'V') != 27) {
            AFKeystoreWrapper("server_request", str, str2);
            return;
        }
        String[] strArr = new String[0];
        strArr[0] = str2;
        AFKeystoreWrapper("server_request", str, strArr);
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final void AFInAppEventParameterName(String str, int i2, String str2) {
        int i3 = w + 123;
        i = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 2 : ')') == ')') {
            AFKeystoreWrapper("server_response", str, String.valueOf(i2), str2);
            return;
        }
        String[] strArr = new String[4];
        strArr[1] = String.valueOf(i2);
        strArr[1] = str2;
        AFKeystoreWrapper("server_response", str, strArr);
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final void valueOf(String str, String str2) {
        int i2 = i + 101;
        w = i2 % 128;
        Object obj = null;
        if ((i2 % 2 == 0 ? '3' : (char) 11) != 11) {
            String[] strArr = new String[0];
            strArr[0] = str2;
            AFKeystoreWrapper(null, str, strArr);
        } else {
            AFKeystoreWrapper(null, str, str2);
        }
        int i3 = i + 117;
        w = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 28 : (char) 11) == 28) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final synchronized void AFKeystoreWrapper() {
        int i2 = w + 25;
        i = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 28 : 'K') != 'K') {
            this.valueOf = true;
            values();
        } else {
            this.valueOf = false;
            values();
        }
        i();
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final void AFInAppEventParameterName() {
        int i2 = i;
        int i3 = i2 + 109;
        w = i3 % 128;
        if (i3 % 2 == 0) {
        }
        this.unregisterClient = false;
        int i4 = i2 + 87;
        w = i4 % 128;
        if ((i4 % 2 == 0 ? 'L' : '.') == '.') {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final boolean e() {
        int i2 = w;
        int i3 = i2 + 109;
        i = i3 % 128;
        Object obj = null;
        if (!(i3 % 2 == 0)) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.AFLogger;
        int i4 = i2 + 59;
        i = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    private static float registerClient() {
        float fNextFloat = new Random().nextFloat();
        int i2 = i + 93;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            return fNextFloat;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Map<String, Object> AFInAppEventParameterName(String str, PackageManager packageManager) {
        int i2 = w + 9;
        i = i2 % 128;
        int i3 = i2 % 2;
        values(str, packageManager, this.registerClient.i(), this.registerClient.getLevel());
        Map<String, Object> mapV = v();
        int i4 = w + 125;
        i = i4 % 128;
        if (i4 % 2 == 0) {
            return mapV;
        }
        throw null;
    }

    private static String unregisterClient() {
        int i2 = i + 41;
        int i3 = i2 % 128;
        w = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 41;
        i = i5 % 128;
        int i6 = i5 % 2;
        return "6.13.0";
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    private boolean force() {
        int i2 = i + 41;
        int i3 = i2 % 128;
        w = i3;
        if ((i2 % 2 == 0 ? (char) 21 : (char) 15) != 15) {
            int i4 = 16 / 0;
            if (this.unregisterClient) {
                int i5 = i3 + 27;
                int i6 = i5 % 128;
                i = i6;
                int i7 = i5 % 2;
                if (!this.valueOf || this.AFLogger) {
                    int i8 = i6 + 9;
                    w = i8 % 128;
                    int i9 = i8 % 2;
                    return true;
                }
            }
        } else {
            if (!(!this.unregisterClient)) {
                int i10 = i3 + 27;
                int i11 = i10 % 128;
                i = i11;
                int i12 = i10 % 2;
                if (!this.valueOf) {
                }
                int i13 = i11 + 9;
                w = i13 % 128;
                int i14 = i13 % 2;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x008e A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #1 {all -> 0x00e6, blocks: (B:3:0x0001, B:5:0x0063, B:10:0x0072, B:17:0x008e, B:19:0x0094, B:27:0x00ba, B:34:0x00d0, B:35:0x00d8, B:36:0x00e0), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x0079, B:20:0x009b, B:26:0x00b0, B:32:0x00c4), top: B:44:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4 A[Catch: all -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x0079, B:20:0x009b, B:26:0x00b0, B:32:0x00c4), top: B:44:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0 A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #1 {all -> 0x00e6, blocks: (B:3:0x0001, B:5:0x0063, B:10:0x0072, B:17:0x008e, B:19:0x0094, B:27:0x00ba, B:34:0x00d0, B:35:0x00d8, B:36:0x00e0), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8 A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:3:0x0001, B:5:0x0063, B:10:0x0072, B:17:0x008e, B:19:0x0094, B:27:0x00ba, B:34:0x00d0, B:35:0x00d8, B:36:0x00e0), top: B:46:0x0001 }] */
    private synchronized void valueOf(String str, String str2, String str3) {
        char c;
        int i2;
        try {
            Map<String, Object> map = this.AFKeystoreWrapper;
            Object[] objArr = new Object[1];
            a((short) (122 - (ViewConfiguration.getWindowTouchSlop() >> 8)), ImageFormat.getBitsPerPixel(0) - 427566643, (byte) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 93, 420366297 - View.resolveSizeAndState(0, 0, 0), objArr);
            map.put(((String) objArr[0]).intern(), Build.BRAND);
            this.AFKeystoreWrapper.put("model", Build.MODEL);
            this.AFKeystoreWrapper.put("platform", "Android");
            this.AFKeystoreWrapper.put("platform_version", Build.VERSION.RELEASE);
            if (str == null) {
                if (str2 != null && str2.length() > 0) {
                    this.AFKeystoreWrapper.put("imei", str2);
                    int i3 = w + 115;
                    i = i3 % 128;
                    int i4 = i3 % 2;
                }
                if (str3 != null) {
                    c = '8';
                } else {
                    c = 28;
                }
                if (c != 28) {
                    int i5 = i + 57;
                    w = i5 % 128;
                    int i6 = i5 % 2;
                    if (str3.length() > 0) {
                        i2 = i + 11;
                        w = i2 % 128;
                        if (i2 % 2 == 0) {
                            this.AFKeystoreWrapper.put("android_id", str3);
                            throw null;
                        }
                        this.AFKeystoreWrapper.put("android_id", str3);
                    }
                }
            } else {
                if ((str.length() > 0 ? '?' : '#') != '#') {
                    this.AFKeystoreWrapper.put("advertiserId", str);
                    int i7 = w + 69;
                    i = i7 % 128;
                    if (i7 % 2 != 0) {
                    }
                    if (str2 != null) {
                        this.AFKeystoreWrapper.put("imei", str2);
                        int i8 = w + 115;
                        i = i8 % 128;
                        int i9 = i8 % 2;
                    }
                    if (str3 != null) {
                        c = '8';
                    } else {
                        c = 28;
                    }
                    if (c != 28) {
                        int i10 = i + 57;
                        w = i10 % 128;
                        int i11 = i10 % 2;
                        if (str3.length() > 0) {
                            i2 = i + 11;
                            w = i2 % 128;
                            if (i2 % 2 == 0) {
                                this.AFKeystoreWrapper.put("android_id", str3);
                                throw null;
                            }
                            this.AFKeystoreWrapper.put("android_id", str3);
                        }
                    }
                } else {
                    if (str2 != null) {
                        this.AFKeystoreWrapper.put("imei", str2);
                        int i12 = w + 115;
                        i = i12 % 128;
                        int i13 = i12 % 2;
                    }
                    if (str3 != null) {
                        c = '8';
                    } else {
                        c = 28;
                    }
                    if (c != 28) {
                        int i14 = i + 57;
                        w = i14 % 128;
                        int i15 = i14 % 2;
                        if (str3.length() > 0) {
                            i2 = i + 11;
                            w = i2 % 128;
                            if (i2 % 2 == 0) {
                                this.AFKeystoreWrapper.put("android_id", str3);
                                throw null;
                            }
                            this.AFKeystoreWrapper.put("android_id", str3);
                        }
                    }
                }
            }
            throw th;
        } catch (Throwable unused) {
        }
    }

    private synchronized void AFInAppEventType(String str, String str2, String str3, String str4) {
        int i2 = w + 111;
        i = i2 % 128;
        Object obj = null;
        try {
            if (i2 % 2 != 0) {
                this.AFKeystoreWrapper.put("sdk_version", str);
                obj.hashCode();
                throw null;
            }
            this.AFKeystoreWrapper.put("sdk_version", str);
            if ((str2 != null ? 'a' : '#') == 'a' && str2.length() > 0) {
                this.AFKeystoreWrapper.put("devkey", str2);
            }
            if (str3 != null) {
                if ((str3.length() > 0 ? '%' : (char) 4) == '%') {
                    this.AFKeystoreWrapper.put("originalAppsFlyerId", str3);
                }
            }
            if (str4 != null) {
                int i3 = w + 27;
                i = i3 % 128;
                int i4 = i3 % 2;
                if (str4.length() > 0) {
                    this.AFKeystoreWrapper.put("uid", str4);
                }
            }
            int i5 = w + 99;
            i = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    private synchronized void valueOf(String str, String str2, String str3, String str4) {
        int i2 = w + 101;
        i = i2 % 128;
        int i3 = i2 % 2;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    int i4 = i + 75;
                    w = i4 % 128;
                    int i5 = i4 % 2;
                    this.AFKeystoreWrapper.put("app_id", str);
                }
            } catch (Throwable unused) {
                return;
            }
        }
        boolean z = false;
        if (str2 != null) {
            int i6 = w + 49;
            i = i6 % 128;
            int i7 = i6 % 2;
            if (!(str2.length() <= 0)) {
                int i8 = w + 125;
                i = i8 % 128;
                if (i8 % 2 != 0) {
                    this.AFKeystoreWrapper.put("app_version", str2);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                this.AFKeystoreWrapper.put("app_version", str2);
            }
        }
        if (str3 != null) {
            if ((str3.length() > 0 ? (char) 17 : '\f') == 17) {
                int i9 = w + ModuleDescriptor.MODULE_VERSION;
                i = i9 % 128;
                int i10 = i9 % 2;
                this.AFKeystoreWrapper.put(AppsFlyerProperties.CHANNEL, str3);
            }
        }
        if (str4 == null) {
            z = true;
        }
        if (!z && str4.length() > 0) {
            this.AFKeystoreWrapper.put("preInstall", str4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        if (r4.values >= 98304) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void AFKeystoreWrapper(java.lang.String r5, java.lang.String r6, java.lang.String... r7) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1hSDK.AFKeystoreWrapper(java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    private synchronized Map<String, Object> v() {
        Map<String, Object> map;
        int i2 = w + 119;
        i = i2 % 128;
        int i3 = i2 % 2;
        this.AFKeystoreWrapper.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, this.AFInAppEventType);
        i();
        map = this.AFKeystoreWrapper;
        int i4 = i + 33;
        w = i4 % 128;
        if (i4 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        return map;
    }

    private synchronized void values(String str, PackageManager packageManager, AFg1zSDK aFg1zSDK, AFd1sSDK aFd1sSDK) {
        int i2 = w + 97;
        i = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String string = appsFlyerProperties.getString("remote_debug_static_data");
        this.AFKeystoreWrapper.clear();
        if (string != null) {
            try {
                this.AFKeystoreWrapper.putAll(AFa1oSDK.AFInAppEventType(new JSONObject(string)));
            } catch (Throwable unused) {
            }
        } else {
            AFb1vSDK aFb1vSDKValueOf = AFb1vSDK.valueOf();
            valueOf(appsFlyerProperties.getString("advertiserId"), aFg1zSDK.unregisterClient, aFd1sSDK.valueOf);
            StringBuilder sb = new StringBuilder("6.13.0.");
            sb.append(AFb1vSDK.AFInAppEventType);
            AFInAppEventType(sb.toString(), aFb1vSDKValueOf.AFInAppEventType().i().registerClient, appsFlyerProperties.getString("KSAppsFlyerId"), appsFlyerProperties.getString("uid"));
            try {
                int i4 = packageManager.getPackageInfo(str, 0).versionCode;
                valueOf(str, String.valueOf(i4), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                int i5 = w + 99;
                i = i5 % 128;
                int i6 = i5 % 2;
            } catch (Throwable unused2) {
            }
            appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.AFKeystoreWrapper).toString());
        }
        this.AFKeystoreWrapper.put("launch_counter", String.valueOf(this.registerClient.AFInAppEventType().AFInAppEventParameterName.valueOf("appsFlyerCount", 0)));
    }

    private static String[] AFInAppEventParameterName(String str, StackTraceElement[] stackTraceElementArr) {
        int i2 = i + 125;
        w = i2 % 128;
        int i3 = i2 % 2;
        if (stackTraceElementArr == null) {
            return new String[]{str};
        }
        String[] strArr = new String[stackTraceElementArr.length + 1];
        strArr[0] = str;
        int i4 = 1;
        while (true) {
            if ((i4 < stackTraceElementArr.length ? '-' : (char) 26) == 26) {
                break;
            }
            strArr[i4] = stackTraceElementArr[i4].toString();
            i4++;
        }
        int i5 = i + 115;
        w = i5 % 128;
        if (i5 % 2 != 0) {
            return strArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private synchronized void i() {
        this.AFInAppEventType = new ArrayList();
        this.values = 0;
        int i2 = w + 9;
        i = i2 % 128;
        if (!(i2 % 2 != 0)) {
            return;
        }
        int i3 = 8 / 0;
    }

    private synchronized boolean AFInAppEventType(AFh1jSDK aFh1jSDK, AFh1jSDK aFh1jSDK2) {
        boolean z;
        try {
            if (aFh1jSDK == null) {
                int i2 = i + 117;
                w = i2 % 128;
                if (i2 % 2 == 0) {
                    w();
                    return false;
                }
                w();
                return false;
            }
            if (!aFh1jSDK.AFInAppEventParameterName()) {
                int i3 = i + 81;
                w = i3 % 128;
                if (i3 % 2 != 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if ((this.registerClient.AFInAppEventType().AFInAppEventParameterName.valueOf("appsFlyerCount", 0) <= aFh1jSDK.values ? (char) 0 : (char) 24) != 0) {
                z = false;
            } else {
                int i4 = i + 23;
                w = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            }
            if (!z) {
                return false;
            }
            if ((!AFKeystoreWrapper(aFh1jSDK, aFh1jSDK2) ? '.' : 'H') != 'H') {
                int i6 = i + 15;
                w = i6 % 128;
                return i6 % 2 == 0 ? false : false;
            }
            if (!values(aFh1jSDK.AFInAppEventParameterName)) {
                return false;
            }
            if (AFKeystoreWrapper(aFh1jSDK.AFInAppEventType)) {
                return true;
            }
            int i7 = w + 105;
            i = i7 % 128;
            if (i7 % 2 != 0) {
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean AFKeystoreWrapper(AFh1jSDK aFh1jSDK, AFh1jSDK aFh1jSDK2) {
        boolean zAFInAppEventType;
        int i2;
        if (aFh1jSDK.equals(aFh1jSDK2)) {
            zAFInAppEventType = afInfoLog();
            i2 = w + 65;
        } else {
            zAFInAppEventType = AFInAppEventType(aFh1jSDK.AFKeystoreWrapper);
            values(zAFInAppEventType);
            i2 = w + 73;
        }
        i = i2 % 128;
        int i3 = i2 % 2;
        return zAFInAppEventType;
    }

    private static boolean AFKeystoreWrapper(String str) {
        int i2 = i + 69;
        w = i2 % 128;
        int i3 = i2 % 2;
        if (AFc1rSDK.AFKeystoreWrapper(str)) {
            int i4 = w + 119;
            i = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        new AFd1cSDK();
        boolean zAFInAppEventType = AFd1cSDK.AFInAppEventType(unregisterClient(), str);
        int i6 = i + 33;
        w = i6 % 128;
        int i7 = i6 % 2;
        return zAFInAppEventType;
    }

    private boolean values(String str) {
        int i2 = i + 27;
        w = i2 % 128;
        if ((i2 % 2 == 0 ? '/' : '8') != '/') {
            if ((AFc1rSDK.AFKeystoreWrapper(str) ? '\r' : 'Z') != '\r') {
                AFd1rSDK aFd1rSDKAFInAppEventType = this.registerClient.AFInAppEventType();
                return str.equals(AFb1qSDK.AFKeystoreWrapper(aFd1rSDKAFInAppEventType.AFKeystoreWrapper.AFInAppEventParameterName, aFd1rSDKAFInAppEventType.AFKeystoreWrapper.AFInAppEventParameterName.getPackageName()));
            }
            int i3 = w + 61;
            i = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
        AFc1rSDK.AFKeystoreWrapper(str);
        throw null;
    }

    private static boolean AFInAppEventType(float f) {
        double d2 = f;
        if (!(d2 < 1.0d)) {
            int i2 = i + 29;
            w = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if ((d2 <= 0.0d ? (char) 22 : 'R') != 22) {
            return registerClient() <= f;
        }
        int i4 = i + 27;
        int i5 = i4 % 128;
        w = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 5;
        i = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private static AFh1jSDK valueOf(AFh1nSDK aFh1nSDK) {
        if (aFh1nSDK != null) {
            int i2 = w + 39;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                AFh1mSDK aFh1mSDK = aFh1nSDK.AFInAppEventType;
                if (aFh1mSDK != null) {
                    return aFh1mSDK.AFInAppEventType;
                }
            } else {
                AFh1mSDK aFh1mSDK2 = aFh1nSDK.AFInAppEventType;
                throw null;
            }
        }
        int i3 = w + 89;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private void w() {
        int i2 = i + 103;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            this.registerClient.AFKeystoreWrapper().AFKeystoreWrapper("participantInProxy");
            throw null;
        }
        this.registerClient.AFKeystoreWrapper().AFKeystoreWrapper("participantInProxy");
        int i3 = w + 19;
        i = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 30 : '[') != 30) {
            return;
        }
        int i4 = 15 / 0;
    }

    private void values(boolean z) {
        int i2 = w + 75;
        i = i2 % 128;
        int i3 = i2 % 2;
        this.registerClient.AFKeystoreWrapper().AFInAppEventParameterName("participantInProxy", z);
        int i4 = w + 113;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private boolean afInfoLog() {
        int i2 = i + 97;
        w = i2 % 128;
        int i3 = i2 % 2;
        boolean zValueOf = this.registerClient.AFKeystoreWrapper().valueOf("participantInProxy");
        int i4 = i + 41;
        w = i4 % 128;
        int i5 = i4 % 2;
        return zValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b2 A[PHI: r8
  0x00b2: PHI (r8v8 int) = (r8v7 int), (r8v41 int) binds: [B:40:0x00b0, B:37:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4 A[PHI: r8
  0x00b4: PHI (r8v38 int) = (r8v7 int), (r8v41 int) binds: [B:40:0x00b0, B:37:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    private static void a(short s, int i2, byte b, int i3, int i4, Object[] objArr) {
        int i5;
        int i6;
        boolean z;
        AFj1nSDK aFj1nSDK = new AFj1nSDK();
        StringBuilder sb = new StringBuilder();
        int i7 = i3 + ((int) (((long) d) ^ 7817788349036865294L));
        boolean z2 = i7 == -1;
        if (!(!z2)) {
            int i8 = $11 + 101;
            $10 = i8 % 128;
            if (i8 % 2 != 0) {
                throw null;
            }
            byte[] bArr = afInfoLog;
            if ((bArr != null ? ':' : '^') == ':') {
                int length = bArr.length;
                byte[] bArr2 = new byte[length];
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    bArr2[i9] = (byte) (((long) bArr[i9]) ^ 7817788349036865294L);
                    i9++;
                }
                bArr = bArr2;
            }
            if (bArr != null) {
                i7 = (byte) (((byte) (((long) afInfoLog[i4 + ((int) (((long) e) ^ 7817788349036865294L))]) ^ 7817788349036865294L)) + ((int) (((long) d) ^ 7817788349036865294L)));
            } else {
                i7 = (short) (((short) (((long) force[i4 + ((int) (((long) e) ^ 7817788349036865294L))]) ^ 7817788349036865294L)) + ((int) (((long) d) ^ 7817788349036865294L)));
            }
        }
        if (i7 > 0) {
            int i10 = $11 + 125;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                i5 = ((i4 / i7) - 5) - ((int) (((long) e) ^ 7817788349036865294L));
                if (z2) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
            } else {
                i5 = ((i4 + i7) - 2) + ((int) (((long) e) ^ 7817788349036865294L));
                if (z2) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
            }
            aFj1nSDK.AFInAppEventParameterName = i5 + i6;
            aFj1nSDK.valueOf = (char) (((int) (((long) v) ^ 7817788349036865294L)) + i2);
            sb.append(aFj1nSDK.valueOf);
            aFj1nSDK.values = aFj1nSDK.valueOf;
            byte[] bArr3 = afInfoLog;
            if (bArr3 != null) {
                int length2 = bArr3.length;
                byte[] bArr4 = new byte[length2];
                int i11 = $10 + 13;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                int i13 = 0;
                while (true) {
                    if (!(i13 < length2)) {
                        break;
                    }
                    bArr4[i13] = (byte) (((long) bArr3[i13]) ^ 7817788349036865294L);
                    i13++;
                }
                bArr3 = bArr4;
            }
            if (bArr3 != null) {
                int i14 = $11 + 57;
                $10 = i14 % 128;
                int i15 = i14 % 2;
                z = true;
            } else {
                z = false;
            }
            aFj1nSDK.AFKeystoreWrapper = 1;
            while (aFj1nSDK.AFKeystoreWrapper < i7) {
                if (z) {
                    byte[] bArr5 = afInfoLog;
                    int i16 = aFj1nSDK.AFInAppEventParameterName;
                    aFj1nSDK.AFInAppEventParameterName = i16 - 1;
                    aFj1nSDK.valueOf = (char) (aFj1nSDK.values + (((byte) (((byte) (((long) bArr5[i16]) ^ 7817788349036865294L)) + s)) ^ b));
                } else {
                    short[] sArr = force;
                    int i17 = aFj1nSDK.AFInAppEventParameterName;
                    aFj1nSDK.AFInAppEventParameterName = i17 - 1;
                    aFj1nSDK.valueOf = (char) (aFj1nSDK.values + (((short) (((short) (((long) sArr[i17]) ^ 7817788349036865294L)) + s)) ^ b));
                }
                sb.append(aFj1nSDK.valueOf);
                aFj1nSDK.values = aFj1nSDK.valueOf;
                aFj1nSDK.AFKeystoreWrapper++;
            }
        }
        objArr[0] = sb.toString();
    }
}
