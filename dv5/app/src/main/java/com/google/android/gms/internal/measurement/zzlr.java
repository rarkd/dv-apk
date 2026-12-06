package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzlr {
    private static final zzlp zza = zzc();
    private static final zzlp zzb = new zzlo();

    static zzlp zza() {
        return zza;
    }

    static zzlp zzb() {
        return zzb;
    }

    private static zzlp zzc() {
        try {
            return (zzlp) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
