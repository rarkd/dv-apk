package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0360o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0384t1 f2359e;

    public C0360o1(C0384t1 c0384t1, String str, boolean z2) {
        this.f2359e = c0384t1;
        AbstractC0066n.e(str);
        this.f2355a = str;
        this.f2356b = z2;
    }

    public final void a(boolean z2) {
        SharedPreferences.Editor editorEdit = this.f2359e.o().edit();
        editorEdit.putBoolean(this.f2355a, z2);
        editorEdit.apply();
        this.f2358d = z2;
    }

    public final boolean b() {
        if (!this.f2357c) {
            this.f2357c = true;
            this.f2358d = this.f2359e.o().getBoolean(this.f2355a, this.f2356b);
        }
        return this.f2358d;
    }
}
