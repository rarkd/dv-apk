package V;

import F.AbstractC0066n;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static String a(String str, String[] strArr, String[] strArr2) {
        AbstractC0066n.i(strArr);
        AbstractC0066n.i(strArr2);
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            String str2 = strArr[i2];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i2];
            }
        }
        return null;
    }

    public static String b(Context context, String str, String str2) {
        AbstractC0066n.i(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str2)) {
            str2 = m.a(context);
        }
        return m.b("google_app_id", resources, str2);
    }
}
