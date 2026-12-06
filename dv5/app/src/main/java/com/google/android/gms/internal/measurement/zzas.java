package com.google.android.gms.internal.measurement;

import com.google.common.base.Ascii;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzas implements zzaq, Iterable<zzaq> {
    private final String zza;

    public final int hashCode() {
        return this.zza.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:117:0x0200  */
    /* JADX WARN: Code duplicated, block: B:119:0x0208  */
    /* JADX WARN: Code duplicated, block: B:121:0x0218  */
    /* JADX WARN: Code duplicated, block: B:122:0x0221  */
    /* JADX WARN: Code duplicated, block: B:126:0x023a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0261  */
    /* JADX WARN: Code duplicated, block: B:131:0x0279  */
    /* JADX WARN: Code duplicated, block: B:133:0x028f  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:144:0x0307  */
    /* JADX WARN: Code duplicated, block: B:145:0x0320  */
    /* JADX WARN: Code duplicated, block: B:148:0x0328  */
    /* JADX WARN: Code duplicated, block: B:149:0x0340  */
    /* JADX WARN: Code duplicated, block: B:152:0x036f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0381  */
    /* JADX WARN: Code duplicated, block: B:156:0x038d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0399  */
    /* JADX WARN: Code duplicated, block: B:159:0x039e  */
    /* JADX WARN: Code duplicated, block: B:161:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:165:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:169:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x0403  */
    /* JADX WARN: Code duplicated, block: B:177:0x040a  */
    /* JADX WARN: Code duplicated, block: B:179:0x040e A[LOOP:0: B:178:0x040c->B:179:0x040e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x0421  */
    /* JADX WARN: Code duplicated, block: B:184:0x0433  */
    /* JADX WARN: Code duplicated, block: B:185:0x0447  */
    /* JADX WARN: Code duplicated, block: B:188:0x0450  */
    /* JADX WARN: Code duplicated, block: B:189:0x045b  */
    /* JADX WARN: Code duplicated, block: B:192:0x046c  */
    /* JADX WARN: Code duplicated, block: B:193:0x047f  */
    /* JADX WARN: Code duplicated, block: B:196:0x048c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0497  */
    /* JADX WARN: Code duplicated, block: B:200:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:206:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:208:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:210:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:212:0x0510  */
    /* JADX WARN: Code duplicated, block: B:214:0x0526  */
    /* JADX WARN: Code duplicated, block: B:216:0x0538  */
    /* JADX WARN: Code duplicated, block: B:217:0x053f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0555  */
    /* JADX WARN: Code duplicated, block: B:221:0x0558  */
    /* JADX WARN: Code duplicated, block: B:224:0x0571  */
    /* JADX WARN: Code duplicated, block: B:225:0x0574  */
    /* JADX WARN: Code duplicated, block: B:228:0x0588  */
    /* JADX WARN: Code duplicated, block: B:230:0x059c  */
    /* JADX WARN: Code duplicated, block: B:232:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:233:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:236:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:238:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:240:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:242:0x0604  */
    /* JADX WARN: Code duplicated, block: B:244:0x0610 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:245:0x0611  */
    /* JADX WARN: Code duplicated, block: B:248:0x061f A[LOOP:1: B:246:0x0619->B:248:0x061f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x063d  */
    /* JADX WARN: Code duplicated, block: B:253:0x064d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0666  */
    /* JADX WARN: Code duplicated, block: B:257:0x066b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0683  */
    /* JADX WARN: Code duplicated, block: B:266:0x0699  */
    /* JADX WARN: Code duplicated, block: B:268:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:270:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:272:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:274:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:282:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:287:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8 A[PHI: r4
  0x00b8: PHI (r4v76 java.lang.String) = 
  (r4v7 java.lang.String)
  (r4v8 java.lang.String)
  (r4v9 java.lang.String)
  (r4v11 java.lang.String)
  (r4v13 java.lang.String)
  (r4v15 java.lang.String)
  (r4v17 java.lang.String)
  (r4v19 java.lang.String)
  (r4v22 java.lang.String)
  (r4v24 java.lang.String)
  (r4v26 java.lang.String)
  (r4v28 java.lang.String)
  (r4v30 java.lang.String)
  (r4v32 java.lang.String)
  (r4v34 java.lang.String)
  (r4v77 java.lang.String)
 binds: [B:104:0x01cc, B:100:0x01bb, B:299:?, B:298:?, B:297:?, B:296:?, B:295:?, B:294:?, B:293:?, B:292:?, B:291:?, B:290:?, B:289:?, B:288:?, B:287:?, B:44:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0108  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x011a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0121  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:75:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:82:0x015d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0169  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171  */
    /* JADX WARN: Code duplicated, block: B:87:0x017c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0184  */
    /* JADX WARN: Code duplicated, block: B:91:0x018f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0197  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        String str2;
        String str3;
        String str4;
        boolean z;
        byte b;
        String str5;
        String str6;
        String str7;
        String str8;
        zzaq zzaqVarZza;
        double dDoubleValue;
        int i;
        int iZza;
        StringBuilder sb;
        int i2;
        String strZzf;
        Matcher matcher;
        String strZzf2;
        double dDoubleValue2;
        double dZza;
        String strZzf3;
        Matcher matcher2;
        String str9;
        double dDoubleValue3;
        double dZza2;
        double dMin;
        double length;
        double dZza3;
        double dMin2;
        String str10;
        ArrayList arrayList;
        String strZzf4;
        long jZzc;
        String[] strArrSplit;
        int length2;
        int i3;
        String str11;
        int iZza2;
        int length3;
        String strZzf5;
        zzaq zzaqVarZza2;
        String str12;
        int iIndexOf;
        zzh zzhVar2;
        String strZzf6;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !FirebaseAnalytics.Event.SEARCH.equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str)) {
            str3 = "toUpperCase";
            str2 = "toLocaleUpperCase";
            if (!str3.equals(str) && !str2.equals(str)) {
                str4 = "hasOwnProperty";
                if (!"trim".equals(str)) {
                    z = false;
                }
                if (z) {
                    str.hashCode();
                    b = -1;
                    switch (str.hashCode()) {
                        case -1789698943:
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            str8 = "toLocaleLowerCase";
                            if (str.equals(str6)) {
                                b = 0;
                            }
                            break;
                        case -1776922004:
                            str5 = "charAt";
                            str7 = "toString";
                            str6 = str4;
                            if (str.equals(str7)) {
                                b = 1;
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -1464939364:
                            str5 = "charAt";
                            if (str.equals("toLocaleLowerCase")) {
                                str6 = str4;
                                str7 = "toString";
                                b = 2;
                            } else {
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -1361633751:
                            str5 = "charAt";
                            if (str.equals(str5)) {
                                str6 = str4;
                                str7 = "toString";
                                b = 3;
                            } else {
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -1354795244:
                            if (str.equals("concat")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 4;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -1137582698:
                            if (str.equals("toLowerCase")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 5;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -906336856:
                            if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 6;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -726908483:
                            if (str.equals(str2)) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 7;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -467511597:
                            if (str.equals("lastIndexOf")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 8;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case -399551817:
                            if (str.equals(str3)) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 9;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 3568674:
                            if (str.equals("trim")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = 10;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 103668165:
                            if (str.equals("match")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = Ascii.VT;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 109526418:
                            if (str.equals("slice")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = Ascii.FF;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 109648666:
                            if (str.equals("split")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = Ascii.CR;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 530542161:
                            if (str.equals("substring")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = Ascii.SO;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 1094496948:
                            if (str.equals("replace")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = Ascii.SI;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        case 1943291465:
                            if (str.equals("indexOf")) {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                                b = Ascii.DLE;
                            } else {
                                str5 = "charAt";
                                str6 = str4;
                                str7 = "toString";
                            }
                            str8 = "toLocaleLowerCase";
                            break;
                        default:
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            str8 = "toLocaleLowerCase";
                            break;
                    }
                    switch (b) {
                        case 0:
                            zzg.zza(str6, 1, list);
                            String str13 = this.zza;
                            zzaqVarZza = zzhVar.zza(list.get(0));
                            if ("length".equals(zzaqVarZza.zzf())) {
                                return zzag.zzh;
                            }
                            dDoubleValue = zzaqVarZza.zze().doubleValue();
                            if (dDoubleValue != Math.floor(dDoubleValue) && (i = (int) dDoubleValue) >= 0 && i < str13.length()) {
                                return zzag.zzh;
                            }
                            return zzag.zzi;
                        case 1:
                            zzg.zza(str7, 0, list);
                            return this;
                        case 2:
                            zzg.zza(str8, 0, list);
                            return new zzas(this.zza.toLowerCase());
                        case 3:
                            zzg.zzc(str5, 1, list);
                            if (list.isEmpty()) {
                                iZza = 0;
                            } else {
                                iZza = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                            }
                            String str14 = this.zza;
                            if (iZza >= 0 || iZza >= str14.length()) {
                                return zzaq.zzj;
                            }
                            return new zzas(String.valueOf(str14.charAt(iZza)));
                        case 4:
                            if (list.isEmpty()) {
                                return this;
                            }
                            sb = new StringBuilder(this.zza);
                            for (i2 = 0; i2 < list.size(); i2++) {
                                sb.append(zzhVar.zza(list.get(i2)).zzf());
                            }
                            return new zzas(sb.toString());
                        case 5:
                            zzg.zza("toLowerCase", 0, list);
                            return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
                        case 6:
                            zzg.zzc(FirebaseAnalytics.Event.SEARCH, 1, list);
                            if (!list.isEmpty()) {
                                strZzf = zzhVar.zza(list.get(0)).zzf();
                            } else {
                                strZzf = zzaq.zzc.zzf();
                            }
                            matcher = Pattern.compile(strZzf).matcher(this.zza);
                            if (matcher.find()) {
                                return new zzai(Double.valueOf(matcher.start()));
                            }
                            return new zzai(Double.valueOf(-1.0d));
                        case 7:
                            zzg.zza(str2, 0, list);
                            return new zzas(this.zza.toUpperCase());
                        case 8:
                            zzg.zzc("lastIndexOf", 2, list);
                            String str15 = this.zza;
                            if (list.size() <= 0) {
                                strZzf2 = zzaq.zzc.zzf();
                            } else {
                                strZzf2 = zzhVar.zza(list.get(0)).zzf();
                            }
                            if (list.size() < 2) {
                                dDoubleValue2 = Double.NaN;
                            } else {
                                dDoubleValue2 = zzhVar.zza(list.get(1)).zze().doubleValue();
                            }
                            if (Double.isNaN(dDoubleValue2)) {
                                dZza = Double.POSITIVE_INFINITY;
                            } else {
                                dZza = zzg.zza(dDoubleValue2);
                            }
                            return new zzai(Double.valueOf(str15.lastIndexOf(strZzf2, (int) dZza)));
                        case 9:
                            zzg.zza(str3, 0, list);
                            return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
                        case 10:
                            zzg.zza(str3, 0, list);
                            return new zzas(this.zza.trim());
                        case 11:
                            zzg.zzc("match", 1, list);
                            String str16 = this.zza;
                            if (list.size() <= 0) {
                                strZzf3 = "";
                            } else {
                                strZzf3 = zzhVar.zza(list.get(0)).zzf();
                            }
                            matcher2 = Pattern.compile(strZzf3).matcher(str16);
                            if (matcher2.find()) {
                                return new zzaf(new zzas(matcher2.group()));
                            }
                            return zzaq.zzd;
                        case 12:
                            zzg.zzc("slice", 2, list);
                            str9 = this.zza;
                            if (list.isEmpty()) {
                                dDoubleValue3 = 0.0d;
                            } else {
                                dDoubleValue3 = zzhVar.zza(list.get(0)).zze().doubleValue();
                            }
                            dZza2 = zzg.zza(dDoubleValue3);
                            if (dZza2 < 0.0d) {
                                dMin = Math.max(((double) str9.length()) + dZza2, 0.0d);
                            } else {
                                dMin = Math.min(dZza2, str9.length());
                            }
                            int i4 = (int) dMin;
                            if (list.size() > 1) {
                                length = zzhVar.zza(list.get(1)).zze().doubleValue();
                            } else {
                                length = str9.length();
                            }
                            dZza3 = zzg.zza(length);
                            if (dZza3 < 0.0d) {
                                dMin2 = Math.max(((double) str9.length()) + dZza3, 0.0d);
                            } else {
                                dMin2 = Math.min(dZza3, str9.length());
                            }
                            return new zzas(str9.substring(i4, Math.max(0, ((int) dMin2) - i4) + i4));
                        case 13:
                            zzg.zzc("split", 2, list);
                            str10 = this.zza;
                            if (str10.length() == 0) {
                                return new zzaf(this);
                            }
                            arrayList = new ArrayList();
                            if (list.isEmpty()) {
                                arrayList.add(this);
                            } else {
                                strZzf4 = zzhVar.zza(list.get(0)).zzf();
                                if (list.size() > 1) {
                                    jZzc = zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue());
                                } else {
                                    jZzc = 2147483647L;
                                }
                                if (jZzc == 0) {
                                    return new zzaf();
                                }
                                strArrSplit = str10.split(Pattern.quote(strZzf4), ((int) jZzc) + 1);
                                length2 = strArrSplit.length;
                                if (strZzf4.isEmpty() || strArrSplit.length <= 0) {
                                    i3 = 0;
                                } else {
                                    boolean zIsEmpty = strArrSplit[0].isEmpty();
                                    i3 = zIsEmpty;
                                    if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                                        length2 = strArrSplit.length - 1;
                                        i3 = zIsEmpty;
                                    }
                                }
                                if (strArrSplit.length > jZzc) {
                                    length2--;
                                }
                                while (i3 < length2) {
                                    arrayList.add(new zzas(strArrSplit[i3]));
                                    i3++;
                                }
                            }
                            return new zzaf(arrayList);
                        case 14:
                            zzg.zzc("substring", 2, list);
                            str11 = this.zza;
                            if (list.isEmpty()) {
                                iZza2 = 0;
                            } else {
                                iZza2 = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                            }
                            if (list.size() > 1) {
                                length3 = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                            } else {
                                length3 = str11.length();
                            }
                            int iMin = Math.min(Math.max(iZza2, 0), str11.length());
                            int iMin2 = Math.min(Math.max(length3, 0), str11.length());
                            return new zzas(str11.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                        case 15:
                            zzg.zzc("replace", 2, list);
                            strZzf5 = zzaq.zzc.zzf();
                            zzaqVarZza2 = zzaq.zzc;
                            if (!list.isEmpty()) {
                                strZzf5 = zzhVar.zza(list.get(0)).zzf();
                                if (list.size() > 1) {
                                    zzaqVarZza2 = zzhVar.zza(list.get(1));
                                }
                            }
                            str12 = this.zza;
                            iIndexOf = str12.indexOf(strZzf5);
                            if (iIndexOf < 0) {
                                return this;
                            }
                            if (zzaqVarZza2 instanceof zzal) {
                                zzaqVarZza2 = ((zzal) zzaqVarZza2).zza(zzhVar, Arrays.asList(new zzas(strZzf5), new zzai(Double.valueOf(iIndexOf)), this));
                            }
                            return new zzas(str12.substring(0, iIndexOf) + zzaqVarZza2.zzf() + str12.substring(iIndexOf + strZzf5.length()));
                        case 16:
                            zzg.zzc("indexOf", 2, list);
                            String str17 = this.zza;
                            if (list.size() <= 0) {
                                strZzf6 = zzaq.zzc.zzf();
                                zzhVar2 = zzhVar;
                            } else {
                                zzhVar2 = zzhVar;
                                strZzf6 = zzhVar2.zza(list.get(0)).zzf();
                            }
                            return new zzai(Double.valueOf(str17.indexOf(strZzf6, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
                        default:
                            throw new IllegalArgumentException("Command not supported");
                    }
                }
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
            z = true;
            if (z) {
                str.hashCode();
                b = -1;
                switch (str.hashCode()) {
                    case -1789698943:
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                        if (str.equals(str6)) {
                            b = 0;
                        }
                        break;
                    case -1776922004:
                        str5 = "charAt";
                        str7 = "toString";
                        str6 = str4;
                        if (str.equals(str7)) {
                            b = 1;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -1464939364:
                        str5 = "charAt";
                        if (str.equals("toLocaleLowerCase")) {
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str6 = str4;
                            str7 = "toString";
                            b = 2;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -1361633751:
                        str5 = "charAt";
                        if (str.equals(str5)) {
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str6 = str4;
                            str7 = "toString";
                            b = 3;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -1354795244:
                        if (str.equals("concat")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 4;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -1137582698:
                        if (str.equals("toLowerCase")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 5;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -906336856:
                        if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 6;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -726908483:
                        if (str.equals(str2)) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 7;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -467511597:
                        if (str.equals("lastIndexOf")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 8;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -399551817:
                        if (str.equals(str3)) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 9;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 3568674:
                        if (str.equals("trim")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = 10;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 103668165:
                        if (str.equals("match")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = Ascii.VT;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 109526418:
                        if (str.equals("slice")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = Ascii.FF;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 109648666:
                        if (str.equals("split")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = Ascii.CR;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 530542161:
                        if (str.equals("substring")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = Ascii.SO;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 1094496948:
                        if (str.equals("replace")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = Ascii.SI;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case 1943291465:
                        if (str.equals("indexOf")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                        } else {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            b = Ascii.DLE;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    default:
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                        break;
                }
                switch (b) {
                    case 0:
                        zzg.zza(str6, 1, list);
                        String str18 = this.zza;
                        zzaqVarZza = zzhVar.zza(list.get(0));
                        if ("length".equals(zzaqVarZza.zzf())) {
                            return zzag.zzh;
                        }
                        dDoubleValue = zzaqVarZza.zze().doubleValue();
                        if (dDoubleValue != Math.floor(dDoubleValue)) {
                            break;
                        }
                        return zzag.zzi;
                    case 1:
                        zzg.zza(str7, 0, list);
                        return this;
                    case 2:
                        zzg.zza(str8, 0, list);
                        return new zzas(this.zza.toLowerCase());
                    case 3:
                        zzg.zzc(str5, 1, list);
                        if (list.isEmpty()) {
                            iZza = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                        } else {
                            iZza = 0;
                        }
                        String str19 = this.zza;
                        if (iZza >= 0) {
                            break;
                        }
                        return zzaq.zzj;
                    case 4:
                        if (list.isEmpty()) {
                            return this;
                        }
                        sb = new StringBuilder(this.zza);
                        while (i2 < list.size()) {
                            sb.append(zzhVar.zza(list.get(i2)).zzf());
                        }
                        return new zzas(sb.toString());
                    case 5:
                        zzg.zza("toLowerCase", 0, list);
                        return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
                    case 6:
                        zzg.zzc(FirebaseAnalytics.Event.SEARCH, 1, list);
                        if (!list.isEmpty()) {
                            strZzf = zzhVar.zza(list.get(0)).zzf();
                        } else {
                            strZzf = zzaq.zzc.zzf();
                        }
                        matcher = Pattern.compile(strZzf).matcher(this.zza);
                        if (matcher.find()) {
                            return new zzai(Double.valueOf(matcher.start()));
                        }
                        return new zzai(Double.valueOf(-1.0d));
                    case 7:
                        zzg.zza(str2, 0, list);
                        return new zzas(this.zza.toUpperCase());
                    case 8:
                        zzg.zzc("lastIndexOf", 2, list);
                        String str110 = this.zza;
                        if (list.size() <= 0) {
                            strZzf2 = zzaq.zzc.zzf();
                        } else {
                            strZzf2 = zzhVar.zza(list.get(0)).zzf();
                        }
                        if (list.size() < 2) {
                            dDoubleValue2 = Double.NaN;
                        } else {
                            dDoubleValue2 = zzhVar.zza(list.get(1)).zze().doubleValue();
                        }
                        if (Double.isNaN(dDoubleValue2)) {
                            dZza = Double.POSITIVE_INFINITY;
                        } else {
                            dZza = zzg.zza(dDoubleValue2);
                        }
                        return new zzai(Double.valueOf(str110.lastIndexOf(strZzf2, (int) dZza)));
                    case 9:
                        zzg.zza(str3, 0, list);
                        return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
                    case 10:
                        zzg.zza(str3, 0, list);
                        return new zzas(this.zza.trim());
                    case 11:
                        zzg.zzc("match", 1, list);
                        String str111 = this.zza;
                        if (list.size() <= 0) {
                            strZzf3 = "";
                        } else {
                            strZzf3 = zzhVar.zza(list.get(0)).zzf();
                        }
                        matcher2 = Pattern.compile(strZzf3).matcher(str111);
                        if (matcher2.find()) {
                            return new zzaf(new zzas(matcher2.group()));
                        }
                        return zzaq.zzd;
                    case 12:
                        zzg.zzc("slice", 2, list);
                        str9 = this.zza;
                        if (list.isEmpty()) {
                            dDoubleValue3 = zzhVar.zza(list.get(0)).zze().doubleValue();
                        } else {
                            dDoubleValue3 = 0.0d;
                        }
                        dZza2 = zzg.zza(dDoubleValue3);
                        if (dZza2 < 0.0d) {
                            dMin = Math.max(((double) str9.length()) + dZza2, 0.0d);
                        } else {
                            dMin = Math.min(dZza2, str9.length());
                        }
                        int i5 = (int) dMin;
                        if (list.size() > 1) {
                            length = zzhVar.zza(list.get(1)).zze().doubleValue();
                        } else {
                            length = str9.length();
                        }
                        dZza3 = zzg.zza(length);
                        if (dZza3 < 0.0d) {
                            dMin2 = Math.max(((double) str9.length()) + dZza3, 0.0d);
                        } else {
                            dMin2 = Math.min(dZza3, str9.length());
                        }
                        return new zzas(str9.substring(i5, Math.max(0, ((int) dMin2) - i5) + i5));
                    case 13:
                        zzg.zzc("split", 2, list);
                        str10 = this.zza;
                        if (str10.length() == 0) {
                            return new zzaf(this);
                        }
                        arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            arrayList.add(this);
                        } else {
                            strZzf4 = zzhVar.zza(list.get(0)).zzf();
                            if (list.size() > 1) {
                                jZzc = zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue());
                            } else {
                                jZzc = 2147483647L;
                            }
                            if (jZzc == 0) {
                                return new zzaf();
                            }
                            strArrSplit = str10.split(Pattern.quote(strZzf4), ((int) jZzc) + 1);
                            length2 = strArrSplit.length;
                            if (strZzf4.isEmpty()) {
                                i3 = 0;
                            } else {
                                i3 = 0;
                            }
                            if (strArrSplit.length > jZzc) {
                                length2--;
                            }
                            while (i3 < length2) {
                                arrayList.add(new zzas(strArrSplit[i3]));
                                i3++;
                            }
                        }
                        return new zzaf(arrayList);
                    case 14:
                        zzg.zzc("substring", 2, list);
                        str11 = this.zza;
                        if (list.isEmpty()) {
                            iZza2 = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                        } else {
                            iZza2 = 0;
                        }
                        if (list.size() > 1) {
                            length3 = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                        } else {
                            length3 = str11.length();
                        }
                        int iMin3 = Math.min(Math.max(iZza2, 0), str11.length());
                        int iMin4 = Math.min(Math.max(length3, 0), str11.length());
                        return new zzas(str11.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                    case 15:
                        zzg.zzc("replace", 2, list);
                        strZzf5 = zzaq.zzc.zzf();
                        zzaqVarZza2 = zzaq.zzc;
                        if (!list.isEmpty()) {
                            strZzf5 = zzhVar.zza(list.get(0)).zzf();
                            if (list.size() > 1) {
                                zzaqVarZza2 = zzhVar.zza(list.get(1));
                            }
                        }
                        str12 = this.zza;
                        iIndexOf = str12.indexOf(strZzf5);
                        if (iIndexOf < 0) {
                            return this;
                        }
                        if (zzaqVarZza2 instanceof zzal) {
                            zzaqVarZza2 = ((zzal) zzaqVarZza2).zza(zzhVar, Arrays.asList(new zzas(strZzf5), new zzai(Double.valueOf(iIndexOf)), this));
                        }
                        return new zzas(str12.substring(0, iIndexOf) + zzaqVarZza2.zzf() + str12.substring(iIndexOf + strZzf5.length()));
                    case 16:
                        zzg.zzc("indexOf", 2, list);
                        String str112 = this.zza;
                        if (list.size() <= 0) {
                            strZzf6 = zzaq.zzc.zzf();
                            zzhVar2 = zzhVar;
                        } else {
                            zzhVar2 = zzhVar;
                            strZzf6 = zzhVar2.zza(list.get(0)).zzf();
                        }
                        return new zzai(Double.valueOf(str112.indexOf(strZzf6, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
                    default:
                        throw new IllegalArgumentException("Command not supported");
                }
            }
            throw new IllegalArgumentException(String.format("%s is not a String function", str));
        }
        str2 = "toLocaleUpperCase";
        str3 = "toUpperCase";
        str4 = "hasOwnProperty";
        z = true;
        if (z) {
            str.hashCode();
            b = -1;
            switch (str.hashCode()) {
                case -1789698943:
                    str5 = "charAt";
                    str6 = str4;
                    str7 = "toString";
                    str8 = "toLocaleLowerCase";
                    if (str.equals(str6)) {
                        b = 0;
                    }
                    break;
                case -1776922004:
                    str5 = "charAt";
                    str7 = "toString";
                    str6 = str4;
                    if (str.equals(str7)) {
                        b = 1;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -1464939364:
                    str5 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str6 = str4;
                        str7 = "toString";
                        b = 2;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -1361633751:
                    str5 = "charAt";
                    if (str.equals(str5)) {
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str6 = str4;
                        str7 = "toString";
                        b = 3;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 4;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 5;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -906336856:
                    if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 6;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 7;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 8;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case -399551817:
                    if (str.equals(str3)) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 9;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 3568674:
                    if (str.equals("trim")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = 10;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = Ascii.VT;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = Ascii.FF;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = Ascii.CR;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = Ascii.SO;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = Ascii.SI;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                    } else {
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        b = Ascii.DLE;
                    }
                    str8 = "toLocaleLowerCase";
                    break;
                default:
                    str5 = "charAt";
                    str6 = str4;
                    str7 = "toString";
                    str8 = "toLocaleLowerCase";
                    break;
            }
            switch (b) {
                case 0:
                    zzg.zza(str6, 1, list);
                    String str113 = this.zza;
                    zzaqVarZza = zzhVar.zza(list.get(0));
                    if ("length".equals(zzaqVarZza.zzf())) {
                        return zzag.zzh;
                    }
                    dDoubleValue = zzaqVarZza.zze().doubleValue();
                    if (dDoubleValue != Math.floor(dDoubleValue)) {
                        break;
                    }
                    return zzag.zzi;
                case 1:
                    zzg.zza(str7, 0, list);
                    return this;
                case 2:
                    zzg.zza(str8, 0, list);
                    return new zzas(this.zza.toLowerCase());
                case 3:
                    zzg.zzc(str5, 1, list);
                    if (list.isEmpty()) {
                        iZza = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                    } else {
                        iZza = 0;
                    }
                    String str114 = this.zza;
                    if (iZza >= 0) {
                        break;
                    }
                    return zzaq.zzj;
                case 4:
                    if (list.isEmpty()) {
                        return this;
                    }
                    sb = new StringBuilder(this.zza);
                    while (i2 < list.size()) {
                        sb.append(zzhVar.zza(list.get(i2)).zzf());
                    }
                    return new zzas(sb.toString());
                case 5:
                    zzg.zza("toLowerCase", 0, list);
                    return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
                case 6:
                    zzg.zzc(FirebaseAnalytics.Event.SEARCH, 1, list);
                    if (!list.isEmpty()) {
                        strZzf = zzhVar.zza(list.get(0)).zzf();
                    } else {
                        strZzf = zzaq.zzc.zzf();
                    }
                    matcher = Pattern.compile(strZzf).matcher(this.zza);
                    if (matcher.find()) {
                        return new zzai(Double.valueOf(matcher.start()));
                    }
                    return new zzai(Double.valueOf(-1.0d));
                case 7:
                    zzg.zza(str2, 0, list);
                    return new zzas(this.zza.toUpperCase());
                case 8:
                    zzg.zzc("lastIndexOf", 2, list);
                    String str115 = this.zza;
                    if (list.size() <= 0) {
                        strZzf2 = zzaq.zzc.zzf();
                    } else {
                        strZzf2 = zzhVar.zza(list.get(0)).zzf();
                    }
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = zzhVar.zza(list.get(1)).zze().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dZza = Double.POSITIVE_INFINITY;
                    } else {
                        dZza = zzg.zza(dDoubleValue2);
                    }
                    return new zzai(Double.valueOf(str115.lastIndexOf(strZzf2, (int) dZza)));
                case 9:
                    zzg.zza(str3, 0, list);
                    return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
                case 10:
                    zzg.zza(str3, 0, list);
                    return new zzas(this.zza.trim());
                case 11:
                    zzg.zzc("match", 1, list);
                    String str116 = this.zza;
                    if (list.size() <= 0) {
                        strZzf3 = "";
                    } else {
                        strZzf3 = zzhVar.zza(list.get(0)).zzf();
                    }
                    matcher2 = Pattern.compile(strZzf3).matcher(str116);
                    if (matcher2.find()) {
                        return new zzaf(new zzas(matcher2.group()));
                    }
                    return zzaq.zzd;
                case 12:
                    zzg.zzc("slice", 2, list);
                    str9 = this.zza;
                    if (list.isEmpty()) {
                        dDoubleValue3 = zzhVar.zza(list.get(0)).zze().doubleValue();
                    } else {
                        dDoubleValue3 = 0.0d;
                    }
                    dZza2 = zzg.zza(dDoubleValue3);
                    if (dZza2 < 0.0d) {
                        dMin = Math.max(((double) str9.length()) + dZza2, 0.0d);
                    } else {
                        dMin = Math.min(dZza2, str9.length());
                    }
                    int i6 = (int) dMin;
                    if (list.size() > 1) {
                        length = zzhVar.zza(list.get(1)).zze().doubleValue();
                    } else {
                        length = str9.length();
                    }
                    dZza3 = zzg.zza(length);
                    if (dZza3 < 0.0d) {
                        dMin2 = Math.max(((double) str9.length()) + dZza3, 0.0d);
                    } else {
                        dMin2 = Math.min(dZza3, str9.length());
                    }
                    return new zzas(str9.substring(i6, Math.max(0, ((int) dMin2) - i6) + i6));
                case 13:
                    zzg.zzc("split", 2, list);
                    str10 = this.zza;
                    if (str10.length() == 0) {
                        return new zzaf(this);
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strZzf4 = zzhVar.zza(list.get(0)).zzf();
                        if (list.size() > 1) {
                            jZzc = zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue());
                        } else {
                            jZzc = 2147483647L;
                        }
                        if (jZzc == 0) {
                            return new zzaf();
                        }
                        strArrSplit = str10.split(Pattern.quote(strZzf4), ((int) jZzc) + 1);
                        length2 = strArrSplit.length;
                        if (strZzf4.isEmpty()) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                        }
                        if (strArrSplit.length > jZzc) {
                            length2--;
                        }
                        while (i3 < length2) {
                            arrayList.add(new zzas(strArrSplit[i3]));
                            i3++;
                        }
                    }
                    return new zzaf(arrayList);
                case 14:
                    zzg.zzc("substring", 2, list);
                    str11 = this.zza;
                    if (list.isEmpty()) {
                        iZza2 = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                    } else {
                        iZza2 = 0;
                    }
                    if (list.size() > 1) {
                        length3 = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                    } else {
                        length3 = str11.length();
                    }
                    int iMin5 = Math.min(Math.max(iZza2, 0), str11.length());
                    int iMin6 = Math.min(Math.max(length3, 0), str11.length());
                    return new zzas(str11.substring(Math.min(iMin5, iMin6), Math.max(iMin5, iMin6)));
                case 15:
                    zzg.zzc("replace", 2, list);
                    strZzf5 = zzaq.zzc.zzf();
                    zzaqVarZza2 = zzaq.zzc;
                    if (!list.isEmpty()) {
                        strZzf5 = zzhVar.zza(list.get(0)).zzf();
                        if (list.size() > 1) {
                            zzaqVarZza2 = zzhVar.zza(list.get(1));
                        }
                    }
                    str12 = this.zza;
                    iIndexOf = str12.indexOf(strZzf5);
                    if (iIndexOf < 0) {
                        return this;
                    }
                    if (zzaqVarZza2 instanceof zzal) {
                        zzaqVarZza2 = ((zzal) zzaqVarZza2).zza(zzhVar, Arrays.asList(new zzas(strZzf5), new zzai(Double.valueOf(iIndexOf)), this));
                    }
                    return new zzas(str12.substring(0, iIndexOf) + zzaqVarZza2.zzf() + str12.substring(iIndexOf + strZzf5.length()));
                case 16:
                    zzg.zzc("indexOf", 2, list);
                    String str117 = this.zza;
                    if (list.size() <= 0) {
                        strZzf6 = zzaq.zzc.zzf();
                        zzhVar2 = zzhVar;
                    } else {
                        zzhVar2 = zzhVar;
                        strZzf6 = zzhVar2.zza(list.get(0)).zzf();
                    }
                    return new zzai(Double.valueOf(str117.indexOf(strZzf6, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        throw new IllegalArgumentException(String.format("%s is not a String function", str));
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zzc() {
        return new zzas(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Boolean zzd() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Double zze() {
        if (this.zza.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.zza);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final String zzf() {
        return this.zza;
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Iterator<zzaq> zzh() {
        return new zzav(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzaq> iterator() {
        return new zzau(this);
    }

    public zzas(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzas) {
            return this.zza.equals(((zzas) obj).zza);
        }
        return false;
    }
}
