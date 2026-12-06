package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.database.Cursor;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1sSDK extends AFi1wSDK {
    private final AFd1nSDK AFKeystoreWrapper;

    public AFi1sSDK(Runnable runnable, AFd1nSDK aFd1nSDK) {
        super("store", "huawei", runnable);
        this.AFKeystoreWrapper = aFd1nSDK;
    }

    @Override // com.appsflyer.internal.AFi1nSDK
    public final void values(Context context) {
        values(this.AFKeystoreWrapper.AFKeystoreWrapper(), new AFd1zSDK<Map<String, Object>>(context, this.AFKeystoreWrapper, "com.huawei.appmarket.commondata", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F") { // from class: com.appsflyer.internal.AFi1sSDK.1
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:22:0x010e A[PHI: r4
  0x010e: PHI (r4v7 android.database.Cursor) = (r4v6 android.database.Cursor), (r4v8 android.database.Cursor) binds: [B:21:0x010c, B:15:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.appsflyer.internal.AFd1zSDK
            /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> AFInAppEventType() {
                String str = ((PackageItemInfo) this.AFKeystoreWrapper.getPackageManager().resolveContentProvider(this.valueOf, 128)).packageName;
                AFi1sSDK.this.values.put("api_ver", Long.valueOf(AFb1qSDK.AFInAppEventParameterName(this.AFKeystoreWrapper, str)));
                AFi1sSDK.this.values.put("api_ver_name", AFb1qSDK.AFKeystoreWrapper(this.AFKeystoreWrapper, str));
                Cursor cursorQuery = null;
                try {
                    try {
                        ContentResolver contentResolver = this.AFKeystoreWrapper.getContentResolver();
                        StringBuilder sb = new StringBuilder("content://");
                        sb.append(this.valueOf);
                        sb.append("/item/5");
                        cursorQuery = contentResolver.query(Uri.parse(sb.toString()), null, null, new String[]{this.AFKeystoreWrapper.getPackageName()}, null);
                        if (cursorQuery != null) {
                            if (cursorQuery.moveToFirst()) {
                                AFi1sSDK.this.values.put("response", "OK");
                                AFi1sSDK.this.values.put(Constants.REFERRER, cursorQuery.getString(0));
                                AFi1sSDK.this.values.put("click_ts", Long.valueOf(cursorQuery.getLong(1)));
                                AFi1sSDK.this.values.put("install_end_ts", Long.valueOf(cursorQuery.getLong(2)));
                                if (cursorQuery.getColumnCount() > 3) {
                                    AFi1sSDK.this.values.put("install_begin_ts", Long.valueOf(cursorQuery.getLong(3)));
                                    HashMap map = new HashMap();
                                    String string = cursorQuery.getString(4);
                                    if (string != null) {
                                        map.put("track_id", string);
                                    }
                                    map.put("referrer_ex", cursorQuery.getString(5));
                                    AFi1sSDK.this.values.put("huawei_custom", map);
                                }
                            } else {
                                AFi1sSDK.this.values.put("response", "FEATURE_NOT_SUPPORTED");
                            }
                        } else {
                            AFi1sSDK.this.values.put("response", "SERVICE_UNAVAILABLE");
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e) {
                        AFi1sSDK.this.values.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e.getMessage(), e, false, true);
                        if (0 != 0) {
                            cursorQuery.close();
                        }
                    }
                    AFi1sSDK.this.AFInAppEventType();
                    return AFi1sSDK.this.values;
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
        });
    }
}
