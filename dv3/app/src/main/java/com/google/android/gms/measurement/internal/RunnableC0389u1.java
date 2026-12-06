package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0389u1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.V f2511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f2512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0394v1 f2513k;

    RunnableC0389u1(ServiceConnectionC0394v1 serviceConnectionC0394v1, com.google.android.gms.internal.measurement.V v2, ServiceConnection serviceConnection) {
        this.f2513k = serviceConnectionC0394v1;
        this.f2511i = v2;
        this.f2512j = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0124  */
    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC0394v1 serviceConnectionC0394v1 = this.f2513k;
        C0399w1 c0399w1 = serviceConnectionC0394v1.f2531b;
        String str = serviceConnectionC0394v1.f2530a;
        com.google.android.gms.internal.measurement.V v2 = this.f2511i;
        ServiceConnection serviceConnection = this.f2512j;
        c0399w1.f2540a.c().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        Bundle bundle2 = null;
        try {
            Bundle bundleV = v2.v(bundle);
            if (bundleV == null) {
                c0399w1.f2540a.f().r().a("Install Referrer Service returned a null response");
            } else {
                bundle2 = bundleV;
            }
        } catch (Exception e2) {
            c0399w1.f2540a.f().r().b("Exception occurred while retrieving the Install Referrer", e2.getMessage());
        }
        c0399w1.f2540a.c().h();
        K1.t();
        if (bundle2 != null) {
            long j2 = bundle2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j2 == 0) {
                c0399w1.f2540a.f().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundle2.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    c0399w1.f2540a.f().r().a("No referrer defined in Install Referrer response");
                } else {
                    c0399w1.f2540a.f().v().b("InstallReferrer API result", string);
                    Bundle bundleT0 = c0399w1.f2540a.N().t0(Uri.parse("?".concat(string)));
                    if (bundleT0 == null) {
                        c0399w1.f2540a.f().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleT0.getString("medium");
                        if (string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) {
                            if (j2 == c0399w1.f2540a.F().f2486f.a()) {
                                c0399w1.f2540a.f().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                            }
                            if (c0399w1.f2540a.o()) {
                                c0399w1.f2540a.F().f2486f.b(j2);
                                c0399w1.f2540a.f().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                bundleT0.putString("_cis", "referrer API v2");
                                c0399w1.f2540a.I().t("auto", "_cmp", bundleT0, str);
                            }
                        } else {
                            long j3 = bundle2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j3 == 0) {
                                c0399w1.f2540a.f().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleT0.putLong("click_timestamp", j3);
                                if (j2 == c0399w1.f2540a.F().f2486f.a()) {
                                    c0399w1.f2540a.f().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                                }
                                if (c0399w1.f2540a.o()) {
                                    c0399w1.f2540a.F().f2486f.b(j2);
                                    c0399w1.f2540a.f().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                    bundleT0.putString("_cis", "referrer API v2");
                                    c0399w1.f2540a.I().t("auto", "_cmp", bundleT0, str);
                                }
                            }
                        }
                    }
                }
            }
        }
        I.b.b().c(c0399w1.f2540a.d(), serviceConnection);
    }
}
