package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1kSDK implements AFd1nSDK {
    private static final int valueOf = (int) TimeUnit.SECONDS.toMillis(30);
    public final AFd1lSDK AFInAppEventParameterName = new AFd1lSDK();
    private ExecutorService AFInAppEventType;
    private ScheduledExecutorService AFKeystoreWrapper;
    private AFe1vSDK AFLogger;
    private AFc1jSDK AFLogger$LogLevel;
    private AFd1vSDK AFVersionDeclaration;
    private AFh1aSDK AppsFlyer2dXConversionCallback;
    private AFb1rSDK afDebugLog;
    private AFg1zSDK afErrorLog;
    private AFd1ySDK afErrorLogForExcManagerOnly;
    private AFi1fSDK afInfoLog;
    private AFc1eSDK afLogForce;
    private AFd1fSDK afRDLog;
    private AFi1xSDK afVerboseLog;
    private AFe1jSDK afWarnLog;
    private AFg1bSDK d;
    private AFd1rSDK e;
    private AFi1kSDK force;
    private AFh1gSDK getLevel;
    private AFb1cSDK i;
    private AFb1zSDK init;
    private AFg1xSDK onAppOpenAttributionNative;
    private AFd1sSDK onConversionDataSuccess;
    private AFg1sSDK onDeepLinkingNative;
    private AFg1gSDK onInstallConversionDataLoadedNative;
    private AFc1kSDK onInstallConversionFailureNative;
    private PurchaseHandler registerClient;
    private AFf1eSDK unregisterClient;
    private AFe1dSDK v;
    private ExecutorService values;
    private AFg1qSDK w;

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFe1zSDK AFInAppEventParameterName() {
        return new AFe1zSDK(onAppOpenAttributionNative(), AFInAppEventType(), AppsFlyerProperties.getInstance(), afVerboseLog());
    }

    private synchronized AFe1vSDK onAppOpenAttributionNative() {
        if (this.AFLogger == null) {
            this.AFLogger = new AFe1vSDK(new AFe1sSDK(valueOf), values());
        }
        return this.AFLogger;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized ExecutorService values() {
        if (this.values == null) {
            this.values = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
        }
        return this.values;
    }

    private synchronized ExecutorService onInstallConversionFailureNative() {
        if (this.AFInAppEventType == null) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
            this.AFInAppEventType = executorServiceNewSingleThreadExecutor;
        }
        return this.AFInAppEventType;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized ScheduledExecutorService valueOf() {
        if (this.AFKeystoreWrapper == null) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(2);
            Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "");
            this.AFKeystoreWrapper = scheduledExecutorServiceNewScheduledThreadPool;
        }
        return this.AFKeystoreWrapper;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFd1rSDK AFInAppEventType() {
        if (this.e == null) {
            AFd1lSDK aFd1lSDKV = v();
            Context context = this.AFInAppEventParameterName.AFInAppEventParameterName;
            if (context != null) {
                this.e = new AFd1rSDK(aFd1lSDKV, new AFd1pSDK(AFb1vSDK.AFInAppEventParameterName(context)));
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.e;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFd1xSDK AFKeystoreWrapper() {
        Context context = this.AFInAppEventParameterName.AFInAppEventParameterName;
        if (context != null) {
            return new AFd1pSDK(AFb1vSDK.AFInAppEventParameterName(context));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized PurchaseHandler registerClient() {
        if (this.registerClient == null) {
            this.registerClient = new PurchaseHandler(this);
        }
        return this.registerClient;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFf1eSDK e() {
        if (this.unregisterClient == null) {
            AFf1gSDK aFf1gSDK = new AFf1gSDK(AFKeystoreWrapper());
            this.unregisterClient = new AFf1eSDK(new AFf1cSDK(), AFInAppEventType(), i(), aFf1gSDK, new AFe1zSDK(onAppOpenAttributionNative(), AFInAppEventType(), AppsFlyerProperties.getInstance(), afVerboseLog()), new AFf1dSDK(AFInAppEventType(), aFf1gSDK), w());
        }
        return this.unregisterClient;
    }

    private synchronized AFg1sSDK onResponseNative() {
        if (this.onDeepLinkingNative == null) {
            this.onDeepLinkingNative = new AFg1sSDK(v(), AFInAppEventType());
        }
        return this.onDeepLinkingNative;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFg1bSDK unregisterClient() {
        if (this.d == null) {
            this.d = new AFg1bSDK(AFKeystoreWrapper());
        }
        return this.d;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFg1qSDK d() {
        if (this.w == null) {
            Context context = this.AFInAppEventParameterName.AFInAppEventParameterName;
            if (context == null) {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
            if (this.afVerboseLog == null) {
                this.afVerboseLog = new AFi1vSDK();
            }
            AFi1xSDK aFi1xSDK = this.afVerboseLog;
            if (this.AFVersionDeclaration == null) {
                this.AFVersionDeclaration = new AFa1tSDK();
            }
            AFd1vSDK aFd1vSDK = this.AFVersionDeclaration;
            if (this.afInfoLog == null) {
                Context context2 = this.AFInAppEventParameterName.AFInAppEventParameterName;
                if (context2 != null) {
                    this.afInfoLog = new AFi1hSDK(context2, onInstallConversionFailureNative());
                } else {
                    throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                }
            }
            AFi1fSDK aFi1fSDK = this.afInfoLog;
            if (this.init == null) {
                this.init = new AFa1bSDK();
            }
            AFb1zSDK aFb1zSDK = this.init;
            AFg1bSDK aFg1bSDKUnregisterClient = unregisterClient();
            AFd1xSDK aFd1xSDKAFKeystoreWrapper = AFKeystoreWrapper();
            AFd1rSDK aFd1rSDKAFInAppEventType = AFInAppEventType();
            if (this.getLevel == null) {
                Context context3 = this.AFInAppEventParameterName.AFInAppEventParameterName;
                if (context3 != null) {
                    this.getLevel = new AFh1gSDK(context3);
                } else {
                    throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                }
            }
            AFh1gSDK aFh1gSDK = this.getLevel;
            AFg1zSDK aFg1zSDKI = i();
            AFb1gSDK aFb1gSDK = new AFb1gSDK();
            AFd1lSDK aFd1lSDKV = v();
            AFg1sSDK aFg1sSDKOnResponseNative = onResponseNative();
            if (this.onConversionDataSuccess == null) {
                this.onConversionDataSuccess = new AFd1sSDK();
            }
            this.w = new AFg1nSDK(context, aFi1xSDK, aFd1vSDK, aFi1fSDK, aFb1zSDK, aFg1bSDKUnregisterClient, aFd1xSDKAFKeystoreWrapper, aFd1rSDKAFInAppEventType, aFh1gSDK, aFg1zSDKI, aFb1gSDK, aFd1lSDKV, aFg1sSDKOnResponseNative, this.onConversionDataSuccess);
        }
        return this.w;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFi1fSDK AFLogger() {
        if (this.afInfoLog == null) {
            Context context = this.AFInAppEventParameterName.AFInAppEventParameterName;
            if (context != null) {
                this.afInfoLog = new AFi1hSDK(context, onInstallConversionFailureNative());
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.afInfoLog;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFe1dSDK w() {
        if (this.v == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 300L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.AFd1kSDK.3
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
                public boolean offer(Runnable runnable) {
                    if (isEmpty()) {
                        return super.offer(runnable);
                    }
                    return false;
                }
            }, new AFa1zSDK());
            threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.AFd1kSDK$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                    AFd1kSDK.valueOf(runnable, threadPoolExecutor2);
                }
            });
            this.v = new AFe1dSDK(threadPoolExecutor);
        }
        return this.v;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFb1cSDK afInfoLog() {
        if (this.i == null) {
            this.i = new AFb1hSDK(this);
        }
        return this.i;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFi1kSDK force() {
        if (this.force == null) {
            this.force = new AFi1kSDK(this);
        }
        return this.force;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFg1zSDK i() {
        if (this.afErrorLog == null) {
            this.afErrorLog = new AFg1zSDK(v(), new AFf1bSDK());
        }
        return this.afErrorLog;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFd1lSDK v() {
        return this.AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFb1rSDK afRDLog() {
        if (this.afDebugLog == null) {
            this.afDebugLog = new AFb1iSDK(v());
        }
        return this.afDebugLog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFd1nSDK
    /* JADX INFO: renamed from: onAttributionFailureNative, reason: merged with bridge method [inline-methods] */
    public synchronized AFd1fSDK init() {
        if (this.afRDLog == null) {
            this.afRDLog = new AFd1fSDK(this);
        }
        return this.afRDLog;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFe1jSDK afVerboseLog() {
        if (this.afWarnLog == null) {
            this.afWarnLog = new AFe1jSDK(AFInAppEventType(), AFKeystoreWrapper());
        }
        return this.afWarnLog;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFi1xSDK afWarnLog() {
        if (this.afVerboseLog == null) {
            this.afVerboseLog = new AFi1vSDK();
        }
        return this.afVerboseLog;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFc1jSDK afErrorLog() {
        if (this.AFLogger$LogLevel == null) {
            this.AFLogger$LogLevel = new AFc1jSDK(this);
        }
        return this.AFLogger$LogLevel;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final synchronized AFc1eSDK afDebugLog() {
        if (this.afLogForce == null) {
            this.afLogForce = new AFc1gSDK(v());
        }
        return this.afLogForce;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFh1gSDK AFLogger$LogLevel() {
        if (this.getLevel == null) {
            Context context = this.AFInAppEventParameterName.AFInAppEventParameterName;
            if (context != null) {
                this.getLevel = new AFh1gSDK(context);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.getLevel;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFh1aSDK afErrorLogForExcManagerOnly() {
        if (this.AppsFlyer2dXConversionCallback == null) {
            this.AppsFlyer2dXConversionCallback = new AFi1uSDK();
        }
        return this.AppsFlyer2dXConversionCallback;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFd1sSDK getLevel() {
        if (this.onConversionDataSuccess == null) {
            this.onConversionDataSuccess = new AFd1sSDK();
        }
        return this.onConversionDataSuccess;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFd1ySDK afLogForce() {
        if (this.afErrorLogForExcManagerOnly == null) {
            ExecutorService executorServiceOnInstallConversionFailureNative = onInstallConversionFailureNative();
            ScheduledExecutorService scheduledExecutorServiceValueOf = valueOf();
            AFc1jSDK aFc1jSDKAfErrorLog = afErrorLog();
            if (this.AppsFlyer2dXConversionCallback == null) {
                this.AppsFlyer2dXConversionCallback = new AFi1uSDK();
            }
            this.afErrorLogForExcManagerOnly = new AFd1uSDK(executorServiceOnInstallConversionFailureNative, scheduledExecutorServiceValueOf, aFc1jSDKAfErrorLog, this.AppsFlyer2dXConversionCallback);
        }
        return this.afErrorLogForExcManagerOnly;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFg1gSDK AFVersionDeclaration() {
        if (this.onInstallConversionDataLoadedNative == null) {
            this.onInstallConversionDataLoadedNative = new AFg1eSDK(this);
        }
        return this.onInstallConversionDataLoadedNative;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFg1xSDK onInstallConversionDataLoadedNative() {
        if (this.onAppOpenAttributionNative == null) {
            Context context = this.AFInAppEventParameterName.AFInAppEventParameterName;
            if (context != null) {
                AFg1wSDK aFg1wSDK = new AFg1wSDK(context, AppsFlyerProperties.getInstance());
                if (this.onConversionDataSuccess == null) {
                    this.onConversionDataSuccess = new AFd1sSDK();
                }
                this.onAppOpenAttributionNative = new AFg1ySDK(aFg1wSDK, this.onConversionDataSuccess, AppsFlyerProperties.getInstance());
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.onAppOpenAttributionNative;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFc1kSDK AppsFlyer2dXConversionCallback() {
        if (this.onInstallConversionFailureNative == null) {
            this.onInstallConversionFailureNative = new AFc1pSDK(AFKeystoreWrapper());
        }
        return this.onInstallConversionFailureNative;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void valueOf(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e);
            Thread.currentThread().interrupt();
        }
    }

    static class AFa1zSDK implements ThreadFactory {
        private static final AtomicInteger valueOf = new AtomicInteger();
        private final AtomicInteger AFKeystoreWrapper = new AtomicInteger();

        public AFa1zSDK() {
            valueOf.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i = valueOf.get();
            int iIncrementAndGet = this.AFKeystoreWrapper.incrementAndGet();
            StringBuilder sb = new StringBuilder("queue-");
            sb.append(i);
            sb.append("-");
            sb.append(iIncrementAndGet);
            return new Thread(runnable, sb.toString());
        }
    }
}
