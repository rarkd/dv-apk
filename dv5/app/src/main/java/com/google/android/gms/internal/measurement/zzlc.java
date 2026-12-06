package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzlc {
    private static final zzla zza = zzc();
    private static final zzla zzb = new zzld();

    static zzla zza() {
        return zza;
    }

    static zzla zzb() {
        return zzb;
    }

    private static zzla zzc() {
        try {
            return (zzla) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
