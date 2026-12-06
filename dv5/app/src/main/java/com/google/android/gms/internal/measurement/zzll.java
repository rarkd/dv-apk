package com.google.android.gms.internal.measurement;

import androidx.core.text.HtmlCompat;
import androidx.core.view.MotionEventCompat;
import com.appsflyer.attribution.RequestError;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzll<T> implements zzlz<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzna.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlh zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final zzls zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzlp zzo;
    private final zzkm zzp;
    private final zzmu<?, ?> zzq;
    private final zzjj<?> zzr;
    private final zzla zzs;

    private static <T> double zza(T t, long j) {
        return ((Double) zzna.zze(t, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzna.zze(t, j)).floatValue();
    }

    private static int zza(byte[] bArr, int i, int i2, zznh zznhVar, Class<?> cls, zzig zzigVar) throws IOException {
        switch (zzlk.zza[zznhVar.ordinal()]) {
            case 1:
                int iZzd = zzid.zzd(bArr, i, zzigVar);
                zzigVar.zzc = Boolean.valueOf(zzigVar.zzb != 0);
                return iZzd;
            case 2:
                return zzid.zza(bArr, i, zzigVar);
            case 3:
                zzigVar.zzc = Double.valueOf(zzid.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzigVar.zzc = Integer.valueOf(zzid.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzigVar.zzc = Long.valueOf(zzid.zzd(bArr, i));
                return i + 8;
            case 8:
                zzigVar.zzc = Float.valueOf(zzid.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzid.zzc(bArr, i, zzigVar);
                zzigVar.zzc = Integer.valueOf(zzigVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzid.zzd(bArr, i, zzigVar);
                zzigVar.zzc = Long.valueOf(zzigVar.zzb);
                return iZzd2;
            case 14:
                return zzid.zza(zzlv.zza().zza((Class) cls), bArr, i, i2, zzigVar);
            case 15:
                int iZzc2 = zzid.zzc(bArr, i, zzigVar);
                zzigVar.zzc = Integer.valueOf(zziv.zza(zzigVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzid.zzd(bArr, i, zzigVar);
                zzigVar.zzc = Long.valueOf(zziv.zza(zzigVar.zzb));
                return iZzd3;
            case 17:
                return zzid.zzb(bArr, i, zzigVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:140:0x0399 A[PHI: r12
  0x0399: PHI (r12v4 int) = 
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v7 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v8 int)
  (r12v1 int)
 binds: [B:18:0x005c, B:179:0x04de, B:176:0x04c8, B:170:0x04a0, B:167:0x0481, B:164:0x0464, B:161:0x0449, B:158:0x042e, B:154:0x0415, B:151:0x0400, B:148:0x03e6, B:145:0x03cc, B:142:0x03ac, B:119:0x02c5, B:116:0x02b0, B:113:0x029b, B:110:0x0286, B:107:0x0271, B:104:0x025c, B:101:0x0246, B:98:0x0230, B:95:0x021a, B:92:0x0204, B:89:0x01ee, B:86:0x01d8, B:83:0x01c2, B:156:0x041c, B:80:0x01ac, B:75:0x0178, B:72:0x016b, B:69:0x015b, B:66:0x014b, B:63:0x013b, B:60:0x012f, B:57:0x0123, B:54:0x0117, B:48:0x00f9, B:45:0x00e5, B:42:0x00d3, B:39:0x00c3, B:36:0x00b3, B:33:0x00a7, B:30:0x009b, B:27:0x008b, B:24:0x007b, B:139:0x0398, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.zzlz
    public final int zza(T t) {
        int i;
        int i2;
        int i3;
        int iZza;
        int iZza2;
        int iZzd;
        int iZzd2;
        int iZzf;
        int iZzg;
        Unsafe unsafe = zzb;
        ?? r9 = 0;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.zzc.length) {
            int iZzc = zzc(i7);
            int i9 = (267386880 & iZzc) >>> 20;
            int[] iArr = this.zzc;
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i5) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(t, i12);
                    i5 = i12;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = iZzc & i4;
            if (i9 >= zzjp.DOUBLE_LIST_PACKED.zza()) {
                zzjp.SINT64_LIST_PACKED.zza();
            }
            int i13 = i3;
            switch (i9) {
                case 0:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zza(i10, 0.0d);
                        i8 += iZza;
                    }
                    break;
                case 1:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zza(i10, 0.0f);
                        i8 += iZza;
                    }
                    break;
                case 2:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zzb(i10, unsafe.getLong(t, j));
                        i8 += iZza;
                    }
                    break;
                case 3:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zze(i10, unsafe.getLong(t, j));
                        i8 += iZza;
                    }
                    break;
                case 4:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zzc(i10, unsafe.getInt(t, j));
                        i8 += iZza;
                    }
                    break;
                case 5:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zza(i10, 0L);
                        i8 += iZza;
                    }
                    break;
                case 6:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza = zzjb.zzb(i10, 0);
                        i8 += iZza;
                    }
                    break;
                case 7:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 8:
                    if (zza(t, i7, i, i2, i13)) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzih) {
                            iZza2 = zzjb.zza(i10, (zzih) object);
                        } else {
                            iZza2 = zzjb.zza(i10, (String) object);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 9:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzmb.zza(i10, unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 10:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zza(i10, (zzih) unsafe.getObject(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 11:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zzf(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 12:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zza(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 13:
                    if (zza(t, i7, i, i2, i13)) {
                        iZzd = zzjb.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 14:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 15:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zze(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 16:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zzd(i10, unsafe.getLong(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 17:
                    if (zza(t, i7, i, i2, i13)) {
                        iZza2 = zzjb.zza(i10, (zzlh) unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 18:
                    iZza2 = zzmb.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 19:
                    iZza2 = zzmb.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 20:
                    iZza2 = zzmb.zzf(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 21:
                    iZza2 = zzmb.zzj(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 22:
                    iZza2 = zzmb.zze(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 23:
                    iZza2 = zzmb.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 24:
                    iZza2 = zzmb.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 25:
                    iZza2 = zzmb.zza(i10, (List<?>) unsafe.getObject(t, j), (boolean) r9);
                    i8 += iZza2;
                    break;
                case 26:
                    iZza2 = zzmb.zzb(i10, (List) unsafe.getObject(t, j));
                    i8 += iZza2;
                    break;
                case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                    iZza2 = zzmb.zzb(i10, (List<?>) unsafe.getObject(t, j), zze(i7));
                    i8 += iZza2;
                    break;
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    iZza2 = zzmb.zza(i10, (List<zzih>) unsafe.getObject(t, j));
                    i8 += iZza2;
                    break;
                case 29:
                    iZza2 = zzmb.zzi(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 30:
                    iZza2 = zzmb.zzb(i10, (List<Integer>) unsafe.getObject(t, j), (boolean) r9);
                    i8 += iZza2;
                    break;
                case 31:
                    iZza2 = zzmb.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case 32:
                    iZza2 = zzmb.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    iZza2 = zzmb.zzg(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    iZza2 = zzmb.zzh(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += iZza2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    iZzd2 = zzmb.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 36:
                    iZzd2 = zzmb.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                    iZzd2 = zzmb.zzf((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    iZzd2 = zzmb.zzj((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                    iZzd2 = zzmb.zze((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 40:
                    iZzd2 = zzmb.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 41:
                    iZzd2 = zzmb.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    iZzd2 = zzmb.zza((List<?>) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    iZzd2 = zzmb.zzi((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    iZzd2 = zzmb.zzb((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                    iZzd2 = zzmb.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    iZzd2 = zzmb.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    iZzd2 = zzmb.zzg((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 48:
                    iZzd2 = zzmb.zzh((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjb.zzf(i10);
                        iZzg = zzjb.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 49:
                    iZza2 = zzmb.zza(i10, (List<zzlh>) unsafe.getObject(t, j), zze(i7));
                    i8 += iZza2;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    iZza2 = this.zzs.zza(i10, unsafe.getObject(t, j), zzf(i7));
                    i8 += iZza2;
                    break;
                case 51:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, 0.0d);
                        i8 += iZza2;
                    }
                    break;
                case 52:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, 0.0f);
                        i8 += iZza2;
                    }
                    break;
                case 53:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzb(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 54:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zze(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 55:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzc(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 56:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 57:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzb(i10, (int) r9);
                        i8 += iZza2;
                    }
                    break;
                case 58:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 59:
                    if (zzc(t, i10, i7)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzih) {
                            iZza2 = zzjb.zza(i10, (zzih) object2);
                        } else {
                            iZza2 = zzjb.zza(i10, (String) object2);
                        }
                        i8 += iZza2;
                    }
                    break;
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzmb.zza(i10, unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, (zzih) unsafe.getObject(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 62:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzf(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 64:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzd(i10, (int) r9);
                        i8 += iZza2;
                    }
                    break;
                case 65:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 66:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zze(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 67:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zzd(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 68:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzjb.zza(i10, (zzlh) unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                default:
                    break;
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            r9 = 0;
            i4 = 1048575;
        }
        int iZza3 = 0;
        zzmu<?, ?> zzmuVar = this.zzq;
        int iZza4 = i8 + zzmuVar.zza(zzmuVar.zzd(t));
        if (!this.zzh) {
            return iZza4;
        }
        zzjk<T> zzjkVarZza = this.zzr.zza(t);
        for (int i14 = 0; i14 < zzjkVarZza.zza.zza(); i14++) {
            Map.Entry entryZzb = zzjkVarZza.zza.zzb(i14);
            iZza3 += zzjk.zza((zzjm<?>) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zzjkVarZza.zza.zzb()) {
            iZza3 += zzjk.zza((zzjm<?>) entry.getKey(), entry.getValue());
        }
        return iZza4 + iZza3;
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    public final int zzb(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzc = zzc(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzjx.zza(Double.doubleToLongBits(zzna.zza(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzna.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzjx.zza(zzna.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzjx.zza(zzna.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzna.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzjx.zza(zzna.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzna.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzjx.zza(zzna.zzh(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzna.zze(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZze = zzna.zze(t, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzna.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzna.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzna.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzna.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzjx.zza(zzna.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzna.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzjx.zza(zzna.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZze2 = zzna.zze(t, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                case 36:
                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                case 40:
                case 41:
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZza = zzna.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i = i2 * 53;
                    iZza = zzna.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzb(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzna.zze(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzna.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzna.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 65:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjx.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzna.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzd(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzna.zze(t, j)).intValue();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.measurement.zzig r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzll.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzig):int");
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    private final int zza(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzna.zze(t, j)).longValue();
    }

    private final zzjy zzd(int i) {
        return (zzjy) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0258  */
    /* JADX WARN: Code duplicated, block: B:125:0x025b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0272  */
    /* JADX WARN: Code duplicated, block: B:129:0x0275  */
    static <T> zzll<T> zza(Class<T> cls, zzlf zzlfVar, zzlp zzlpVar, zzkm zzkmVar, zzmu<?, ?> zzmuVar, zzjj<?> zzjjVar, zzla zzlaVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        zzlx zzlxVar;
        int iObjectFieldOffset;
        int i17;
        int i18;
        int iObjectFieldOffset2;
        int i19;
        Field fieldZza;
        char cCharAt9;
        int i20;
        int i21;
        int i22;
        Object obj;
        Field fieldZza2;
        int i23;
        Object obj2;
        Field fieldZza3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        if (zzlfVar instanceof zzlx) {
            zzlx zzlxVar2 = (zzlx) zzlfVar;
            String strZzd = zzlxVar2.zzd();
            int length = strZzd.length();
            char c = 55296;
            if (strZzd.charAt(0) >= 55296) {
                int i28 = 1;
                while (true) {
                    i = i28 + 1;
                    if (strZzd.charAt(i28) < 55296) {
                        break;
                    }
                    i28 = i;
                }
            } else {
                i = 1;
            }
            int i29 = i + 1;
            int iCharAt3 = strZzd.charAt(i);
            if (iCharAt3 >= 55296) {
                int i30 = iCharAt3 & 8191;
                int i31 = 13;
                while (true) {
                    i27 = i29 + 1;
                    cCharAt13 = strZzd.charAt(i29);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i30 |= (cCharAt13 & 8191) << i31;
                    i31 += 13;
                    i29 = i27;
                }
                iCharAt3 = i30 | (cCharAt13 << i31);
                i29 = i27;
            }
            if (iCharAt3 == 0) {
                iArr = zza;
                i3 = 0;
                iCharAt = 0;
                iCharAt2 = 0;
                i5 = 0;
                i6 = 0;
                i2 = 0;
                i4 = 0;
            } else {
                int i32 = i29 + 1;
                int iCharAt4 = strZzd.charAt(i29);
                if (iCharAt4 >= 55296) {
                    int i33 = iCharAt4 & 8191;
                    int i34 = 13;
                    while (true) {
                        i14 = i32 + 1;
                        cCharAt8 = strZzd.charAt(i32);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i33 |= (cCharAt8 & 8191) << i34;
                        i34 += 13;
                        i32 = i14;
                    }
                    iCharAt4 = i33 | (cCharAt8 << i34);
                    i32 = i14;
                }
                int i35 = i32 + 1;
                int iCharAt5 = strZzd.charAt(i32);
                if (iCharAt5 >= 55296) {
                    int i36 = iCharAt5 & 8191;
                    int i37 = 13;
                    while (true) {
                        i13 = i35 + 1;
                        cCharAt7 = strZzd.charAt(i35);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i36 |= (cCharAt7 & 8191) << i37;
                        i37 += 13;
                        i35 = i13;
                    }
                    iCharAt5 = i36 | (cCharAt7 << i37);
                    i35 = i13;
                }
                int i38 = i35 + 1;
                int iCharAt6 = strZzd.charAt(i35);
                if (iCharAt6 >= 55296) {
                    int i39 = iCharAt6 & 8191;
                    int i40 = 13;
                    while (true) {
                        i12 = i38 + 1;
                        cCharAt6 = strZzd.charAt(i38);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i39 |= (cCharAt6 & 8191) << i40;
                        i40 += 13;
                        i38 = i12;
                    }
                    iCharAt6 = i39 | (cCharAt6 << i40);
                    i38 = i12;
                }
                int i41 = i38 + 1;
                int iCharAt7 = strZzd.charAt(i38);
                if (iCharAt7 >= 55296) {
                    int i42 = iCharAt7 & 8191;
                    int i43 = 13;
                    while (true) {
                        i11 = i41 + 1;
                        cCharAt5 = strZzd.charAt(i41);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i42 |= (cCharAt5 & 8191) << i43;
                        i43 += 13;
                        i41 = i11;
                    }
                    iCharAt7 = i42 | (cCharAt5 << i43);
                    i41 = i11;
                }
                int i44 = i41 + 1;
                iCharAt = strZzd.charAt(i41);
                if (iCharAt >= 55296) {
                    int i45 = iCharAt & 8191;
                    int i46 = 13;
                    while (true) {
                        i10 = i44 + 1;
                        cCharAt4 = strZzd.charAt(i44);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i45 |= (cCharAt4 & 8191) << i46;
                        i46 += 13;
                        i44 = i10;
                    }
                    iCharAt = i45 | (cCharAt4 << i46);
                    i44 = i10;
                }
                int i47 = i44 + 1;
                iCharAt2 = strZzd.charAt(i44);
                if (iCharAt2 >= 55296) {
                    int i48 = iCharAt2 & 8191;
                    int i49 = 13;
                    while (true) {
                        i9 = i47 + 1;
                        cCharAt3 = strZzd.charAt(i47);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i48 |= (cCharAt3 & 8191) << i49;
                        i49 += 13;
                        i47 = i9;
                    }
                    iCharAt2 = i48 | (cCharAt3 << i49);
                    i47 = i9;
                }
                int i50 = i47 + 1;
                int iCharAt8 = strZzd.charAt(i47);
                if (iCharAt8 >= 55296) {
                    int i51 = iCharAt8 & 8191;
                    int i52 = 13;
                    while (true) {
                        i8 = i50 + 1;
                        cCharAt2 = strZzd.charAt(i50);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i51 |= (cCharAt2 & 8191) << i52;
                        i52 += 13;
                        i50 = i8;
                    }
                    iCharAt8 = i51 | (cCharAt2 << i52);
                    i50 = i8;
                }
                int i53 = i50 + 1;
                int iCharAt9 = strZzd.charAt(i50);
                if (iCharAt9 >= 55296) {
                    int i54 = iCharAt9 & 8191;
                    int i55 = 13;
                    while (true) {
                        i7 = i53 + 1;
                        cCharAt = strZzd.charAt(i53);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i54 |= (cCharAt & 8191) << i55;
                        i55 += 13;
                        i53 = i7;
                    }
                    iCharAt9 = i54 | (cCharAt << i55);
                    i53 = i7;
                }
                i2 = (iCharAt4 << 1) + iCharAt5;
                i3 = iCharAt4;
                iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
                i4 = iCharAt9;
                i29 = i53;
                i5 = iCharAt6;
                i6 = iCharAt7;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzlxVar2.zze();
            Class<?> cls2 = zzlxVar2.zza().getClass();
            int[] iArr2 = new int[iCharAt * 3];
            Object[] objArr = new Object[iCharAt << 1];
            int i56 = i4 + iCharAt2;
            int i57 = i4;
            int i58 = i56;
            int i59 = 0;
            int i60 = 0;
            while (i29 < length) {
                int i61 = i29 + 1;
                int iCharAt10 = strZzd.charAt(i29);
                if (iCharAt10 >= c) {
                    int i62 = iCharAt10 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i26 = i63 + 1;
                        cCharAt12 = strZzd.charAt(i63);
                        if (cCharAt12 < c) {
                            break;
                        }
                        i62 |= (cCharAt12 & 8191) << i64;
                        i64 += 13;
                        i63 = i26;
                    }
                    iCharAt10 = i62 | (cCharAt12 << i64);
                    i15 = i26;
                } else {
                    i15 = i61;
                }
                int i65 = i15 + 1;
                int iCharAt11 = strZzd.charAt(i15);
                if (iCharAt11 >= c) {
                    int i66 = iCharAt11 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i25 = i67 + 1;
                        cCharAt11 = strZzd.charAt(i67);
                        if (cCharAt11 < c) {
                            break;
                        }
                        i66 |= (cCharAt11 & 8191) << i68;
                        i68 += 13;
                        i67 = i25;
                    }
                    iCharAt11 = i66 | (cCharAt11 << i68);
                    i16 = i25;
                } else {
                    i16 = i65;
                }
                int i69 = iCharAt11 & 255;
                int i70 = length;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i60] = i59;
                    i60++;
                }
                int i71 = i6;
                if (i69 >= 51) {
                    int i72 = i16 + 1;
                    int iCharAt12 = strZzd.charAt(i16);
                    char c2 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i73 = iCharAt12 & 8191;
                        int i74 = 13;
                        while (true) {
                            i24 = i72 + 1;
                            cCharAt10 = strZzd.charAt(i72);
                            if (cCharAt10 < c2) {
                                break;
                            }
                            i73 |= (cCharAt10 & 8191) << i74;
                            i74 += 13;
                            i72 = i24;
                            c2 = 55296;
                        }
                        iCharAt12 = i73 | (cCharAt10 << i74);
                        i72 = i24;
                    }
                    int i75 = i69 - 51;
                    int i76 = i72;
                    if (i75 == 9 || i75 == 17) {
                        i21 = i2 + 1;
                        objArr[((i59 / 3) << 1) + 1] = objArrZze[i2];
                    } else {
                        if (i75 == 12 && (zzlxVar2.zzb().equals(zzls.PROTO2) || (iCharAt11 & 2048) != 0)) {
                            i21 = i2 + 1;
                            objArr[((i59 / 3) << 1) + 1] = objArrZze[i2];
                        }
                        i22 = iCharAt12 << 1;
                        obj = objArrZze[i22];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i22] = fieldZza2;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i23 = i22 + 1;
                        obj2 = objArrZze[i23];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i23] = fieldZza3;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza3);
                        zzlxVar = zzlxVar2;
                        i17 = i76;
                        i19 = 0;
                    }
                    i2 = i21;
                    i22 = iCharAt12 << 1;
                    obj = objArrZze[i22];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i22] = fieldZza2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i23 = i22 + 1;
                    obj2 = objArrZze[i23];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i23] = fieldZza3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza3);
                    zzlxVar = zzlxVar2;
                    i17 = i76;
                    i19 = 0;
                } else {
                    i2++;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i2]);
                    if (i69 == 9 || i69 == 17) {
                        zzlxVar = zzlxVar2;
                        objArr[((i59 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i69 == 27 || i69 == 49) {
                            zzlxVar = zzlxVar2;
                            i20 = i2 + 1;
                            objArr[((i59 / 3) << 1) + 1] = objArrZze[i2];
                        } else if (i69 == 12 || i69 == 30 || i69 == 44) {
                            zzlxVar = zzlxVar2;
                            if (zzlxVar2.zzb() == zzls.PROTO2 || (iCharAt11 & 2048) != 0) {
                                i20 = i2 + 1;
                                objArr[((i59 / 3) << 1) + 1] = objArrZze[i2];
                            }
                        } else if (i69 == 50) {
                            int i77 = i57 + 1;
                            iArr[i57] = i59;
                            int i78 = (i59 / 3) << 1;
                            int i79 = i2 + 1;
                            objArr[i78] = objArrZze[i2];
                            if ((iCharAt11 & 2048) != 0) {
                                i2 = i79 + 1;
                                objArr[i78 + 1] = objArrZze[i79];
                                zzlxVar = zzlxVar2;
                                i57 = i77;
                            } else {
                                i57 = i77;
                                i2 = i79;
                                zzlxVar = zzlxVar2;
                            }
                        } else {
                            zzlxVar = zzlxVar2;
                        }
                        i2 = i20;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza4);
                    if (!((iCharAt11 & 4096) != 0) || i69 > 17) {
                        iObjectFieldOffset = 1048575;
                        i17 = i16;
                        i18 = 0;
                    } else {
                        int i80 = i16 + 1;
                        int iCharAt13 = strZzd.charAt(i16);
                        if (iCharAt13 >= 55296) {
                            int i81 = iCharAt13 & 8191;
                            int i82 = 13;
                            while (true) {
                                i17 = i80 + 1;
                                cCharAt9 = strZzd.charAt(i80);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i81 |= (cCharAt9 & 8191) << i82;
                                i82 += 13;
                                i80 = i17;
                            }
                            iCharAt13 = i81 | (cCharAt9 << i82);
                        } else {
                            i17 = i80;
                        }
                        int i83 = (i3 << 1) + (iCharAt13 / 32);
                        Object obj3 = objArrZze[i83];
                        if (obj3 instanceof Field) {
                            fieldZza = (Field) obj3;
                        } else {
                            fieldZza = zza(cls2, (String) obj3);
                            objArrZze[i83] = fieldZza;
                        }
                        i18 = iCharAt13 % 32;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza);
                    }
                    if (i69 >= 18 && i69 <= 49) {
                        iArr[i58] = iObjectFieldOffset3;
                        i58++;
                    }
                    int i84 = i18;
                    iObjectFieldOffset2 = iObjectFieldOffset3;
                    i19 = i84;
                }
                int i85 = i59 + 1;
                iArr2[i59] = iCharAt10;
                int i86 = i85 + 1;
                iArr2[i85] = (i69 << 20) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | iObjectFieldOffset2;
                i59 = i86 + 1;
                iArr2[i86] = (i19 << 20) | iObjectFieldOffset;
                length = i70;
                zzlxVar2 = zzlxVar;
                i29 = i17;
                i6 = i71;
                i5 = i5;
                c = 55296;
            }
            zzlx zzlxVar3 = zzlxVar2;
            return new zzll<>(iArr2, objArr, i5, i6, zzlxVar3.zza(), zzlxVar3.zzb(), false, iArr, i4, i56, zzlpVar, zzkmVar, zzmuVar, zzjjVar, zzlaVar);
        }
        throw new NoSuchMethodError();
    }

    private final zzlz zze(int i) {
        int i2 = (i / 3) << 1;
        zzlz zzlzVar = (zzlz) this.zzd[i2];
        if (zzlzVar != null) {
            return zzlzVar;
        }
        zzlz<T> zzlzVarZza = zzlv.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzlzVarZza;
        return zzlzVarZza;
    }

    private static zzmx zze(Object obj) {
        zzju zzjuVar = (zzju) obj;
        zzmx zzmxVar = zzjuVar.zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zzjuVar.zzb = zzmxVarZzd;
        return zzmxVarZzd;
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzmu<UT, UB> zzmuVar, Object obj2) {
        zzjy zzjyVarZzd;
        int i2 = this.zzc[i];
        Object objZze = zzna.zze(obj, zzc(i) & 1048575);
        return (objZze == null || (zzjyVarZzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zze(objZze), zzjyVarZzd, ub, zzmuVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzjy zzjyVar, UB ub, zzmu<UT, UB> zzmuVar, Object obj) {
        zzky<?, ?> zzkyVarZza = this.zzs.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjyVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmuVar.zzc(obj);
                }
                zziq zziqVarZzc = zzih.zzc(zzkz.zza(zzkyVarZza, next.getKey(), next.getValue()));
                try {
                    zzkz.zza(zziqVarZzc.zzb(), zzkyVarZza, next.getKey(), next.getValue());
                    zzmuVar.zza(ub, i2, zziqVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i) {
        zzlz zzlzVarZze = zze(i);
        long jZzc = zzc(i) & 1048575;
        if (!zzc((Object) t, i)) {
            return zzlzVarZze.zza();
        }
        Object object = zzb.getObject(t, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzlzVarZze.zza();
        if (object != null) {
            zzlzVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i, int i2) {
        zzlz zzlzVarZze = zze(i2);
        if (!zzc(t, i, i2)) {
            return zzlzVarZze.zza();
        }
        Object object = zzb.getObject(t, zzc(i2) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzlzVarZze.zza();
        if (object != null) {
            zzlzVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private zzll(int[] iArr, Object[] objArr, int i, int i2, zzlh zzlhVar, zzls zzlsVar, boolean z, int[] iArr2, int i3, int i4, zzlp zzlpVar, zzkm zzkmVar, zzmu<?, ?> zzmuVar, zzjj<?> zzjjVar, zzla zzlaVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzlhVar instanceof zzju;
        this.zzj = zzlsVar;
        this.zzh = zzjjVar != null && zzjjVar.zza(zzlhVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzlpVar;
        this.zzp = zzkmVar;
        this.zzq = zzmuVar;
        this.zzr = zzjjVar;
        this.zzg = zzlhVar;
        this.zzs = zzlaVar;
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlz
    public final void zzc(T t) {
        if (zzg(t)) {
            if (t instanceof zzju) {
                zzju zzjuVar = (zzju) t;
                zzjuVar.zzc(Integer.MAX_VALUE);
                zzjuVar.zza = 0;
                zzjuVar.zzci();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzc = zzc(i);
                long j = 1048575 & iZzc;
                int i2 = (iZzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 != 60 && i2 != 68) {
                        switch (i2) {
                            case 17:
                                if (zzc((Object) t, i)) {
                                    zze(i).zzc(zzb.getObject(t, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                            case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            case 36:
                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            case 40:
                            case 41:
                            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                            case 48:
                            case 49:
                                this.zzp.zzb(t, j);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.zzs.zzc(object));
                                }
                                break;
                        }
                    } else if (zzc(t, this.zzc[i], i)) {
                        zze(i).zzc(zzb.getObject(t, j));
                    }
                } else if (zzc((Object) t, i)) {
                    zze(i).zzc(zzb.getObject(t, j));
                }
            }
            this.zzq.zzf(t);
            if (this.zzh) {
                this.zzr.zzc(t);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzc = zzc(i);
            long j = 1048575 & iZzc;
            int i2 = this.zzc[i];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t2, i)) {
                        zzna.zza(t, j, zzna.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zzc((Object) t2, i)) {
                        zzna.zzc(t, j, zzna.zzh(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zzc((Object) t2, i)) {
                        zzna.zza(t, j, zzna.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((Object) t2, i)) {
                        zzna.zza(t, j, zzna.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zzc((Object) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                case 36:
                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                case 40:
                case 41:
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                case 48:
                case 49:
                    this.zzp.zza(t, t2, j);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    zzmb.zza(this.zzs, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzc(t2, i2, i)) {
                        zzna.zza(t, j, zzna.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    zzb(t, t2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(t2, i2, i)) {
                        zzna.zza(t, j, zzna.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzmb.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzmb.zza(this.zzr, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0620 A[Catch: all -> 0x0295, TryCatch #1 {all -> 0x0295, blocks: (B:153:0x05f4, B:163:0x061b, B:165:0x0620, B:166:0x0625, B:49:0x00c9, B:50:0x00db, B:51:0x00ed, B:52:0x00ff, B:53:0x0110, B:54:0x0121, B:56:0x012b, B:59:0x0132, B:60:0x0139, B:61:0x0146, B:62:0x0157, B:63:0x0164, B:64:0x0175, B:66:0x0180, B:67:0x0191, B:68:0x01a2, B:69:0x01b3, B:70:0x01c4, B:71:0x01d5, B:72:0x01e6, B:73:0x01f7, B:74:0x0209, B:76:0x0219, B:80:0x023a, B:77:0x0223, B:79:0x022b, B:81:0x024b, B:82:0x025d, B:83:0x026b, B:84:0x0279, B:85:0x0287), top: B:189:0x05f4 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0631 A[LOOP:3: B:169:0x062d->B:171:0x0631, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0645  */
    /* JADX WARN: Code duplicated, block: B:183:0x0657 A[LOOP:2: B:181:0x0653->B:183:0x0657, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x066b  */
    /* JADX WARN: Code duplicated, block: B:208:0x062b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzlw] */
    @Override // com.google.android.gms.internal.measurement.zzlz
    public final void zza(T t, zzlw zzlwVar, zzjh zzjhVar) throws Throwable {
        zzmu zzmuVar;
        int i;
        zzmu zzmuVar2;
        T t2;
        Object obj;
        zzjj<?> zzjjVar;
        zzjh zzjhVar2;
        Object obj2;
        int i2;
        T t3 = t;
        zzjh zzjhVar3 = zzjhVar;
        zzjhVar.getClass();
        zzf(t);
        zzmu zzmuVar3 = this.zzq;
        zzjj<?> zzjjVar2 = this.zzr;
        Object objZza = null;
        zzjk zzjkVarZzb = null;
        while (true) {
            try {
                int iZzc = zzlwVar.zzc();
                int iZza = zza(iZzc);
                if (iZza < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzm; i3 < this.zzn; i3++) {
                            objZza = zza(t, this.zzl[i3], objZza, (zzmu<UT, Object>) zzmuVar3, t);
                        }
                        if (objZza != null) {
                            zzmuVar3.zzb(t3, objZza);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objZza2 = !this.zzh ? null : zzjjVar2.zza(zzjhVar3, this.zzg, iZzc);
                        if (objZza2 != null) {
                            if (zzjkVarZzb == null) {
                                zzjkVarZzb = zzjjVar2.zzb(t3);
                            }
                            zzjk zzjkVar = zzjkVarZzb;
                            zzmuVar2 = zzmuVar3;
                            t2 = t3;
                            try {
                                objZza = zzjjVar2.zza(t, zzlwVar, objZza2, zzjhVar, zzjkVar, objZza, zzmuVar2);
                                zzjkVarZzb = zzjkVar;
                            } catch (Throwable th) {
                                th = th;
                                t3 = t2;
                                zzmuVar = zzmuVar2;
                                while (i < this.zzn) {
                                    objZza = zza(t, this.zzl[i], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                }
                                if (objZza != null) {
                                    zzmuVar.zzb(t3, objZza);
                                }
                                throw th;
                            }
                        } else {
                            zzmuVar2 = zzmuVar3;
                            t2 = t3;
                            zzmuVar2.zza((zzlw) zzlwVar);
                            if (objZza == null) {
                                objZza = zzmuVar2.zzc(t2);
                            }
                            zzjkVarZzb = zzjkVarZzb;
                            if (!zzmuVar2.zza(objZza, (zzlw) zzlwVar)) {
                                int i4 = this.zzm;
                                while (i4 < this.zzn) {
                                    zzmu zzmuVar4 = zzmuVar2;
                                    objZza = zza(t, this.zzl[i4], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                                    i4++;
                                    t2 = t2;
                                    zzmuVar2 = zzmuVar4;
                                }
                                T t4 = t2;
                                zzmu zzmuVar5 = zzmuVar2;
                                if (objZza != null) {
                                    zzmuVar5.zzb(t4, objZza);
                                    return;
                                }
                                return;
                            }
                        }
                        t3 = t2;
                        zzmuVar3 = zzmuVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        zzmuVar = zzmuVar3;
                        t3 = t3;
                        while (i < this.zzn) {
                            objZza = zza(t, this.zzl[i], objZza, (zzmu<UT, Object>) zzmuVar, t);
                        }
                        if (objZza != null) {
                            zzmuVar.zzb(t3, objZza);
                        }
                        throw th;
                    }
                } else {
                    zzmuVar = zzmuVar3;
                    t3 = t3;
                    try {
                        int iZzc2 = zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza(t3, iZzc2 & 1048575, zzlwVar.zza());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 1:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzb());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 2:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzl());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 3:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzo());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 4:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzg());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 5:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzk());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 6:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzf());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 7:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zzc(t3, iZzc2 & 1048575, zzlwVar.zzs());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 8:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zza((Object) t3, iZzc2, (zzlw) zzlwVar);
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 9:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlh zzlhVar = (zzlh) zza((Object) t3, iZza);
                                zzlwVar.zzb(zzlhVar, zze(iZza), zzjhVar2);
                                zza(t3, iZza, zzlhVar);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 10:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza(t3, iZzc2 & 1048575, zzlwVar.zzp());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 11:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzj());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 12:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                int iZze = zzlwVar.zze();
                                zzjy zzjyVarZzd = zzd(iZza);
                                if (zzjyVarZzd != null && !zzjyVarZzd.zza(iZze)) {
                                    objZza = zzmb.zza(t3, iZzc, iZze, obj2, zzmuVar);
                                    zzjjVar2 = zzjjVar;
                                    zzjhVar3 = zzjhVar2;
                                    zzmuVar3 = zzmuVar;
                                }
                                zzna.zza((Object) t3, iZzc2 & 1048575, iZze);
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 13:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzh());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 14:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzm());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 15:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzi());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 16:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzna.zza((Object) t3, iZzc2 & 1048575, zzlwVar.zzn());
                                zzb((Object) t3, iZza);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 17:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlh zzlhVar2 = (zzlh) zza((Object) t3, iZza);
                                zzlwVar.zza(zzlhVar2, zze(iZza), zzjhVar2);
                                zza(t3, iZza, zzlhVar2);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 18:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzc(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 19:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzg(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 20:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzi(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 21:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzq(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 22:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzh(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 23:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzf(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 24:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zze(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 25:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zza(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 26:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                if (zzg(iZzc2)) {
                                    zzlwVar.zzo(this.zzp.zza(t3, iZzc2 & 1048575));
                                } else {
                                    zzlwVar.zzn(this.zzp.zza(t3, iZzc2 & 1048575));
                                }
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzb(this.zzp.zza(t3, iZzc2 & 1048575), zze(iZza), zzjhVar2);
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzb(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 29:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzp(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 30:
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                List listZza = this.zzp.zza(t3, iZzc2 & 1048575);
                                zzlwVar.zzd(listZza);
                                objZza = zzmb.zza(t, iZzc, listZza, zzd(iZza), objZza, zzmuVar);
                                zzjjVar2 = zzjjVar;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 31:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzj(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 32:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzk(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzl(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzm(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzc(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 36:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzg(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzi(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzq(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzh(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 40:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzf(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 41:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zze(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zza(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzlwVar.zzp(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                List listZza2 = this.zzp.zza(t3, iZzc2 & 1048575);
                                zzlwVar.zzd(listZza2);
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                objZza = zzmb.zza(t, iZzc, listZza2, zzd(iZza), objZza, zzmuVar);
                                zzjjVar2 = zzjjVar;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                zzlwVar.zzj(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                zzlwVar.zzk(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                zzlwVar.zzl(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 48:
                                zzlwVar.zzm(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 49:
                                zzlwVar.zza(this.zzp.zza(t3, iZzc2 & 1048575), zze(iZza), zzjhVar3);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Object objZzf = zzf(iZza);
                                long jZzc = zzc(iZza) & 1048575;
                                Object objZze = zzna.zze(t3, jZzc);
                                if (objZze == null) {
                                    objZze = this.zzs.zzb(objZzf);
                                    zzna.zza(t3, jZzc, objZze);
                                } else if (this.zzs.zzf(objZze)) {
                                    Object objZzb = this.zzs.zzb(objZzf);
                                    this.zzs.zza(objZzb, objZze);
                                    zzna.zza(t3, jZzc, objZzb);
                                    objZze = objZzb;
                                }
                                zzlwVar.zza(this.zzs.zze(objZze), this.zzs.zza(objZzf), zzjhVar3);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 51:
                                zzna.zza(t3, iZzc2 & 1048575, Double.valueOf(zzlwVar.zza()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 52:
                                zzna.zza(t3, iZzc2 & 1048575, Float.valueOf(zzlwVar.zzb()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 53:
                                zzna.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlwVar.zzl()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 54:
                                zzna.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlwVar.zzo()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 55:
                                zzna.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlwVar.zzg()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 56:
                                zzna.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlwVar.zzk()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 57:
                                zzna.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlwVar.zzf()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 58:
                                zzna.zza(t3, iZzc2 & 1048575, Boolean.valueOf(zzlwVar.zzs()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 59:
                                zza((Object) t3, iZzc2, (zzlw) zzlwVar);
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                                zzlh zzlhVar3 = (zzlh) zza(t3, iZzc, iZza);
                                zzlwVar.zzb(zzlhVar3, zze(iZza), zzjhVar3);
                                zza(t3, iZzc, iZza, zzlhVar3);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                zzna.zza(t3, iZzc2 & 1048575, zzlwVar.zzp());
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 62:
                                zzna.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlwVar.zzj()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                int iZze2 = zzlwVar.zze();
                                zzjy zzjyVarZzd2 = zzd(iZza);
                                if (zzjyVarZzd2 == null || zzjyVarZzd2.zza(iZze2)) {
                                    zzna.zza(t3, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                    zzb(t3, iZzc, iZza);
                                    obj2 = objZza;
                                    zzjjVar = zzjjVar2;
                                    zzjhVar2 = zzjhVar3;
                                    zzjjVar2 = zzjjVar;
                                    objZza = obj2;
                                    zzjhVar3 = zzjhVar2;
                                } else {
                                    objZza = zzmb.zza(t3, iZzc, iZze2, objZza, zzmuVar);
                                    t3 = t3;
                                }
                                zzmuVar3 = zzmuVar;
                                break;
                            case 64:
                                zzna.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlwVar.zzh()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 65:
                                zzna.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlwVar.zzm()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 66:
                                zzna.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlwVar.zzi()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 67:
                                zzna.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlwVar.zzn()));
                                zzb(t3, iZzc, iZza);
                                obj2 = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                zzjjVar2 = zzjjVar;
                                objZza = obj2;
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 68:
                                try {
                                    zzlh zzlhVar4 = (zzlh) zza(t3, iZzc, iZza);
                                    zzlwVar.zza(zzlhVar4, zze(iZza), zzjhVar3);
                                    zza(t3, iZzc, iZza, zzlhVar4);
                                    obj2 = objZza;
                                    zzjjVar = zzjjVar2;
                                    zzjhVar2 = zzjhVar3;
                                    zzjjVar2 = zzjjVar;
                                    objZza = obj2;
                                } catch (zzkf unused) {
                                    obj = objZza;
                                    zzjjVar = zzjjVar2;
                                    zzjhVar2 = zzjhVar3;
                                    objZza = obj;
                                    zzmuVar.zza((zzlw) zzlwVar);
                                    if (objZza == null) {
                                        objZza = zzmuVar.zzc(t3);
                                    }
                                    if (!zzmuVar.zza(objZza, (zzlw) zzlwVar)) {
                                        for (i2 = this.zzm; i2 < this.zzn; i2++) {
                                            objZza = zza(t, this.zzl[i2], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                        }
                                        if (objZza != null) {
                                            zzmuVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    zzjjVar2 = zzjjVar;
                                }
                                zzjhVar3 = zzjhVar2;
                                zzmuVar3 = zzmuVar;
                                break;
                            default:
                                obj = objZza;
                                zzjjVar = zzjjVar2;
                                zzjhVar2 = zzjhVar3;
                                if (obj == null) {
                                    try {
                                        objZza = zzmuVar.zzc(t3);
                                    } catch (zzkf unused2) {
                                        objZza = obj;
                                        zzmuVar.zza((zzlw) zzlwVar);
                                        if (objZza == null) {
                                            objZza = zzmuVar.zzc(t3);
                                        }
                                        if (!zzmuVar.zza(objZza, (zzlw) zzlwVar)) {
                                            while (i2 < this.zzn) {
                                                objZza = zza(t, this.zzl[i2], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                            }
                                            if (objZza != null) {
                                                zzmuVar.zzb(t3, objZza);
                                                return;
                                            }
                                            return;
                                        }
                                        zzjjVar2 = zzjjVar;
                                        zzjhVar3 = zzjhVar2;
                                        zzmuVar3 = zzmuVar;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        objZza = obj;
                                        for (i = this.zzm; i < this.zzn; i++) {
                                            objZza = zza(t, this.zzl[i], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                        }
                                        if (objZza != null) {
                                            zzmuVar.zzb(t3, objZza);
                                        }
                                        throw th;
                                    }
                                } else {
                                    objZza = obj;
                                }
                                try {
                                    try {
                                        if (!zzmuVar.zza(objZza, (zzlw) zzlwVar)) {
                                            for (int i5 = this.zzm; i5 < this.zzn; i5++) {
                                                objZza = zza(t, this.zzl[i5], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                            }
                                            if (objZza != null) {
                                                zzmuVar.zzb(t3, objZza);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (zzkf unused3) {
                                        zzmuVar.zza((zzlw) zzlwVar);
                                        if (objZza == null) {
                                            objZza = zzmuVar.zzc(t3);
                                        }
                                        if (!zzmuVar.zza(objZza, (zzlw) zzlwVar)) {
                                            while (i2 < this.zzn) {
                                                objZza = zza(t, this.zzl[i2], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                            }
                                            if (objZza != null) {
                                                zzmuVar.zzb(t3, objZza);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    zzjjVar2 = zzjjVar;
                                    zzjhVar3 = zzjhVar2;
                                    zzmuVar3 = zzmuVar;
                                } catch (Throwable th4) {
                                    th = th4;
                                    while (i < this.zzn) {
                                        objZza = zza(t, this.zzl[i], objZza, (zzmu<UT, Object>) zzmuVar, t);
                                    }
                                    if (objZza != null) {
                                        zzmuVar.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                break;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    public final void zza(T t, byte[] bArr, int i, int i2, zzig zzigVar) throws IOException {
        zza(t, bArr, i, i2, 0, zzigVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((Object) t2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzlz zzlzVarZze = zze(i);
            if (!zzc((Object) t, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, jZzc, object);
                } else {
                    Object objZza = zzlzVarZze.zza();
                    zzlzVarZze.zza(objZza, object);
                    unsafe.putObject(t, jZzc, objZza);
                }
                zzb((Object) t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzlzVarZze.zza();
                zzlzVarZze.zza(objZza2, object2);
                unsafe.putObject(t, jZzc, objZza2);
                object2 = objZza2;
            }
            zzlzVarZze.zza(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i) {
        int i2 = this.zzc[i];
        if (zzc(t2, i2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzlz zzlzVarZze = zze(i);
            if (!zzc(t, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, jZzc, object);
                } else {
                    Object objZza = zzlzVarZze.zza();
                    zzlzVarZze.zza(objZza, object);
                    unsafe.putObject(t, jZzc, objZza);
                }
                zzb(t, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzlzVarZze.zza();
                zzlzVarZze.zza(objZza2, object2);
                unsafe.putObject(t, jZzc, objZza2);
                object2 = objZza2;
            }
            zzlzVarZze.zza(object2, object);
        }
    }

    private final void zza(Object obj, int i, zzlw zzlwVar) throws IOException {
        if (zzg(i)) {
            zzna.zza(obj, i & 1048575, zzlwVar.zzr());
        } else if (this.zzi) {
            zzna.zza(obj, i & 1048575, zzlwVar.zzq());
        } else {
            zzna.zza(obj, i & 1048575, zzlwVar.zzp());
        }
    }

    private final void zzb(T t, int i) {
        int iZzb = zzb(i);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzna.zza((Object) t, j, (1 << (iZzb >>> 20)) | zzna.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzna.zza((Object) t, zzb(i2) & 1048575, i);
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((Object) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb(t, i, i2);
    }

    private final <K, V> void zza(zznu zznuVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zznuVar.zza(i, this.zzs.zza(zzf(i2)), this.zzs.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zznu zznuVar) throws IOException {
        if (obj instanceof String) {
            zznuVar.zza(i, (String) obj);
        } else {
            zznuVar.zza(i, (zzih) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x054b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    @Override // com.google.android.gms.internal.measurement.zzlz
    public final void zza(T t, zznu zznuVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        int i4;
        Map.Entry<?, ?> entry2;
        int i5;
        int i6;
        Unsafe unsafe;
        Iterator itZzc;
        Map.Entry<?, ?> entry3;
        zznu zznuVar2 = zznuVar;
        int i7 = 267386880;
        int i8 = 1048575;
        if (zznuVar.zza() == zznt.zzb) {
            zza(this.zzq, t, zznuVar2);
            if (this.zzh) {
                zzjk<T> zzjkVarZza = this.zzr.zza(t);
                if (zzjkVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry3 = null;
                } else {
                    itZzc = zzjkVarZza.zzc();
                    entry3 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry3 = null;
            }
            for (int length = this.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzc(length);
                int i9 = this.zzc[length];
                while (entry3 != null && this.zzr.zza(entry3) > i9) {
                    this.zzr.zza(zznuVar2, entry3);
                    entry3 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, zzna.zza(t, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, zzna.zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzb(i9, zzna.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zze(i9, zzna.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzc(i9, zzna.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, zzna.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzb(i9, zzna.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, zzna.zzh(t, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzc((Object) t, length)) {
                            zza(i9, zzna.zze(t, iZzc & 1048575), zznuVar2);
                        }
                        break;
                    case 9:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzb(i9, zzna.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 10:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, (zzih) zzna.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzf(i9, zzna.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, zzna.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzd(i9, zzna.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzc(i9, zzna.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zze(i9, zzna.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zzd(i9, zzna.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzc((Object) t, length)) {
                            zznuVar2.zza(i9, zzna.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 18:
                        zzmb.zzb(this.zzc[length], (List<Double>) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 19:
                        zzmb.zzf(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 20:
                        zzmb.zzh(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 21:
                        zzmb.zzn(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 22:
                        zzmb.zzg(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 23:
                        zzmb.zze(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 24:
                        zzmb.zzd(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 25:
                        zzmb.zza(this.zzc[length], (List<Boolean>) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 26:
                        zzmb.zzb(this.zzc[length], (List<String>) zzna.zze(t, iZzc & 1048575), zznuVar2);
                        break;
                    case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                        zzmb.zzb(this.zzc[length], (List<?>) zzna.zze(t, iZzc & 1048575), zznuVar2, zze(length));
                        break;
                    case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                        zzmb.zza(this.zzc[length], (List<zzih>) zzna.zze(t, iZzc & 1048575), zznuVar2);
                        break;
                    case 29:
                        zzmb.zzm(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 30:
                        zzmb.zzc(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 31:
                        zzmb.zzi(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case 32:
                        zzmb.zzj(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        zzmb.zzk(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        zzmb.zzl(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, false);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        zzmb.zzb(this.zzc[length], (List<Double>) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case 36:
                        zzmb.zzf(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        zzmb.zzh(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        zzmb.zzn(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        zzmb.zzg(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case 40:
                        zzmb.zze(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case 41:
                        zzmb.zzd(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        zzmb.zza(this.zzc[length], (List<Boolean>) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        zzmb.zzm(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                        zzmb.zzc(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                        zzmb.zzi(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                        zzmb.zzj(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                        zzmb.zzk(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case 48:
                        zzmb.zzl(this.zzc[length], (List) zzna.zze(t, iZzc & 1048575), zznuVar2, true);
                        break;
                    case 49:
                        zzmb.zza(this.zzc[length], (List<?>) zzna.zze(t, iZzc & 1048575), zznuVar2, zze(length));
                        break;
                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                        zza(zznuVar2, i9, zzna.zze(t, iZzc & 1048575), length);
                        break;
                    case 51:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, zza(t, iZzc & 1048575));
                        }
                        break;
                    case 52:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 53:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzb(i9, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 54:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zze(i9, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 55:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzc(i9, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 56:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 57:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzb(i9, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 58:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, zze(t, iZzc & 1048575));
                        }
                        break;
                    case 59:
                        if (zzc(t, i9, length)) {
                            zza(i9, zzna.zze(t, iZzc & 1048575), zznuVar2);
                        }
                        break;
                    case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzb(i9, zzna.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, (zzih) zzna.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 62:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzf(i9, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 64:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzd(i9, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 65:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzc(i9, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 66:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zze(i9, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 67:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zzd(i9, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzc(t, i9, length)) {
                            zznuVar2.zza(i9, zzna.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                }
            }
            while (entry3 != null) {
                this.zzr.zza(zznuVar2, entry3);
                entry3 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (this.zzh) {
            zzjk<T> zzjkVarZza2 = this.zzr.zza(t);
            if (zzjkVarZza2.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzjkVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        } else {
            entry = null;
            it = null;
        }
        int length2 = this.zzc.length;
        Unsafe unsafe2 = zzb;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length2) {
            int iZzc2 = zzc(i12);
            int[] iArr = this.zzc;
            int i13 = iArr[i12];
            int i14 = (iZzc2 & i7) >>> 20;
            if (i14 <= 17) {
                int i15 = iArr[i12 + 2];
                int i16 = i15 & i8;
                if (i16 != i10) {
                    i11 = i16 == i8 ? 0 : unsafe2.getInt(t, i16);
                    i10 = i16;
                } else {
                    it = it;
                }
                i2 = i11;
                i3 = 1 << (i15 >>> 20);
                i = i10;
            } else {
                it = it;
                i = i10;
                i2 = i11;
                i3 = 0;
            }
            while (entry != null && this.zzr.zza(entry) <= i13) {
                this.zzr.zza(zznuVar2, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzc2 & 1048575;
            switch (i14) {
                case 0:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zza(i13, zzna.zza(t, j));
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 1:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zza(i13, zzna.zzb(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 2:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzb(i13, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 3:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zze(i13, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 4:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzc(i13, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 5:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zza(i13, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 6:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzb(i13, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 7:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zza(i13, zzna.zzh(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 8:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zza(i13, unsafe.getObject(t, j), zznuVar2);
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 9:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzb(i13, unsafe.getObject(t, j), zze(i6));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 10:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zza(i13, (zzih) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 11:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzf(i13, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 12:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zza(i13, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 13:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzd(i13, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 14:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zzc(i13, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 15:
                    i4 = i;
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    if (zza(t, i6, i4, i2, i3)) {
                        zznuVar2.zze(i13, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 16:
                    entry2 = entry;
                    i5 = length2;
                    i6 = i12;
                    unsafe = unsafe2;
                    i4 = i;
                    if (zza(t, i6, i, i2, i3)) {
                        zznuVar2.zzd(i13, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 17:
                    entry2 = entry;
                    i6 = i12;
                    i5 = length2;
                    unsafe = unsafe2;
                    if (zza(t, i12, i, i2, i3)) {
                        zznuVar2 = zznuVar;
                        zznuVar2.zza(i13, unsafe.getObject(t, j), zze(i6));
                    } else {
                        zznuVar2 = zznuVar;
                    }
                    i4 = i;
                    continue;
                    i12 = i6 + 3;
                    i11 = i2;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i5;
                    i10 = i4;
                    i7 = 267386880;
                    i8 = 1048575;
                    break;
                case 18:
                    zzmb.zzb(this.zzc[i12], (List<Double>) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 19:
                    zzmb.zzf(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 20:
                    zzmb.zzh(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 21:
                    zzmb.zzn(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 22:
                    zzmb.zzg(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 23:
                    zzmb.zze(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 24:
                    zzmb.zzd(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 25:
                    zzmb.zza(this.zzc[i12], (List<Boolean>) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 26:
                    zzmb.zzb(this.zzc[i12], (List<String>) unsafe2.getObject(t, j), zznuVar2);
                    break;
                case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                    zzmb.zzb(this.zzc[i12], (List<?>) unsafe2.getObject(t, j), zznuVar2, zze(i12));
                    break;
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    zzmb.zza(this.zzc[i12], (List<zzih>) unsafe2.getObject(t, j), zznuVar2);
                    break;
                case 29:
                    zzmb.zzm(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 30:
                    zzmb.zzc(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 31:
                    zzmb.zzi(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case 32:
                    zzmb.zzj(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    zzmb.zzk(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    zzmb.zzl(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, false);
                    break;
                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    zzmb.zzb(this.zzc[i12], (List<Double>) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case 36:
                    zzmb.zzf(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                    zzmb.zzh(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    zzmb.zzn(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                    zzmb.zzg(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case 40:
                    zzmb.zze(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case 41:
                    zzmb.zzd(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    zzmb.zza(this.zzc[i12], (List<Boolean>) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    zzmb.zzm(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    zzmb.zzc(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                    zzmb.zzi(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    zzmb.zzj(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    zzmb.zzk(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case 48:
                    zzmb.zzl(this.zzc[i12], (List) unsafe2.getObject(t, j), zznuVar2, true);
                    break;
                case 49:
                    zzmb.zza(this.zzc[i12], (List<?>) unsafe2.getObject(t, j), zznuVar2, zze(i12));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    zza(zznuVar2, i13, unsafe2.getObject(t, j), i12);
                    break;
                case 51:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, zza(t, j));
                    }
                    break;
                case 52:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, zzb(t, j));
                    }
                    break;
                case 53:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzb(i13, zzd(t, j));
                    }
                    break;
                case 54:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zze(i13, zzd(t, j));
                    }
                    break;
                case 55:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzc(i13, zzc(t, j));
                    }
                    break;
                case 56:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, zzd(t, j));
                    }
                    break;
                case 57:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzb(i13, zzc(t, j));
                    }
                    break;
                case 58:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, zze(t, j));
                    }
                    break;
                case 59:
                    if (zzc(t, i13, i12)) {
                        zza(i13, unsafe2.getObject(t, j), zznuVar2);
                    }
                    break;
                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzb(i13, unsafe2.getObject(t, j), zze(i12));
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, (zzih) unsafe2.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzf(i13, zzc(t, j));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, zzc(t, j));
                    }
                    break;
                case 64:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzd(i13, zzc(t, j));
                    }
                    break;
                case 65:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzc(i13, zzd(t, j));
                    }
                    break;
                case 66:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zze(i13, zzc(t, j));
                    }
                    break;
                case 67:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zzd(i13, zzd(t, j));
                    }
                    break;
                case 68:
                    if (zzc(t, i13, i12)) {
                        zznuVar2.zza(i13, unsafe2.getObject(t, j), zze(i12));
                    }
                    break;
            }
            i4 = i;
            entry2 = entry;
            i5 = length2;
            i6 = i12;
            unsafe = unsafe2;
            i12 = i6 + 3;
            i11 = i2;
            unsafe2 = unsafe;
            it = it;
            entry = entry2;
            length2 = i5;
            i10 = i4;
            i7 = 267386880;
            i8 = 1048575;
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzr.zza(zznuVar2, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zza(this.zzq, t, zznuVar2);
    }

    private static <UT, UB> void zza(zzmu<UT, UB> zzmuVar, T t, zznu zznuVar) throws IOException {
        zzmuVar.zzb(zzmuVar.zzd(t), zznuVar);
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((Object) t, i) == zzc((Object) t2, i);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.measurement.zzlz
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean zZza = true;
            if (i < length) {
                int iZzc = zzc(i);
                long j = iZzc & 1048575;
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzna.zza(t, j)) != Double.doubleToLongBits(zzna.zza(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzna.zzb(t, j)) != Float.floatToIntBits(zzna.zzb(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzna.zzd(t, j) != zzna.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzna.zzd(t, j) != zzna.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzna.zzc(t, j) != zzna.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzna.zzd(t, j) != zzna.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzna.zzc(t, j) != zzna.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzna.zzh(t, j) != zzna.zzh(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzna.zzc(t, j) != zzna.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzna.zzc(t, j) != zzna.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzna.zzc(t, j) != zzna.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzna.zzd(t, j) != zzna.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzna.zzc(t, j) != zzna.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzna.zzd(t, j) != zzna.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                    case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    case 36:
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                    case 40:
                    case 41:
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    case 48:
                    case 49:
                        zZza = zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j));
                        break;
                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                        zZza = zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    case 62:
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long jZzb = zzb(i) & 1048575;
                        if (zzna.zzc(t, jZzb) != zzna.zzc(t2, jZzb) || !zzmb.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzq.zzd(t).equals(this.zzq.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzr.zza(t).equals(this.zzr.zza(t2));
                }
                return true;
            }
        }
    }

    private final boolean zzc(T t, int i) {
        int iZzb = zzb(i);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return (zzna.zzc(t, j) & (1 << (iZzb >>> 20))) != 0;
        }
        int iZzc = zzc(i);
        long j2 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzna.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzna.zzb(t, j2)) != 0;
            case 2:
                return zzna.zzd(t, j2) != 0;
            case 3:
                return zzna.zzd(t, j2) != 0;
            case 4:
                return zzna.zzc(t, j2) != 0;
            case 5:
                return zzna.zzd(t, j2) != 0;
            case 6:
                return zzna.zzc(t, j2) != 0;
            case 7:
                return zzna.zzh(t, j2);
            case 8:
                Object objZze = zzna.zze(t, j2);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzih) {
                    return !zzih.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzna.zze(t, j2) != null;
            case 10:
                return !zzih.zza.equals(zzna.zze(t, j2));
            case 11:
                return zzna.zzc(t, j2) != 0;
            case 12:
                return zzna.zzc(t, j2) != 0;
            case 13:
                return zzna.zzc(t, j2) != 0;
            case 14:
                return zzna.zzd(t, j2) != 0;
            case 15:
                return zzna.zzc(t, j2) != 0;
            case 16:
                return zzna.zzd(t, j2) != 0;
            case 17:
                return zzna.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0105 A[LOOP:2: B:57:0x00f3->B:62:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzlz] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzlz] */
    @Override // com.google.android.gms.internal.measurement.zzlz
    public final boolean zzd(T t) {
        int i;
        int i2;
        List list;
        ?? Zze;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z = true;
            if (i6 >= this.zzm) {
                return !this.zzh || this.zzr.zza(t).zzg();
            }
            int i7 = this.zzl[i6];
            int i8 = this.zzc[i7];
            int iZzc = zzc(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(t, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if (((268435456 & iZzc) != 0) && !zza(t, i7, i, i2, i11)) {
                return false;
            }
            int i12 = (267386880 & iZzc) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zza(t, i7, i, i2, i11) && !zza((Object) t, iZzc, zze(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzna.zze(t, iZzc & 1048575);
                if (!list.isEmpty()) {
                    Zze = zze(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zze.zzd(list.get(i3))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzc(t, i8, i7) && !zza((Object) t, iZzc, zze(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzna.zze(t, iZzc & 1048575);
                if (!list.isEmpty()) {
                    Zze = zze(i7);
                    while (i3 < list.size()) {
                        if (!Zze.zzd(list.get(i3))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = this.zzs.zzd(zzna.zze(t, iZzc & 1048575));
                if (!mapZzd.isEmpty()) {
                    if (this.zzs.zza(zzf(i7)).zzc.zzb() == zznr.MESSAGE) {
                        ?? Zza = 0;
                        for (Object obj : mapZzd.values()) {
                            Zza = Zza;
                            if (Zza == 0) {
                                Zza = zzlv.zza().zza((Class) obj.getClass());
                            }
                            if (!Zza.zzd(obj)) {
                                z = false;
                                break;
                            }
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzlz zzlzVar) {
        return zzlzVar.zzd(zzna.zze(obj, i & 1048575));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzju) {
            return ((zzju) obj).zzcj();
        }
        return true;
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzna.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzna.zze(t, j)).booleanValue();
    }
}
