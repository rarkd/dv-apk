package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class I2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile AbstractC0106a3 f1066a = AbstractC0106a3.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f1067b = new Object();

    public static boolean a(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (f1066a.b()) {
            return ((Boolean) f1066a.a()).booleanValue();
        }
        synchronized (f1067b) {
            try {
                if (f1066a.b()) {
                    return ((Boolean) f1066a.a()).booleanValue();
                }
                try {
                    if (!"com.google.android.gms".equals(context.getPackageName())) {
                        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                        if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                        }
                        f1066a = AbstractC0106a3.d(Boolean.valueOf(z2));
                        return ((Boolean) f1066a.a()).booleanValue();
                    }
                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                        z2 = true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                f1066a = AbstractC0106a3.d(Boolean.valueOf(z2));
                return ((Boolean) f1066a.a()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
