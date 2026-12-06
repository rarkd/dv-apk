package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzkw implements zzle {
    private zzle[] zza;

    @Override // com.google.android.gms.internal.measurement.zzle
    public final zzlf zza(Class<?> cls) {
        for (zzle zzleVar : this.zza) {
            if (zzleVar.zzb(cls)) {
                return zzleVar.zza(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
    }

    zzkw(zzle... zzleVarArr) {
        this.zza = zzleVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzle
    public final boolean zzb(Class<?> cls) {
        for (zzle zzleVar : this.zza) {
            if (zzleVar.zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
