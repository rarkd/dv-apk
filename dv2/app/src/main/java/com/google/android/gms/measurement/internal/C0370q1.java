package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0370q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0384t1 f2427e;

    public C0370q1(C0384t1 c0384t1, String str, long j2) {
        this.f2427e = c0384t1;
        AbstractC0066n.e(str);
        this.f2423a = str;
        this.f2424b = j2;
    }

    public final long a() {
        if (!this.f2425c) {
            this.f2425c = true;
            this.f2426d = this.f2427e.o().getLong(this.f2423a, this.f2424b);
        }
        return this.f2426d;
    }

    public final void b(long j2) {
        SharedPreferences.Editor editorEdit = this.f2427e.o().edit();
        editorEdit.putLong(this.f2423a, j2);
        editorEdit.apply();
        this.f2426d = j2;
    }
}
