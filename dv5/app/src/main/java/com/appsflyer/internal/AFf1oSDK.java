package com.appsflyer.internal;

import android.content.Context;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.appsflyer.AFLogger;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1oSDK extends AFe1fSDK<Map<String, Object>> {
    private static final int e = (int) TimeUnit.SECONDS.toMillis(2);
    private Map<String, Object> AFLogger;
    private final Uri d;
    private final Context registerClient;
    private final AFc1oSDK unregisterClient;
    private final List<String> w;

    @Override // com.appsflyer.internal.AFe1fSDK
    public final long AFKeystoreWrapper() {
        return 60000L;
    }

    @Override // com.appsflyer.internal.AFe1fSDK
    public final boolean values() {
        return false;
    }

    public AFf1oSDK(Context context, AFc1oSDK aFc1oSDK, Uri uri, List<String> list) {
        super(AFe1bSDK.RESOLVE_ESP, new AFe1bSDK[]{AFe1bSDK.RC_CDN}, "ResolveEsp");
        this.registerClient = context;
        this.unregisterClient = aFc1oSDK;
        this.d = uri;
        this.w = list;
    }

    @Override // com.appsflyer.internal.AFe1fSDK
    public final AFe1cSDK AFInAppEventType() throws Exception {
        Integer num = null;
        if (!valueOf(this.d.toString())) {
            AFb1vSDK.valueOf().values(this.registerClient, this.unregisterClient, this.d, null);
            return AFe1cSDK.SUCCESS;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = this.d.toString();
        ArrayList arrayList = new ArrayList();
        String str = null;
        int i = 0;
        while (i < 5) {
            Map<String, Object> mapValues = values(Uri.parse(string));
            String str2 = (String) mapValues.get("res");
            Integer num2 = (Integer) mapValues.get(NotificationCompat.CATEGORY_STATUS);
            String str3 = (String) mapValues.get(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (str2 == null || !valueOf(str2)) {
                str = str3;
                string = str2;
                num = num2;
                break;
            }
            if (i < 4) {
                arrayList.add(str2);
            }
            i++;
            str = str3;
            string = str2;
            num = num2;
        }
        HashMap map = new HashMap();
        map.put("res", string != null ? string : "");
        map.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(num != null ? num.intValue() : -1));
        if (str != null) {
            map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str);
        }
        if (!arrayList.isEmpty()) {
            map.put("redirects", arrayList);
        }
        map.put("latency", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        synchronized (this.unregisterClient) {
            this.unregisterClient.AFInAppEventType("af_deeplink_r", map);
            this.unregisterClient.AFInAppEventType("af_deeplink", this.d.toString());
        }
        AFb1vSDK.valueOf().values(this.registerClient, this.unregisterClient, string != null ? Uri.parse(string) : this.d, this.d);
        this.AFLogger = map;
        return AFe1cSDK.SUCCESS;
    }

    private static Map<String, Object> values(Uri uri) {
        HashMap map = new HashMap();
        try {
            StringBuilder sb = new StringBuilder("ESP deeplink resolving is started: ");
            sb.append(uri.toString());
            AFLogger.afDebugLog(sb.toString());
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
            httpURLConnection.setInstanceFollowRedirects(false);
            int i = e;
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
            httpURLConnection.setRequestProperty("af-esp", "6.13.0");
            int responseCode = httpURLConnection.getResponseCode();
            map.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(responseCode));
            if (300 <= responseCode && responseCode <= 305) {
                map.put("res", httpURLConnection.getHeaderField(HttpHeaders.LOCATION));
            }
            httpURLConnection.disconnect();
            AFLogger.afDebugLog("ESP deeplink resolving is finished");
        } catch (Throwable th) {
            map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.getLocalizedMessage());
            AFLogger.afErrorLog(th.getMessage(), th);
        }
        return map;
    }

    private boolean valueOf(String str) {
        if (str.contains("af_tranid=")) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Validate if link ");
        sb.append(str);
        sb.append(" belongs to ESP domains: ");
        sb.append(this.w);
        AFLogger.afRDLog(sb.toString());
        try {
            return this.w.contains(new URL(str).getHost());
        } catch (MalformedURLException e2) {
            AFLogger.afErrorLogForExcManagerOnly("MalformedURLException ESP link", e2);
            return false;
        }
    }
}
