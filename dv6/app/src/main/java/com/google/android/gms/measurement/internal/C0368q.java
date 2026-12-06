package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0368q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f2417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f2418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f2419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f2420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C0382t f2421f;

    C0368q(K1 k1, String str, String str2, String str3, long j2, long j3, Bundle bundle) {
        C0382t c0382t;
        AbstractC0066n.e(str2);
        AbstractC0066n.e(str3);
        this.f2416a = str2;
        this.f2417b = str3;
        this.f2418c = true == TextUtils.isEmpty(str) ? null : str;
        this.f2419d = j2;
        this.f2420e = j3;
        if (j3 != 0 && j3 > j2) {
            k1.f().w().b("Event created with reverse previous/current timestamps. appId", C0320g1.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            c0382t = new C0382t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    k1.f().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = k1.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        k1.f().w().b("Param value can't be null", k1.D().e(next));
                        it.remove();
                    } else {
                        k1.N().C(bundle2, next, objO);
                    }
                }
            }
            c0382t = new C0382t(bundle2);
        }
        this.f2421f = c0382t;
    }

    final C0368q a(K1 k1, long j2) {
        return new C0368q(k1, this.f2418c, this.f2416a, this.f2417b, this.f2419d, j2, this.f2421f);
    }

    public final String toString() {
        return "Event{appId='" + this.f2416a + "', name='" + this.f2417b + "', params=" + this.f2421f.toString() + "}";
    }

    private C0368q(K1 k1, String str, String str2, String str3, long j2, long j3, C0382t c0382t) {
        AbstractC0066n.e(str2);
        AbstractC0066n.e(str3);
        AbstractC0066n.i(c0382t);
        this.f2416a = str2;
        this.f2417b = str3;
        this.f2418c = true == TextUtils.isEmpty(str) ? null : str;
        this.f2419d = j2;
        this.f2420e = j3;
        if (j3 != 0 && j3 > j2) {
            k1.f().w().c("Event created with reverse previous/current timestamps. appId, name", C0320g1.z(str2), C0320g1.z(str3));
        }
        this.f2421f = c0382t;
    }
}
