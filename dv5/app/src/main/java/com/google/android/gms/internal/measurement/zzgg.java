package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgg {
    private static zzgj zza;

    public static synchronized zzgj zza() {
        if (zza == null) {
            zza(new zzgi());
        }
        return zza;
    }

    private static synchronized void zza(zzgj zzgjVar) {
        if (zza != null) {
            throw new IllegalStateException("init() already called");
        }
        zza = zzgjVar;
    }
}
