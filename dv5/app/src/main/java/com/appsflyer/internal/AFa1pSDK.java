package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFa1pSDK {
    public Map<String, Object> AFInAppEventParameterName;
    public String AFInAppEventType;
    public final Map<String, Object> AFKeystoreWrapper;
    public String AFLogger;
    public String d;
    public String e;
    private byte[] i;
    public int registerClient;
    public String unregisterClient;
    public AppsFlyerRequestListener valueOf;
    public String values;
    private final boolean w;

    public abstract AFe1bSDK AFInAppEventParameterName();

    public boolean AFLogger() {
        return true;
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }

    public boolean registerClient() {
        return false;
    }

    public AFa1pSDK() {
        this(null, null, null);
    }

    public AFa1pSDK(String str, String str2, Boolean bool) {
        this.AFKeystoreWrapper = new HashMap();
        this.AFLogger = str;
        this.unregisterClient = str2;
        this.w = bool != null ? bool.booleanValue() : true;
    }

    public AFa1pSDK AFKeystoreWrapper(String str) {
        this.unregisterClient = str;
        return this;
    }

    public final boolean valueOf() {
        return this.AFLogger == null && this.values == null;
    }

    public final AFa1pSDK AFInAppEventType(Map<String, ?> map) {
        synchronized (map) {
            this.AFKeystoreWrapper.putAll(map);
        }
        return this;
    }

    public final AFa1pSDK AFKeystoreWrapper(String str, Object obj) {
        synchronized (this.AFKeystoreWrapper) {
            this.AFKeystoreWrapper.put(str, obj);
        }
        return this;
    }

    public final Map<String, Object> AFInAppEventType() {
        return this.AFKeystoreWrapper;
    }

    public final AFa1pSDK AFInAppEventType(int i) {
        this.registerClient = i;
        synchronized (this.AFKeystoreWrapper) {
            if (this.AFKeystoreWrapper.containsKey("counter")) {
                this.AFKeystoreWrapper.put("counter", Integer.toString(i));
            }
            if (this.AFKeystoreWrapper.containsKey("launch_counter")) {
                this.AFKeystoreWrapper.put("launch_counter", Integer.toString(i));
            }
        }
        return this;
    }

    public final AFa1pSDK values(byte[] bArr) {
        this.i = bArr;
        return this;
    }

    public final byte[] values() {
        return this.i;
    }

    public final boolean AFKeystoreWrapper() {
        return this.w;
    }

    protected static String valueOf(String str) {
        String strValues = AFb1vSDK.valueOf().AFInAppEventType().AFInAppEventType().values();
        return strValues != null ? Uri.parse(str).buildUpon().appendQueryParameter(AppsFlyerProperties.CHANNEL, strValues).build().toString() : str;
    }

    public static boolean values(double d) {
        if (d < 0.0d || d >= 1.0d) {
            return false;
        }
        if (d == 0.0d) {
            return true;
        }
        int i = (int) (1.0d / d);
        int i2 = i + 1;
        if (i2 > 0) {
            return ((int) ((Math.random() * ((double) (i2 - 1))) + 1.0d)) != i;
        }
        throw new IllegalArgumentException("Unsupported max value");
    }
}
