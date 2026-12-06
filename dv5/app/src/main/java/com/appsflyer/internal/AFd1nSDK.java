package com.appsflyer.internal;

import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface AFd1nSDK {
    AFe1zSDK AFInAppEventParameterName();

    AFd1rSDK AFInAppEventType();

    AFd1xSDK AFKeystoreWrapper();

    AFi1fSDK AFLogger();

    AFh1gSDK AFLogger$LogLevel();

    AFg1gSDK AFVersionDeclaration();

    AFc1kSDK AppsFlyer2dXConversionCallback();

    AFc1eSDK afDebugLog();

    AFc1jSDK afErrorLog();

    AFh1aSDK afErrorLogForExcManagerOnly();

    AFb1cSDK afInfoLog();

    AFd1ySDK afLogForce();

    AFb1rSDK afRDLog();

    AFe1jSDK afVerboseLog();

    AFi1xSDK afWarnLog();

    AFg1qSDK d();

    AFf1eSDK e();

    AFi1kSDK force();

    AFd1sSDK getLevel();

    AFg1zSDK i();

    AFd1iSDK init();

    AFg1xSDK onInstallConversionDataLoadedNative();

    PurchaseHandler registerClient();

    AFg1bSDK unregisterClient();

    AFd1lSDK v();

    ScheduledExecutorService valueOf();

    ExecutorService values();

    AFe1dSDK w();
}
