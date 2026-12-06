package com.appsflyer.internal;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.adjust.sdk.Constants;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class AFi1pSDK extends AFi1ySDK {
    private final ExecutorService AFKeystoreWrapper;
    public final Map<String, Object> valueOf;

    public AFi1pSDK(Runnable runnable, ExecutorService executorService, AFd1rSDK aFd1rSDK) {
        super("store", Constants.REFERRER_API_GOOGLE, aFd1rSDK, runnable);
        this.valueOf = new HashMap();
        this.AFKeystoreWrapper = executorService;
    }

    private boolean AFInAppEventType(Context context) {
        if (!AFInAppEventParameterName()) {
            return false;
        }
        try {
            Class.forName("com.android.installreferrer.api.InstallReferrerClient");
            if (AFb1qSDK.AFInAppEventType(context, "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE")) {
                AFLogger.INSTANCE.d(AFg1hSDK.REFERRER, "Install referrer is allowed");
                return true;
            }
            AFLogger.INSTANCE.d(AFg1hSDK.REFERRER, "Install referrer is not allowed");
            return false;
        } catch (ClassNotFoundException e) {
            AFLogger.afErrorLogForExcManagerOnly("InstallReferrerClient not found", e);
            AFLogger.INSTANCE.v(AFg1hSDK.REFERRER, "Class com.android.installreferrer.api.InstallReferrerClient not found");
            return false;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1hSDK.REFERRER, "An error occurred while trying to verify manifest : ".concat("com.android.installreferrer.api.InstallReferrerClient"), th);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFi1nSDK
    public final void values(Context context) {
        if (AFInAppEventType(context)) {
            this.d = System.currentTimeMillis();
            this.unregisterClient = AFi1nSDK.AFa1uSDK.STARTED;
            addObserver(new AFi1nSDK.AnonymousClass3());
            try {
                InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(context).build();
                AFLogger.INSTANCE.d(AFg1hSDK.REFERRER, "Connecting to Install Referrer Library...");
                installReferrerClientBuild.startConnection(new AnonymousClass5(installReferrerClientBuild, context));
            } catch (Throwable th) {
                AFLogger.INSTANCE.e(AFg1hSDK.REFERRER, "referrerClient -> startConnection", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFi1pSDK$5, reason: invalid class name */
    final class AnonymousClass5 implements InstallReferrerStateListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ InstallReferrerClient val$referrerClient;

        AnonymousClass5(InstallReferrerClient installReferrerClient, Context context) {
            this.val$referrerClient = installReferrerClient;
            this.val$context = context;
        }

        /* JADX INFO: renamed from: lambda$onInstallReferrerSetupFinished$0$com-appsflyer-internal-AFi1pSDK$5, reason: not valid java name */
        /* synthetic */ void m35x1bedb526(InstallReferrerClient installReferrerClient, Context context, int i) {
            AFi1pSDK.this.AFInAppEventType(installReferrerClient, context, i);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerSetupFinished(final int i) {
            ExecutorService executorService = AFi1pSDK.this.AFKeystoreWrapper;
            final InstallReferrerClient installReferrerClient = this.val$referrerClient;
            final Context context = this.val$context;
            executorService.execute(new Runnable() { // from class: com.appsflyer.internal.AFi1pSDK$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m35x1bedb526(installReferrerClient, context, i);
                }
            });
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerServiceDisconnected() {
            AFLogger.INSTANCE.d(AFg1hSDK.REFERRER, "Install Referrer service disconnected");
        }
    }

    protected final void AFInAppEventType(InstallReferrerClient installReferrerClient, Context context, int i) {
        this.valueOf.put("code", String.valueOf(i));
        this.values.put("api_ver", Long.valueOf(AFb1qSDK.AFInAppEventParameterName(context, "com.android.vending")));
        this.values.put("api_ver_name", AFb1qSDK.AFKeystoreWrapper(context, "com.android.vending"));
        if (i == -1) {
            AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "InstallReferrer SERVICE_DISCONNECTED");
            this.values.put("response", "SERVICE_DISCONNECTED");
        } else if (i == 0) {
            this.values.put("response", "OK");
            try {
                AFLogger.INSTANCE.d(AFg1hSDK.REFERRER, "InstallReferrer connected");
                if (installReferrerClient.isReady()) {
                    ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null) {
                        this.valueOf.put("val", installReferrer2);
                        this.values.put(Constants.REFERRER, installReferrer2);
                    }
                    long referrerClickTimestampSeconds = installReferrer.getReferrerClickTimestampSeconds();
                    this.valueOf.put("clk", Long.toString(referrerClickTimestampSeconds));
                    this.values.put("click_ts", Long.valueOf(referrerClickTimestampSeconds));
                    long installBeginTimestampSeconds = installReferrer.getInstallBeginTimestampSeconds();
                    this.valueOf.put("install", Long.toString(installBeginTimestampSeconds));
                    this.values.put("install_begin_ts", Long.valueOf(installBeginTimestampSeconds));
                    HashMap map = new HashMap();
                    try {
                        boolean googlePlayInstantParam = installReferrer.getGooglePlayInstantParam();
                        this.valueOf.put("instant", Boolean.valueOf(googlePlayInstantParam));
                        map.put("instant", Boolean.valueOf(googlePlayInstantParam));
                    } catch (NoSuchMethodError e) {
                        AFLogger.afErrorLogForExcManagerOnly("getGooglePlayInstantParam not exist", e);
                    }
                    try {
                        map.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                        map.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                        map.put("install_version", installReferrer.getInstallVersion());
                    } catch (NoSuchMethodError e2) {
                        AFLogger.INSTANCE.e(AFg1hSDK.REFERRER, "some method not exist", e2, false, false);
                    }
                    if (!map.isEmpty()) {
                        this.values.put("google_custom", map);
                    }
                    installReferrerClient.endConnection();
                } else {
                    AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "ReferrerClient: InstallReferrer is not ready");
                    this.valueOf.put(NotificationCompat.CATEGORY_ERROR, "ReferrerClient: InstallReferrer is not ready");
                }
            } catch (Throwable th) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1hSDK aFg1hSDK = AFg1hSDK.REFERRER;
                StringBuilder sb = new StringBuilder("Failed to get install referrer: ");
                sb.append(th.getMessage());
                aFLogger.w(aFg1hSDK, sb.toString());
                this.valueOf.put(NotificationCompat.CATEGORY_ERROR, th.getMessage());
                AFLogger.INSTANCE.e(AFg1hSDK.REFERRER, "Failed to get install referrer", th, false, false);
            }
        } else if (i == 1) {
            this.values.put("response", "SERVICE_UNAVAILABLE");
            AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "InstallReferrer not supported");
        } else if (i == 2) {
            AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "InstallReferrer FEATURE_NOT_SUPPORTED");
            this.values.put("response", "FEATURE_NOT_SUPPORTED");
        } else if (i == 3) {
            AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "InstallReferrer DEVELOPER_ERROR");
            this.values.put("response", "DEVELOPER_ERROR");
        } else {
            AFLogger.INSTANCE.w(AFg1hSDK.REFERRER, "responseCode not found.");
        }
        AFLogger.INSTANCE.d(AFg1hSDK.REFERRER, "Install Referrer collected locally");
        AFInAppEventType();
    }
}
