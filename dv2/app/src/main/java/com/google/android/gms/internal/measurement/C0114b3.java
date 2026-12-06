package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0114b3 extends AbstractC0106a3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f1363i;

    C0114b3(Object obj) {
        this.f1363i = obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0106a3
    public final Object a() {
        return this.f1363i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0106a3
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0114b3) {
            return this.f1363i.equals(((C0114b3) obj).f1363i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1363i.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f1363i + ")";
    }
}
