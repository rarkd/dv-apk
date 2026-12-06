package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
final class AFb1jSDK extends AFd1zSDK<String> {
    AFb1jSDK(Context context, AFd1nSDK aFd1nSDK) {
        super(context, aFd1nSDK, "com.facebook.katana.provider.AttributionIdProvider", "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFd1zSDK
    /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
    public String AFInAppEventType() throws Throwable {
        Cursor cursorQuery;
        Throwable th;
        try {
            ContentResolver contentResolver = this.AFKeystoreWrapper.getContentResolver();
            StringBuilder sb = new StringBuilder("content://");
            sb.append(this.valueOf);
            cursorQuery = contentResolver.query(Uri.parse(sb.toString()), new String[]{"aid"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("aid"));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            cursorQuery = null;
            th = th3;
        }
    }

    public final String AFKeystoreWrapper() {
        this.AFInAppEventParameterName.values().execute(this.AFInAppEventType);
        return (String) super.valueOf();
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final /* synthetic */ String valueOf() {
        this.AFInAppEventParameterName.values().execute(this.AFInAppEventType);
        return (String) super.valueOf();
    }
}
