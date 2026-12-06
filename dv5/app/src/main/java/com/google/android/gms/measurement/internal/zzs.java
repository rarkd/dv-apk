package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzov;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzs extends zznf {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzu> zzc;
    private Long zzd;
    private Long zze;

    private final zzu zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    @Override // com.google.android.gms.measurement.internal.zznf
    protected final boolean zzc() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:267:0x0300 A[SYNTHETIC] */
    final List<com.google.android.gms.internal.measurement.zzfs.zzc> zza(String str, List<com.google.android.gms.internal.measurement.zzfs.zze> list, List<com.google.android.gms.internal.measurement.zzfs.zzn> list2, Long l, Long l2) {
        boolean z;
        zzbb zzbbVar;
        zzw zzwVar;
        Map<Integer, com.google.android.gms.internal.measurement.zzfs.zzl> map;
        List<com.google.android.gms.internal.measurement.zzfg.zzb> list3;
        Map<Integer, com.google.android.gms.internal.measurement.zzfs.zzl> map2;
        boolean z2;
        Map<Integer, List<Integer>> map3;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator<com.google.android.gms.internal.measurement.zzfs.zze> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(it.next().zzg())) {
                z = true;
                break;
            }
        }
        boolean z3 = zzov.zza() && zze().zzf(this.zza, zzbh.zzbi);
        boolean z4 = zzov.zza() && zze().zzf(this.zza, zzbh.zzbh);
        if (z) {
            zzan zzanVarZzh = zzh();
            String str2 = this.zza;
            zzanVarZzh.zzak();
            zzanVarZzh.zzt();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                zzanVarZzh.e_().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                zzanVarZzh.zzj().zzg().zza("Error resetting session-scoped event counts. appId", zzgb.zza(str2), e);
            }
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzfg.zzb>> mapEmptyMap = Collections.emptyMap();
        if (z4 && z3) {
            mapEmptyMap = zzh().zzl(this.zza);
        }
        Map<Integer, com.google.android.gms.internal.measurement.zzfs.zzl> mapZzk = zzh().zzk(this.zza);
        if (!mapZzk.isEmpty()) {
            HashSet hashSet = new HashSet(mapZzk.keySet());
            if (z) {
                String str3 = this.zza;
                Map<Integer, List<Integer>> mapZzm = zzh().zzm(this.zza);
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzk);
                ArrayMap arrayMap = new ArrayMap();
                if (!mapZzk.isEmpty()) {
                    Iterator<Integer> it2 = mapZzk.keySet().iterator();
                    while (it2.hasNext()) {
                        int iIntValue = it2.next().intValue();
                        com.google.android.gms.internal.measurement.zzfs.zzl zzlVar = mapZzk.get(Integer.valueOf(iIntValue));
                        List<Integer> list4 = mapZzm.get(Integer.valueOf(iIntValue));
                        if (list4 == null || list4.isEmpty()) {
                            map3 = mapZzm;
                            arrayMap.put(Integer.valueOf(iIntValue), zzlVar);
                            mapZzm = map3;
                        } else {
                            List<Long> listZza = g_().zza(zzlVar.zzi(), list4);
                            if (!listZza.isEmpty()) {
                                com.google.android.gms.internal.measurement.zzfs.zzl.zza zzaVarZzb = zzlVar.zzca().zzb().zzb(listZza);
                                zzaVarZzb.zzd().zzd(g_().zza(zzlVar.zzk(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzfs.zzd zzdVar : zzlVar.zzh()) {
                                    Map<Integer, List<Integer>> map4 = mapZzm;
                                    if (!list4.contains(Integer.valueOf(zzdVar.zza()))) {
                                        arrayList.add(zzdVar);
                                    }
                                    mapZzm = map4;
                                }
                                map3 = mapZzm;
                                zzaVarZzb.zza().zza(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzfs.zzm zzmVar : zzlVar.zzj()) {
                                    if (!list4.contains(Integer.valueOf(zzmVar.zzb()))) {
                                        arrayList2.add(zzmVar);
                                    }
                                }
                                zzaVarZzb.zzc().zzc(arrayList2);
                                arrayMap.put(Integer.valueOf(iIntValue), (com.google.android.gms.internal.measurement.zzfs.zzl) ((com.google.android.gms.internal.measurement.zzju) zzaVarZzb.zzah()));
                                mapZzm = map3;
                            }
                        }
                    }
                }
                map = arrayMap;
            } else {
                map = mapZzk;
            }
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                int iIntValue2 = ((Integer) it3.next()).intValue();
                com.google.android.gms.internal.measurement.zzfs.zzl zzlVar2 = map.get(Integer.valueOf(iIntValue2));
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                ArrayMap arrayMap2 = new ArrayMap();
                if (zzlVar2 != null && zzlVar2.zza() != 0) {
                    for (com.google.android.gms.internal.measurement.zzfs.zzd zzdVar2 : zzlVar2.zzh()) {
                        if (zzdVar2.zzf()) {
                            arrayMap2.put(Integer.valueOf(zzdVar2.zza()), zzdVar2.zze() ? Long.valueOf(zzdVar2.zzb()) : null);
                        }
                    }
                }
                ArrayMap arrayMap3 = new ArrayMap();
                if (zzlVar2 != null && zzlVar2.zzc() != 0) {
                    for (com.google.android.gms.internal.measurement.zzfs.zzm zzmVar2 : zzlVar2.zzj()) {
                        if (zzmVar2.zzf() && zzmVar2.zza() > 0) {
                            arrayMap3.put(Integer.valueOf(zzmVar2.zzb()), Long.valueOf(zzmVar2.zza(zzmVar2.zza() - 1)));
                        }
                    }
                }
                if (zzlVar2 != null) {
                    int i = 0;
                    while (i < (zzlVar2.zzd() << 6)) {
                        if (zznt.zza(zzlVar2.zzk(), i)) {
                            map2 = map;
                            zzj().zzp().zza("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue2), Integer.valueOf(i));
                            bitSet2.set(i);
                            if (zznt.zza(zzlVar2.zzi(), i)) {
                                bitSet.set(i);
                                z2 = true;
                            }
                            if (!z2) {
                                arrayMap2.remove(Integer.valueOf(i));
                            }
                            i++;
                            map = map2;
                        } else {
                            map2 = map;
                        }
                        z2 = false;
                        if (!z2) {
                            arrayMap2.remove(Integer.valueOf(i));
                        }
                        i++;
                        map = map2;
                    }
                }
                Map<Integer, com.google.android.gms.internal.measurement.zzfs.zzl> map5 = map;
                com.google.android.gms.internal.measurement.zzfs.zzl zzlVar3 = mapZzk.get(Integer.valueOf(iIntValue2));
                if (z4 && z3 && (list3 = mapEmptyMap.get(Integer.valueOf(iIntValue2))) != null && this.zze != null && this.zzd != null) {
                    for (com.google.android.gms.internal.measurement.zzfg.zzb zzbVar : list3) {
                        int iZzb = zzbVar.zzb();
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzbVar.zzi()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap2.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap3.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                    }
                }
                this.zzc.put(Integer.valueOf(iIntValue2), new zzu(this, this.zza, zzlVar3, bitSet, bitSet2, arrayMap2, arrayMap3));
                it3 = it3;
                map = map5;
            }
        }
        zzz zzzVar = null;
        if (!list.isEmpty()) {
            zzw zzwVar2 = new zzw(this);
            ArrayMap arrayMap4 = new ArrayMap();
            for (com.google.android.gms.internal.measurement.zzfs.zze zzeVar : list) {
                com.google.android.gms.internal.measurement.zzfs.zze zzeVarZza = zzwVar2.zza(this.zza, zzeVar);
                if (zzeVarZza != null) {
                    zzan zzanVarZzh2 = zzh();
                    String str4 = this.zza;
                    String strZzg = zzeVarZza.zzg();
                    zzbb zzbbVarZzd = zzanVarZzh2.zzd(str4, zzeVar.zzg());
                    if (zzbbVarZzd == null) {
                        zzanVarZzh2.zzj().zzu().zza("Event aggregate wasn't created during raw event logging. appId, event", zzgb.zza(str4), zzanVarZzh2.zzi().zza(strZzg));
                        zzbbVar = new zzbb(str4, zzeVar.zzg(), 1L, 1L, 1L, zzeVar.zzd(), 0L, null, null, null, null);
                    } else {
                        zzbbVar = new zzbb(zzbbVarZzd.zza, zzbbVarZzd.zzb, zzbbVarZzd.zzc + 1, zzbbVarZzd.zzd + 1, zzbbVarZzd.zze + 1, zzbbVarZzd.zzf, zzbbVarZzd.zzg, zzbbVarZzd.zzh, zzbbVarZzd.zzi, zzbbVarZzd.zzj, zzbbVarZzd.zzk);
                    }
                    zzh().zza(zzbbVar);
                    long j = zzbbVar.zzc;
                    String strZzg2 = zzeVarZza.zzg();
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzfg.zzb>> mapZzf = (Map) arrayMap4.get(strZzg2);
                    if (mapZzf == null) {
                        mapZzf = zzh().zzf(this.zza, strZzg2);
                        arrayMap4.put(strZzg2, mapZzf);
                    }
                    Iterator<Integer> it4 = mapZzf.keySet().iterator();
                    while (it4.hasNext()) {
                        int iIntValue3 = it4.next().intValue();
                        if (this.zzb.contains(Integer.valueOf(iIntValue3))) {
                            zzj().zzp().zza("Skipping failed audience ID", Integer.valueOf(iIntValue3));
                        } else {
                            Iterator<com.google.android.gms.internal.measurement.zzfg.zzb> it5 = mapZzf.get(Integer.valueOf(iIntValue3)).iterator();
                            boolean zZza = true;
                            while (true) {
                                if (!it5.hasNext()) {
                                    zzwVar = zzwVar2;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.zzfg.zzb next = it5.next();
                                zzy zzyVar = new zzy(this, this.zza, iIntValue3, next);
                                zzwVar = zzwVar2;
                                zZza = zzyVar.zza(this.zzd, this.zze, zzeVarZza, j, zzbbVar, zza(iIntValue3, next.zzb()));
                                if (zZza) {
                                    zza(Integer.valueOf(iIntValue3)).zza(zzyVar);
                                    zzwVar2 = zzwVar;
                                } else {
                                    this.zzb.add(Integer.valueOf(iIntValue3));
                                    break;
                                }
                            }
                            if (!zZza) {
                                this.zzb.add(Integer.valueOf(iIntValue3));
                            }
                            zzwVar2 = zzwVar;
                        }
                    }
                }
            }
        }
        if (!list2.isEmpty()) {
            ArrayMap arrayMap5 = new ArrayMap();
            for (com.google.android.gms.internal.measurement.zzfs.zzn zznVar : list2) {
                String strZzg3 = zznVar.zzg();
                Map<Integer, List<com.google.android.gms.internal.measurement.zzfg.zze>> mapZzg = (Map) arrayMap5.get(strZzg3);
                if (mapZzg == null) {
                    mapZzg = zzh().zzg(this.zza, strZzg3);
                    arrayMap5.put(strZzg3, mapZzg);
                }
                Iterator<Integer> it6 = mapZzg.keySet().iterator();
                while (it6.hasNext()) {
                    int iIntValue4 = it6.next().intValue();
                    if (this.zzb.contains(Integer.valueOf(iIntValue4))) {
                        zzj().zzp().zza("Skipping failed audience ID", Integer.valueOf(iIntValue4));
                        break;
                    }
                    boolean zZza2 = true;
                    for (com.google.android.gms.internal.measurement.zzfg.zze zzeVar2 : mapZzg.get(Integer.valueOf(iIntValue4))) {
                        if (zzj().zza(2)) {
                            zzj().zzp().zza("Evaluating filter. audience, filter, property", Integer.valueOf(iIntValue4), zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null, zzi().zzc(zzeVar2.zze()));
                            zzj().zzp().zza("Filter definition", g_().zza(zzeVar2));
                        }
                        if (!zzeVar2.zzi() || zzeVar2.zza() > 256) {
                            zzj().zzu().zza("Invalid property filter ID. appId, id", zzgb.zza(this.zza), String.valueOf(zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null));
                            zZza2 = false;
                            break;
                        }
                        zzaa zzaaVar = new zzaa(this, this.zza, iIntValue4, zzeVar2);
                        zZza2 = zzaaVar.zza(this.zzd, this.zze, zznVar, zza(iIntValue4, zzeVar2.zza()));
                        if (zZza2) {
                            zza(Integer.valueOf(iIntValue4)).zza(zzaaVar);
                        } else {
                            this.zzb.add(Integer.valueOf(iIntValue4));
                            break;
                        }
                    }
                    if (!zZza2) {
                        this.zzb.add(Integer.valueOf(iIntValue4));
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Set<Integer> setKeySet = this.zzc.keySet();
        setKeySet.removeAll(this.zzb);
        Iterator<Integer> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            int iIntValue5 = it7.next().intValue();
            zzu zzuVar = this.zzc.get(Integer.valueOf(iIntValue5));
            Preconditions.checkNotNull(zzuVar);
            com.google.android.gms.internal.measurement.zzfs.zzc zzcVarZza = zzuVar.zza(iIntValue5);
            arrayList3.add(zzcVarZza);
            zzan zzanVarZzh3 = zzh();
            String str5 = this.zza;
            com.google.android.gms.internal.measurement.zzfs.zzl zzlVarZzd = zzcVarZza.zzd();
            zzanVarZzh3.zzak();
            zzanVarZzh3.zzt();
            Preconditions.checkNotEmpty(str5);
            Preconditions.checkNotNull(zzlVarZzd);
            byte[] bArrZzbx = zzlVarZzd.zzbx();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str5);
            contentValues2.put("audience_id", Integer.valueOf(iIntValue5));
            contentValues2.put("current_results", bArrZzbx);
            try {
                try {
                    if (zzanVarZzh3.e_().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                        zzanVarZzh3.zzj().zzg().zza("Failed to insert filter results (got -1). appId", zzgb.zza(str5));
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzanVarZzh3.zzj().zzg().zza("Error storing filter results. appId", zzgb.zza(str5), e);
                }
            } catch (SQLiteException e3) {
                e = e3;
            }
        }
        return arrayList3;
    }

    zzs(zzng zzngVar) {
        super(zzngVar);
    }

    private final boolean zza(int i, int i2) {
        zzu zzuVar = this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzuVar.zzd.get(i2);
    }
}
