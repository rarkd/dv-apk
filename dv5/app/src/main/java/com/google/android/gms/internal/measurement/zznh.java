package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
public class zznh {
    public static final zznh zza;
    public static final zznh zzb;
    public static final zznh zzc;
    public static final zznh zzd;
    public static final zznh zze;
    public static final zznh zzf;
    public static final zznh zzg;
    public static final zznh zzh;
    public static final zznh zzi;
    public static final zznh zzj;
    public static final zznh zzk;
    public static final zznh zzl;
    public static final zznh zzm;
    public static final zznh zzn;
    public static final zznh zzo;
    public static final zznh zzp;
    public static final zznh zzq;
    public static final zznh zzr;
    private static final /* synthetic */ zznh[] zzs;
    private final zznr zzt;
    private final int zzu;

    public final int zza() {
        return this.zzu;
    }

    public final zznr zzb() {
        return this.zzt;
    }

    static {
        zznh zznhVar = new zznh("DOUBLE", 0, zznr.DOUBLE, 1);
        zza = zznhVar;
        zznh zznhVar2 = new zznh("FLOAT", 1, zznr.FLOAT, 5);
        zzb = zznhVar2;
        zznh zznhVar3 = new zznh("INT64", 2, zznr.LONG, 0);
        zzc = zznhVar3;
        zznh zznhVar4 = new zznh("UINT64", 3, zznr.LONG, 0);
        zzd = zznhVar4;
        zznh zznhVar5 = new zznh("INT32", 4, zznr.INT, 0);
        zze = zznhVar5;
        zznh zznhVar6 = new zznh("FIXED64", 5, zznr.LONG, 1);
        zzf = zznhVar6;
        zznh zznhVar7 = new zznh("FIXED32", 6, zznr.INT, 5);
        zzg = zznhVar7;
        zznh zznhVar8 = new zznh("BOOL", 7, zznr.BOOLEAN, 0);
        zzh = zznhVar8;
        int i = 2;
        zznk zznkVar = new zznk("STRING", zznr.STRING);
        zzi = zznkVar;
        zznm zznmVar = new zznm("GROUP", zznr.MESSAGE);
        zzj = zznmVar;
        zzno zznoVar = new zzno("MESSAGE", zznr.MESSAGE);
        zzk = zznoVar;
        zznq zznqVar = new zznq("BYTES", zznr.BYTE_STRING);
        zzl = zznqVar;
        zznh zznhVar9 = new zznh("UINT32", 12, zznr.INT, 0);
        zzm = zznhVar9;
        zznh zznhVar10 = new zznh("ENUM", 13, zznr.ENUM, 0);
        zzn = zznhVar10;
        zznh zznhVar11 = new zznh("SFIXED32", 14, zznr.INT, 5);
        zzo = zznhVar11;
        zznh zznhVar12 = new zznh("SFIXED64", 15, zznr.LONG, 1);
        zzp = zznhVar12;
        zznh zznhVar13 = new zznh("SINT32", 16, zznr.INT, 0);
        zzq = zznhVar13;
        zznh zznhVar14 = new zznh("SINT64", 17, zznr.LONG, 0);
        zzr = zznhVar14;
        zzs = new zznh[]{zznhVar, zznhVar2, zznhVar3, zznhVar4, zznhVar5, zznhVar6, zznhVar7, zznhVar8, zznkVar, zznmVar, zznoVar, zznqVar, zznhVar9, zznhVar10, zznhVar11, zznhVar12, zznhVar13, zznhVar14};
    }

    private zznh(String str, int i, zznr zznrVar, int i2) {
        super(str, i);
        this.zzt = zznrVar;
        this.zzu = i2;
    }

    public static zznh[] values() {
        return (zznh[]) zzs.clone();
    }
}
