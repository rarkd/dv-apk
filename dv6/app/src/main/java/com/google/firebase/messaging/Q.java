package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends G.a {
    public static final Parcelable.Creator<Q> CREATOR = new S();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Bundle f2675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f2676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f2677k;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f2680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f2681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f2682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f2683f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f2684g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f2685h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f2686i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f2687j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f2688k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f2689l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f2690m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Uri f2691n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final String f2692o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Integer f2693p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Integer f2694q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Integer f2695r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int[] f2696s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Long f2697t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f2698u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f2699v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f2700w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f2701x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f2702y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long[] f2703z;

        private static String[] b(J j2, String str) {
            Object[] objArrG = j2.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i2 = 0; i2 < objArrG.length; i2++) {
                strArr[i2] = String.valueOf(objArrG[i2]);
            }
            return strArr;
        }

        public String a() {
            return this.f2681d;
        }

        public String c() {
            return this.f2678a;
        }

        private b(J j2) {
            this.f2678a = j2.p("gcm.n.title");
            this.f2679b = j2.h("gcm.n.title");
            this.f2680c = b(j2, "gcm.n.title");
            this.f2681d = j2.p("gcm.n.body");
            this.f2682e = j2.h("gcm.n.body");
            this.f2683f = b(j2, "gcm.n.body");
            this.f2684g = j2.p("gcm.n.icon");
            this.f2686i = j2.o();
            this.f2687j = j2.p("gcm.n.tag");
            this.f2688k = j2.p("gcm.n.color");
            this.f2689l = j2.p("gcm.n.click_action");
            this.f2690m = j2.p("gcm.n.android_channel_id");
            this.f2691n = j2.f();
            this.f2685h = j2.p("gcm.n.image");
            this.f2692o = j2.p("gcm.n.ticker");
            this.f2693p = j2.b("gcm.n.notification_priority");
            this.f2694q = j2.b("gcm.n.visibility");
            this.f2695r = j2.b("gcm.n.notification_count");
            this.f2698u = j2.a("gcm.n.sticky");
            this.f2699v = j2.a("gcm.n.local_only");
            this.f2700w = j2.a("gcm.n.default_sound");
            this.f2701x = j2.a("gcm.n.default_vibrate_timings");
            this.f2702y = j2.a("gcm.n.default_light_settings");
            this.f2697t = j2.j("gcm.n.event_time");
            this.f2696s = j2.e();
            this.f2703z = j2.q();
        }
    }

    public Q(Bundle bundle) {
        this.f2675i = bundle;
    }

    public Map d() {
        if (this.f2676j == null) {
            this.f2676j = AbstractC0421e.a.a(this.f2675i);
        }
        return this.f2676j;
    }

    public String g() {
        return this.f2675i.getString("from");
    }

    public b h() {
        if (this.f2677k == null && J.t(this.f2675i)) {
            this.f2677k = new b(new J(this.f2675i));
        }
        return this.f2677k;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        S.c(this, parcel, i2);
    }
}
