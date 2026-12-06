package C;

import F.l0;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* JADX INFO: renamed from: C.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0047k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f120a = AbstractC0050n.f124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0047k f121b = new C0047k();

    C0047k() {
    }

    public static C0047k f() {
        return f121b;
    }

    public int a(Context context) {
        return AbstractC0050n.a(context);
    }

    public Intent b(Context context, int i2, String str) {
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return null;
            }
            return l0.c("com.google.android.gms");
        }
        if (context != null && J.h.d(context)) {
            return l0.a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f120a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(L.e.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return l0.b("com.google.android.gms", sb.toString());
    }

    public PendingIntent c(Context context, int i2, int i3) {
        return d(context, i2, i3, null);
    }

    public PendingIntent d(Context context, int i2, int i3, String str) {
        Intent intentB = b(context, i2, str);
        if (intentB == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i3, intentB, R.d.f421a | 134217728);
    }

    public String e(int i2) {
        return AbstractC0050n.b(i2);
    }

    public int g(Context context) {
        return h(context, f120a);
    }

    public int h(Context context, int i2) {
        int iE = AbstractC0050n.e(context, i2);
        if (AbstractC0050n.f(context, iE)) {
            return 18;
        }
        return iE;
    }

    public boolean i(Context context, String str) {
        return AbstractC0050n.j(context, str);
    }

    public boolean j(int i2) {
        return AbstractC0050n.h(i2);
    }
}
