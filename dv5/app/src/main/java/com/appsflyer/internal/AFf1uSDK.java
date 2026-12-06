package com.appsflyer.internal;

import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.share.LinkGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1uSDK extends AFf1tSDK<String> {
    private final UUID afInfoLog;
    private final String force;
    private final LinkGenerator i;
    private final String registerClient;
    private final LinkGenerator.ResponseListener v;
    private final Map<String, String> w;

    @Override // com.appsflyer.internal.AFf1tSDK, com.appsflyer.internal.AFe1fSDK
    public final long AFKeystoreWrapper() {
        return 3000L;
    }

    @Override // com.appsflyer.internal.AFf1tSDK
    protected final boolean force() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1tSDK
    protected final AppsFlyerRequestListener registerClient() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1tSDK
    protected final boolean unregisterClient() {
        return false;
    }

    public AFf1uSDK(AFd1nSDK aFd1nSDK, UUID uuid, String str, Map<String, String> map, String str2, LinkGenerator.ResponseListener responseListener, LinkGenerator linkGenerator) {
        super(AFe1bSDK.ONELINK, new AFe1bSDK[]{AFe1bSDK.RC_CDN}, aFd1nSDK, uuid.toString());
        this.afInfoLog = uuid;
        this.registerClient = str;
        this.w = new HashMap(map);
        this.v = responseListener;
        this.force = str2;
        this.i = linkGenerator;
    }

    @Override // com.appsflyer.internal.AFf1tSDK, com.appsflyer.internal.AFe1fSDK
    public final void valueOf() {
        super.valueOf();
        LinkGenerator.ResponseListener responseListener = this.v;
        if (responseListener != null) {
            if (this.AFKeystoreWrapper == AFe1cSDK.SUCCESS && this.AFLogger != null) {
                responseListener.onResponse((String) this.AFLogger.getBody());
                return;
            }
            Throwable thD = d();
            if (thD instanceof ParsingException) {
                if (((ParsingException) thD).getRawResponse().isSuccessful()) {
                    responseListener.onResponseError("Can't parse one link data");
                    return;
                } else {
                    responseListener.onResponse(this.i.generateLink());
                    return;
                }
            }
            responseListener.onResponse(this.i.generateLink());
        }
    }

    @Override // com.appsflyer.internal.AFf1tSDK
    protected final AFe1xSDK<String> valueOf(String str) {
        return ((AFf1tSDK) this).e.AFInAppEventType(this.registerClient, this.w, this.force, this.afInfoLog, str);
    }
}
