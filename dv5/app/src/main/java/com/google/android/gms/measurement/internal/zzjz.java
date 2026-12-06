package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzjz extends zzav {
    private final /* synthetic */ zzja zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjz(zzja zzjaVar, zziq zziqVar) {
        super(zziqVar);
        this.zza = zzjaVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzav
    public final void zzb() {
        if (this.zza.zzu.zzah()) {
            this.zza.zzp.zza(2000L);
        }
    }
}
