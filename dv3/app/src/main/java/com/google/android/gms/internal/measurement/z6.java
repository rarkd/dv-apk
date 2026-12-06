package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class z6 extends AbstractC0177k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Callable f1643k;

    public z6(String str, Callable callable) {
        super("internal.appMetadata");
        this.f1643k = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0177k
    public final r a(R1 r1, List list) {
        try {
            return T2.b(this.f1643k.call());
        } catch (Exception unused) {
            return r.f1537a;
        }
    }
}
