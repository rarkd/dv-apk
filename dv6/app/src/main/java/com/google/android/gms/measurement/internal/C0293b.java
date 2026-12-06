package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0104a1;
import com.google.android.gms.internal.measurement.C0105a2;
import com.google.android.gms.internal.measurement.C0121c2;
import com.google.android.gms.internal.measurement.C0137e2;
import com.google.android.gms.internal.measurement.C0165i1;
import com.google.android.gms.internal.measurement.C0172j1;
import com.google.android.gms.internal.measurement.E5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0293b extends R3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set f2086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f2087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f2088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f2089h;

    C0293b(b4 b4Var) {
        super(b4Var);
    }

    private final r4 n(Integer num) {
        if (this.f2087f.containsKey(num)) {
            return (r4) this.f2087f.get(num);
        }
        r4 r4Var = new r4(this, this.f2085d, null);
        this.f2087f.put(num, r4Var);
        return r4Var;
    }

    private final boolean o(int i2, int i3) {
        r4 r4Var = (r4) this.f2087f.get(Integer.valueOf(i2));
        if (r4Var == null) {
            return false;
        }
        return r4Var.f2460d.get(i3);
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0258  */
    /* JADX WARN: Code duplicated, block: B:101:0x0260  */
    /* JADX WARN: Code duplicated, block: B:103:0x026b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0297 A[Catch: all -> 0x02b2, SQLiteException -> 0x02b5, LOOP:11: B:107:0x0297->B:514:?, LOOP_START, TryCatch #8 {all -> 0x02b2, blocks: (B:105:0x0291, B:107:0x0297, B:109:0x02a8, B:115:0x02b7, B:118:0x02cc, B:126:0x02d9), top: B:446:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02a8 A[Catch: all -> 0x02b2, SQLiteException -> 0x02b5, TryCatch #8 {all -> 0x02b2, blocks: (B:105:0x0291, B:107:0x0297, B:109:0x02a8, B:115:0x02b7, B:118:0x02cc, B:126:0x02d9), top: B:446:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02cc A[Catch: all -> 0x02b2, SQLiteException -> 0x02b5, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x02b2, blocks: (B:105:0x0291, B:107:0x0297, B:109:0x02a8, B:115:0x02b7, B:118:0x02cc, B:126:0x02d9), top: B:446:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0308  */
    /* JADX WARN: Code duplicated, block: B:135:0x0316  */
    /* JADX WARN: Code duplicated, block: B:137:0x032d  */
    /* JADX WARN: Code duplicated, block: B:178:0x044c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0450  */
    /* JADX WARN: Code duplicated, block: B:184:0x045d  */
    /* JADX WARN: Code duplicated, block: B:186:0x047e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0493  */
    /* JADX WARN: Code duplicated, block: B:196:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:197:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:201:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:207:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:213:0x050f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0518  */
    /* JADX WARN: Code duplicated, block: B:218:0x0522  */
    /* JADX WARN: Code duplicated, block: B:220:0x0544  */
    /* JADX WARN: Code duplicated, block: B:221:0x0548  */
    /* JADX WARN: Code duplicated, block: B:226:0x0560 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:251:0x0606  */
    /* JADX WARN: Code duplicated, block: B:254:0x061b  */
    /* JADX WARN: Code duplicated, block: B:258:0x063f  */
    /* JADX WARN: Code duplicated, block: B:259:0x067e  */
    /* JADX WARN: Code duplicated, block: B:262:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:268:0x070f  */
    /* JADX WARN: Code duplicated, block: B:275:0x0737  */
    /* JADX WARN: Code duplicated, block: B:281:0x0747  */
    /* JADX WARN: Code duplicated, block: B:290:0x0772 A[LOOP:8: B:269:0x0711->B:290:0x0772, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:291:0x0775  */
    /* JADX WARN: Code duplicated, block: B:293:0x077d A[PHI: r0 r5 r22 r26 r27
  0x077d: PHI (r0v99 java.util.Map) = (r0v101 java.util.Map), (r0v107 java.util.Map) binds: [B:305:0x07ab, B:292:0x0779] A[DONT_GENERATE, DONT_INLINE]
  0x077d: PHI (r5v29 android.database.Cursor) = (r5v30 android.database.Cursor), (r5v31 android.database.Cursor) binds: [B:305:0x07ab, B:292:0x0779] A[DONT_GENERATE, DONT_INLINE]
  0x077d: PHI (r22v11 com.google.android.gms.measurement.internal.r) = (r22v12 com.google.android.gms.measurement.internal.r), (r22v16 com.google.android.gms.measurement.internal.r) binds: [B:305:0x07ab, B:292:0x0779] A[DONT_GENERATE, DONT_INLINE]
  0x077d: PHI (r26v7 java.lang.String) = (r26v8 java.lang.String), (r26v11 java.lang.String) binds: [B:305:0x07ab, B:292:0x0779] A[DONT_GENERATE, DONT_INLINE]
  0x077d: PHI (r27v8 java.lang.String) = (r27v9 java.lang.String), (r27v11 java.lang.String) binds: [B:305:0x07ab, B:292:0x0779] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:311:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:315:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:321:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:323:0x082e A[LOOP:10: B:319:0x07f9->B:323:0x082e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:327:0x0846  */
    /* JADX WARN: Code duplicated, block: B:333:0x0864  */
    /* JADX WARN: Code duplicated, block: B:336:0x0873  */
    /* JADX WARN: Code duplicated, block: B:338:0x0886  */
    /* JADX WARN: Code duplicated, block: B:342:0x08c3 A[Catch: all -> 0x08f2, SQLiteException -> 0x08f4, LOOP:4: B:342:0x08c3->B:361:0x0921, LOOP_START, PHI: r3
  0x08c3: PHI (r3v65 java.util.Iterator) = (r3v58 java.util.Iterator), (r3v67 java.util.Iterator) binds: [B:341:0x08c1, B:361:0x0921] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #9 {all -> 0x08f2, blocks: (B:340:0x08bd, B:342:0x08c3, B:343:0x08c8, B:345:0x08d9, B:347:0x08e9, B:353:0x08fa, B:358:0x0916, B:355:0x0901, B:357:0x090f, B:374:0x093b, B:365:0x0928), top: B:447:0x08bd }] */
    /* JADX WARN: Code duplicated, block: B:347:0x08e9 A[Catch: all -> 0x08f2, SQLiteException -> 0x08f4, TryCatch #9 {all -> 0x08f2, blocks: (B:340:0x08bd, B:342:0x08c3, B:343:0x08c8, B:345:0x08d9, B:347:0x08e9, B:353:0x08fa, B:358:0x0916, B:355:0x0901, B:357:0x090f, B:374:0x093b, B:365:0x0928), top: B:447:0x08bd }] */
    /* JADX WARN: Code duplicated, block: B:352:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:361:0x0921 A[LOOP:4: B:342:0x08c3->B:361:0x0921, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:364:0x0926  */
    /* JADX WARN: Code duplicated, block: B:381:0x095d  */
    /* JADX WARN: Code duplicated, block: B:385:0x0971  */
    /* JADX WARN: Code duplicated, block: B:389:0x0998  */
    /* JADX WARN: Code duplicated, block: B:392:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:394:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:396:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:397:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:399:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:411:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a72 A[PHI: r64
  0x0a72: PHI (r64v6 java.util.Map) = (r64v7 java.util.Map), (r0v128 java.util.Map) binds: [B:415:0x0a70, B:413:0x0a64] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:421:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:426:0x0af1 A[Catch: SQLiteException -> 0x0b07, TRY_LEAVE, TryCatch #26 {SQLiteException -> 0x0b07, blocks: (B:424:0x0ae7, B:426:0x0af1), top: B:464:0x0ae7 }] */
    /* JADX WARN: Code duplicated, block: B:486:0x0b04 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x091c A[EDGE_INSN: B:491:0x091c->B:360:0x091c BREAK  A[LOOP:4: B:342:0x08c3->B:361:0x0921], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x0983 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x0a77 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x0a6e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x0a44 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x0629 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0615 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x076d A[EDGE_INSN: B:504:0x076d->B:289:0x076d BREAK  A[LOOP:8: B:269:0x0711->B:290:0x0772], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x07ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x07e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x083a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x05be A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:522:0x049f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x04d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x0333 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x0215 A[EDGE_INSN: B:563:0x0215->B:81:0x0215 BREAK  A[LOOP:22: B:70:0x01c9->B:82:0x021b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0177  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ac A[Catch: all -> 0x01ba, SQLiteException -> 0x01bd, TRY_LEAVE, TryCatch #14 {all -> 0x01ba, blocks: (B:60:0x01a6, B:62:0x01ac, B:69:0x01c4, B:70:0x01c9, B:71:0x01d3, B:72:0x01e3, B:79:0x020f, B:74:0x01f2, B:76:0x0202, B:78:0x0208, B:94:0x0235), top: B:454:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4 A[Catch: all -> 0x01ba, SQLiteException -> 0x01bd, TRY_ENTER, TryCatch #14 {all -> 0x01ba, blocks: (B:60:0x01a6, B:62:0x01ac, B:69:0x01c4, B:70:0x01c9, B:71:0x01d3, B:72:0x01e3, B:79:0x020f, B:74:0x01f2, B:76:0x0202, B:78:0x0208, B:94:0x0235), top: B:454:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x021b A[LOOP:22: B:70:0x01c9->B:82:0x021b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x024e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v48, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    final List m(String str, List list, List list2, Long l2, Long l3) throws Throwable {
        int i2;
        int i3;
        boolean z2;
        ?? r5;
        Map map;
        Cursor cursor;
        String str2;
        Cursor cursorQuery;
        Map map2;
        String str3;
        Map map3;
        String str4;
        String str5;
        String str6;
        C0105a2 c0105a2;
        BitSet bitSet;
        BitSet bitSet2;
        p000a.a aVar;
        List<C0104a1> list3;
        int i4;
        String str7;
        Iterator it;
        C0121c2 c0121c2;
        Long lValueOf;
        String str8;
        Map aVar2;
        SQLiteDatabase sQLiteDatabaseP;
        ?? r6;
        Cursor cursorRawQuery;
        p000a.a aVar3;
        Iterator it2;
        Integer num;
        C0105a2 c0105a3;
        List list4;
        Map map4;
        Integer numValueOf;
        List arrayList;
        s4 s4Var;
        p000a.a aVar4;
        Iterator it3;
        com.google.android.gms.internal.measurement.K1 k1;
        com.google.android.gms.internal.measurement.K1 k1A;
        C0343l c0343lW;
        String str9;
        String strK;
        r rVarV;
        r rVar;
        long j2;
        String strK2;
        Map mapEmptyMap;
        r rVar2;
        Iterator it4;
        Integer num2;
        int iIntValue;
        Iterator it5;
        boolean zK;
        Map map5;
        Iterator it6;
        t4 t4Var;
        C0343l c0343lW2;
        String str10;
        p000a.a aVar5;
        String str11;
        String str12;
        Cursor cursorQuery2;
        Integer numValueOf2;
        List list5;
        List arrayList2;
        String str13;
        p000a.a aVar6;
        Iterator it7;
        String strI;
        Map mapEmptyMap2;
        String str14;
        String str15;
        Iterator it8;
        boolean zK2;
        C0172j1 c0172j1;
        Integer numValueOf3;
        v4 v4Var;
        Integer numValueOf4;
        C0343l c0343lW3;
        String str16;
        p000a.a aVar7;
        Cursor cursor2;
        Cursor cursorQuery3;
        Integer numValueOf5;
        List list6;
        List arrayList3;
        String str17;
        ArrayList arrayList4;
        C0343l c0343lW4;
        String str18;
        ContentValues contentValues;
        p000a.a aVar8;
        int i5;
        ?? r7;
        Cursor cursorQuery4;
        List arrayList5;
        String str19 = "current_results";
        AbstractC0066n.e(str);
        AbstractC0066n.i(list);
        AbstractC0066n.i(list2);
        this.f2085d = str;
        this.f2086e = new HashSet();
        this.f2087f = new p000a.a();
        this.f2088g = l2;
        this.f2089h = l3;
        Iterator it9 = list.iterator();
        while (true) {
            i2 = 0;
            i3 = 1;
            if (!it9.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.K1) it9.next()).K())) {
                z2 = true;
                break;
            }
        }
        A5.c();
        boolean zB = this.f2160a.z().B(this.f2085d, V0.f1950Y);
        A5.c();
        boolean zB2 = this.f2160a.z().B(this.f2085d, V0.f1949X);
        if (z2) {
            C0343l c0343lW5 = this.f1885b.W();
            String str20 = this.f2085d;
            c0343lW5.i();
            c0343lW5.h();
            AbstractC0066n.e(str20);
            ContentValues contentValues2 = new ContentValues();
            ?? r8 = "current_session_count";
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                r8 = new String[]{str20};
                c0343lW5.P().update("events", contentValues2, "app_id = ?", r8);
                r5 = r8;
            } catch (SQLiteException e2) {
                c0343lW5.f2160a.f().r().c("Error resetting session-scoped event counts. appId", C0320g1.z(str20), e2);
                r5 = r8;
            }
        }
        Map mapEmptyMap3 = Collections.emptyMap();
        String str21 = "Failed to merge filter. appId";
        String str22 = "Database error querying filters. appId";
        String str23 = "data";
        String str24 = "audience_id";
        if (zB2 && zB) {
            C0343l c0343lW6 = this.f1885b.W();
            String str25 = this.f2085d;
            AbstractC0066n.e(str25);
            p000a.a aVar9 = new p000a.a();
            try {
                try {
                    cursorQuery4 = c0343lW6.P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str25}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    C0104a1 c0104a1 = (C0104a1) ((com.google.android.gms.internal.measurement.Z0) d4.C(C0104a1.F(), cursorQuery4.getBlob(i3))).m();
                                    if (c0104a1.Q()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i2));
                                        List list7 = (List) aVar9.get(numValueOf6);
                                        if (list7 == null) {
                                            arrayList5 = new ArrayList();
                                            aVar9.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list7;
                                        }
                                        arrayList5.add(c0104a1);
                                    }
                                } catch (IOException e3) {
                                    c0343lW6.f2160a.f().r().c("Failed to merge filter. appId", C0320g1.z(str25), e3);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i2 = 0;
                                i3 = 1;
                            }
                            cursorQuery4.close();
                            map = aVar9;
                        } else {
                            mapEmptyMap3 = Collections.emptyMap();
                            cursorQuery4.close();
                            map = mapEmptyMap3;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        c0343lW6.f2160a.f().r().c("Database error querying filters. appId", C0320g1.z(str25), e);
                        mapEmptyMap3 = Collections.emptyMap();
                        if (cursorQuery4 != null) {
                        }
                        map = mapEmptyMap3;
                        C0343l c0343lW7 = this.f1885b.W();
                        String str26 = this.f2085d;
                        c0343lW7.i();
                        c0343lW7.h();
                        AbstractC0066n.e(str26);
                        cursorQuery = c0343lW7.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str26}, null, null, null);
                        try {
                            if (cursorQuery.moveToFirst()) {
                                aVar8 = new p000a.a();
                                while (true) {
                                    i5 = cursorQuery.getInt(0);
                                    try {
                                        aVar8.put(Integer.valueOf(i5), (C0105a2) ((com.google.android.gms.internal.measurement.Z1) d4.C(C0105a2.I(), cursorQuery.getBlob(1))).m());
                                        str2 = str24;
                                    } catch (IOException e5) {
                                        str2 = str24;
                                        try {
                                            c0343lW7.f2160a.f().r().d("Failed to merge filter results. appId, audienceId, error", C0320g1.z(str26), Integer.valueOf(i5), e5);
                                        } catch (SQLiteException e6) {
                                            e = e6;
                                            str23 = str23;
                                            c0343lW7.f2160a.f().r().c("Database error querying filter results. appId", C0320g1.z(str26), e);
                                            Map mapEmptyMap4 = Collections.emptyMap();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = mapEmptyMap4;
                                            if (map2.isEmpty()) {
                                                str6 = "Database error querying filters. appId";
                                                str4 = "Failed to merge filter. appId";
                                                str5 = str2;
                                            } else {
                                                HashSet<Integer> hashSet = new HashSet(map2.keySet());
                                                if (z2) {
                                                    String str27 = this.f2085d;
                                                    C0343l c0343lW8 = this.f1885b.W();
                                                    str8 = this.f2085d;
                                                    c0343lW8.i();
                                                    c0343lW8.h();
                                                    AbstractC0066n.e(str8);
                                                    aVar2 = new p000a.a();
                                                    sQLiteDatabaseP = c0343lW8.P();
                                                    try {
                                                        try {
                                                            cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str8, str8});
                                                            try {
                                                                if (cursorRawQuery.moveToFirst()) {
                                                                    do {
                                                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                        arrayList = (List) aVar2.get(numValueOf);
                                                                        if (arrayList == null) {
                                                                            arrayList = new ArrayList();
                                                                            aVar2.put(numValueOf, arrayList);
                                                                        }
                                                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                    } while (cursorRawQuery.moveToNext());
                                                                } else {
                                                                    aVar2 = Collections.emptyMap();
                                                                }
                                                            } catch (SQLiteException e7) {
                                                                e = e7;
                                                                c0343lW8.f2160a.f().r().c("Database error querying scoped filters. appId", C0320g1.z(str8), e);
                                                                aVar2 = Collections.emptyMap();
                                                                if (cursorRawQuery != null) {
                                                                }
                                                                AbstractC0066n.e(str27);
                                                                AbstractC0066n.i(map2);
                                                                aVar3 = new p000a.a();
                                                                if (!map2.isEmpty()) {
                                                                    it2 = map2.keySet().iterator();
                                                                    while (it2.hasNext()) {
                                                                        num = (Integer) it2.next();
                                                                        num.intValue();
                                                                        c0105a3 = (C0105a2) map2.get(num);
                                                                        list4 = (List) aVar2.get(num);
                                                                        if (list4 != null) {
                                                                        }
                                                                        map4 = aVar2;
                                                                        aVar3.put(num, c0105a3);
                                                                        aVar2 = map4;
                                                                        it2 = it2;
                                                                        str22 = str22;
                                                                    }
                                                                }
                                                                str3 = str22;
                                                                map3 = aVar3;
                                                                for (Integer num3 : hashSet) {
                                                                    num3.intValue();
                                                                    c0105a2 = (C0105a2) map3.get(num3);
                                                                    bitSet = new BitSet();
                                                                    bitSet2 = new BitSet();
                                                                    aVar = new p000a.a();
                                                                    if (c0105a2 != null) {
                                                                        for (com.google.android.gms.internal.measurement.I1 i1 : c0105a2.M()) {
                                                                            if (i1.K()) {
                                                                                Integer numValueOf7 = Integer.valueOf(i1.D());
                                                                                if (i1.J()) {
                                                                                    lValueOf = Long.valueOf(i1.E());
                                                                                } else {
                                                                                    lValueOf = null;
                                                                                }
                                                                                aVar.put(numValueOf7, lValueOf);
                                                                            }
                                                                        }
                                                                    }
                                                                    p000a.a aVar10 = new p000a.a();
                                                                    if (c0105a2 != null) {
                                                                        it = c0105a2.O().iterator();
                                                                        while (it.hasNext()) {
                                                                            c0121c2 = (C0121c2) it.next();
                                                                            if (!c0121c2.L()) {
                                                                            }
                                                                        }
                                                                    }
                                                                    Map map6 = map3;
                                                                    if (c0105a2 != null) {
                                                                        i4 = 0;
                                                                        while (i4 < c0105a2.G() * 64) {
                                                                            if (d4.L(c0105a2.P(), i4)) {
                                                                                str7 = str21;
                                                                                this.f2160a.f().v().c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i4));
                                                                                bitSet2.set(i4);
                                                                                if (d4.L(c0105a2.N(), i4)) {
                                                                                    bitSet.set(i4);
                                                                                }
                                                                                i4++;
                                                                                str21 = str7;
                                                                            } else {
                                                                                str7 = str21;
                                                                            }
                                                                            aVar.remove(Integer.valueOf(i4));
                                                                            i4++;
                                                                            str21 = str7;
                                                                        }
                                                                    }
                                                                    String str28 = str21;
                                                                    C0105a2 c0105a4 = (C0105a2) map2.get(num3);
                                                                    if (!zB2) {
                                                                    }
                                                                    this.f2087f.put(num3, new r4(this, this.f2085d, c0105a4, bitSet, bitSet2, aVar, aVar10, null));
                                                                    str21 = str28;
                                                                    zB = zB;
                                                                    map = map;
                                                                    map3 = map6;
                                                                    str2 = str2;
                                                                    map2 = map2;
                                                                }
                                                                str4 = str21;
                                                                str5 = str2;
                                                                str6 = str3;
                                                                if (!list.isEmpty()) {
                                                                    s4Var = new s4(this, null);
                                                                    aVar4 = new p000a.a();
                                                                    it3 = list.iterator();
                                                                    while (it3.hasNext()) {
                                                                        k1 = (com.google.android.gms.internal.measurement.K1) it3.next();
                                                                        k1A = s4Var.a(this.f2085d, k1);
                                                                        if (k1A != null) {
                                                                            c0343lW = this.f1885b.W();
                                                                            str9 = this.f2085d;
                                                                            strK = k1A.K();
                                                                            rVarV = c0343lW.V(str9, k1.K());
                                                                            if (rVarV == null) {
                                                                                c0343lW.f2160a.f().w().c("Event aggregate wasn't created during raw event logging. appId, event", C0320g1.z(str9), c0343lW.f2160a.D().d(strK));
                                                                                rVar = new r(str9, k1.K(), 1L, 1L, 1L, k1.G(), 0L, null, null, null, null);
                                                                            } else {
                                                                                rVar = new r(rVarV.f2436a, rVarV.f2437b, rVarV.f2438c + 1, rVarV.f2439d + 1, rVarV.f2440e + 1, rVarV.f2441f, rVarV.f2442g, rVarV.f2443h, rVarV.f2444i, rVarV.f2445j, rVarV.f2446k);
                                                                            }
                                                                            this.f1885b.W().q(rVar);
                                                                            j2 = rVar.f2438c;
                                                                            strK2 = k1A.K();
                                                                            mapEmptyMap = (Map) aVar4.get(strK2);
                                                                            if (mapEmptyMap == null) {
                                                                                c0343lW2 = this.f1885b.W();
                                                                                str10 = this.f2085d;
                                                                                c0343lW2.i();
                                                                                c0343lW2.h();
                                                                                AbstractC0066n.e(str10);
                                                                                AbstractC0066n.e(strK2);
                                                                                aVar5 = new p000a.a();
                                                                                str11 = str5;
                                                                                str12 = str23;
                                                                                try {
                                                                                    try {
                                                                                        str23 = str12;
                                                                                        try {
                                                                                            cursorQuery2 = c0343lW2.P().query("event_filters", new String[]{str11, str12}, "app_id=? AND event_name=?", new String[]{str10, strK2}, null, null, null);
                                                                                            try {
                                                                                                try {
                                                                                                    if (cursorQuery2.moveToFirst()) {
                                                                                                        str5 = str11;
                                                                                                        while (true) {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    C0104a1 c0104a2 = (C0104a1) ((com.google.android.gms.internal.measurement.Z0) d4.C(C0104a1.F(), cursorQuery2.getBlob(1))).m();
                                                                                                                    numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                    list5 = (List) aVar5.get(numValueOf2);
                                                                                                                    if (list5 == null) {
                                                                                                                        rVar2 = rVar;
                                                                                                                        try {
                                                                                                                            arrayList2 = new ArrayList();
                                                                                                                            aVar5.put(numValueOf2, arrayList2);
                                                                                                                        } catch (SQLiteException e8) {
                                                                                                                            e = e8;
                                                                                                                            c0343lW2.f2160a.f().r().c(str6, C0320g1.z(str10), e);
                                                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                                                            if (cursorQuery2 != null) {
                                                                                                                                cursorQuery2.close();
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        rVar2 = rVar;
                                                                                                                        arrayList2 = list5;
                                                                                                                    }
                                                                                                                    arrayList2.add(c0104a2);
                                                                                                                } catch (IOException e9) {
                                                                                                                    rVar2 = rVar;
                                                                                                                    c0343lW2.f2160a.f().r().c(str4, C0320g1.z(str10), e9);
                                                                                                                }
                                                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                                                    break;
                                                                                                                }
                                                                                                                rVar = rVar2;
                                                                                                            } catch (SQLiteException e10) {
                                                                                                                e = e10;
                                                                                                                rVar2 = rVar;
                                                                                                            }
                                                                                                        }
                                                                                                        cursorQuery2.close();
                                                                                                        mapEmptyMap = aVar5;
                                                                                                    } else {
                                                                                                        rVar2 = rVar;
                                                                                                        str5 = str11;
                                                                                                        mapEmptyMap = Collections.emptyMap();
                                                                                                        cursorQuery2.close();
                                                                                                    }
                                                                                                } catch (SQLiteException e11) {
                                                                                                    e = e11;
                                                                                                    rVar2 = rVar;
                                                                                                    str5 = str11;
                                                                                                }
                                                                                                aVar4.put(strK2, mapEmptyMap);
                                                                                            } catch (Throwable th) {
                                                                                                th = th;
                                                                                                if (cursorQuery2 != null) {
                                                                                                    cursorQuery2.close();
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (SQLiteException e12) {
                                                                                            e = e12;
                                                                                            rVar2 = rVar;
                                                                                            str5 = str11;
                                                                                            cursorQuery2 = null;
                                                                                            c0343lW2.f2160a.f().r().c(str6, C0320g1.z(str10), e);
                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                            if (cursorQuery2 != null) {
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                            aVar4.put(strK2, mapEmptyMap);
                                                                                            it4 = mapEmptyMap.keySet().iterator();
                                                                                            while (it4.hasNext()) {
                                                                                                num2 = (Integer) it4.next();
                                                                                                iIntValue = num2.intValue();
                                                                                                if (this.f2086e.contains(num2)) {
                                                                                                    this.f2160a.f().v().b("Skipping failed audience ID", num2);
                                                                                                } else {
                                                                                                    it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                                    zK = true;
                                                                                                    while (true) {
                                                                                                        if (!it5.hasNext()) {
                                                                                                            map5 = mapEmptyMap;
                                                                                                            it6 = it4;
                                                                                                            break;
                                                                                                        }
                                                                                                        C0104a1 c0104a3 = (C0104a1) it5.next();
                                                                                                        t4Var = new t4(this, this.f2085d, iIntValue, c0104a3);
                                                                                                        map5 = mapEmptyMap;
                                                                                                        it6 = it4;
                                                                                                        zK = t4Var.k(this.f2088g, this.f2089h, k1A, j2, rVar2, o(iIntValue, c0104a3.E()));
                                                                                                        if (!zK) {
                                                                                                            this.f2086e.add(num2);
                                                                                                            break;
                                                                                                        }
                                                                                                        n(num2).c(t4Var);
                                                                                                        mapEmptyMap = map5;
                                                                                                        it4 = it6;
                                                                                                    }
                                                                                                    if (!zK) {
                                                                                                        this.f2086e.add(num2);
                                                                                                    }
                                                                                                    mapEmptyMap = map5;
                                                                                                    it4 = it6;
                                                                                                }
                                                                                            }
                                                                                            s4Var = s4Var;
                                                                                            it3 = it3;
                                                                                            str19 = str19;
                                                                                        }
                                                                                    } catch (SQLiteException e13) {
                                                                                        e = e13;
                                                                                        str23 = str12;
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    cursorQuery2 = null;
                                                                                }
                                                                            } else {
                                                                                rVar2 = rVar;
                                                                            }
                                                                            it4 = mapEmptyMap.keySet().iterator();
                                                                            while (it4.hasNext()) {
                                                                                num2 = (Integer) it4.next();
                                                                                iIntValue = num2.intValue();
                                                                                if (this.f2086e.contains(num2)) {
                                                                                    this.f2160a.f().v().b("Skipping failed audience ID", num2);
                                                                                } else {
                                                                                    it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                    zK = true;
                                                                                    while (true) {
                                                                                        if (!it5.hasNext()) {
                                                                                            map5 = mapEmptyMap;
                                                                                            it6 = it4;
                                                                                            break;
                                                                                        }
                                                                                        C0104a1 c0104a4 = (C0104a1) it5.next();
                                                                                        t4Var = new t4(this, this.f2085d, iIntValue, c0104a4);
                                                                                        map5 = mapEmptyMap;
                                                                                        it6 = it4;
                                                                                        zK = t4Var.k(this.f2088g, this.f2089h, k1A, j2, rVar2, o(iIntValue, c0104a4.E()));
                                                                                        if (!zK) {
                                                                                            this.f2086e.add(num2);
                                                                                            break;
                                                                                        }
                                                                                        n(num2).c(t4Var);
                                                                                        mapEmptyMap = map5;
                                                                                        it4 = it6;
                                                                                    }
                                                                                    if (!zK) {
                                                                                        this.f2086e.add(num2);
                                                                                    }
                                                                                    mapEmptyMap = map5;
                                                                                    it4 = it6;
                                                                                }
                                                                            }
                                                                            s4Var = s4Var;
                                                                            it3 = it3;
                                                                            str19 = str19;
                                                                        }
                                                                    }
                                                                }
                                                                str13 = str19;
                                                                if (!list2.isEmpty()) {
                                                                    aVar6 = new p000a.a();
                                                                    it7 = list2.iterator();
                                                                    while (it7.hasNext()) {
                                                                        C0137e2 c0137e2 = (C0137e2) it7.next();
                                                                        strI = c0137e2.I();
                                                                        mapEmptyMap2 = (Map) aVar6.get(strI);
                                                                        if (mapEmptyMap2 == null) {
                                                                            c0343lW3 = this.f1885b.W();
                                                                            str16 = this.f2085d;
                                                                            c0343lW3.i();
                                                                            c0343lW3.h();
                                                                            AbstractC0066n.e(str16);
                                                                            AbstractC0066n.e(strI);
                                                                            aVar7 = new p000a.a();
                                                                            str14 = str5;
                                                                            str15 = str23;
                                                                            try {
                                                                                cursorQuery3 = c0343lW3.P().query("property_filters", new String[]{str14, str15}, "app_id=? AND property_name=?", new String[]{str16, strI}, null, null, null);
                                                                                try {
                                                                                    try {
                                                                                        if (cursorQuery3.moveToFirst()) {
                                                                                            while (true) {
                                                                                                try {
                                                                                                    C0172j1 c0172j2 = (C0172j1) ((C0165i1) d4.C(C0172j1.F(), cursorQuery3.getBlob(1))).m();
                                                                                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                    list6 = (List) aVar7.get(numValueOf5);
                                                                                                    if (list6 == null) {
                                                                                                        arrayList3 = new ArrayList();
                                                                                                        aVar7.put(numValueOf5, arrayList3);
                                                                                                    } else {
                                                                                                        arrayList3 = list6;
                                                                                                    }
                                                                                                    arrayList3.add(c0172j2);
                                                                                                } catch (IOException e14) {
                                                                                                    c0343lW3.f2160a.f().r().c("Failed to merge filter", C0320g1.z(str16), e14);
                                                                                                }
                                                                                                try {
                                                                                                    if (!cursorQuery3.moveToNext()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    it7 = it7;
                                                                                                } catch (SQLiteException e15) {
                                                                                                    e = e15;
                                                                                                    c0343lW3.f2160a.f().r().c(str6, C0320g1.z(str16), e);
                                                                                                    mapEmptyMap2 = Collections.emptyMap();
                                                                                                    if (cursorQuery3 != null) {
                                                                                                        cursorQuery3.close();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            cursorQuery3.close();
                                                                                            mapEmptyMap2 = aVar7;
                                                                                        } else {
                                                                                            it7 = it7;
                                                                                            mapEmptyMap2 = Collections.emptyMap();
                                                                                            cursorQuery3.close();
                                                                                        }
                                                                                    } catch (SQLiteException e16) {
                                                                                        e = e16;
                                                                                        it7 = it7;
                                                                                    }
                                                                                    aVar6.put(strI, mapEmptyMap2);
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    cursor2 = cursorQuery3;
                                                                                    if (cursor2 != null) {
                                                                                        cursor2.close();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            } catch (SQLiteException e17) {
                                                                                e = e17;
                                                                                it7 = it7;
                                                                                cursorQuery3 = null;
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                cursor2 = null;
                                                                            }
                                                                        } else {
                                                                            it7 = it7;
                                                                            str14 = str5;
                                                                            str15 = str23;
                                                                        }
                                                                        for (Integer num4 : mapEmptyMap2.keySet()) {
                                                                            int iIntValue2 = num4.intValue();
                                                                            if (this.f2086e.contains(num4)) {
                                                                                this.f2160a.f().v().b("Skipping failed audience ID", num4);
                                                                                break;
                                                                            }
                                                                            it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                                                                            zK2 = true;
                                                                            while (true) {
                                                                                if (it8.hasNext()) {
                                                                                    c0172j1 = (C0172j1) it8.next();
                                                                                    if (Log.isLoggable(this.f2160a.f().C(), 2)) {
                                                                                        C0310e1 c0310e1V = this.f2160a.f().v();
                                                                                        if (c0172j1.M()) {
                                                                                            numValueOf4 = Integer.valueOf(c0172j1.D());
                                                                                        } else {
                                                                                            numValueOf4 = null;
                                                                                        }
                                                                                        c0310e1V.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.f2160a.D().f(c0172j1.H()));
                                                                                        this.f2160a.f().v().b("Filter definition", this.f1885b.g0().F(c0172j1));
                                                                                    }
                                                                                    if (c0172j1.M()) {
                                                                                    }
                                                                                    C0310e1 c0310e1W = this.f2160a.f().w();
                                                                                    Object objZ = C0320g1.z(this.f2085d);
                                                                                    if (c0172j1.M()) {
                                                                                        numValueOf3 = Integer.valueOf(c0172j1.D());
                                                                                    } else {
                                                                                        numValueOf3 = null;
                                                                                    }
                                                                                    c0310e1W.c("Invalid property filter ID. appId, id", objZ, String.valueOf(numValueOf3));
                                                                                    this.f2086e.add(num4);
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                } else {
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                }
                                                                                if (!zK2) {
                                                                                    this.f2086e.add(num4);
                                                                                }
                                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                                n(num4).c(v4Var);
                                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                            }
                                                                        }
                                                                        it7 = it7;
                                                                        str23 = str15;
                                                                        str5 = str14;
                                                                    }
                                                                }
                                                                str17 = str5;
                                                                arrayList4 = new ArrayList();
                                                                Set<Integer> setKeySet = this.f2087f.keySet();
                                                                setKeySet.removeAll(this.f2086e);
                                                                for (Integer num5 : setKeySet) {
                                                                    int iIntValue3 = num5.intValue();
                                                                    r4 r4Var = (r4) this.f2087f.get(num5);
                                                                    AbstractC0066n.i(r4Var);
                                                                    com.google.android.gms.internal.measurement.G1 g1A = r4Var.a(iIntValue3);
                                                                    arrayList4.add(g1A);
                                                                    c0343lW4 = this.f1885b.W();
                                                                    str18 = this.f2085d;
                                                                    C0105a2 c0105a2G = g1A.G();
                                                                    c0343lW4.i();
                                                                    c0343lW4.h();
                                                                    AbstractC0066n.e(str18);
                                                                    AbstractC0066n.i(c0105a2G);
                                                                    byte[] bArrJ = c0105a2G.j();
                                                                    contentValues = new ContentValues();
                                                                    contentValues.put("app_id", str18);
                                                                    contentValues.put(str17, num5);
                                                                    String str29 = str13;
                                                                    contentValues.put(str29, bArrJ);
                                                                    try {
                                                                        try {
                                                                            if (c0343lW4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                c0343lW4.f2160a.f().r().b("Failed to insert filter results (got -1). appId", C0320g1.z(str18));
                                                                            }
                                                                        } catch (SQLiteException e18) {
                                                                            e = e18;
                                                                            c0343lW4.f2160a.f().r().c("Error storing filter results. appId", C0320g1.z(str18), e);
                                                                        }
                                                                    } catch (SQLiteException e19) {
                                                                        e = e19;
                                                                    }
                                                                    str13 = str29;
                                                                }
                                                                return arrayList4;
                                                            }
                                                        } catch (SQLiteException e20) {
                                                            e = e20;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            r6 = 0;
                                                            if (r6 != 0) {
                                                                r6.close();
                                                            }
                                                            throw th;
                                                        }
                                                        cursorRawQuery.close();
                                                        AbstractC0066n.e(str27);
                                                        AbstractC0066n.i(map2);
                                                        aVar3 = new p000a.a();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                c0105a3 = (C0105a2) map2.get(num);
                                                                list4 = (List) aVar2.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = aVar2;
                                                                aVar3.put(num, c0105a3);
                                                                aVar2 = map4;
                                                                it2 = it2;
                                                                str22 = str22;
                                                            }
                                                        }
                                                        str3 = str22;
                                                        map3 = aVar3;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        r6 = sQLiteDatabaseP;
                                                        if (r6 != 0) {
                                                            r6.close();
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    str3 = "Database error querying filters. appId";
                                                    map3 = map2;
                                                }
                                                while (r16.hasNext()) {
                                                    num3.intValue();
                                                    c0105a2 = (C0105a2) map3.get(num3);
                                                    bitSet = new BitSet();
                                                    bitSet2 = new BitSet();
                                                    aVar = new p000a.a();
                                                    if (c0105a2 != null) {
                                                        while (r2.hasNext()) {
                                                            if (i1.K()) {
                                                                Integer numValueOf8 = Integer.valueOf(i1.D());
                                                                if (i1.J()) {
                                                                    lValueOf = Long.valueOf(i1.E());
                                                                } else {
                                                                    lValueOf = null;
                                                                }
                                                                aVar.put(numValueOf8, lValueOf);
                                                            }
                                                        }
                                                    }
                                                    p000a.a aVar11 = new p000a.a();
                                                    if (c0105a2 != null) {
                                                        it = c0105a2.O().iterator();
                                                        while (it.hasNext()) {
                                                            c0121c2 = (C0121c2) it.next();
                                                            if (!c0121c2.L()) {
                                                            }
                                                        }
                                                    }
                                                    Map map7 = map3;
                                                    if (c0105a2 != null) {
                                                        i4 = 0;
                                                        while (i4 < c0105a2.G() * 64) {
                                                            if (d4.L(c0105a2.P(), i4)) {
                                                                str7 = str21;
                                                                this.f2160a.f().v().c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i4));
                                                                bitSet2.set(i4);
                                                                if (d4.L(c0105a2.N(), i4)) {
                                                                    bitSet.set(i4);
                                                                }
                                                                i4++;
                                                                str21 = str7;
                                                            } else {
                                                                str7 = str21;
                                                            }
                                                            aVar.remove(Integer.valueOf(i4));
                                                            i4++;
                                                            str21 = str7;
                                                        }
                                                    }
                                                    String str210 = str21;
                                                    C0105a2 c0105a5 = (C0105a2) map2.get(num3);
                                                    if (!zB2) {
                                                    }
                                                    this.f2087f.put(num3, new r4(this, this.f2085d, c0105a5, bitSet, bitSet2, aVar, aVar11, null));
                                                    str21 = str210;
                                                    zB = zB;
                                                    map = map;
                                                    map3 = map7;
                                                    str2 = str2;
                                                    map2 = map2;
                                                }
                                                str4 = str21;
                                                str5 = str2;
                                                str6 = str3;
                                            }
                                            if (!list.isEmpty()) {
                                                s4Var = new s4(this, null);
                                                aVar4 = new p000a.a();
                                                it3 = list.iterator();
                                                while (it3.hasNext()) {
                                                    k1 = (com.google.android.gms.internal.measurement.K1) it3.next();
                                                    k1A = s4Var.a(this.f2085d, k1);
                                                    if (k1A != null) {
                                                        c0343lW = this.f1885b.W();
                                                        str9 = this.f2085d;
                                                        strK = k1A.K();
                                                        rVarV = c0343lW.V(str9, k1.K());
                                                        if (rVarV == null) {
                                                            c0343lW.f2160a.f().w().c("Event aggregate wasn't created during raw event logging. appId, event", C0320g1.z(str9), c0343lW.f2160a.D().d(strK));
                                                            rVar = new r(str9, k1.K(), 1L, 1L, 1L, k1.G(), 0L, null, null, null, null);
                                                        } else {
                                                            rVar = new r(rVarV.f2436a, rVarV.f2437b, rVarV.f2438c + 1, rVarV.f2439d + 1, rVarV.f2440e + 1, rVarV.f2441f, rVarV.f2442g, rVarV.f2443h, rVarV.f2444i, rVarV.f2445j, rVarV.f2446k);
                                                        }
                                                        this.f1885b.W().q(rVar);
                                                        j2 = rVar.f2438c;
                                                        strK2 = k1A.K();
                                                        mapEmptyMap = (Map) aVar4.get(strK2);
                                                        if (mapEmptyMap == null) {
                                                            c0343lW2 = this.f1885b.W();
                                                            str10 = this.f2085d;
                                                            c0343lW2.i();
                                                            c0343lW2.h();
                                                            AbstractC0066n.e(str10);
                                                            AbstractC0066n.e(strK2);
                                                            aVar5 = new p000a.a();
                                                            str11 = str5;
                                                            str12 = str23;
                                                            str23 = str12;
                                                            cursorQuery2 = c0343lW2.P().query("event_filters", new String[]{str11, str12}, "app_id=? AND event_name=?", new String[]{str10, strK2}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                str5 = str11;
                                                                while (true) {
                                                                    C0104a1 c0104a5 = (C0104a1) ((com.google.android.gms.internal.measurement.Z0) d4.C(C0104a1.F(), cursorQuery2.getBlob(1))).m();
                                                                    numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) aVar5.get(numValueOf2);
                                                                    if (list5 == null) {
                                                                        rVar2 = rVar;
                                                                        arrayList2 = new ArrayList();
                                                                        aVar5.put(numValueOf2, arrayList2);
                                                                    } else {
                                                                        rVar2 = rVar;
                                                                        arrayList2 = list5;
                                                                    }
                                                                    arrayList2.add(c0104a5);
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    rVar = rVar2;
                                                                }
                                                                cursorQuery2.close();
                                                                mapEmptyMap = aVar5;
                                                            } else {
                                                                rVar2 = rVar;
                                                                str5 = str11;
                                                                mapEmptyMap = Collections.emptyMap();
                                                                cursorQuery2.close();
                                                            }
                                                            aVar4.put(strK2, mapEmptyMap);
                                                        } else {
                                                            rVar2 = rVar;
                                                        }
                                                        it4 = mapEmptyMap.keySet().iterator();
                                                        while (it4.hasNext()) {
                                                            num2 = (Integer) it4.next();
                                                            iIntValue = num2.intValue();
                                                            if (this.f2086e.contains(num2)) {
                                                                this.f2160a.f().v().b("Skipping failed audience ID", num2);
                                                            } else {
                                                                it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                zK = true;
                                                                while (true) {
                                                                    if (!it5.hasNext()) {
                                                                        map5 = mapEmptyMap;
                                                                        it6 = it4;
                                                                        break;
                                                                    }
                                                                    C0104a1 c0104a6 = (C0104a1) it5.next();
                                                                    t4Var = new t4(this, this.f2085d, iIntValue, c0104a6);
                                                                    map5 = mapEmptyMap;
                                                                    it6 = it4;
                                                                    zK = t4Var.k(this.f2088g, this.f2089h, k1A, j2, rVar2, o(iIntValue, c0104a6.E()));
                                                                    if (!zK) {
                                                                        this.f2086e.add(num2);
                                                                        break;
                                                                    }
                                                                    n(num2).c(t4Var);
                                                                    mapEmptyMap = map5;
                                                                    it4 = it6;
                                                                }
                                                                if (!zK) {
                                                                    this.f2086e.add(num2);
                                                                }
                                                                mapEmptyMap = map5;
                                                                it4 = it6;
                                                            }
                                                        }
                                                        s4Var = s4Var;
                                                        it3 = it3;
                                                        str19 = str19;
                                                    }
                                                }
                                            }
                                            str13 = str19;
                                            if (!list2.isEmpty()) {
                                                aVar6 = new p000a.a();
                                                it7 = list2.iterator();
                                                while (it7.hasNext()) {
                                                    C0137e2 c0137e3 = (C0137e2) it7.next();
                                                    strI = c0137e3.I();
                                                    mapEmptyMap2 = (Map) aVar6.get(strI);
                                                    if (mapEmptyMap2 == null) {
                                                        c0343lW3 = this.f1885b.W();
                                                        str16 = this.f2085d;
                                                        c0343lW3.i();
                                                        c0343lW3.h();
                                                        AbstractC0066n.e(str16);
                                                        AbstractC0066n.e(strI);
                                                        aVar7 = new p000a.a();
                                                        str14 = str5;
                                                        str15 = str23;
                                                        cursorQuery3 = c0343lW3.P().query("property_filters", new String[]{str14, str15}, "app_id=? AND property_name=?", new String[]{str16, strI}, null, null, null);
                                                        if (cursorQuery3.moveToFirst()) {
                                                            while (true) {
                                                                C0172j1 c0172j3 = (C0172j1) ((C0165i1) d4.C(C0172j1.F(), cursorQuery3.getBlob(1))).m();
                                                                numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                list6 = (List) aVar7.get(numValueOf5);
                                                                if (list6 == null) {
                                                                    arrayList3 = new ArrayList();
                                                                    aVar7.put(numValueOf5, arrayList3);
                                                                } else {
                                                                    arrayList3 = list6;
                                                                }
                                                                arrayList3.add(c0172j3);
                                                                if (!cursorQuery3.moveToNext()) {
                                                                    break;
                                                                    break;
                                                                }
                                                                it7 = it7;
                                                            }
                                                            cursorQuery3.close();
                                                            mapEmptyMap2 = aVar7;
                                                        } else {
                                                            it7 = it7;
                                                            mapEmptyMap2 = Collections.emptyMap();
                                                            cursorQuery3.close();
                                                        }
                                                        aVar6.put(strI, mapEmptyMap2);
                                                    } else {
                                                        it7 = it7;
                                                        str14 = str5;
                                                        str15 = str23;
                                                    }
                                                    while (r3.hasNext()) {
                                                        int iIntValue4 = num4.intValue();
                                                        if (this.f2086e.contains(num4)) {
                                                            this.f2160a.f().v().b("Skipping failed audience ID", num4);
                                                            break;
                                                            break;
                                                        }
                                                        it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                                                        zK2 = true;
                                                        while (true) {
                                                            if (it8.hasNext()) {
                                                                c0172j1 = (C0172j1) it8.next();
                                                                if (Log.isLoggable(this.f2160a.f().C(), 2)) {
                                                                    C0310e1 c0310e1V2 = this.f2160a.f().v();
                                                                    if (c0172j1.M()) {
                                                                        numValueOf4 = Integer.valueOf(c0172j1.D());
                                                                    } else {
                                                                        numValueOf4 = null;
                                                                    }
                                                                    c0310e1V2.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.f2160a.D().f(c0172j1.H()));
                                                                    this.f2160a.f().v().b("Filter definition", this.f1885b.g0().F(c0172j1));
                                                                }
                                                                if (c0172j1.M()) {
                                                                }
                                                                C0310e1 c0310e1W2 = this.f2160a.f().w();
                                                                Object objZ2 = C0320g1.z(this.f2085d);
                                                                if (c0172j1.M()) {
                                                                    numValueOf3 = Integer.valueOf(c0172j1.D());
                                                                } else {
                                                                    numValueOf3 = null;
                                                                }
                                                                c0310e1W2.c("Invalid property filter ID. appId, id", objZ2, String.valueOf(numValueOf3));
                                                                this.f2086e.add(num4);
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            } else {
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            }
                                                            if (!zK2) {
                                                                this.f2086e.add(num4);
                                                            }
                                                            mapEmptyMap2 = mapEmptyMap2;
                                                            n(num4).c(v4Var);
                                                            mapEmptyMap2 = mapEmptyMap2;
                                                        }
                                                    }
                                                    it7 = it7;
                                                    str23 = str15;
                                                    str5 = str14;
                                                }
                                            }
                                            str17 = str5;
                                            arrayList4 = new ArrayList();
                                            Set<Integer> setKeySet2 = this.f2087f.keySet();
                                            setKeySet2.removeAll(this.f2086e);
                                            while (r2.hasNext()) {
                                                int iIntValue5 = num5.intValue();
                                                r4 r4Var2 = (r4) this.f2087f.get(num5);
                                                AbstractC0066n.i(r4Var2);
                                                com.google.android.gms.internal.measurement.G1 g1A2 = r4Var2.a(iIntValue5);
                                                arrayList4.add(g1A2);
                                                c0343lW4 = this.f1885b.W();
                                                str18 = this.f2085d;
                                                C0105a2 c0105a2G2 = g1A2.G();
                                                c0343lW4.i();
                                                c0343lW4.h();
                                                AbstractC0066n.e(str18);
                                                AbstractC0066n.i(c0105a2G2);
                                                byte[] bArrJ2 = c0105a2G2.j();
                                                contentValues = new ContentValues();
                                                contentValues.put("app_id", str18);
                                                contentValues.put(str17, num5);
                                                String str211 = str13;
                                                contentValues.put(str211, bArrJ2);
                                                if (c0343lW4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                    c0343lW4.f2160a.f().r().b("Failed to insert filter results (got -1). appId", C0320g1.z(str18));
                                                }
                                                str13 = str211;
                                            }
                                            return arrayList4;
                                        }
                                    }
                                    try {
                                        if (!cursorQuery.moveToNext()) {
                                            break;
                                        }
                                        aVar8 = aVar8;
                                        str24 = str2;
                                        str23 = str23;
                                    } catch (SQLiteException e21) {
                                        e = e21;
                                        c0343lW7.f2160a.f().r().c("Database error querying filter results. appId", C0320g1.z(str26), e);
                                        Map mapEmptyMap5 = Collections.emptyMap();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        map2 = mapEmptyMap5;
                                    }
                                }
                                cursorQuery.close();
                                map2 = aVar8;
                            } else {
                                Map mapEmptyMap6 = Collections.emptyMap();
                                cursorQuery.close();
                                map2 = mapEmptyMap6;
                                str2 = "audience_id";
                                str23 = "data";
                            }
                        } catch (SQLiteException e22) {
                            e = e22;
                            str2 = "audience_id";
                        }
                        if (map2.isEmpty()) {
                            str6 = "Database error querying filters. appId";
                            str4 = "Failed to merge filter. appId";
                            str5 = str2;
                        } else {
                            HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
                            if (z2) {
                                String str212 = this.f2085d;
                                C0343l c0343lW9 = this.f1885b.W();
                                str8 = this.f2085d;
                                c0343lW9.i();
                                c0343lW9.h();
                                AbstractC0066n.e(str8);
                                aVar2 = new p000a.a();
                                sQLiteDatabaseP = c0343lW9.P();
                                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str8, str8});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) aVar2.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            aVar2.put(numValueOf, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    aVar2 = Collections.emptyMap();
                                }
                                cursorRawQuery.close();
                                AbstractC0066n.e(str212);
                                AbstractC0066n.i(map2);
                                aVar3 = new p000a.a();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.intValue();
                                        c0105a3 = (C0105a2) map2.get(num);
                                        list4 = (List) aVar2.get(num);
                                        if (list4 != null) {
                                        }
                                        map4 = aVar2;
                                        aVar3.put(num, c0105a3);
                                        aVar2 = map4;
                                        it2 = it2;
                                        str22 = str22;
                                    }
                                }
                                str3 = str22;
                                map3 = aVar3;
                            } else {
                                str3 = "Database error querying filters. appId";
                                map3 = map2;
                            }
                            while (r16.hasNext()) {
                                num3.intValue();
                                c0105a2 = (C0105a2) map3.get(num3);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                aVar = new p000a.a();
                                if (c0105a2 != null) {
                                    while (r2.hasNext()) {
                                        if (i1.K()) {
                                            Integer numValueOf9 = Integer.valueOf(i1.D());
                                            if (i1.J()) {
                                                lValueOf = Long.valueOf(i1.E());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(numValueOf9, lValueOf);
                                        }
                                    }
                                }
                                p000a.a aVar12 = new p000a.a();
                                if (c0105a2 != null) {
                                    it = c0105a2.O().iterator();
                                    while (it.hasNext()) {
                                        c0121c2 = (C0121c2) it.next();
                                        if (!c0121c2.L()) {
                                        }
                                    }
                                }
                                Map map8 = map3;
                                if (c0105a2 != null) {
                                    i4 = 0;
                                    while (i4 < c0105a2.G() * 64) {
                                        if (d4.L(c0105a2.P(), i4)) {
                                            str7 = str21;
                                            this.f2160a.f().v().c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i4));
                                            bitSet2.set(i4);
                                            if (d4.L(c0105a2.N(), i4)) {
                                                bitSet.set(i4);
                                            }
                                            i4++;
                                            str21 = str7;
                                        } else {
                                            str7 = str21;
                                        }
                                        aVar.remove(Integer.valueOf(i4));
                                        i4++;
                                        str21 = str7;
                                    }
                                }
                                String str213 = str21;
                                C0105a2 c0105a6 = (C0105a2) map2.get(num3);
                                if (!zB2) {
                                }
                                this.f2087f.put(num3, new r4(this, this.f2085d, c0105a6, bitSet, bitSet2, aVar, aVar12, null));
                                str21 = str213;
                                zB = zB;
                                map = map;
                                map3 = map8;
                                str2 = str2;
                                map2 = map2;
                            }
                            str4 = str21;
                            str5 = str2;
                            str6 = str3;
                        }
                        if (!list.isEmpty()) {
                            s4Var = new s4(this, null);
                            aVar4 = new p000a.a();
                            it3 = list.iterator();
                            while (it3.hasNext()) {
                                k1 = (com.google.android.gms.internal.measurement.K1) it3.next();
                                k1A = s4Var.a(this.f2085d, k1);
                                if (k1A != null) {
                                    c0343lW = this.f1885b.W();
                                    str9 = this.f2085d;
                                    strK = k1A.K();
                                    rVarV = c0343lW.V(str9, k1.K());
                                    if (rVarV == null) {
                                        c0343lW.f2160a.f().w().c("Event aggregate wasn't created during raw event logging. appId, event", C0320g1.z(str9), c0343lW.f2160a.D().d(strK));
                                        rVar = new r(str9, k1.K(), 1L, 1L, 1L, k1.G(), 0L, null, null, null, null);
                                    } else {
                                        rVar = new r(rVarV.f2436a, rVarV.f2437b, rVarV.f2438c + 1, rVarV.f2439d + 1, rVarV.f2440e + 1, rVarV.f2441f, rVarV.f2442g, rVarV.f2443h, rVarV.f2444i, rVarV.f2445j, rVarV.f2446k);
                                    }
                                    this.f1885b.W().q(rVar);
                                    j2 = rVar.f2438c;
                                    strK2 = k1A.K();
                                    mapEmptyMap = (Map) aVar4.get(strK2);
                                    if (mapEmptyMap == null) {
                                        c0343lW2 = this.f1885b.W();
                                        str10 = this.f2085d;
                                        c0343lW2.i();
                                        c0343lW2.h();
                                        AbstractC0066n.e(str10);
                                        AbstractC0066n.e(strK2);
                                        aVar5 = new p000a.a();
                                        str11 = str5;
                                        str12 = str23;
                                        str23 = str12;
                                        cursorQuery2 = c0343lW2.P().query("event_filters", new String[]{str11, str12}, "app_id=? AND event_name=?", new String[]{str10, strK2}, null, null, null);
                                        if (cursorQuery2.moveToFirst()) {
                                            str5 = str11;
                                            while (true) {
                                                C0104a1 c0104a7 = (C0104a1) ((com.google.android.gms.internal.measurement.Z0) d4.C(C0104a1.F(), cursorQuery2.getBlob(1))).m();
                                                numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                list5 = (List) aVar5.get(numValueOf2);
                                                if (list5 == null) {
                                                    rVar2 = rVar;
                                                    arrayList2 = new ArrayList();
                                                    aVar5.put(numValueOf2, arrayList2);
                                                } else {
                                                    rVar2 = rVar;
                                                    arrayList2 = list5;
                                                }
                                                arrayList2.add(c0104a7);
                                                if (!cursorQuery2.moveToNext()) {
                                                    break;
                                                    break;
                                                }
                                                rVar = rVar2;
                                            }
                                            cursorQuery2.close();
                                            mapEmptyMap = aVar5;
                                        } else {
                                            rVar2 = rVar;
                                            str5 = str11;
                                            mapEmptyMap = Collections.emptyMap();
                                            cursorQuery2.close();
                                        }
                                        aVar4.put(strK2, mapEmptyMap);
                                    } else {
                                        rVar2 = rVar;
                                    }
                                    it4 = mapEmptyMap.keySet().iterator();
                                    while (it4.hasNext()) {
                                        num2 = (Integer) it4.next();
                                        iIntValue = num2.intValue();
                                        if (this.f2086e.contains(num2)) {
                                            this.f2160a.f().v().b("Skipping failed audience ID", num2);
                                        } else {
                                            it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                            zK = true;
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    map5 = mapEmptyMap;
                                                    it6 = it4;
                                                    break;
                                                }
                                                C0104a1 c0104a8 = (C0104a1) it5.next();
                                                t4Var = new t4(this, this.f2085d, iIntValue, c0104a8);
                                                map5 = mapEmptyMap;
                                                it6 = it4;
                                                zK = t4Var.k(this.f2088g, this.f2089h, k1A, j2, rVar2, o(iIntValue, c0104a8.E()));
                                                if (!zK) {
                                                    this.f2086e.add(num2);
                                                    break;
                                                }
                                                n(num2).c(t4Var);
                                                mapEmptyMap = map5;
                                                it4 = it6;
                                            }
                                            if (!zK) {
                                                this.f2086e.add(num2);
                                            }
                                            mapEmptyMap = map5;
                                            it4 = it6;
                                        }
                                    }
                                    s4Var = s4Var;
                                    it3 = it3;
                                    str19 = str19;
                                }
                            }
                        }
                        str13 = str19;
                        if (!list2.isEmpty()) {
                            aVar6 = new p000a.a();
                            it7 = list2.iterator();
                            while (it7.hasNext()) {
                                C0137e2 c0137e4 = (C0137e2) it7.next();
                                strI = c0137e4.I();
                                mapEmptyMap2 = (Map) aVar6.get(strI);
                                if (mapEmptyMap2 == null) {
                                    c0343lW3 = this.f1885b.W();
                                    str16 = this.f2085d;
                                    c0343lW3.i();
                                    c0343lW3.h();
                                    AbstractC0066n.e(str16);
                                    AbstractC0066n.e(strI);
                                    aVar7 = new p000a.a();
                                    str14 = str5;
                                    str15 = str23;
                                    cursorQuery3 = c0343lW3.P().query("property_filters", new String[]{str14, str15}, "app_id=? AND property_name=?", new String[]{str16, strI}, null, null, null);
                                    if (cursorQuery3.moveToFirst()) {
                                        while (true) {
                                            C0172j1 c0172j4 = (C0172j1) ((C0165i1) d4.C(C0172j1.F(), cursorQuery3.getBlob(1))).m();
                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                            list6 = (List) aVar7.get(numValueOf5);
                                            if (list6 == null) {
                                                arrayList3 = new ArrayList();
                                                aVar7.put(numValueOf5, arrayList3);
                                            } else {
                                                arrayList3 = list6;
                                            }
                                            arrayList3.add(c0172j4);
                                            if (!cursorQuery3.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            it7 = it7;
                                        }
                                        cursorQuery3.close();
                                        mapEmptyMap2 = aVar7;
                                    } else {
                                        it7 = it7;
                                        mapEmptyMap2 = Collections.emptyMap();
                                        cursorQuery3.close();
                                    }
                                    aVar6.put(strI, mapEmptyMap2);
                                } else {
                                    it7 = it7;
                                    str14 = str5;
                                    str15 = str23;
                                }
                                while (r3.hasNext()) {
                                    int iIntValue6 = num4.intValue();
                                    if (this.f2086e.contains(num4)) {
                                        this.f2160a.f().v().b("Skipping failed audience ID", num4);
                                        break;
                                        break;
                                    }
                                    it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                                    zK2 = true;
                                    while (true) {
                                        if (it8.hasNext()) {
                                            c0172j1 = (C0172j1) it8.next();
                                            if (Log.isLoggable(this.f2160a.f().C(), 2)) {
                                                C0310e1 c0310e1V3 = this.f2160a.f().v();
                                                if (c0172j1.M()) {
                                                    numValueOf4 = Integer.valueOf(c0172j1.D());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                c0310e1V3.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.f2160a.D().f(c0172j1.H()));
                                                this.f2160a.f().v().b("Filter definition", this.f1885b.g0().F(c0172j1));
                                            }
                                            if (c0172j1.M()) {
                                            }
                                            C0310e1 c0310e1W3 = this.f2160a.f().w();
                                            Object objZ3 = C0320g1.z(this.f2085d);
                                            if (c0172j1.M()) {
                                                numValueOf3 = Integer.valueOf(c0172j1.D());
                                            } else {
                                                numValueOf3 = null;
                                            }
                                            c0310e1W3.c("Invalid property filter ID. appId, id", objZ3, String.valueOf(numValueOf3));
                                            this.f2086e.add(num4);
                                            mapEmptyMap2 = mapEmptyMap2;
                                        } else {
                                            mapEmptyMap2 = mapEmptyMap2;
                                        }
                                        if (!zK2) {
                                            this.f2086e.add(num4);
                                        }
                                        mapEmptyMap2 = mapEmptyMap2;
                                        n(num4).c(v4Var);
                                        mapEmptyMap2 = mapEmptyMap2;
                                    }
                                }
                                it7 = it7;
                                str23 = str15;
                                str5 = str14;
                            }
                        }
                        str17 = str5;
                        arrayList4 = new ArrayList();
                        Set<Integer> setKeySet3 = this.f2087f.keySet();
                        setKeySet3.removeAll(this.f2086e);
                        while (r2.hasNext()) {
                            int iIntValue7 = num5.intValue();
                            r4 r4Var3 = (r4) this.f2087f.get(num5);
                            AbstractC0066n.i(r4Var3);
                            com.google.android.gms.internal.measurement.G1 g1A3 = r4Var3.a(iIntValue7);
                            arrayList4.add(g1A3);
                            c0343lW4 = this.f1885b.W();
                            str18 = this.f2085d;
                            C0105a2 c0105a2G3 = g1A3.G();
                            c0343lW4.i();
                            c0343lW4.h();
                            AbstractC0066n.e(str18);
                            AbstractC0066n.i(c0105a2G3);
                            byte[] bArrJ3 = c0105a2G3.j();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str18);
                            contentValues.put(str17, num5);
                            String str214 = str13;
                            contentValues.put(str214, bArrJ3);
                            if (c0343lW4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                c0343lW4.f2160a.f().r().b("Failed to insert filter results (got -1). appId", C0320g1.z(str18));
                            }
                            str13 = str214;
                        }
                        return arrayList4;
                    }
                } catch (SQLiteException e23) {
                    e = e23;
                    cursorQuery4 = null;
                } catch (Throwable th7) {
                    th = th7;
                    r7 = 0;
                    if (r7 != 0) {
                        r7.close();
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                r7 = r5;
                if (r7 != 0) {
                    r7.close();
                }
                throw th;
            }
        } else {
            map = mapEmptyMap3;
        }
        C0343l c0343lW10 = this.f1885b.W();
        String str215 = this.f2085d;
        c0343lW10.i();
        c0343lW10.h();
        AbstractC0066n.e(str215);
        try {
            cursorQuery = c0343lW10.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str215}, null, null, null);
            try {
                if (cursorQuery.moveToFirst()) {
                    Map mapEmptyMap7 = Collections.emptyMap();
                    cursorQuery.close();
                    map2 = mapEmptyMap7;
                    str2 = "audience_id";
                    str23 = "data";
                } else {
                    aVar8 = new p000a.a();
                    while (true) {
                        i5 = cursorQuery.getInt(0);
                        aVar8.put(Integer.valueOf(i5), (C0105a2) ((com.google.android.gms.internal.measurement.Z1) d4.C(C0105a2.I(), cursorQuery.getBlob(1))).m());
                        str2 = str24;
                        if (!cursorQuery.moveToNext()) {
                            break;
                            break;
                        }
                        aVar8 = aVar8;
                        str24 = str2;
                        str23 = str23;
                    }
                    cursorQuery.close();
                    map2 = aVar8;
                }
                if (map2.isEmpty()) {
                    str6 = "Database error querying filters. appId";
                    str4 = "Failed to merge filter. appId";
                    str5 = str2;
                } else {
                    HashSet<Integer> hashSet3 = new HashSet(map2.keySet());
                    if (z2) {
                        String str216 = this.f2085d;
                        C0343l c0343lW11 = this.f1885b.W();
                        str8 = this.f2085d;
                        c0343lW11.i();
                        c0343lW11.h();
                        AbstractC0066n.e(str8);
                        aVar2 = new p000a.a();
                        sQLiteDatabaseP = c0343lW11.P();
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str8, str8});
                        if (cursorRawQuery.moveToFirst()) {
                            do {
                                numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                arrayList = (List) aVar2.get(numValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    aVar2.put(numValueOf, arrayList);
                                }
                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                            } while (cursorRawQuery.moveToNext());
                        } else {
                            aVar2 = Collections.emptyMap();
                        }
                        cursorRawQuery.close();
                        AbstractC0066n.e(str216);
                        AbstractC0066n.i(map2);
                        aVar3 = new p000a.a();
                        if (!map2.isEmpty()) {
                            it2 = map2.keySet().iterator();
                            while (it2.hasNext()) {
                                num = (Integer) it2.next();
                                num.intValue();
                                c0105a3 = (C0105a2) map2.get(num);
                                list4 = (List) aVar2.get(num);
                                if (list4 != null || list4.isEmpty()) {
                                    map4 = aVar2;
                                    aVar3.put(num, c0105a3);
                                    aVar2 = map4;
                                    it2 = it2;
                                    str22 = str22;
                                } else {
                                    map4 = aVar2;
                                    List listG = this.f1885b.g0().G(c0105a3.N(), list4);
                                    if (listG.isEmpty()) {
                                        aVar2 = map4;
                                    } else {
                                        com.google.android.gms.internal.measurement.Z1 z1 = (com.google.android.gms.internal.measurement.Z1) c0105a3.A();
                                        z1.w();
                                        z1.s(listG);
                                        List listG2 = this.f1885b.g0().G(c0105a3.P(), list4);
                                        z1.y();
                                        z1.u(listG2);
                                        E5.c();
                                        if (this.f2160a.z().B(null, V0.f1993u0)) {
                                            ArrayList arrayList6 = new ArrayList();
                                            Iterator it10 = c0105a3.M().iterator();
                                            while (it10.hasNext()) {
                                                com.google.android.gms.internal.measurement.I1 i6 = (com.google.android.gms.internal.measurement.I1) it10.next();
                                                Iterator it11 = it10;
                                                if (!list4.contains(Integer.valueOf(i6.D()))) {
                                                    arrayList6.add(i6);
                                                }
                                                it10 = it11;
                                            }
                                            z1.v();
                                            z1.r(arrayList6);
                                            ArrayList arrayList7 = new ArrayList();
                                            for (C0121c2 c0121c3 : c0105a3.O()) {
                                                if (!list4.contains(Integer.valueOf(c0121c3.E()))) {
                                                    arrayList7.add(c0121c3);
                                                }
                                            }
                                            z1.x();
                                            z1.t(arrayList7);
                                        } else {
                                            for (int i7 = 0; i7 < c0105a3.D(); i7++) {
                                                if (list4.contains(Integer.valueOf(c0105a3.H(i7).D()))) {
                                                    z1.z(i7);
                                                }
                                            }
                                            for (int i8 = 0; i8 < c0105a3.F(); i8++) {
                                                if (list4.contains(Integer.valueOf(c0105a3.L(i8).E()))) {
                                                    z1.A(i8);
                                                }
                                            }
                                        }
                                        aVar3.put(num, (C0105a2) z1.m());
                                        aVar2 = map4;
                                        it2 = it2;
                                        str22 = str22;
                                    }
                                }
                            }
                        }
                        str3 = str22;
                        map3 = aVar3;
                    } else {
                        str3 = "Database error querying filters. appId";
                        map3 = map2;
                    }
                    while (r16.hasNext()) {
                        num3.intValue();
                        c0105a2 = (C0105a2) map3.get(num3);
                        bitSet = new BitSet();
                        bitSet2 = new BitSet();
                        aVar = new p000a.a();
                        if (c0105a2 != null && c0105a2.D() != 0) {
                            while (r2.hasNext()) {
                                if (i1.K()) {
                                    Integer numValueOf10 = Integer.valueOf(i1.D());
                                    if (i1.J()) {
                                        lValueOf = Long.valueOf(i1.E());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(numValueOf10, lValueOf);
                                }
                            }
                        }
                        p000a.a aVar13 = new p000a.a();
                        if (c0105a2 != null && c0105a2.F() != 0) {
                            it = c0105a2.O().iterator();
                            while (it.hasNext()) {
                                c0121c2 = (C0121c2) it.next();
                                if (!c0121c2.L() && c0121c2.D() > 0) {
                                    aVar13.put(Integer.valueOf(c0121c2.E()), Long.valueOf(c0121c2.F(c0121c2.D() - 1)));
                                    map3 = map3;
                                    it = it;
                                }
                            }
                        }
                        Map map9 = map3;
                        if (c0105a2 != null) {
                            i4 = 0;
                            while (i4 < c0105a2.G() * 64) {
                                if (d4.L(c0105a2.P(), i4)) {
                                    str7 = str21;
                                    this.f2160a.f().v().c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i4));
                                    bitSet2.set(i4);
                                    if (d4.L(c0105a2.N(), i4)) {
                                        bitSet.set(i4);
                                    }
                                    i4++;
                                    str21 = str7;
                                } else {
                                    str7 = str21;
                                }
                                aVar.remove(Integer.valueOf(i4));
                                i4++;
                                str21 = str7;
                            }
                        }
                        String str217 = str21;
                        C0105a2 c0105a7 = (C0105a2) map2.get(num3);
                        if (!zB2 && zB && (list3 = (List) map.get(num3)) != null && this.f2089h != null && this.f2088g != null) {
                            for (C0104a1 c0104a9 : list3) {
                                int iE = c0104a9.E();
                                long jLongValue = this.f2089h.longValue() / 1000;
                                if (c0104a9.O()) {
                                    jLongValue = this.f2088g.longValue() / 1000;
                                }
                                Integer numValueOf11 = Integer.valueOf(iE);
                                if (aVar.containsKey(numValueOf11)) {
                                    aVar.put(numValueOf11, Long.valueOf(jLongValue));
                                }
                                if (aVar13.containsKey(numValueOf11)) {
                                    aVar13.put(numValueOf11, Long.valueOf(jLongValue));
                                }
                            }
                        }
                        this.f2087f.put(num3, new r4(this, this.f2085d, c0105a7, bitSet, bitSet2, aVar, aVar13, null));
                        str21 = str217;
                        zB = zB;
                        map = map;
                        map3 = map9;
                        str2 = str2;
                        map2 = map2;
                    }
                    str4 = str21;
                    str5 = str2;
                    str6 = str3;
                }
                if (!list.isEmpty()) {
                    s4Var = new s4(this, null);
                    aVar4 = new p000a.a();
                    it3 = list.iterator();
                    while (it3.hasNext()) {
                        k1 = (com.google.android.gms.internal.measurement.K1) it3.next();
                        k1A = s4Var.a(this.f2085d, k1);
                        if (k1A != null) {
                            c0343lW = this.f1885b.W();
                            str9 = this.f2085d;
                            strK = k1A.K();
                            rVarV = c0343lW.V(str9, k1.K());
                            if (rVarV == null) {
                                c0343lW.f2160a.f().w().c("Event aggregate wasn't created during raw event logging. appId, event", C0320g1.z(str9), c0343lW.f2160a.D().d(strK));
                                rVar = new r(str9, k1.K(), 1L, 1L, 1L, k1.G(), 0L, null, null, null, null);
                            } else {
                                rVar = new r(rVarV.f2436a, rVarV.f2437b, rVarV.f2438c + 1, rVarV.f2439d + 1, rVarV.f2440e + 1, rVarV.f2441f, rVarV.f2442g, rVarV.f2443h, rVarV.f2444i, rVarV.f2445j, rVarV.f2446k);
                            }
                            this.f1885b.W().q(rVar);
                            j2 = rVar.f2438c;
                            strK2 = k1A.K();
                            mapEmptyMap = (Map) aVar4.get(strK2);
                            if (mapEmptyMap == null) {
                                c0343lW2 = this.f1885b.W();
                                str10 = this.f2085d;
                                c0343lW2.i();
                                c0343lW2.h();
                                AbstractC0066n.e(str10);
                                AbstractC0066n.e(strK2);
                                aVar5 = new p000a.a();
                                str11 = str5;
                                str12 = str23;
                                str23 = str12;
                                cursorQuery2 = c0343lW2.P().query("event_filters", new String[]{str11, str12}, "app_id=? AND event_name=?", new String[]{str10, strK2}, null, null, null);
                                if (cursorQuery2.moveToFirst()) {
                                    str5 = str11;
                                    while (true) {
                                        C0104a1 c0104a10 = (C0104a1) ((com.google.android.gms.internal.measurement.Z0) d4.C(C0104a1.F(), cursorQuery2.getBlob(1))).m();
                                        numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                        list5 = (List) aVar5.get(numValueOf2);
                                        if (list5 == null) {
                                            rVar2 = rVar;
                                            arrayList2 = new ArrayList();
                                            aVar5.put(numValueOf2, arrayList2);
                                        } else {
                                            rVar2 = rVar;
                                            arrayList2 = list5;
                                        }
                                        arrayList2.add(c0104a10);
                                        if (!cursorQuery2.moveToNext()) {
                                            break;
                                            break;
                                        }
                                        rVar = rVar2;
                                    }
                                    cursorQuery2.close();
                                    mapEmptyMap = aVar5;
                                } else {
                                    rVar2 = rVar;
                                    str5 = str11;
                                    mapEmptyMap = Collections.emptyMap();
                                    cursorQuery2.close();
                                }
                                aVar4.put(strK2, mapEmptyMap);
                            } else {
                                rVar2 = rVar;
                            }
                            it4 = mapEmptyMap.keySet().iterator();
                            while (it4.hasNext()) {
                                num2 = (Integer) it4.next();
                                iIntValue = num2.intValue();
                                if (this.f2086e.contains(num2)) {
                                    this.f2160a.f().v().b("Skipping failed audience ID", num2);
                                } else {
                                    it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                    zK = true;
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            map5 = mapEmptyMap;
                                            it6 = it4;
                                            break;
                                        }
                                        C0104a1 c0104a11 = (C0104a1) it5.next();
                                        t4Var = new t4(this, this.f2085d, iIntValue, c0104a11);
                                        map5 = mapEmptyMap;
                                        it6 = it4;
                                        zK = t4Var.k(this.f2088g, this.f2089h, k1A, j2, rVar2, o(iIntValue, c0104a11.E()));
                                        if (!zK) {
                                            this.f2086e.add(num2);
                                            break;
                                        }
                                        n(num2).c(t4Var);
                                        mapEmptyMap = map5;
                                        it4 = it6;
                                    }
                                    if (!zK) {
                                        this.f2086e.add(num2);
                                    }
                                    mapEmptyMap = map5;
                                    it4 = it6;
                                }
                            }
                            s4Var = s4Var;
                            it3 = it3;
                            str19 = str19;
                        }
                    }
                }
                str13 = str19;
                if (!list2.isEmpty()) {
                    aVar6 = new p000a.a();
                    it7 = list2.iterator();
                    while (it7.hasNext()) {
                        C0137e2 c0137e5 = (C0137e2) it7.next();
                        strI = c0137e5.I();
                        mapEmptyMap2 = (Map) aVar6.get(strI);
                        if (mapEmptyMap2 == null) {
                            c0343lW3 = this.f1885b.W();
                            str16 = this.f2085d;
                            c0343lW3.i();
                            c0343lW3.h();
                            AbstractC0066n.e(str16);
                            AbstractC0066n.e(strI);
                            aVar7 = new p000a.a();
                            str14 = str5;
                            str15 = str23;
                            cursorQuery3 = c0343lW3.P().query("property_filters", new String[]{str14, str15}, "app_id=? AND property_name=?", new String[]{str16, strI}, null, null, null);
                            if (cursorQuery3.moveToFirst()) {
                                while (true) {
                                    C0172j1 c0172j5 = (C0172j1) ((C0165i1) d4.C(C0172j1.F(), cursorQuery3.getBlob(1))).m();
                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                    list6 = (List) aVar7.get(numValueOf5);
                                    if (list6 == null) {
                                        arrayList3 = new ArrayList();
                                        aVar7.put(numValueOf5, arrayList3);
                                    } else {
                                        arrayList3 = list6;
                                    }
                                    arrayList3.add(c0172j5);
                                    if (!cursorQuery3.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    it7 = it7;
                                }
                                cursorQuery3.close();
                                mapEmptyMap2 = aVar7;
                            } else {
                                it7 = it7;
                                mapEmptyMap2 = Collections.emptyMap();
                                cursorQuery3.close();
                            }
                            aVar6.put(strI, mapEmptyMap2);
                        } else {
                            it7 = it7;
                            str14 = str5;
                            str15 = str23;
                        }
                        while (r3.hasNext()) {
                            int iIntValue8 = num4.intValue();
                            if (this.f2086e.contains(num4)) {
                                this.f2160a.f().v().b("Skipping failed audience ID", num4);
                                break;
                                break;
                            }
                            it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                            zK2 = true;
                            while (true) {
                                if (it8.hasNext()) {
                                    c0172j1 = (C0172j1) it8.next();
                                    if (Log.isLoggable(this.f2160a.f().C(), 2)) {
                                        C0310e1 c0310e1V4 = this.f2160a.f().v();
                                        if (c0172j1.M()) {
                                            numValueOf4 = Integer.valueOf(c0172j1.D());
                                        } else {
                                            numValueOf4 = null;
                                        }
                                        c0310e1V4.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.f2160a.D().f(c0172j1.H()));
                                        this.f2160a.f().v().b("Filter definition", this.f1885b.g0().F(c0172j1));
                                    }
                                    if (c0172j1.M() || c0172j1.D() > 256) {
                                        C0310e1 c0310e1W4 = this.f2160a.f().w();
                                        Object objZ4 = C0320g1.z(this.f2085d);
                                        if (c0172j1.M()) {
                                            numValueOf3 = Integer.valueOf(c0172j1.D());
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        c0310e1W4.c("Invalid property filter ID. appId, id", objZ4, String.valueOf(numValueOf3));
                                        this.f2086e.add(num4);
                                        mapEmptyMap2 = mapEmptyMap2;
                                    } else {
                                        v4Var = new v4(this, this.f2085d, iIntValue8, c0172j1);
                                        zK2 = v4Var.k(this.f2088g, this.f2089h, c0137e5, o(iIntValue8, c0172j1.D()));
                                        if (zK2) {
                                            n(num4).c(v4Var);
                                            mapEmptyMap2 = mapEmptyMap2;
                                        } else {
                                            this.f2086e.add(num4);
                                        }
                                    }
                                } else {
                                    mapEmptyMap2 = mapEmptyMap2;
                                }
                                if (!zK2) {
                                    this.f2086e.add(num4);
                                }
                                mapEmptyMap2 = mapEmptyMap2;
                            }
                        }
                        it7 = it7;
                        str23 = str15;
                        str5 = str14;
                    }
                }
                str17 = str5;
                arrayList4 = new ArrayList();
                Set<Integer> setKeySet4 = this.f2087f.keySet();
                setKeySet4.removeAll(this.f2086e);
                while (r2.hasNext()) {
                    int iIntValue9 = num5.intValue();
                    r4 r4Var4 = (r4) this.f2087f.get(num5);
                    AbstractC0066n.i(r4Var4);
                    com.google.android.gms.internal.measurement.G1 g1A4 = r4Var4.a(iIntValue9);
                    arrayList4.add(g1A4);
                    c0343lW4 = this.f1885b.W();
                    str18 = this.f2085d;
                    C0105a2 c0105a2G4 = g1A4.G();
                    c0343lW4.i();
                    c0343lW4.h();
                    AbstractC0066n.e(str18);
                    AbstractC0066n.i(c0105a2G4);
                    byte[] bArrJ4 = c0105a2G4.j();
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str18);
                    contentValues.put(str17, num5);
                    String str218 = str13;
                    contentValues.put(str218, bArrJ4);
                    if (c0343lW4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                        c0343lW4.f2160a.f().r().b("Failed to insert filter results (got -1). appId", C0320g1.z(str18));
                    }
                    str13 = str218;
                }
                return arrayList4;
            } catch (Throwable th9) {
                th = th9;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e24) {
            e = e24;
            str2 = "audience_id";
            str23 = "data";
            cursorQuery = null;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
    }
}
