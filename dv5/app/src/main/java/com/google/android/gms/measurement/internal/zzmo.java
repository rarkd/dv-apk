package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzmo implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzmp zzb;

    zzmo(zzmp zzmpVar, long j) {
        this.zza = j;
        this.zzb = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmp.zzb(this.zzb, this.zza);
    }
}
