package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1pSDK extends AFa1pSDK {
    @Override // com.appsflyer.internal.AFa1pSDK
    public final boolean e() {
        return false;
    }

    public AFg1pSDK(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(AFg1tSDK.valueOf, AppsFlyerLib.getInstance().getHostPrefix(), AFb1vSDK.valueOf().getHostName()));
        sb.append(context.getPackageName());
        super("Register", sb.toString(), Boolean.FALSE);
    }

    @Override // com.appsflyer.internal.AFa1pSDK
    public final AFe1bSDK AFInAppEventParameterName() {
        return AFe1bSDK.REGISTER;
    }
}
