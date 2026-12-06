package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzjt implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzja zzb;

    zzjt(zzja zzjaVar, long j) {
        this.zza = j;
        this.zzb = zzjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzk().zzf.zza(this.zza);
        this.zzb.zzj().zzc().zza("Session timeout duration set", Long.valueOf(this.zza));
    }
}
