package com.appsflyer.internal;

import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1cSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 1;
    private static long AFKeystoreWrapper;
    private static char[] valueOf;

    static {
        AFKeystoreWrapper();
        TextUtils.indexOf((CharSequence) "", '0', 0, 0);
        TextUtils.lastIndexOf("", '0', 0, 0);
        ViewConfiguration.getPressedStateDuration();
        int i = AFInAppEventParameterName + 1;
        AFInAppEventType = i % 128;
        int i2 = i % 2;
    }

    static void AFKeystoreWrapper() {
        valueOf = new char[]{6229, 30102, 50135, 20764, 44889, 15519, 35523, 6149, 30285, 50052, 20943, 44862, 15728, 35509, 6392, 30265, 50276, 20899, 45028, 15658, 35688, 6304, 30352, 50395, 21018, 41053, 15772, 35763, 6404, 30530, 50313, 21194, 41008, 15987, 35765, 6651, 30524, 50440, 21153, 41188, 15912, 35864, 6573, 30694, 50645, 21264, 41311, 16031, 36033, 6657, 26691, 50568, 21453, 41230, 16246, 36018, 6905, 26700, 50810, 21410, 41446, 16162, 36206, 6874};
        AFKeystoreWrapper = 2927107144130647763L;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    public final AFh1hSDK valueOf(AFh1nSDK aFh1nSDK, String str, String str2, String str3) {
        boolean z;
        int i = AFInAppEventType;
        int i2 = i + 119;
        AFInAppEventParameterName = i2 % 128;
        int i3 = i2 % 2;
        if ((aFh1nSDK != null ? '+' : '.') != '+') {
            z = false;
        } else {
            z = true;
            if (str2 == null) {
                z = false;
            } else {
                if ((str3 != null ? (char) 19 : '3') != '3') {
                    int i4 = i + 63;
                    AFInAppEventParameterName = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    z = false;
                }
            }
        }
        if (!z) {
            return new AFh1hSDK(false, AFh1fSDK.INTERNAL_ERROR);
        }
        return values(aFh1nSDK, str, str2, str3);
    }

    private static AFh1hSDK values(AFh1nSDK aFh1nSDK, String str, String str2, String str3) {
        if (str == null) {
            return new AFh1hSDK(aFh1nSDK.valueOf == AFh1pSDK.DEFAULT, AFh1fSDK.NA);
        }
        String string = "";
        Object[] objArr = new Object[1];
        a(TextUtils.indexOf((CharSequence) "", '0', 0) + 65, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 9077), (Process.getThreadPriority(0) + 20) >> 6, objArr);
        String strIntern = ((String) objArr[0]).intern();
        if (aFh1nSDK.valueOf == AFh1pSDK.CUSTOM) {
            string = new StringBuilder(str2).reverse().toString();
        } else {
            str3 = strIntern;
        }
        boolean zEquals = AFInAppEventParameterName(new StringBuilder(str3).reverse().toString(), aFh1nSDK.AFInAppEventParameterName, "android", "v1", string).equals(str);
        return new AFh1hSDK(zEquals, zEquals ? AFh1fSDK.SUCCESS : AFh1fSDK.FAILURE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        if ((r8.length() < 12) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        r9 = com.appsflyer.internal.AFf1cSDK.AFInAppEventType + 123;
        com.appsflyer.internal.AFf1cSDK.AFInAppEventParameterName = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if ((r9 % 2) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r8.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        return r8.substring(0, 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r8.length() < 79) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String AFInAppEventParameterName(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            int r0 = com.appsflyer.internal.AFf1cSDK.AFInAppEventParameterName
            int r0 = r0 + 27
            int r1 = r0 % 128
            com.appsflyer.internal.AFf1cSDK.AFInAppEventType = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            r4 = 12
            java.lang.String r5 = "\u2063"
            java.lang.String r6 = ""
            r7 = 5
            if (r0 == 0) goto L37
            java.lang.String[] r0 = new java.lang.String[r7]
            r0[r2] = r9
            r0[r3] = r10
            r0[r7] = r11
            r0[r1] = r12
            r0[r7] = r6
            java.lang.String r9 = android.text.TextUtils.join(r5, r0)
            java.lang.String r8 = com.appsflyer.internal.AFb1mSDK.AFInAppEventParameterName(r9, r8)
            int r9 = r8.length()
            r10 = 79
            if (r9 >= r10) goto L6a
            goto L57
        L37:
            java.lang.String[] r0 = new java.lang.String[r7]
            r0[r3] = r9
            r0[r2] = r10
            r0[r1] = r11
            r9 = 3
            r0[r9] = r12
            r9 = 4
            r0[r9] = r6
            java.lang.String r9 = android.text.TextUtils.join(r5, r0)
            java.lang.String r8 = com.appsflyer.internal.AFb1mSDK.AFInAppEventParameterName(r9, r8)
            int r9 = r8.length()
            if (r9 >= r4) goto L54
            goto L55
        L54:
            r2 = 0
        L55:
            if (r2 == 0) goto L6a
        L57:
            int r9 = com.appsflyer.internal.AFf1cSDK.AFInAppEventType
            int r9 = r9 + 123
            int r10 = r9 % 128
            com.appsflyer.internal.AFf1cSDK.AFInAppEventParameterName = r10
            int r9 = r9 % r1
            if (r9 != 0) goto L63
            return r8
        L63:
            r8 = 0
            r8.hashCode()     // Catch: java.lang.Throwable -> L68
            throw r8     // Catch: java.lang.Throwable -> L68
        L68:
            r8 = move-exception
            throw r8
        L6a:
            java.lang.String r8 = r8.substring(r3, r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1cSDK.AFInAppEventParameterName(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private static void a(int i, char c, int i2, Object[] objArr) {
        int i3;
        AFj1qSDK aFj1qSDK = new AFj1qSDK();
        long[] jArr = new long[i];
        aFj1qSDK.AFInAppEventParameterName = 0;
        while (true) {
            if (aFj1qSDK.AFInAppEventParameterName >= i) {
                break;
            }
            jArr[aFj1qSDK.AFInAppEventParameterName] = (((long) ((char) (((long) valueOf[i2 + aFj1qSDK.AFInAppEventParameterName]) ^ (-2584935672999232752L)))) ^ (((long) aFj1qSDK.AFInAppEventParameterName) * ((-2584935672999232752L) ^ AFKeystoreWrapper))) ^ ((long) c);
            aFj1qSDK.AFInAppEventParameterName++;
            int i4 = $11 + 103;
            $10 = i4 % 128;
            int i5 = i4 % 2;
        }
        char[] cArr = new char[i];
        aFj1qSDK.AFInAppEventParameterName = 0;
        while (aFj1qSDK.AFInAppEventParameterName < i) {
            int i6 = $11 + 69;
            $10 = i6 % 128;
            if ((i6 % 2 != 0 ? Typography.quote : '3') != '3') {
                cArr[aFj1qSDK.AFInAppEventParameterName] = (char) jArr[aFj1qSDK.AFInAppEventParameterName];
                i3 = aFj1qSDK.AFInAppEventParameterName % 1;
            } else {
                cArr[aFj1qSDK.AFInAppEventParameterName] = (char) jArr[aFj1qSDK.AFInAppEventParameterName];
                i3 = aFj1qSDK.AFInAppEventParameterName + 1;
            }
            aFj1qSDK.AFInAppEventParameterName = i3;
        }
        objArr[0] = new String(cArr);
    }
}
