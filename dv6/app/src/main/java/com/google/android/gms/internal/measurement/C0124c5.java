package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124c5 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B5 f1389k;

    public C0124c5(String str, B5 b5) {
        super("internal.remoteConfig");
        this.f1389k = b5;
        this.f1450j.put("getValue", new N4(this, "getValue", b5));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        return r.f1537a;
    }
}
