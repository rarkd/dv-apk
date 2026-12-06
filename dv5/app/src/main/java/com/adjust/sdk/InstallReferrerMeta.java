package com.adjust.sdk;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class InstallReferrerMeta {
    private static final String COLUMN_ACTUAL_TIMESTAMP = "actual_timestamp";
    private static final String COLUMN_INSTALL_REFERRER = "install_referrer";
    private static final String COLUMN_IS_CT = "is_ct";
    private static final String FACEBOOK_REFERRER_PROVIDER_AUTHORITY = "com.facebook.katana.provider.InstallReferrerProvider";
    private static final String INSTAGRAM_REFERRER_PROVIDER_AUTHORITY = "com.instagram.contentprovider.InstallReferrerProvider";
    private Context context;
    private String fbAppId;
    private final InstallReferrerReadListener referrerCallback;
    private ILogger logger = AdjustFactory.getLogger();
    private final AtomicBoolean shouldTryToRead = new AtomicBoolean(true);

    public InstallReferrerMeta(Context context, String str, InstallReferrerReadListener installReferrerReadListener) {
        this.context = context;
        this.fbAppId = str;
        this.referrerCallback = installReferrerReadListener;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f9 A[PHI: r7
  0x00f9: PHI (r7v1 android.database.Cursor) = (r7v0 android.database.Cursor), (r7v2 android.database.Cursor) binds: [B:40:0x00f7, B:31:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    public void readReferrer() {
        Uri uri;
        if (!this.shouldTryToRead.get()) {
            this.logger.debug("Should not retry to read Install referrer Meta", new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(this.fbAppId)) {
            this.logger.debug("Can't read Install referrer Meta with null or empty FB app ID", new Object[0]);
            return;
        }
        Cursor cursorQuery = null;
        try {
            try {
                if (Util.resolveContentProvider(this.context, FACEBOOK_REFERRER_PROVIDER_AUTHORITY)) {
                    uri = Uri.parse("content://com.facebook.katana.provider.InstallReferrerProvider/" + this.fbAppId);
                } else {
                    if (!Util.resolveContentProvider(this.context, INSTAGRAM_REFERRER_PROVIDER_AUTHORITY)) {
                        return;
                    }
                    uri = Uri.parse("content://com.instagram.contentprovider.InstallReferrerProvider/" + this.fbAppId);
                }
                cursorQuery = this.context.getContentResolver().query(uri, new String[]{"install_referrer", COLUMN_IS_CT, COLUMN_ACTUAL_TIMESTAMP}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex("install_referrer");
                    int columnIndex2 = cursorQuery.getColumnIndex(COLUMN_ACTUAL_TIMESTAMP);
                    int columnIndex3 = cursorQuery.getColumnIndex(COLUMN_IS_CT);
                    String string = cursorQuery.getString(columnIndex);
                    long j = cursorQuery.getLong(columnIndex2);
                    int i = cursorQuery.getInt(columnIndex3);
                    boolean z = i == 1;
                    this.logger.debug("InstallReferrerMeta reads installReferrer[%s] actualTimestampInSec[%d] isClick[%b]", string, Long.valueOf(j), Integer.valueOf(i));
                    if (isValidReferrer(string)) {
                        this.referrerCallback.onInstallReferrerRead(new ReferrerDetails(string, j, Boolean.valueOf(z)), Constants.REFERRER_API_META);
                    } else {
                        this.logger.debug("InstallReferrerMeta invalid installReferrer", new Object[0]);
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    this.shouldTryToRead.set(false);
                    return;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                this.logger.debug("InstallReferrerMeta error [%s]", e.getMessage());
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    private boolean isValidReferrer(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }
}
