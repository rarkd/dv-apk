package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzm extends zzal {
    private final zzo zzk;

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List<zzaq> list) {
        return zzc;
    }

    public zzm(String str, zzo zzoVar) {
        super(str);
        this.zzk = zzoVar;
        this.zzb.put("getValue", new zzp(this, "getValue", zzoVar));
    }
}
