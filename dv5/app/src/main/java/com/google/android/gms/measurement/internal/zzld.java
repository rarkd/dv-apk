package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzld implements Runnable {
    private final /* synthetic */ zzkx zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzkw zzc;

    zzld(zzkw zzkwVar, zzkx zzkxVar, long j) {
        this.zza = zzkxVar;
        this.zzb = j;
        this.zzc = zzkwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza(this.zza, false, this.zzb);
        this.zzc.zza = null;
        this.zzc.zzo().zza((zzkx) null);
    }
}
