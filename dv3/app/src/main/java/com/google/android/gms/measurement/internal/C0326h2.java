package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0220q0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0326h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f2216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f2217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f2218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f2219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    C0220q0 f2220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f2222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f2223j;

    public C0326h2(Context context, C0220q0 c0220q0, Long l2) {
        this.f2221h = true;
        AbstractC0066n.i(context);
        Context applicationContext = context.getApplicationContext();
        AbstractC0066n.i(applicationContext);
        this.f2214a = applicationContext;
        this.f2222i = l2;
        if (c0220q0 != null) {
            this.f2220g = c0220q0;
            this.f2215b = c0220q0.f1491n;
            this.f2216c = c0220q0.f1490m;
            this.f2217d = c0220q0.f1489l;
            this.f2221h = c0220q0.f1488k;
            this.f2219f = c0220q0.f1487j;
            this.f2223j = c0220q0.f1493p;
            Bundle bundle = c0220q0.f1492o;
            if (bundle != null) {
                this.f2218e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
