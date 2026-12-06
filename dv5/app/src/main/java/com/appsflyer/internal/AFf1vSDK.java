package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1dSDK.AnonymousClass4;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1vSDK extends AFe1fSDK<Boolean> {
    private static volatile boolean e;
    private final AFb1rSDK AFLogger;
    private final AFe1dSDK d;
    private final AFd1nSDK registerClient;
    private Boolean unregisterClient;

    @Override // com.appsflyer.internal.AFe1fSDK
    public final long AFKeystoreWrapper() {
        return 30000L;
    }

    @Override // com.appsflyer.internal.AFe1fSDK
    public final boolean values() {
        return false;
    }

    public AFf1vSDK(AFd1nSDK aFd1nSDK) {
        super(AFe1bSDK.LOAD_CACHE, new AFe1bSDK[0], "LoadCachedRequests");
        this.AFLogger = aFd1nSDK.afRDLog();
        this.d = aFd1nSDK.w();
        this.registerClient = aFd1nSDK;
    }

    public static boolean unregisterClient() {
        return e;
    }

    @Override // com.appsflyer.internal.AFe1fSDK
    public final AFe1cSDK AFInAppEventType() throws Exception {
        for (AFb1kSDK aFb1kSDK : this.AFLogger.valueOf()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1hSDK aFg1hSDK = AFg1hSDK.CACHE;
            StringBuilder sb = new StringBuilder("resending request: ");
            sb.append(aFb1kSDK.valueOf);
            aFLogger.i(aFg1hSDK, sb.toString());
            try {
                AFh1tSDK aFh1tSDK = new AFh1tSDK(values(aFb1kSDK), aFb1kSDK.AFInAppEventType(), aFb1kSDK.AFInAppEventParameterName, aFb1kSDK.AFKeystoreWrapper);
                AFe1dSDK aFe1dSDK = this.d;
                aFe1dSDK.values.execute(aFe1dSDK.new AnonymousClass4(new AFf1qSDK(aFh1tSDK, this.registerClient)));
            } catch (Exception e2) {
                AFLogger.INSTANCE.e(AFg1hSDK.QUEUE, "Failed to resend cached request", e2);
            }
        }
        this.unregisterClient = Boolean.TRUE;
        e = true;
        return AFe1cSDK.SUCCESS;
    }

    private static String values(AFb1kSDK aFb1kSDK) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = Long.parseLong(aFb1kSDK.AFInAppEventParameterName, 10);
        String str = aFb1kSDK.valueOf;
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("isCachedRequest", "true").appendQueryParameter("timeincache", String.valueOf((jCurrentTimeMillis - j) / 1000)).toString();
        } catch (Exception e2) {
            AFLogger.afErrorLogForExcManagerOnly("Couldn't parse the uri", e2);
            return str;
        }
    }
}
