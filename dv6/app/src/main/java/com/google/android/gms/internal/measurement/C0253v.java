package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0253v implements Iterable, r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f1595i;

    public C0253v(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f1595i = str;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        return new C0253v(this.f1595i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0253v) {
            return this.f1595i.equals(((C0253v) obj).f1595i);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        if (this.f1595i.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.f1595i);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        return this.f1595i;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return new C0239t(this);
    }

    public final int hashCode() {
        return this.f1595i.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0246u(this);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        return Boolean.valueOf(!this.f1595i.isEmpty());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0184  */
    /* JADX WARN: Code duplicated, block: B:105:0x019b  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:112:0x020a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0224  */
    /* JADX WARN: Code duplicated, block: B:116:0x022e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0247  */
    /* JADX WARN: Code duplicated, block: B:120:0x0277  */
    /* JADX WARN: Code duplicated, block: B:122:0x0289  */
    /* JADX WARN: Code duplicated, block: B:124:0x029c  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:140:0x0310  */
    /* JADX WARN: Code duplicated, block: B:143:0x0318  */
    /* JADX WARN: Code duplicated, block: B:145:0x031b A[LOOP:0: B:144:0x0319->B:145:0x031b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x032f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0341  */
    /* JADX WARN: Code duplicated, block: B:150:0x0355  */
    /* JADX WARN: Code duplicated, block: B:153:0x035e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0369  */
    /* JADX WARN: Code duplicated, block: B:157:0x037a  */
    /* JADX WARN: Code duplicated, block: B:158:0x038d  */
    /* JADX WARN: Code duplicated, block: B:161:0x039a  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:170:0x0400  */
    /* JADX WARN: Code duplicated, block: B:171:0x040d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0421  */
    /* JADX WARN: Code duplicated, block: B:175:0x0437  */
    /* JADX WARN: Code duplicated, block: B:178:0x044b  */
    /* JADX WARN: Code duplicated, block: B:180:0x044f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0475  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:185:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:189:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:190:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:191:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:194:0x0509  */
    /* JADX WARN: Code duplicated, block: B:197:0x051e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0521  */
    /* JADX WARN: Code duplicated, block: B:201:0x053a  */
    /* JADX WARN: Code duplicated, block: B:202:0x053d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0554  */
    /* JADX WARN: Code duplicated, block: B:207:0x0569  */
    /* JADX WARN: Code duplicated, block: B:211:0x0580  */
    /* JADX WARN: Code duplicated, block: B:213:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:215:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:216:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:223:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:224:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:226:0x0601  */
    /* JADX WARN: Code duplicated, block: B:229:0x060f A[LOOP:1: B:227:0x0609->B:229:0x060f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:232:0x0630  */
    /* JADX WARN: Code duplicated, block: B:234:0x0640  */
    /* JADX WARN: Code duplicated, block: B:235:0x0659  */
    /* JADX WARN: Code duplicated, block: B:247:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0 A[PHI: r6
  0x00c0: PHI (r6v52 java.lang.String) = 
  (r6v5 java.lang.String)
  (r6v6 java.lang.String)
  (r6v7 java.lang.String)
  (r6v8 java.lang.String)
  (r6v10 java.lang.String)
  (r6v11 java.lang.String)
  (r6v12 java.lang.String)
  (r6v13 java.lang.String)
  (r6v14 java.lang.String)
  (r6v15 java.lang.String)
  (r6v16 java.lang.String)
  (r6v17 java.lang.String)
  (r6v18 java.lang.String)
  (r6v19 java.lang.String)
  (r6v22 java.lang.String)
  (r6v23 java.lang.String)
  (r6v53 java.lang.String)
 binds: [B:93:0x015e, B:90:0x0153, B:87:0x0147, B:259:?, B:258:?, B:257:?, B:256:?, B:255:?, B:254:?, B:253:?, B:252:?, B:251:?, B:250:?, B:249:?, B:248:?, B:247:?, B:43:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0121  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x012a  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0132  */
    /* JADX WARN: Code duplicated, block: B:83:0x0135  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Code duplicated, block: B:88:0x0149  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0155  */
    /* JADX WARN: Code duplicated, block: B:92:0x0158  */
    /* JADX WARN: Code duplicated, block: B:94:0x0160  */
    /* JADX WARN: Code duplicated, block: B:95:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:0x016e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0170 A[PHI: r6 r12
  0x0170: PHI (r6v51 java.lang.String) = (r6v4 java.lang.String), (r6v52 java.lang.String) binds: [B:96:0x016c, B:44:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r12v7 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:96:0x016c, B:44:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        byte b2;
        String strG;
        int iA;
        C0253v c0253v;
        StringBuilder sb;
        int i2;
        r c0253v2;
        r rVarB;
        double dDoubleValue;
        int i3;
        double dDoubleValue2;
        double dA;
        String strG2;
        Matcher matcher;
        r c0142f;
        r rVarA;
        String str6;
        String str7;
        int iIndexOf;
        int i4;
        Matcher matcher2;
        String str8;
        double dDoubleValue3;
        double dA2;
        double dMin;
        double length;
        double dA3;
        double dMin2;
        String str9;
        ArrayList arrayList;
        String strG3;
        long jD;
        String[] strArrSplit;
        int length2;
        int i5;
        int i6;
        int i7;
        String str10;
        R1 r2;
        int iA2;
        int length3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str) && !"toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
            if (!str2.equals(str)) {
                str3 = "trim";
                if (!str3.equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            switch (str.hashCode()) {
                case -1789698943:
                    str4 = "charAt";
                    str5 = r6;
                    if (str.equals(str5)) {
                        b2 = 2;
                    } else {
                        b2 = -1;
                    }
                    break;
                case -1776922004:
                    str4 = "charAt";
                    if (str.equals("toString")) {
                        b2 = 14;
                        str5 = r6;
                    }
                    str5 = "hasOwnProperty";
                    b2 = -1;
                    break;
                case -1464939364:
                    str4 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        b2 = 12;
                        str5 = r6;
                    }
                    str5 = "hasOwnProperty";
                    b2 = -1;
                    break;
                case -1361633751:
                    str4 = "charAt";
                    if (str.equals(str4)) {
                        str5 = r6;
                        b2 = 0;
                    } else {
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str4 = "charAt";
                        str5 = r6;
                        b2 = 1;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        b2 = 13;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        b2 = 7;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        b2 = 11;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b2 = 4;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case -399551817:
                    if (str.equals("toUpperCase")) {
                        b2 = 15;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 3568674:
                    if (str.equals(str3)) {
                        b2 = 16;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        b2 = 5;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b2 = 8;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        b2 = 9;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        b2 = 10;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        b2 = 6;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        str4 = "charAt";
                        str5 = r6;
                        b2 = 3;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b2 = -1;
                    }
                    break;
                default:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                    break;
            }
            strG = "undefined";
            switch (b2) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    AbstractC0235s2.j(str4, 1, list);
                    if (list.isEmpty()) {
                        iA = 0;
                    } else {
                        iA = (int) AbstractC0235s2.a(r1.b((r) list.get(0)).f().doubleValue());
                    }
                    String str11 = this.f1595i;
                    return (iA >= 0 || iA >= str11.length()) ? r.f1544h : new C0253v(String.valueOf(str11.charAt(iA)));
                case 1:
                    c0253v = this;
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(c0253v.f1595i);
                        for (i2 = 0; i2 < list.size(); i2++) {
                            sb.append(r1.b((r) list.get(i2)).g());
                        }
                        c0253v2 = new C0253v(sb.toString());
                        return c0253v2;
                    }
                    return c0253v;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    c0253v = this;
                    AbstractC0235s2.h(str5, 1, list);
                    String str12 = c0253v.f1595i;
                    rVarB = r1.b((r) list.get(0));
                    if ("length".equals(rVarB.g())) {
                        c0253v2 = r.f1542f;
                    } else {
                        dDoubleValue = rVarB.f().doubleValue();
                        if (dDoubleValue == Math.floor(dDoubleValue) || (i3 = (int) dDoubleValue) < 0 || i3 >= str12.length()) {
                            c0253v2 = r.f1543g;
                        } else {
                            c0253v2 = r.f1542f;
                        }
                    }
                    return c0253v2;
                case 3:
                    AbstractC0235s2.j("indexOf", 2, list);
                    return new C0170j(Double.valueOf(this.f1595i.indexOf(list.size() > 0 ? r1.b((r) list.get(0)).g() : "undefined", (int) AbstractC0235s2.a(list.size() >= 2 ? r1.b((r) list.get(1)).f().doubleValue() : 0.0d))));
                case Platform.INFO /* 4 */:
                    AbstractC0235s2.j("lastIndexOf", 2, list);
                    String str13 = this.f1595i;
                    String strG4 = list.size() > 0 ? r1.b((r) list.get(0)).g() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = r1.b((r) list.get(1)).f().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dA = Double.POSITIVE_INFINITY;
                    } else {
                        dA = AbstractC0235s2.a(dDoubleValue2);
                    }
                    return new C0170j(Double.valueOf(str13.lastIndexOf(strG4, (int) dA)));
                case Platform.WARN /* 5 */:
                    c0253v = this;
                    AbstractC0235s2.j("match", 1, list);
                    String str14 = c0253v.f1595i;
                    if (list.size() <= 0) {
                        strG2 = "";
                    } else {
                        strG2 = r1.b((r) list.get(0)).g();
                    }
                    matcher = Pattern.compile(strG2).matcher(str14);
                    if (matcher.find()) {
                        c0142f = new C0142f(Arrays.asList(new C0253v(matcher.group())));
                        return c0142f;
                    }
                    c0253v2 = r.f1538b;
                    return c0253v2;
                case 6:
                    c0253v = this;
                    AbstractC0235s2.j("replace", 2, list);
                    rVarA = r.f1537a;
                    if (!list.isEmpty()) {
                        strG = r1.b((r) list.get(0)).g();
                        if (list.size() > 1) {
                            rVarA = r1.b((r) list.get(1));
                        }
                    }
                    str6 = strG;
                    str7 = c0253v.f1595i;
                    iIndexOf = str7.indexOf(str6);
                    if (iIndexOf >= 0) {
                        if (rVarA instanceof AbstractC0177k) {
                            i4 = 0;
                            rVarA = ((AbstractC0177k) rVarA).a(r1, Arrays.asList(new C0253v(str6), new C0170j(Double.valueOf(iIndexOf)), c0253v));
                        } else {
                            i4 = 0;
                        }
                        c0142f = new C0253v(str7.substring(i4, iIndexOf) + rVarA.g() + str7.substring(iIndexOf + str6.length()));
                        return c0142f;
                    }
                    return c0253v;
                case 7:
                    c0253v = this;
                    AbstractC0235s2.j("search", 1, list);
                    matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : r1.b((r) list.get(0)).g()).matcher(c0253v.f1595i);
                    if (matcher2.find()) {
                        c0142f = new C0170j(Double.valueOf(matcher2.start()));
                        return c0142f;
                    }
                    c0253v2 = new C0170j(Double.valueOf(-1.0d));
                    return c0253v2;
                case 8:
                    c0253v = this;
                    AbstractC0235s2.j("slice", 2, list);
                    str8 = c0253v.f1595i;
                    if (list.isEmpty()) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = r1.b((r) list.get(0)).f().doubleValue();
                    }
                    dA2 = AbstractC0235s2.a(dDoubleValue3);
                    if (dA2 < 0.0d) {
                        dMin = Math.max(((double) str8.length()) + dA2, 0.0d);
                    } else {
                        dMin = Math.min(dA2, str8.length());
                    }
                    int i8 = (int) dMin;
                    if (list.size() > 1) {
                        length = r1.b((r) list.get(1)).f().doubleValue();
                    } else {
                        length = str8.length();
                    }
                    dA3 = AbstractC0235s2.a(length);
                    if (dA3 < 0.0d) {
                        dMin2 = Math.max(((double) str8.length()) + dA3, 0.0d);
                    } else {
                        dMin2 = Math.min(dA3, str8.length());
                    }
                    c0142f = new C0253v(str8.substring(i8, Math.max(0, ((int) dMin2) - i8) + i8));
                    return c0142f;
                case 9:
                    c0253v = this;
                    AbstractC0235s2.j("split", 2, list);
                    str9 = c0253v.f1595i;
                    if (str9.length() == 0) {
                        c0253v2 = new C0142f(Arrays.asList(c0253v));
                    } else {
                        arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            arrayList.add(c0253v);
                        } else {
                            strG3 = r1.b((r) list.get(0)).g();
                            if (list.size() > 1) {
                                jD = AbstractC0235s2.d(r1.b((r) list.get(1)).f().doubleValue());
                            } else {
                                jD = 2147483647L;
                            }
                            if (jD == 0) {
                                c0253v2 = new C0142f();
                            } else {
                                strArrSplit = str9.split(Pattern.quote(strG3), ((int) jD) + 1);
                                length2 = strArrSplit.length;
                                if (strG3.isEmpty() || length2 <= 0) {
                                    i5 = -1;
                                    i6 = length2;
                                    i7 = 0;
                                } else {
                                    boolean zIsEmpty = strArrSplit[0].isEmpty();
                                    i5 = -1;
                                    i6 = length2 - 1;
                                    i7 = zIsEmpty;
                                    if (!strArrSplit[i6].isEmpty()) {
                                        i6 = length2;
                                        i7 = zIsEmpty;
                                    }
                                }
                                if (length2 > jD) {
                                    i6 += i5;
                                }
                                while (i7 < i6) {
                                    arrayList.add(new C0253v(strArrSplit[i7]));
                                    i7++;
                                }
                            }
                        }
                        c0253v2 = new C0142f(arrayList);
                    }
                    return c0253v2;
                case 10:
                    c0253v = this;
                    AbstractC0235s2.j("substring", 2, list);
                    str10 = c0253v.f1595i;
                    if (list.isEmpty()) {
                        r2 = r1;
                        iA2 = 0;
                    } else {
                        r2 = r1;
                        iA2 = (int) AbstractC0235s2.a(r2.b((r) list.get(0)).f().doubleValue());
                    }
                    if (list.size() > 1) {
                        length3 = (int) AbstractC0235s2.a(r2.b((r) list.get(1)).f().doubleValue());
                    } else {
                        length3 = str10.length();
                    }
                    int iMin = Math.min(Math.max(iA2, 0), str10.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str10.length());
                    c0142f = new C0253v(str10.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    return c0142f;
                case 11:
                    c0253v = this;
                    AbstractC0235s2.h(str2, 0, list);
                    c0142f = new C0253v(c0253v.f1595i.toUpperCase());
                    return c0142f;
                case 12:
                    c0253v = this;
                    AbstractC0235s2.h("toLocaleLowerCase", 0, list);
                    c0142f = new C0253v(c0253v.f1595i.toLowerCase());
                    return c0142f;
                case 13:
                    c0253v = this;
                    AbstractC0235s2.h("toLowerCase", 0, list);
                    c0142f = new C0253v(c0253v.f1595i.toLowerCase(Locale.ENGLISH));
                    return c0142f;
                case 14:
                    c0253v = this;
                    AbstractC0235s2.h("toString", 0, list);
                    return c0253v;
                case 15:
                    c0253v = this;
                    AbstractC0235s2.h("toUpperCase", 0, list);
                    c0142f = new C0253v(c0253v.f1595i.toUpperCase(Locale.ENGLISH));
                    return c0142f;
                case 16:
                    AbstractC0235s2.h("toUpperCase", 0, list);
                    c0253v = this;
                    c0142f = new C0253v(c0253v.f1595i.trim());
                    return c0142f;
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "trim";
        switch (str.hashCode()) {
            case -1789698943:
                str4 = "charAt";
                str5 = r6;
                if (str.equals(str5)) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
                break;
            case -1776922004:
                str4 = "charAt";
                if (str.equals("toString")) {
                    b2 = 14;
                    str5 = r6;
                }
                str5 = "hasOwnProperty";
                b2 = -1;
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b2 = 12;
                    str5 = r6;
                }
                str5 = "hasOwnProperty";
                b2 = -1;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str5 = r6;
                    b2 = 0;
                } else {
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = "charAt";
                    str5 = r6;
                    b2 = 1;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b2 = 13;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    b2 = 7;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b2 = 11;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b2 = 4;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b2 = 15;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 3568674:
                if (str.equals(str3)) {
                    b2 = 16;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b2 = 5;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b2 = 8;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b2 = 9;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b2 = 10;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b2 = 6;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str4 = "charAt";
                    str5 = r6;
                    b2 = 3;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b2 = -1;
                }
                break;
            default:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                b2 = -1;
                break;
        }
        strG = "undefined";
        switch (b2) {
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                AbstractC0235s2.j(str4, 1, list);
                if (list.isEmpty()) {
                    iA = (int) AbstractC0235s2.a(r1.b((r) list.get(0)).f().doubleValue());
                } else {
                    iA = 0;
                }
                String str15 = this.f1595i;
                if (iA >= 0) {
                }
                break;
            case 1:
                c0253v = this;
                if (!list.isEmpty()) {
                    sb = new StringBuilder(c0253v.f1595i);
                    while (i2 < list.size()) {
                        sb.append(r1.b((r) list.get(i2)).g());
                    }
                    c0253v2 = new C0253v(sb.toString());
                    return c0253v2;
                }
                return c0253v;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                c0253v = this;
                AbstractC0235s2.h(str5, 1, list);
                String str16 = c0253v.f1595i;
                rVarB = r1.b((r) list.get(0));
                if ("length".equals(rVarB.g())) {
                    c0253v2 = r.f1542f;
                } else {
                    dDoubleValue = rVarB.f().doubleValue();
                    if (dDoubleValue == Math.floor(dDoubleValue)) {
                        c0253v2 = r.f1543g;
                    } else {
                        c0253v2 = r.f1543g;
                    }
                }
                return c0253v2;
            case 3:
                AbstractC0235s2.j("indexOf", 2, list);
                return new C0170j(Double.valueOf(this.f1595i.indexOf(list.size() > 0 ? r1.b((r) list.get(0)).g() : "undefined", (int) AbstractC0235s2.a(list.size() >= 2 ? r1.b((r) list.get(1)).f().doubleValue() : 0.0d))));
            case Platform.INFO /* 4 */:
                AbstractC0235s2.j("lastIndexOf", 2, list);
                String str17 = this.f1595i;
                String strG5 = list.size() > 0 ? r1.b((r) list.get(0)).g() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue2 = Double.NaN;
                } else {
                    dDoubleValue2 = r1.b((r) list.get(1)).f().doubleValue();
                }
                if (Double.isNaN(dDoubleValue2)) {
                    dA = Double.POSITIVE_INFINITY;
                } else {
                    dA = AbstractC0235s2.a(dDoubleValue2);
                }
                return new C0170j(Double.valueOf(str17.lastIndexOf(strG5, (int) dA)));
            case Platform.WARN /* 5 */:
                c0253v = this;
                AbstractC0235s2.j("match", 1, list);
                String str18 = c0253v.f1595i;
                if (list.size() <= 0) {
                    strG2 = "";
                } else {
                    strG2 = r1.b((r) list.get(0)).g();
                }
                matcher = Pattern.compile(strG2).matcher(str18);
                if (matcher.find()) {
                    c0142f = new C0142f(Arrays.asList(new C0253v(matcher.group())));
                    return c0142f;
                }
                c0253v2 = r.f1538b;
                return c0253v2;
            case 6:
                c0253v = this;
                AbstractC0235s2.j("replace", 2, list);
                rVarA = r.f1537a;
                if (!list.isEmpty()) {
                    strG = r1.b((r) list.get(0)).g();
                    if (list.size() > 1) {
                        rVarA = r1.b((r) list.get(1));
                    }
                }
                str6 = strG;
                str7 = c0253v.f1595i;
                iIndexOf = str7.indexOf(str6);
                if (iIndexOf >= 0) {
                    if (rVarA instanceof AbstractC0177k) {
                        i4 = 0;
                        rVarA = ((AbstractC0177k) rVarA).a(r1, Arrays.asList(new C0253v(str6), new C0170j(Double.valueOf(iIndexOf)), c0253v));
                    } else {
                        i4 = 0;
                    }
                    c0142f = new C0253v(str7.substring(i4, iIndexOf) + rVarA.g() + str7.substring(iIndexOf + str6.length()));
                    return c0142f;
                }
                return c0253v;
            case 7:
                c0253v = this;
                AbstractC0235s2.j("search", 1, list);
                matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : r1.b((r) list.get(0)).g()).matcher(c0253v.f1595i);
                if (matcher2.find()) {
                    c0142f = new C0170j(Double.valueOf(matcher2.start()));
                    return c0142f;
                }
                c0253v2 = new C0170j(Double.valueOf(-1.0d));
                return c0253v2;
            case 8:
                c0253v = this;
                AbstractC0235s2.j("slice", 2, list);
                str8 = c0253v.f1595i;
                if (list.isEmpty()) {
                    dDoubleValue3 = r1.b((r) list.get(0)).f().doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                dA2 = AbstractC0235s2.a(dDoubleValue3);
                if (dA2 < 0.0d) {
                    dMin = Math.max(((double) str8.length()) + dA2, 0.0d);
                } else {
                    dMin = Math.min(dA2, str8.length());
                }
                int i9 = (int) dMin;
                if (list.size() > 1) {
                    length = r1.b((r) list.get(1)).f().doubleValue();
                } else {
                    length = str8.length();
                }
                dA3 = AbstractC0235s2.a(length);
                if (dA3 < 0.0d) {
                    dMin2 = Math.max(((double) str8.length()) + dA3, 0.0d);
                } else {
                    dMin2 = Math.min(dA3, str8.length());
                }
                c0142f = new C0253v(str8.substring(i9, Math.max(0, ((int) dMin2) - i9) + i9));
                return c0142f;
            case 9:
                c0253v = this;
                AbstractC0235s2.j("split", 2, list);
                str9 = c0253v.f1595i;
                if (str9.length() == 0) {
                    c0253v2 = new C0142f(Arrays.asList(c0253v));
                } else {
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(c0253v);
                    } else {
                        strG3 = r1.b((r) list.get(0)).g();
                        if (list.size() > 1) {
                            jD = AbstractC0235s2.d(r1.b((r) list.get(1)).f().doubleValue());
                        } else {
                            jD = 2147483647L;
                        }
                        if (jD == 0) {
                            c0253v2 = new C0142f();
                        } else {
                            strArrSplit = str9.split(Pattern.quote(strG3), ((int) jD) + 1);
                            length2 = strArrSplit.length;
                            if (strG3.isEmpty()) {
                                i5 = -1;
                                i6 = length2;
                                i7 = 0;
                            } else {
                                i5 = -1;
                                i6 = length2;
                                i7 = 0;
                            }
                            if (length2 > jD) {
                                i6 += i5;
                            }
                            while (i7 < i6) {
                                arrayList.add(new C0253v(strArrSplit[i7]));
                                i7++;
                            }
                        }
                    }
                    c0253v2 = new C0142f(arrayList);
                }
                return c0253v2;
            case 10:
                c0253v = this;
                AbstractC0235s2.j("substring", 2, list);
                str10 = c0253v.f1595i;
                if (list.isEmpty()) {
                    r2 = r1;
                    iA2 = (int) AbstractC0235s2.a(r2.b((r) list.get(0)).f().doubleValue());
                } else {
                    r2 = r1;
                    iA2 = 0;
                }
                if (list.size() > 1) {
                    length3 = (int) AbstractC0235s2.a(r2.b((r) list.get(1)).f().doubleValue());
                } else {
                    length3 = str10.length();
                }
                int iMin3 = Math.min(Math.max(iA2, 0), str10.length());
                int iMin4 = Math.min(Math.max(length3, 0), str10.length());
                c0142f = new C0253v(str10.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                return c0142f;
            case 11:
                c0253v = this;
                AbstractC0235s2.h(str2, 0, list);
                c0142f = new C0253v(c0253v.f1595i.toUpperCase());
                return c0142f;
            case 12:
                c0253v = this;
                AbstractC0235s2.h("toLocaleLowerCase", 0, list);
                c0142f = new C0253v(c0253v.f1595i.toLowerCase());
                return c0142f;
            case 13:
                c0253v = this;
                AbstractC0235s2.h("toLowerCase", 0, list);
                c0142f = new C0253v(c0253v.f1595i.toLowerCase(Locale.ENGLISH));
                return c0142f;
            case 14:
                c0253v = this;
                AbstractC0235s2.h("toString", 0, list);
                return c0253v;
            case 15:
                c0253v = this;
                AbstractC0235s2.h("toUpperCase", 0, list);
                c0142f = new C0253v(c0253v.f1595i.toUpperCase(Locale.ENGLISH));
                return c0142f;
            case 16:
                AbstractC0235s2.h("toUpperCase", 0, list);
                c0253v = this;
                c0142f = new C0253v(c0253v.f1595i.trim());
                return c0142f;
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        return "\"" + this.f1595i + "\"";
    }
}
