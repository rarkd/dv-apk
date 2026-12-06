package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1082b;

    J3(Object obj, int i2) {
        this.f1081a = obj;
        this.f1082b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J3)) {
            return false;
        }
        J3 j3 = (J3) obj;
        return this.f1081a == j3.f1081a && this.f1082b == j3.f1082b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f1081a) * 65535) + this.f1082b;
    }
}
