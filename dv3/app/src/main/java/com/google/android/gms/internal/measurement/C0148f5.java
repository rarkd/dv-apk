package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0148f5 extends IllegalArgumentException {
    C0148f5(int i2, int i3) {
        super("Unpaired surrogate at index " + i2 + " of " + i3);
    }
}
