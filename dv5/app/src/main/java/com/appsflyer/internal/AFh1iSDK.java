package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFh1iSDK {
    public final long AFInAppEventParameterName;
    public final long AFInAppEventType;
    public final String AFKeystoreWrapper;
    public final AFh1fSDK e;
    public final Throwable registerClient;
    public final String unregisterClient;
    public final int valueOf;
    public final String values;

    public AFh1iSDK(String str, String str2, long j, long j2, int i, AFh1fSDK aFh1fSDK, String str3, Throwable th) {
        this.AFKeystoreWrapper = str;
        this.values = str2;
        this.AFInAppEventParameterName = j;
        this.AFInAppEventType = j2;
        this.valueOf = i;
        this.e = aFh1fSDK;
        this.unregisterClient = str3;
        this.registerClient = th;
    }
}
