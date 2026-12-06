package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.B5;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class D1 implements B5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ E1 f1681b;

    D1(E1 e1, String str) {
        this.f1681b = e1;
        this.f1680a = str;
    }

    @Override // com.google.android.gms.internal.measurement.B5
    public final String h(String str) {
        Map map = (Map) this.f1681b.f1688d.get(this.f1680a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
