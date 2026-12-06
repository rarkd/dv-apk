package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class G implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1 f1044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1045b;

    public G(R1 r1, String str) {
        this.f1044a = r1;
        this.f1045b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final R1 a(r rVar) {
        R1 r1A = this.f1044a.a();
        r1A.f(this.f1045b, rVar);
        return r1A;
    }
}
