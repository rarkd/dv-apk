package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class I2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ J2 f1755a;

    /* synthetic */ I2(J2 j2, V.v vVar) {
        this.f1755a = j2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        K1 k1;
        Uri data;
        try {
            try {
                this.f1755a.f2160a.f().v().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
                    k1 = this.f1755a.f2160a;
                } else {
                    this.f1755a.f2160a.N();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    this.f1755a.f2160a.c().z(new H2(this, bundle == null, data, ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto", data.getQueryParameter("referrer")));
                    k1 = this.f1755a.f2160a;
                }
            } catch (RuntimeException e2) {
                this.f1755a.f2160a.f().r().b("Throwable caught in onActivityCreated", e2);
                k1 = this.f1755a.f2160a;
            }
            W2 w2K = k1.K();
        } finally {
            this.f1755a.f2160a.K().y(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f1755a.f2160a.K().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f1755a.f2160a.K().A(activity);
        M3 m3M = this.f1755a.f2160a.M();
        m3M.f2160a.c().z(new E3(m3M, m3M.f2160a.a().b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        M3 m3M = this.f1755a.f2160a.M();
        m3M.f2160a.c().z(new D3(m3M, m3M.f2160a.a().b()));
        this.f1755a.f2160a.K().B(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f1755a.f2160a.K().C(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
