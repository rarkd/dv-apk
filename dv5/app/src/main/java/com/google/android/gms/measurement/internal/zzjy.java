package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzjy implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzja zzb;

    zzjy(zzja zzjaVar, long j) {
        this.zza = j;
        this.zzb = zzjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza(this.zza, true);
        this.zzb.zzo().zza(new AtomicReference<>());
    }
}
