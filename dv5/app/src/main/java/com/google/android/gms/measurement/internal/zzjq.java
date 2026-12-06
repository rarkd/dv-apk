package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzjq implements Runnable {
    private final /* synthetic */ zzja zza;

    zzjq(zzja zzjaVar) {
        this.zza = zzjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb.zza();
    }
}
