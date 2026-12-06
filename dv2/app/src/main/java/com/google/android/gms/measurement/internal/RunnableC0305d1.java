package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0305d1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f2154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Object f2156k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ Object f2157l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Object f2158m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0320g1 f2159n;

    RunnableC0305d1(C0320g1 c0320g1, int i2, String str, Object obj, Object obj2, Object obj3) {
        this.f2159n = c0320g1;
        this.f2154i = i2;
        this.f2155j = str;
        this.f2156k = obj;
        this.f2157l = obj2;
        this.f2158m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0384t1 c0384t1F = this.f2159n.f2160a.F();
        if (!c0384t1F.n()) {
            Log.println(6, this.f2159n.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        C0320g1 c0320g1 = this.f2159n;
        if (c0320g1.f2184c == 0) {
            if (c0320g1.f2160a.z().H()) {
                C0320g1 c0320g2 = this.f2159n;
                c0320g2.f2160a.e();
                c0320g2.f2184c = 'C';
            } else {
                C0320g1 c0320g3 = this.f2159n;
                c0320g3.f2160a.e();
                c0320g3.f2184c = 'c';
            }
        }
        C0320g1 c0320g4 = this.f2159n;
        if (c0320g4.f2185d < 0) {
            c0320g4.f2160a.z().q();
            c0320g4.f2185d = 74029L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f2154i);
        C0320g1 c0320g5 = this.f2159n;
        String strSubstring = "2" + cCharAt + c0320g5.f2184c + c0320g5.f2185d + ":" + C0320g1.A(true, this.f2155j, this.f2156k, this.f2157l, this.f2158m);
        if (strSubstring.length() > 1024) {
            strSubstring = this.f2155j.substring(0, 1024);
        }
        C0374r1 c0374r1 = c0384t1F.f2484d;
        if (c0374r1 != null) {
            c0374r1.b(strSubstring, 1L);
        }
    }
}
