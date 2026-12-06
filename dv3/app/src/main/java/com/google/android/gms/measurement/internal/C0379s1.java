package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0379s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0384t1 f2471d;

    public C0379s1(C0384t1 c0384t1, String str, String str2) {
        this.f2471d = c0384t1;
        AbstractC0066n.e(str);
        this.f2468a = str;
    }

    public final String a() {
        if (!this.f2469b) {
            this.f2469b = true;
            this.f2470c = this.f2471d.o().getString(this.f2468a, null);
        }
        return this.f2470c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f2471d.o().edit();
        editorEdit.putString(this.f2468a, str);
        editorEdit.apply();
        this.f2470c = str;
    }
}
