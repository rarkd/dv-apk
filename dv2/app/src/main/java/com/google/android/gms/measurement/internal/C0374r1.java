package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0384t1 f2452e;

    /* synthetic */ C0374r1(C0384t1 c0384t1, String str, long j2, V.i iVar) {
        this.f2452e = c0384t1;
        AbstractC0066n.e("health_monitor");
        AbstractC0066n.a(j2 > 0);
        this.f2448a = "health_monitor:start";
        this.f2449b = "health_monitor:count";
        this.f2450c = "health_monitor:value";
        this.f2451d = j2;
    }

    private final long c() {
        return this.f2452e.o().getLong(this.f2448a, 0L);
    }

    private final void d() {
        this.f2452e.h();
        long jA = this.f2452e.f2160a.a().a();
        SharedPreferences.Editor editorEdit = this.f2452e.o().edit();
        editorEdit.remove(this.f2449b);
        editorEdit.remove(this.f2450c);
        editorEdit.putLong(this.f2448a, jA);
        editorEdit.apply();
    }

    public final Pair a() {
        long jAbs;
        this.f2452e.h();
        this.f2452e.h();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - this.f2452e.f2160a.a().a());
        }
        long j2 = this.f2451d;
        if (jAbs < j2) {
            return null;
        }
        if (jAbs > j2 + j2) {
            d();
            return null;
        }
        String string = this.f2452e.o().getString(this.f2450c, null);
        long j3 = this.f2452e.o().getLong(this.f2449b, 0L);
        d();
        return (string == null || j3 <= 0) ? C0384t1.f2482y : new Pair(string, Long.valueOf(j3));
    }

    public final void b(String str, long j2) {
        this.f2452e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j3 = this.f2452e.o().getLong(this.f2449b, 0L);
        if (j3 <= 0) {
            SharedPreferences.Editor editorEdit = this.f2452e.o().edit();
            editorEdit.putString(this.f2450c, str);
            editorEdit.putLong(this.f2449b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.f2452e.f2160a.N().u().nextLong();
        long j4 = j3 + 1;
        long j5 = Long.MAX_VALUE / j4;
        SharedPreferences.Editor editorEdit2 = this.f2452e.o().edit();
        if ((jNextLong & Long.MAX_VALUE) < j5) {
            editorEdit2.putString(this.f2450c, str);
        }
        editorEdit2.putLong(this.f2449b, j4);
        editorEdit2.apply();
    }
}
