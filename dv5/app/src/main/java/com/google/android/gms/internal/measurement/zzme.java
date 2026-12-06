package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzme extends zzmm {
    private final /* synthetic */ zzma zza;

    @Override // com.google.android.gms.internal.measurement.zzmm, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new zzmc(this.zza);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzme(zzma zzmaVar) {
        super(zzmaVar);
        this.zza = zzmaVar;
    }
}
