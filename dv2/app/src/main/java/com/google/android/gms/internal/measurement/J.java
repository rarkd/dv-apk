package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class J implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1 f1071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1072b;

    public J(R1 r1, String str) {
        this.f1071a = r1;
        this.f1072b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final R1 a(r rVar) {
        this.f1071a.e(this.f1072b, rVar);
        return this.f1071a;
    }
}
