package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class Y2 extends AbstractC0106a3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final Y2 f1346i = new Y2();

    private Y2() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0106a3
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0106a3
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
