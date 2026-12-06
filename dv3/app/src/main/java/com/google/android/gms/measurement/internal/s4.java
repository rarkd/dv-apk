package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.K1 f2476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f2477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0293b f2479d;

    /* synthetic */ s4(C0293b c0293b, V.E e2) {
        this.f2479d = c0293b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b A[Catch: all -> 0x009f, SQLiteException -> 0x00a1, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x00a1, blocks: (B:18:0x0085, B:20:0x008b, B:28:0x00a4, B:29:0x00b1, B:30:0x00c1, B:33:0x00ca), top: B:84:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v10, types: [long] */
    final com.google.android.gms.internal.measurement.K1 a(String str, com.google.android.gms.internal.measurement.K1 k1) {
        C0343l c0343lW;
        SQLiteException e2;
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        ?? LongValue;
        String strK = k1.K();
        List listL = k1.L();
        this.f2479d.f1885b.g0();
        Long l2 = (Long) d4.o(k1, "_eid");
        if (l2 != null) {
            if (strK.equals("_ep")) {
                AbstractC0066n.i(l2);
                this.f2479d.f1885b.g0();
                strK = (String) d4.o(k1, "_en");
                ?? r7 = 0;
                if (TextUtils.isEmpty(strK)) {
                    this.f2479d.f2160a.f().t().b("Extra parameter without an event name. eventId", l2);
                    return null;
                }
                if (this.f2476a == null || this.f2477b == null) {
                    c0343lW = this.f2479d.f1885b.W();
                    c0343lW.h();
                    c0343lW.i();
                    try {
                        try {
                            cursorRawQuery = c0343lW.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l2.toString()});
                            try {
                                if (!cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((com.google.android.gms.internal.measurement.K1) ((com.google.android.gms.internal.measurement.J1) d4.C(com.google.android.gms.internal.measurement.K1.H(), cursorRawQuery.getBlob(0))).m(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e3) {
                                        c0343lW.f2160a.f().r().d("Failed to merge main event. appId, eventId", C0320g1.z(str), l2, e3);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                                        this.f2479d.f2160a.f().t().c("Extra parameter without existing main event. eventName, eventId", strK, l2);
                                        return null;
                                    }
                                    this.f2476a = (com.google.android.gms.internal.measurement.K1) obj;
                                    this.f2478c = ((Long) pairCreate.second).longValue();
                                    this.f2479d.f1885b.g0();
                                    this.f2477b = (Long) d4.o(this.f2476a, "_eid");
                                } else {
                                    c0343lW.f2160a.f().v().a("Main event not found");
                                }
                            } catch (SQLiteException e4) {
                                e2 = e4;
                                c0343lW.f2160a.f().r().b("Error selecting main event", e2);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.f2479d.f2160a.f().t().c("Extra parameter without existing main event. eventName, eventId", strK, l2);
                                return null;
                            }
                        } catch (SQLiteException e5) {
                            e2 = e5;
                            cursorRawQuery = null;
                        } catch (Throwable th) {
                            th = th;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                        cursorRawQuery.close();
                        pairCreate = null;
                        if (pairCreate != null) {
                        }
                        this.f2479d.f2160a.f().t().c("Extra parameter without existing main event. eventName, eventId", strK, l2);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        r7 = LongValue;
                        if (r7 != 0) {
                            r7.close();
                        }
                        throw th;
                    }
                }
                LongValue = l2.longValue();
                if (LongValue != this.f2477b.longValue()) {
                    c0343lW = this.f2479d.f1885b.W();
                    c0343lW.h();
                    c0343lW.i();
                    cursorRawQuery = c0343lW.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l2.toString()});
                    if (!cursorRawQuery.moveToFirst()) {
                        pairCreate = Pair.create((com.google.android.gms.internal.measurement.K1) ((com.google.android.gms.internal.measurement.J1) d4.C(com.google.android.gms.internal.measurement.K1.H(), cursorRawQuery.getBlob(0))).m(), Long.valueOf(cursorRawQuery.getLong(1)));
                        cursorRawQuery.close();
                        if (pairCreate != null) {
                        }
                        this.f2479d.f2160a.f().t().c("Extra parameter without existing main event. eventName, eventId", strK, l2);
                        return null;
                    }
                    c0343lW.f2160a.f().v().a("Main event not found");
                    cursorRawQuery.close();
                    pairCreate = null;
                    if (pairCreate != null) {
                    }
                    this.f2479d.f2160a.f().t().c("Extra parameter without existing main event. eventName, eventId", strK, l2);
                    return null;
                }
                long j2 = this.f2478c - 1;
                this.f2478c = j2;
                if (j2 <= 0) {
                    C0343l c0343lW2 = this.f2479d.f1885b.W();
                    c0343lW2.h();
                    c0343lW2.f2160a.f().v().b("Clearing complex main event info. appId", str);
                    try {
                        c0343lW2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e6) {
                        c0343lW2.f2160a.f().r().b("Error clearing complex main event", e6);
                    }
                } else {
                    this.f2479d.f1885b.W().v(str, l2, this.f2478c, this.f2476a);
                }
                ArrayList arrayList = new ArrayList();
                for (com.google.android.gms.internal.measurement.O1 o1 : this.f2476a.L()) {
                    this.f2479d.f1885b.g0();
                    if (d4.n(k1, o1.J()) == null) {
                        arrayList.add(o1);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.f2479d.f2160a.f().t().b("No unique parameters in main event. eventName", strK);
                } else {
                    arrayList.addAll(listL);
                    listL = arrayList;
                }
            } else {
                this.f2477b = l2;
                this.f2476a = k1;
                this.f2479d.f1885b.g0();
                Object objO = d4.o(k1, "_epc");
                long jLongValue = ((Long) (objO != null ? objO : 0L)).longValue();
                this.f2478c = jLongValue;
                if (jLongValue <= 0) {
                    this.f2479d.f2160a.f().t().b("Complex event with zero extra param count. eventName", strK);
                } else {
                    this.f2479d.f1885b.W().v(str, (Long) AbstractC0066n.i(l2), this.f2478c, k1);
                }
            }
        }
        com.google.android.gms.internal.measurement.J1 j1 = (com.google.android.gms.internal.measurement.J1) k1.A();
        j1.z(strK);
        j1.x();
        j1.u(listL);
        return (com.google.android.gms.internal.measurement.K1) j1.m();
    }
}
