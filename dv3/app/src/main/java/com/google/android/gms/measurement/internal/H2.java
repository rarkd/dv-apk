package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class H2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f1736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Uri f1737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f1738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ String f1739l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ I2 f1740m;

    H2(I2 i2, boolean z2, Uri uri, String str, String str2) {
        this.f1740m = i2;
        this.f1736i = z2;
        this.f1737j = uri;
        this.f1738k = str;
        this.f1739l = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleT0;
        Bundle bundleT1;
        I2 i2 = this.f1740m;
        boolean z2 = this.f1736i;
        Uri uri = this.f1737j;
        String str = this.f1738k;
        String str2 = this.f1739l;
        i2.f1755a.h();
        try {
            j4 j4VarN = i2.f1755a.f2160a.N();
            if (TextUtils.isEmpty(str2)) {
                bundleT0 = null;
            } else if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid")) {
                bundleT0 = j4VarN.t0(Uri.parse("https://google.com/search?".concat(str2)));
                if (bundleT0 != null) {
                    bundleT0.putString("_cis", "referrer");
                }
            } else {
                j4VarN.f2160a.f().q().a("Activity created with data 'referrer' without required params");
                bundleT0 = null;
            }
            if (z2 && (bundleT1 = i2.f1755a.f2160a.N().t0(uri)) != null) {
                bundleT1.putString("_cis", "intent");
                if (!bundleT1.containsKey("gclid") && bundleT0 != null && bundleT0.containsKey("gclid")) {
                    bundleT1.putString("_cer", String.format("gclid=%s", bundleT0.getString("gclid")));
                }
                i2.f1755a.u(str, "_cmp", bundleT1);
                i2.f1755a.f1772n.a(str, bundleT1);
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            i2.f1755a.f2160a.f().q().b("Activity created with referrer", str2);
            if (i2.f1755a.f2160a.z().B(null, V0.f1953a0)) {
                if (bundleT0 != null) {
                    i2.f1755a.u(str, "_cmp", bundleT0);
                    i2.f1755a.f1772n.a(str, bundleT0);
                } else {
                    i2.f1755a.f2160a.f().q().b("Referrer does not contain valid parameters", str2);
                }
                i2.f1755a.K("auto", "_ldl", null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                i2.f1755a.f2160a.f().q().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                i2.f1755a.K("auto", "_ldl", str2, true);
            }
        } catch (RuntimeException e2) {
            i2.f1755a.f2160a.f().r().b("Throwable caught in handleReferrerForOnActivityCreated", e2);
        }
    }
}
