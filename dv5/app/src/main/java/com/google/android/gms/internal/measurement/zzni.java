package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzni extends IllegalArgumentException {
    zzni(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}
