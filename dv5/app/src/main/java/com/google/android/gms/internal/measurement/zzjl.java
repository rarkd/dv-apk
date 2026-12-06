package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzjl {
    private static final zzjj<?> zza = new zzji();
    private static final zzjj<?> zzb = zzc();

    static zzjj<?> zza() {
        zzjj<?> zzjjVar = zzb;
        if (zzjjVar != null) {
            return zzjjVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzjj<?> zzb() {
        return zza;
    }

    private static zzjj<?> zzc() {
        try {
            return (zzjj) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
