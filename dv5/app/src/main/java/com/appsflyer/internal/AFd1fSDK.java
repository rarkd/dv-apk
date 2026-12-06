package com.appsflyer.internal;

import android.os.Build;
import android.view.KeyEvent;
import com.appsflyer.AFLogger;
import com.google.common.net.HttpHeaders;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlin.time.DurationKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1fSDK implements AFd1iSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long afInfoLog = 157669476547063524L;
    private static int force = 0;
    private static int v = 1;
    private final Lazy AFInAppEventParameterName;
    private AFd1nSDK AFInAppEventType;
    private final Lazy AFKeystoreWrapper;
    private final Lazy AFLogger;
    private final Lazy d;
    private final Lazy e;
    private final String registerClient;
    private AFd1iSDK.AFa1zSDK unregisterClient;
    private final Lazy valueOf;
    private final Lazy values;

    public AFd1fSDK(AFd1nSDK aFd1nSDK) {
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        this.AFInAppEventType = aFd1nSDK;
        this.AFKeystoreWrapper = LazyKt.lazy(new Function0<AFf1eSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
            public final AFf1eSDK invoke() {
                AFf1eSDK aFf1eSDKE = AFd1fSDK.values(AFd1fSDK.this).e();
                Intrinsics.checkNotNullExpressionValue(aFf1eSDKE, "");
                return aFf1eSDKE;
            }
        });
        this.AFInAppEventParameterName = LazyKt.lazy(new Function0<AFd1rSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
            public final AFd1rSDK invoke() {
                AFd1rSDK aFd1rSDKAFInAppEventType = AFd1fSDK.values(AFd1fSDK.this).AFInAppEventType();
                Intrinsics.checkNotNullExpressionValue(aFd1rSDKAFInAppEventType, "");
                return aFd1rSDKAFInAppEventType;
            }
        });
        this.valueOf = LazyKt.lazy(new Function0<AFd1xSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
            public final AFd1xSDK invoke() {
                AFd1xSDK aFd1xSDKAFKeystoreWrapper = AFd1fSDK.values(AFd1fSDK.this).AFKeystoreWrapper();
                Intrinsics.checkNotNullExpressionValue(aFd1xSDKAFKeystoreWrapper, "");
                return aFd1xSDKAFKeystoreWrapper;
            }
        });
        this.values = LazyKt.lazy(new Function0<AFg1zSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final AFg1zSDK invoke() {
                AFg1zSDK aFg1zSDKI = AFd1fSDK.values(AFd1fSDK.this).i();
                Intrinsics.checkNotNullExpressionValue(aFg1zSDKI, "");
                return aFg1zSDKI;
            }
        });
        this.AFLogger = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFd1fSDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                ExecutorService executorServiceValues = AFd1fSDK.values(AFd1fSDK.this).values();
                Intrinsics.checkNotNullExpressionValue(executorServiceValues, "");
                return executorServiceValues;
            }
        });
        this.registerClient = "6.13.0";
        this.d = LazyKt.lazy(new Function0<AFd1hSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
            public final AFd1hSDK invoke() {
                AFd1lSDK aFd1lSDKV = AFd1fSDK.values(AFd1fSDK.this).v();
                Intrinsics.checkNotNullExpressionValue(aFd1lSDKV, "");
                return new AFd1hSDK(aFd1lSDKV);
            }
        });
        this.e = LazyKt.lazy(new Function0<AFd1dSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public final AFd1dSDK invoke() {
                return new AFd1dSDK(AFd1fSDK.this.AFInAppEventParameterName());
            }
        });
    }

    public static final /* synthetic */ AFd1nSDK values(AFd1fSDK aFd1fSDK) {
        int i = force + 73;
        v = i % 128;
        boolean z = i % 2 != 0;
        AFd1nSDK aFd1nSDK = aFd1fSDK.AFInAppEventType;
        if (z) {
            return aFd1nSDK;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final AFf1eSDK valueOf() {
        int i = v + 17;
        force = i % 128;
        int i2 = i % 2;
        AFf1eSDK aFf1eSDK = (AFf1eSDK) this.AFKeystoreWrapper.getValue();
        int i3 = v + 39;
        force = i3 % 128;
        if (i3 % 2 == 0) {
            return aFf1eSDK;
        }
        throw null;
    }

    private final AFd1rSDK AFInAppEventType() {
        int i = v + 57;
        force = i % 128;
        int i2 = i % 2;
        AFd1rSDK aFd1rSDK = (AFd1rSDK) this.AFInAppEventParameterName.getValue();
        int i3 = force + 87;
        v = i3 % 128;
        int i4 = i3 % 2;
        return aFd1rSDK;
    }

    private final AFd1xSDK d() {
        int i = force + 49;
        v = i % 128;
        if (!(i % 2 != 0)) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AFd1xSDK aFd1xSDK = (AFd1xSDK) this.valueOf.getValue();
        int i2 = v + 7;
        force = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 3 : (char) 23) == 23) {
            return aFd1xSDK;
        }
        int i3 = 66 / 0;
        return aFd1xSDK;
    }

    private final AFg1zSDK e() {
        int i = force + 85;
        v = i % 128;
        int i2 = i % 2;
        AFg1zSDK aFg1zSDK = (AFg1zSDK) this.values.getValue();
        int i3 = force + 121;
        v = i3 % 128;
        int i4 = i3 % 2;
        return aFg1zSDK;
    }

    private final ExecutorService AFLogger() {
        int i = v + 39;
        force = i % 128;
        if ((i % 2 != 0 ? (char) 29 : '.') == 29) {
            throw null;
        }
        ExecutorService executorService = (ExecutorService) this.AFLogger.getValue();
        int i2 = v + 121;
        force = i2 % 128;
        int i3 = i2 % 2;
        return executorService;
    }

    public final AFd1gSDK AFInAppEventParameterName() {
        int i = force + 31;
        v = i % 128;
        if (i % 2 != 0) {
            return (AFd1gSDK) this.d.getValue();
        }
        throw null;
    }

    private AFd1jSDK unregisterClient() {
        int i = v + 77;
        force = i % 128;
        int i2 = i % 2;
        AFd1jSDK aFd1jSDK = (AFd1jSDK) this.e.getValue();
        int i3 = v + 11;
        force = i3 % 128;
        if (i3 % 2 == 0) {
            return aFd1jSDK;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1iSDK
    public final void values(final Throwable th, final String str) {
        int i = force + 89;
        v = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFLogger().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AFd1fSDK.values(this.f$0, th, str);
            }
        });
        int i3 = v + 69;
        force = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public static final void values(AFd1fSDK aFd1fSDK, Throwable th, String str) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1lSDK aFh1lSDKRegisterClient = aFd1fSDK.registerClient();
        if (aFh1lSDKRegisterClient != null) {
            int i2 = force + 65;
            v = i2 % 128;
            int i3 = i2 % 2;
            if (!(!aFd1fSDK.AFInAppEventType(aFh1lSDKRegisterClient))) {
                z = true;
            }
            if (!(z ? false : true)) {
                int i4 = v + 109;
                force = i4 % 128;
                i = i4 % 2;
                aFd1fSDK.AFInAppEventParameterName().values(th, str);
                if (i == 0) {
                    return;
                }
                Object obj = null;
                try {
                    obj.hashCode();
                    throw null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i5 = force + 13;
        v = i5 % 128;
        int i6 = i5 % 2;
        z = false;
        if (!(z ? false : true)) {
            int i7 = v + 109;
            force = i7 % 128;
            i = i7 % 2;
            aFd1fSDK.AFInAppEventParameterName().values(th, str);
            if (i == 0) {
                return;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1iSDK
    public final void valueOf(AFd1iSDK.AFa1zSDK aFa1zSDK) {
        int i = force + 31;
        v = i % 128;
        if (!(i % 2 != 0)) {
            this.unregisterClient = aFa1zSDK;
            AFLogger().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.valueOf(this.f$0);
                }
            });
            int i2 = 85 / 0;
        } else {
            this.unregisterClient = aFa1zSDK;
            AFLogger().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.valueOf(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void valueOf(AFd1fSDK aFd1fSDK) {
        int i = force + 25;
        v = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(aFd1fSDK, "");
            aFd1fSDK.i();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        aFd1fSDK.i();
        int i2 = force + 105;
        v = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.internal.AFd1iSDK
    public final void values() {
        int i = v + 49;
        force = i % 128;
        if (!(i % 2 == 0)) {
            AFLogger().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.AFKeystoreWrapper(this.f$0);
                }
            });
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AFLogger().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AFd1fSDK.AFKeystoreWrapper(this.f$0);
            }
        });
        int i2 = v + 37;
        force = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFKeystoreWrapper(AFd1fSDK aFd1fSDK) {
        int i = force + 35;
        v = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFd1fSDK, "");
            aFd1fSDK.afInfoLog();
        } else {
            Intrinsics.checkNotNullParameter(aFd1fSDK, "");
            aFd1fSDK.afInfoLog();
            int i2 = 66 / 0;
        }
    }

    @Override // com.appsflyer.internal.AFd1iSDK
    public final void AFKeystoreWrapper() {
        int i = v + 91;
        force = i % 128;
        int i2 = i % 2;
        AFLogger().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AFd1fSDK.AFInAppEventType(this.f$0);
            }
        });
        int i3 = force + 31;
        v = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 66 / 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFInAppEventType(AFd1fSDK aFd1fSDK) {
        int i = v + 117;
        force = i % 128;
        if (!(i % 2 != 0)) {
            Intrinsics.checkNotNullParameter(aFd1fSDK, "");
            aFd1fSDK.w();
        } else {
            Intrinsics.checkNotNullParameter(aFd1fSDK, "");
            aFd1fSDK.w();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01d4 A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01df A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0200 A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x021e A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x023a A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x0125 A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0130 A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x0147 A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0178 A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0016, B:9:0x0024, B:12:0x004e, B:17:0x005b, B:19:0x0065, B:33:0x0081, B:139:0x024a, B:144:0x0253, B:146:0x0259, B:147:0x025d, B:34:0x0093, B:36:0x009b, B:38:0x009f, B:40:0x00b3, B:42:0x00bd, B:48:0x00ca, B:50:0x00d0, B:52:0x00d6, B:54:0x00e5, B:56:0x00eb, B:61:0x00ff, B:68:0x010f, B:72:0x0117, B:74:0x0125, B:76:0x0130, B:82:0x013c, B:84:0x0142, B:90:0x014e, B:92:0x0151, B:94:0x0157, B:96:0x015d, B:98:0x016a, B:100:0x0181, B:102:0x0187, B:108:0x0195, B:110:0x01a0, B:111:0x01a5, B:115:0x01ad, B:125:0x01c3, B:127:0x01d4, B:129:0x01df, B:134:0x01ff, B:135:0x0200, B:137:0x021e, B:138:0x023a, B:118:0x01b1, B:99:0x0178, B:85:0x0147, B:88:0x014c, B:64:0x0106, B:70:0x0115, B:25:0x0071, B:66:0x010c, B:86:0x014a, B:112:0x01a8, B:113:0x01ab, B:131:0x01fc), top: B:157:0x0001, inners: #0, #2, #3, #4 }] */
    private final synchronized void i() {
        long j;
        boolean z;
        Integer numValueOf;
        Pair<Integer, Integer> pairValueOf;
        int i;
        String str;
        int i2;
        int iIntValue;
        int iIntValue2;
        MatchGroup matchGroup;
        int i3;
        String value;
        boolean z2;
        Integer intOrNull;
        String value2;
        Integer intOrNull2;
        Integer intOrNull3;
        AFh1lSDK aFh1lSDKRegisterClient = registerClient();
        if (aFh1lSDKRegisterClient != null) {
            int i4 = v + 65;
            force = i4 % 128;
            int i5 = i4 % 2;
            j = aFh1lSDKRegisterClient.AFKeystoreWrapper;
        } else {
            j = -1;
        }
        if (j < TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
            AFg1mSDK.v$default(AFLogger.INSTANCE, AFg1hSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
            d().AFKeystoreWrapper("af_send_exc_to_server_window");
            AFInAppEventParameterName().AFInAppEventType();
            int i6 = v + 111;
            force = i6 % 128;
            int i7 = i6 % 2;
            return;
        }
        AFh1lSDK aFh1lSDKRegisterClient2 = registerClient();
        if (!(aFh1lSDKRegisterClient2 == null)) {
            int i8 = force + 1;
            v = i8 % 128;
            if (i8 % 2 == 0) {
                if (!(values(aFh1lSDKRegisterClient2))) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (values(aFh1lSDKRegisterClient2)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            d().AFKeystoreWrapper("af_send_exc_to_server_window");
            AFInAppEventParameterName().AFInAppEventType();
        } else {
            AFh1lSDK aFh1lSDKRegisterClient3 = registerClient();
            Pair<Integer, Integer> pairAFKeystoreWrapper = null;
            if (aFh1lSDKRegisterClient3 == null || (str = aFh1lSDKRegisterClient3.values) == null) {
                numValueOf = null;
            } else {
                Intrinsics.checkNotNullParameter(str, "");
                MatchResult matchResultMatchEntire = new Regex("(\\d+).(\\d+).(\\d+).*").matchEntire(str);
                if (matchResultMatchEntire != null) {
                    MatchGroup matchGroup2 = matchResultMatchEntire.getGroups().get(1);
                    if (matchGroup2 == null) {
                        iIntValue = 0;
                    } else {
                        String value3 = matchGroup2.getValue();
                        if ((value3 != null ? (char) 7 : (char) 4) == 7 && (intOrNull3 = StringsKt.toIntOrNull(value3)) != null) {
                            iIntValue = intOrNull3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                    int i9 = iIntValue * DurationKt.NANOS_IN_MILLIS;
                    MatchGroup matchGroup3 = matchResultMatchEntire.getGroups().get(2);
                    if (matchGroup3 != null && (value2 = matchGroup3.getValue()) != null) {
                        int i10 = v + 35;
                        force = i10 % 128;
                        if ((i10 % 2 != 0 ? (char) 17 : ']') != 17) {
                            intOrNull2 = StringsKt.toIntOrNull(value2);
                            iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
                        } else {
                            intOrNull2 = StringsKt.toIntOrNull(value2);
                            int i11 = 10 / 0;
                            if (intOrNull2 != null) {
                            }
                        }
                        int i12 = i9 + (iIntValue2 * 1000);
                        matchGroup = matchResultMatchEntire.getGroups().get(3);
                        if (matchGroup != null) {
                            i3 = v + 63;
                            force = i3 % 128;
                            if (i3 % 2 == 0) {
                                matchGroup.getValue();
                                throw null;
                            }
                            value = matchGroup.getValue();
                            if (value != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            int iIntValue3 = (!z2 || (intOrNull = StringsKt.toIntOrNull(value)) == null) ? 0 : intOrNull.intValue();
                            i2 = i12 + iIntValue3;
                            throw th;
                        }
                        i2 = i12 + iIntValue3;
                    }
                    int i13 = i9 + (iIntValue2 * 1000);
                    matchGroup = matchResultMatchEntire.getGroups().get(3);
                    if (matchGroup != null) {
                        i3 = v + 63;
                        force = i3 % 128;
                        if (i3 % 2 == 0) {
                            matchGroup.getValue();
                            throw null;
                        }
                        value = matchGroup.getValue();
                        if (value != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            i2 = i13 + iIntValue3;
                        }
                        throw th;
                    }
                    i2 = i13 + iIntValue3;
                } else {
                    i2 = -1;
                }
                numValueOf = Integer.valueOf(i2);
            }
            AFh1lSDK aFh1lSDKRegisterClient4 = registerClient();
            if (aFh1lSDKRegisterClient4 != null) {
                int i14 = force + 69;
                v = i14 % 128;
                int i15 = i14 % 2;
                String str2 = aFh1lSDKRegisterClient4.values;
                if (str2 != null) {
                    int i16 = force + 21;
                    v = i16 % 128;
                    int i17 = i16 % 2;
                    pairValueOf = AFe1wSDK.valueOf(str2);
                } else {
                    int i18 = v + 1;
                    force = i18 % 128;
                    int i19 = i18 % 2;
                    pairValueOf = null;
                }
            } else {
                int i110 = v + 1;
                force = i110 % 128;
                int i111 = i110 % 2;
                pairValueOf = null;
            }
            AFh1lSDK aFh1lSDKRegisterClient5 = registerClient();
            if (aFh1lSDKRegisterClient5 != null) {
                String str3 = aFh1lSDKRegisterClient5.values;
                if ((str3 != null ? 'Q' : 'T') == 'Q') {
                    int i20 = v + 95;
                    force = i20 % 128;
                    if (i20 % 2 != 0) {
                        AFe1wSDK.AFKeystoreWrapper(str3);
                        pairAFKeystoreWrapper.hashCode();
                        throw null;
                    }
                    pairAFKeystoreWrapper = AFe1wSDK.AFKeystoreWrapper(str3);
                    throw th;
                }
            }
            if (numValueOf != null) {
                if ((numValueOf.intValue() != -1 ? '*' : 'O') != '*') {
                }
                if (pairValueOf != null) {
                    i = v + 77;
                    force = i % 128;
                    if (i % 2 != 0) {
                        AFInAppEventParameterName().valueOf(pairValueOf.getFirst().intValue(), pairValueOf.getSecond().intValue());
                        int i21 = 48 / 0;
                    } else {
                        AFInAppEventParameterName().valueOf(pairValueOf.getFirst().intValue(), pairValueOf.getSecond().intValue());
                    }
                } else if (pairAFKeystoreWrapper != null) {
                    AFInAppEventParameterName().valueOf(pairAFKeystoreWrapper.getFirst().intValue(), pairAFKeystoreWrapper.getSecond().intValue());
                } else {
                    d().AFKeystoreWrapper("af_send_exc_to_server_window");
                    AFInAppEventParameterName().AFInAppEventType();
                }
            }
            if (pairValueOf == null) {
                AFInAppEventParameterName().values(this.registerClient);
            } else if (pairValueOf != null) {
                i = v + 77;
                force = i % 128;
                if (i % 2 != 0) {
                    AFInAppEventParameterName().valueOf(pairValueOf.getFirst().intValue(), pairValueOf.getSecond().intValue());
                    int i22 = 48 / 0;
                } else {
                    AFInAppEventParameterName().valueOf(pairValueOf.getFirst().intValue(), pairValueOf.getSecond().intValue());
                }
            } else if (pairAFKeystoreWrapper != null) {
                AFInAppEventParameterName().valueOf(pairAFKeystoreWrapper.getFirst().intValue(), pairAFKeystoreWrapper.getSecond().intValue());
            } else {
                d().AFKeystoreWrapper("af_send_exc_to_server_window");
                AFInAppEventParameterName().AFInAppEventType();
            }
        }
        AFd1iSDK.AFa1zSDK aFa1zSDK = this.unregisterClient;
        if (!(aFa1zSDK == null)) {
            AFh1lSDK aFh1lSDKRegisterClient6 = registerClient();
            aFa1zSDK.onConfigurationChanged(aFh1lSDKRegisterClient6 != null ? AFInAppEventType(aFh1lSDKRegisterClient6) : false);
        }
    }

    private final void afInfoLog() {
        int i = force + 35;
        v = i % 128;
        Object obj = null;
        if ((i % 2 == 0 ? ',' : ')') == ',') {
            registerClient();
            try {
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        AFh1lSDK aFh1lSDKRegisterClient = registerClient();
        if (aFh1lSDKRegisterClient != null) {
            if ((valueOf(aFh1lSDKRegisterClient) ? ']' : 'M') != ']') {
                AFg1mSDK.v$default(AFLogger.INSTANCE, AFg1hSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
                return;
            }
            int i2 = v + 11;
            force = i2 % 128;
            if (i2 % 2 != 0) {
                String str = e().registerClient;
                try {
                    throw null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            String str2 = e().registerClient;
            if (str2 != null) {
                String string = new JSONObject(valueOf(AFKeystoreWrapper(aFh1lSDKRegisterClient), AFInAppEventParameterName().AFInAppEventParameterName())).toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
                Intrinsics.checkNotNullExpressionValue(str2, "");
                values(string, str2);
            }
        }
    }

    private final synchronized void w() {
        int i = force + 33;
        v = i % 128;
        int i2 = i % 2;
        AFh1lSDK aFh1lSDKRegisterClient = registerClient();
        boolean zAFInAppEventType = false;
        if (aFh1lSDKRegisterClient != null) {
            if (aFh1lSDKRegisterClient.AFInAppEventType == -1) {
                d().AFKeystoreWrapper("af_send_exc_to_server_window");
            } else {
                if (d().AFInAppEventType("af_send_exc_to_server_window", -1L) != -1) {
                    zAFInAppEventType = true;
                }
                if (!zAFInAppEventType) {
                    int i3 = v + 81;
                    force = i3 % 128;
                    if (i3 % 2 != 0) {
                        AFInAppEventParameterName(aFh1lSDKRegisterClient);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    AFInAppEventParameterName(aFh1lSDKRegisterClient);
                }
            }
            zAFInAppEventType = AFInAppEventType(aFh1lSDKRegisterClient);
        }
        AFd1iSDK.AFa1zSDK aFa1zSDK = this.unregisterClient;
        if (aFa1zSDK != null) {
            aFa1zSDK.onConfigurationChanged(zAFInAppEventType);
            int i4 = v + 1;
            force = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void AFInAppEventParameterName(AFh1lSDK aFh1lSDK) {
        int i;
        long jCurrentTimeMillis;
        int i2 = v + 67;
        force = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 14 : (char) 31) != 31) {
            i = aFh1lSDK.valueOf;
            jCurrentTimeMillis = System.currentTimeMillis() / TimeUnit.DAYS.toMillis(aFh1lSDK.AFInAppEventType);
        } else {
            i = aFh1lSDK.valueOf;
            jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(aFh1lSDK.AFInAppEventType);
        }
        AFd1xSDK aFd1xSDKD = d();
        aFd1xSDKD.AFInAppEventParameterName("af_send_exc_to_server_window", jCurrentTimeMillis);
        aFd1xSDKD.AFInAppEventParameterName("af_send_exc_min", i);
        int i3 = force + 5;
        v = i3 % 128;
        if ((i3 % 2 == 0 ? ']' : '+') != ']') {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Map<String, String> AFKeystoreWrapper(AFh1lSDK aFh1lSDK) {
        Object[] objArr = new Object[1];
        a("읋\uf0aaꢪ悔ᢉ", KeyEvent.keyCodeFromString("") + 14321, objArr);
        AFd1rSDK aFd1rSDKAFInAppEventType = AFInAppEventType();
        Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to(((String) objArr[0]).intern(), Build.BRAND), TuplesKt.to("model", Build.MODEL), TuplesKt.to("app_id", AFInAppEventType().AFKeystoreWrapper.AFInAppEventParameterName.getPackageName()), TuplesKt.to("p_ex", new AFb1gSDK().AFInAppEventType()), TuplesKt.to("api", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to("sdk", this.registerClient), TuplesKt.to("uid", AFb1lSDK.values(aFd1rSDKAFInAppEventType.AFKeystoreWrapper, aFd1rSDKAFInAppEventType.AFInAppEventParameterName)), TuplesKt.to("exc_config", aFh1lSDK.AFInAppEventType()));
        int i = v + 99;
        force = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return mapMapOf;
    }

    private static Map<String, Object> valueOf(Map<String, ? extends Object> map, List<AFd1oSDK> list) {
        int i = v + 115;
        force = i % 128;
        int i2 = i % 2;
        Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("deviceInfo", map), TuplesKt.to("excs", AFd1eSDK.values(list)));
        int i3 = v + 97;
        force = i3 % 128;
        if ((i3 % 2 != 0 ? 'M' : Typography.amp) == '&') {
            return mapMapOf;
        }
        int i4 = 33 / 0;
        return mapMapOf;
    }

    private final boolean valueOf(AFh1lSDK aFh1lSDK) {
        int i = force + 85;
        v = i % 128;
        int i2 = i % 2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAFInAppEventType = d().AFInAppEventType("af_send_exc_to_server_window", -1L);
        if (!(aFh1lSDK.AFKeystoreWrapper < TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis))) {
            if (jAFInAppEventType != -1) {
                if ((jAFInAppEventType < jCurrentTimeMillis ? '\n' : 'O') != '\n') {
                    int iValueOf = d().valueOf("af_send_exc_min", -1);
                    if (iValueOf != -1) {
                        int i3 = v + 89;
                        force = i3 % 128;
                        int i4 = i3 % 2;
                        if (!(AFInAppEventParameterName().valueOf() < iValueOf)) {
                            return values(aFh1lSDK);
                        }
                    }
                }
            }
        }
        return false;
    }

    private final boolean AFInAppEventType(AFh1lSDK aFh1lSDK) {
        int i = v + 25;
        force = i % 128;
        int i2 = i % 2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAFInAppEventType = d().AFInAppEventType("af_send_exc_to_server_window", -1L);
        if (aFh1lSDK.AFKeystoreWrapper < TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)) {
            return false;
        }
        if ((jAFInAppEventType != -1 ? '*' : 'Z') != 'Z' && jAFInAppEventType >= jCurrentTimeMillis) {
            return values(aFh1lSDK);
        }
        int i3 = force + 89;
        v = i3 % 128;
        if ((i3 % 2 == 0 ? ',' : '2') != ',') {
            return false;
        }
        throw null;
    }

    private final boolean values(AFh1lSDK aFh1lSDK) {
        new AFd1cSDK();
        String str = this.registerClient;
        String str2 = aFh1lSDK.values;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean zAFInAppEventType = AFd1cSDK.AFInAppEventType(str, str2);
        int i = v + 57;
        force = i % 128;
        int i2 = i % 2;
        return zAFInAppEventType;
    }

    private final AFh1lSDK registerClient() {
        int i = force + 67;
        v = i % 128;
        int i2 = i % 2;
        AFh1nSDK aFh1nSDK = valueOf().valueOf.AFInAppEventType;
        if ((aFh1nSDK != null ? '4' : (char) 15) != '4') {
            return null;
        }
        AFh1mSDK aFh1mSDK = aFh1nSDK.AFInAppEventType;
        if ((aFh1mSDK != null ? 'X' : 'K') == 'K') {
            return null;
        }
        AFh1lSDK aFh1lSDK = aFh1mSDK.valueOf;
        int i3 = force + 53;
        v = i3 % 128;
        int i4 = i3 % 2;
        return aFh1lSDK;
    }

    private final void values(String str, String str2) {
        int i = v + 39;
        force = i % 128;
        int i2 = i % 2;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        unregisterClient().AFKeystoreWrapper(bytes, MapsKt.mapOf(TuplesKt.to(HttpHeaders.AUTHORIZATION, AFb1mSDK.AFInAppEventParameterName(str, str2))), 2000);
        int i3 = force + 69;
        v = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 6 : Typography.amp) != 6) {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    private static void a(String str, int i, Object[] objArr) {
        int i2 = $11 + 37;
        $10 = i2 % 128;
        Object charArray = str;
        if ((i2 % 2 != 0 ? '/' : (char) 11) != 11) {
            int i3 = 36 / 0;
            charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFj1mSDK aFj1mSDK = new AFj1mSDK();
        aFj1mSDK.AFInAppEventType = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFj1mSDK.valueOf = 0;
        while (aFj1mSDK.valueOf < cArr.length) {
            jArr[aFj1mSDK.valueOf] = (((long) cArr[aFj1mSDK.valueOf]) ^ (((long) aFj1mSDK.valueOf) * ((long) aFj1mSDK.AFInAppEventType))) ^ (afInfoLog ^ (-6248676346930026035L));
            aFj1mSDK.valueOf++;
            int i4 = $11 + 49;
            $10 = i4 % 128;
            int i5 = i4 % 2;
        }
        char[] cArr2 = new char[length];
        aFj1mSDK.valueOf = 0;
        while (true) {
            if (aFj1mSDK.valueOf >= cArr.length) {
                break;
            }
            cArr2[aFj1mSDK.valueOf] = (char) jArr[aFj1mSDK.valueOf];
            aFj1mSDK.valueOf++;
        }
        String str2 = new String(cArr2);
        int i6 = $10 + 27;
        $11 = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
        objArr[0] = str2;
    }
}
