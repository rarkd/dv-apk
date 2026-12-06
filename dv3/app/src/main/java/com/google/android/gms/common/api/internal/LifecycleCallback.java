package com.google.android.gms.common.api.internal;

import F.AbstractC0066n;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final E.e f861a;

    protected LifecycleCallback(E.e eVar) {
        this.f861a = eVar;
    }

    protected static E.e c(E.d dVar) {
        if (dVar.d()) {
            dVar.b();
            return E.A.d(null);
        }
        if (dVar.c()) {
            return E.z.f(dVar.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static E.e d(Activity activity) {
        return c(new E.d(activity));
    }

    @Keep
    private static E.e getChimeraLifecycleFragmentImpl(E.d dVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity b() {
        Activity activityC = this.f861a.c();
        AbstractC0066n.i(activityC);
        return activityC;
    }

    public void e(int i2, int i3, Intent intent) {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Bundle bundle) {
    }

    public void j() {
    }

    public void k() {
    }
}
