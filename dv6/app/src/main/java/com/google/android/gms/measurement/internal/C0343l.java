package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0104a1;
import com.google.android.gms.internal.measurement.C0112b1;
import com.google.android.gms.internal.measurement.C0120c1;
import com.google.android.gms.internal.measurement.C0165i1;
import com.google.android.gms.internal.measurement.C0172j1;
import com.google.android.gms.internal.measurement.C0252u5;
import com.google.android.gms.internal.measurement.g6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0343l extends R3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f2276f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f2277g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f2278h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f2279i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f2280j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f2281k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f2282l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f2283m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0338k f2284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N3 f2285e;

    C0343l(b4 b4Var) {
        super(b4Var);
        this.f2285e = new N3(this.f2160a.a());
        this.f2160a.z();
        this.f2284d = new C0338k(this, this.f2160a.d(), "google_app_measurement.db");
    }

    static final void H(ContentValues contentValues, String str, Object obj) {
        AbstractC0066n.e("value");
        AbstractC0066n.i(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                this.f2160a.f().r().c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    private final long K(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e2) {
                this.f2160a.f().r().c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0079: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:122), block:B:27:0x0079 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void G(String str, long j2, long j3, Z3 z3) throws Throwable {
        ?? IsEmpty;
        Cursor cursor;
        Cursor cursorRawQuery;
        String string;
        String str2;
        String[] strArr;
        AbstractC0066n.i(z3);
        h();
        i();
        Cursor cursor2 = null;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                IsEmpty = TextUtils.isEmpty(null);
                try {
                    if (IsEmpty != 0) {
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j3 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j3 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        } else {
                            string = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                        }
                    }
                    Cursor cursor3 = cursorRawQuery;
                    String str3 = string;
                    try {
                        Cursor cursorQuery = sQLiteDatabaseP.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, str3}, null, null, "rowid", "2");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                this.f2160a.f().r().b("Raw event metadata record is missing. appId", C0320g1.z(string2));
                                cursorQuery.close();
                                return;
                            }
                            try {
                                com.google.android.gms.internal.measurement.V1 v1 = (com.google.android.gms.internal.measurement.V1) ((com.google.android.gms.internal.measurement.U1) d4.C(com.google.android.gms.internal.measurement.V1.O1(), cursorQuery.getBlob(0))).m();
                                if (cursorQuery.moveToNext()) {
                                    this.f2160a.f().w().b("Get multiple raw event metadata records, expected one. appId", C0320g1.z(string2));
                                }
                                cursorQuery.close();
                                AbstractC0066n.i(v1);
                                z3.f2066a = v1;
                                if (j3 != -1) {
                                    str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    strArr = new String[]{string2, str3, String.valueOf(j3)};
                                } else {
                                    str2 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr = new String[]{string2, str3};
                                }
                                Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr, null, null, "rowid", null);
                                if (!cursorQuery2.moveToFirst()) {
                                    this.f2160a.f().w().b("Raw event data disappeared while in transaction. appId", C0320g1.z(string2));
                                    cursorQuery2.close();
                                    return;
                                }
                                do {
                                    long j4 = cursorQuery2.getLong(0);
                                    try {
                                        com.google.android.gms.internal.measurement.J1 j1 = (com.google.android.gms.internal.measurement.J1) d4.C(com.google.android.gms.internal.measurement.K1.H(), cursorQuery2.getBlob(3));
                                        j1.z(cursorQuery2.getString(1));
                                        j1.D(cursorQuery2.getLong(2));
                                        if (!z3.a(j4, (com.google.android.gms.internal.measurement.K1) j1.m())) {
                                            cursorQuery2.close();
                                            return;
                                        }
                                    } catch (IOException e2) {
                                        this.f2160a.f().r().c("Data loss. Failed to merge raw event. appId", C0320g1.z(string2), e2);
                                    }
                                } while (cursorQuery2.moveToNext());
                                cursorQuery2.close();
                            } catch (IOException e3) {
                                this.f2160a.f().r().c("Data loss. Failed to merge raw event metadata. appId", C0320g1.z(string2), e3);
                                cursorQuery.close();
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            IsEmpty = cursorQuery;
                            this.f2160a.f().r().c("Data loss. Error selecting raw event. appId", C0320g1.z(string2), e);
                            if (IsEmpty != 0) {
                                IsEmpty.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor2 = cursorQuery;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        IsEmpty = cursor3;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor3;
                    }
                } catch (SQLiteException e6) {
                    e = e6;
                }
            } catch (SQLiteException e7) {
                e = e7;
                IsEmpty = 0;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            cursor2 = cursor;
        }
    }

    public final int J(String str, String str2) {
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            this.f2160a.f().r().d("Error deleting conditional property", C0320g1.z(str), this.f2160a.D().f(str2), e2);
            return 0;
        }
    }

    protected final long L(String str, String str2) {
        AbstractC0066n.e(str);
        AbstractC0066n.e("first_open_count");
        h();
        i();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jK = K("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jK == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.f2160a.f().r().c("Failed to insert column (got -1). appId", C0320g1.z(str), "first_open_count");
                        return -1L;
                    }
                    jK = 0;
                    this.f2160a.f().r().d("Error inserting column. appId", C0320g1.z(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jK));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        this.f2160a.f().r().c("Failed to update column (got 0). appId", C0320g1.z(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jK;
                } catch (SQLiteException e2) {
                    e = e2;
                    j2 = jK;
                }
            } finally {
                sQLiteDatabaseP.endTransaction();
            }
        } catch (SQLiteException e3) {
            e = e3;
        }
    }

    public final long M() {
        return K("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long N() {
        return K("select max(timestamp) from raw_events", null, 0L);
    }

    public final long O(String str) {
        AbstractC0066n.e(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    final SQLiteDatabase P() {
        h();
        try {
            return this.f2284d.getWritableDatabase();
        } catch (SQLiteException e2) {
            this.f2160a.f().w().b("Error opening database", e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00bf: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:192), block:B:38:0x00bf */
    public final Bundle Q(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = P().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        this.f2160a.f().v().a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.K1 k1 = (com.google.android.gms.internal.measurement.K1) ((com.google.android.gms.internal.measurement.J1) d4.C(com.google.android.gms.internal.measurement.K1.H(), cursorRawQuery.getBlob(0))).m();
                        this.f1885b.g0();
                        List<com.google.android.gms.internal.measurement.O1> listL = k1.L();
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.O1 o1 : listL) {
                            String strJ = o1.J();
                            if (o1.W()) {
                                bundle.putDouble(strJ, o1.D());
                            } else if (o1.X()) {
                                bundle.putFloat(strJ, o1.E());
                            } else if (o1.a0()) {
                                bundle.putString(strJ, o1.K());
                            } else if (o1.Y()) {
                                bundle.putLong(strJ, o1.G());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e2) {
                        this.f2160a.f().r().c("Failed to retrieve default event parameters. appId", C0320g1.z(str), e2);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    this.f2160a.f().r().b("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e4) {
                e = e4;
                cursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01ff  */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x01de: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:479), block:B:44:0x01de */
    public final C0356n2 R(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        AbstractC0066n.e(str);
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    C0356n2 c0356n2 = new C0356n2(this.f1885b.c0(), str);
                    c0356n2.h(cursorQuery.getString(0));
                    c0356n2.w(cursorQuery.getString(1));
                    c0356n2.F(cursorQuery.getString(2));
                    c0356n2.B(cursorQuery.getLong(3));
                    c0356n2.C(cursorQuery.getLong(4));
                    c0356n2.z(cursorQuery.getLong(5));
                    c0356n2.j(cursorQuery.getString(6));
                    c0356n2.i(cursorQuery.getString(7));
                    c0356n2.x(cursorQuery.getLong(8));
                    c0356n2.s(cursorQuery.getLong(9));
                    c0356n2.D(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    c0356n2.r(cursorQuery.getLong(11));
                    c0356n2.p(cursorQuery.getLong(12));
                    c0356n2.o(cursorQuery.getLong(13));
                    c0356n2.m(cursorQuery.getLong(14));
                    c0356n2.l(cursorQuery.getLong(15));
                    c0356n2.u(cursorQuery.getLong(16));
                    c0356n2.k(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    c0356n2.v(cursorQuery.getString(18));
                    c0356n2.n(cursorQuery.getLong(19));
                    c0356n2.q(cursorQuery.getLong(20));
                    c0356n2.y(cursorQuery.getString(21));
                    c0356n2.g(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                    c0356n2.f(cursorQuery.getString(24));
                    c0356n2.t(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        c0356n2.G(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    g6.c();
                    if (this.f2160a.z().B(null, V0.f1979n0) && this.f2160a.z().B(str, V0.f1983p0)) {
                        c0356n2.H(cursorQuery.getString(28));
                    }
                    c0356n2.d();
                    if (cursorQuery.moveToNext()) {
                        this.f2160a.f().r().b("Got multiple records for app, expected one. appId", C0320g1.z(str));
                    }
                    cursorQuery.close();
                    return c0356n2;
                } catch (SQLiteException e2) {
                    e = e2;
                    this.f2160a.f().r().c("Error querying app. appId", C0320g1.z(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final C0303d S(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    Object objY = Y(cursorQuery, 1);
                    boolean z2 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    d4 d4VarG0 = this.f1885b.g0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<C0392v> creator = C0392v.CREATOR;
                    C0303d c0303d = new C0303d(str, str3, new e4(str2, cursorQuery.getLong(8), objY, str3), cursorQuery.getLong(6), z2, string2, (C0392v) d4VarG0.z(blob, creator), j2, (C0392v) this.f1885b.g0().z(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (C0392v) this.f1885b.g0().z(cursorQuery.getBlob(10), creator));
                    if (cursorQuery.moveToNext()) {
                        this.f2160a.f().r().c("Got multiple records for conditional property, expected one", C0320g1.z(str), this.f2160a.D().f(str2));
                    }
                    cursorQuery.close();
                    return c0303d;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                }
            } catch (SQLiteException e2) {
                e = e2;
                this.f2160a.f().r().d("Error querying conditional property", C0320g1.z(str), this.f2160a.D().f(str2), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        th = th;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final C0333j T(long j2, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return U(j2, str, 1L, false, false, z4, false, z6);
    }

    public final C0333j U(long j2, String str, long j3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        AbstractC0066n.e(str);
        h();
        i();
        String[] strArr = {str};
        C0333j c0333j = new C0333j();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    this.f2160a.f().w().b("Not updating daily counts, app is not known. appId", C0320g1.z(str));
                    cursorQuery.close();
                    return c0333j;
                }
                if (cursorQuery.getLong(0) == j2) {
                    c0333j.f2237b = cursorQuery.getLong(1);
                    c0333j.f2236a = cursorQuery.getLong(2);
                    c0333j.f2238c = cursorQuery.getLong(3);
                    c0333j.f2239d = cursorQuery.getLong(4);
                    c0333j.f2240e = cursorQuery.getLong(5);
                }
                if (z2) {
                    c0333j.f2237b += j3;
                }
                if (z3) {
                    c0333j.f2236a += j3;
                }
                if (z4) {
                    c0333j.f2238c += j3;
                }
                if (z5) {
                    c0333j.f2239d += j3;
                }
                if (z6) {
                    c0333j.f2240e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(c0333j.f2236a));
                contentValues.put("daily_events_count", Long.valueOf(c0333j.f2237b));
                contentValues.put("daily_conversions_count", Long.valueOf(c0333j.f2238c));
                contentValues.put("daily_error_events_count", Long.valueOf(c0333j.f2239d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(c0333j.f2240e));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return c0333j;
            } catch (SQLiteException e2) {
                this.f2160a.f().r().c("Error updating daily counts. appId", C0320g1.z(str), e2);
                if (0 != 0) {
                    cursor.close();
                }
                return c0333j;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    public final r V(String str, String str2) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        h();
        i();
        AbstractWindowedCursor abstractWindowedCursor = 0;
        try {
            try {
                cursorQuery = P().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    r rVar = new r(str, str2, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        this.f2160a.f().r().b("Got multiple records for event aggregates, expected one. appId", C0320g1.z(str));
                    }
                    cursorQuery.close();
                    return rVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    this.f2160a.f().r().d("Error querying events. appId", C0320g1.z(str), this.f2160a.D().d(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                if (abstractWindowedCursor != 0) {
                    abstractWindowedCursor.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            abstractWindowedCursor = "current_bundle_count";
            if (abstractWindowedCursor != 0) {
                abstractWindowedCursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0073: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:116), block:B:24:0x0073 */
    public final g4 X(String str, String str2) {
        SQLiteException e2;
        Cursor cursorQuery;
        Cursor cursor;
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objY = Y(cursorQuery, 1);
                    if (objY == null) {
                        cursorQuery.close();
                        return null;
                    }
                    g4 g4Var = new g4(str, cursorQuery.getString(2), str2, j2, objY);
                    if (cursorQuery.moveToNext()) {
                        this.f2160a.f().r().b("Got multiple records for user property, expected one. appId", C0320g1.z(str));
                    }
                    cursorQuery.close();
                    return g4Var;
                } catch (SQLiteException e3) {
                    e2 = e3;
                    this.f2160a.f().r().d("Error querying user property. appId", C0320g1.z(str), this.f2160a.D().f(str2), e2);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e4) {
                e2 = e4;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    final Object Y(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            this.f2160a.f().r().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            this.f2160a.f().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.f2160a.f().r().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final String Z() throws Throwable {
        SQLiteException e2;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseP = P();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e3) {
                    e2 = e3;
                    this.f2160a.f().r().b("Database error getting next bundle app id", e2);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e4) {
                e2 = e4;
                cursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            r1 = sQLiteDatabaseP;
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    public final List a0(String str, String str2, String str3) {
        AbstractC0066n.e(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List b0(String str, String[] strArr) {
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.f2160a.z();
                cursorQuery = P().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    int size = arrayList.size();
                    this.f2160a.z();
                    if (size >= 1000) {
                        C0310e1 c0310e1R = this.f2160a.f().r();
                        this.f2160a.z();
                        c0310e1R.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = Y(cursorQuery, 3);
                    boolean z2 = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    d4 d4VarG0 = this.f1885b.g0();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<C0392v> creator = C0392v.CREATOR;
                    C0392v c0392v = (C0392v) d4VarG0.z(blob, creator);
                    arrayList.add(new C0303d(string, string2, new e4(string3, cursorQuery.getLong(10), objY, string2), cursorQuery.getLong(8), z2, string4, c0392v, j2, (C0392v) this.f1885b.g0().z(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (C0392v) this.f1885b.g0().z(cursorQuery.getBlob(12), creator)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e2) {
                this.f2160a.f().r().b("Error querying conditional user property value", e2);
                List listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final List c0(String str) {
        AbstractC0066n.e(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.f2160a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objY = Y(cursorQuery, 3);
                    if (objY == null) {
                        this.f2160a.f().r().b("Read invalid user property value, ignoring it. appId", C0320g1.z(str));
                    } else {
                        arrayList.add(new g4(str, str2, string, j2, objY));
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e2) {
                this.f2160a.f().r().c("Error querying user properties. appId", C0320g1.z(str), e2);
                List listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    public final List d0(String str, String str2, String str3) {
        String string;
        AbstractC0066n.e(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                try {
                    arrayList2.add(str);
                    StringBuilder sb = new StringBuilder("app_id=?");
                    if (TextUtils.isEmpty(str2)) {
                        string = str2;
                    } else {
                        string = str2;
                        try {
                            arrayList2.add(string);
                            sb.append(" and origin=?");
                        } catch (SQLiteException e2) {
                            e = e2;
                            this.f2160a.f().r().d("(2)Error querying user properties", C0320g1.z(str), string, e);
                            List listEmptyList = Collections.emptyList();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return listEmptyList;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        arrayList2.add(str3 + "*");
                        sb.append(" and name glob ?");
                    }
                    String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                    String string2 = sb.toString();
                    this.f2160a.z();
                    cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string2, strArr, null, null, "rowid", "1001");
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    do {
                        int size = arrayList.size();
                        this.f2160a.z();
                        if (size >= 1000) {
                            C0310e1 c0310e1R = this.f2160a.f().r();
                            this.f2160a.z();
                            c0310e1R.b("Read more than the max allowed user properties, ignoring excess", 1000);
                            break;
                        }
                        String string3 = cursorQuery.getString(0);
                        long j2 = cursorQuery.getLong(1);
                        Object objY = Y(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objY == null) {
                            this.f2160a.f().r().d("(2)Read invalid user property value, ignoring it", C0320g1.z(str), string, str3);
                        } else {
                            arrayList.add(new g4(str, string, string3, j2, objY));
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e3) {
                    e = e3;
                    string = str2;
                    this.f2160a.f().r().d("(2)Error querying user properties", C0320g1.z(str), string, e);
                    List listEmptyList2 = Collections.emptyList();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return listEmptyList2;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
        }
    }

    public final void e0() {
        i();
        P().beginTransaction();
    }

    public final void f0() {
        i();
        P().endTransaction();
    }

    final void g0(List list) {
        h();
        i();
        AbstractC0066n.i(list);
        AbstractC0066n.k(list.size());
        if (u()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.f2160a.f().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e2) {
                this.f2160a.f().r().b("Error incrementing retry count. error", e2);
            }
        }
    }

    final void h0() {
        h();
        i();
        if (u()) {
            long jA = this.f1885b.e0().f2569e.a();
            long jB = this.f2160a.a().b();
            long jAbs = Math.abs(jB - jA);
            this.f2160a.z();
            if (jAbs > ((Long) V0.f2000z.a(null)).longValue()) {
                this.f1885b.e0().f2569e.b(jB);
                h();
                i();
                if (u()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    String strValueOf = String.valueOf(this.f2160a.a().a());
                    this.f2160a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(C0323h.i())});
                    if (iDelete > 0) {
                        this.f2160a.f().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    public final void m(String str, String str2) {
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            this.f2160a.f().r().d("Error deleting user property. appId", C0320g1.z(str), this.f2160a.D().f(str2), e2);
        }
    }

    final void n(String str, List list) {
        Iterator it;
        boolean z2;
        String str2 = "app_id=? and audience_id=?";
        AbstractC0066n.i(list);
        int i2 = 0;
        while (i2 < list.size()) {
            com.google.android.gms.internal.measurement.X0 x1 = (com.google.android.gms.internal.measurement.X0) ((com.google.android.gms.internal.measurement.Y0) list.get(i2)).A();
            if (x1.r() != 0) {
                int i3 = 0;
                while (i3 < x1.r()) {
                    com.google.android.gms.internal.measurement.Z0 z0 = (com.google.android.gms.internal.measurement.Z0) x1.v(i3).A();
                    com.google.android.gms.internal.measurement.Z0 z1 = (com.google.android.gms.internal.measurement.Z0) z0.clone();
                    String strB = V.q.b(z0.v());
                    if (strB != null) {
                        z1.s(strB);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i4 = 0;
                    while (i4 < z0.r()) {
                        C0120c1 c0120c1U = z0.u(i4);
                        com.google.android.gms.internal.measurement.Z0 z3 = z0;
                        String str3 = str2;
                        String strA = V.x.a(c0120c1U.H(), V.r.f442a, V.r.f443b);
                        if (strA != null) {
                            C0112b1 c0112b1 = (C0112b1) c0120c1U.A();
                            c0112b1.r(strA);
                            z1.t(i4, (C0120c1) c0112b1.m());
                            z2 = true;
                        }
                        i4++;
                        z0 = z3;
                        str2 = str3;
                    }
                    String str4 = str2;
                    if (z2) {
                        x1.t(i3, z1);
                        list.set(i2, (com.google.android.gms.internal.measurement.Y0) x1.m());
                    }
                    i3++;
                    str2 = str4;
                }
            }
            String str5 = str2;
            if (x1.s() != 0) {
                for (int i5 = 0; i5 < x1.s(); i5++) {
                    C0172j1 c0172j1W = x1.w(i5);
                    String strA2 = V.x.a(c0172j1W.H(), V.s.f446a, V.s.f447b);
                    if (strA2 != null) {
                        C0165i1 c0165i1 = (C0165i1) c0172j1W.A();
                        c0165i1.r(strA2);
                        x1.u(i5, c0165i1);
                        list.set(i2, (com.google.android.gms.internal.measurement.Y0) x1.m());
                    }
                }
            }
            i2++;
            str2 = str5;
        }
        String str6 = str2;
        i();
        h();
        AbstractC0066n.e(str);
        AbstractC0066n.i(list);
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            i();
            h();
            AbstractC0066n.e(str);
            SQLiteDatabase sQLiteDatabaseP2 = P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                com.google.android.gms.internal.measurement.Y0 y1 = (com.google.android.gms.internal.measurement.Y0) it2.next();
                i();
                h();
                AbstractC0066n.e(str);
                AbstractC0066n.i(y1);
                if (y1.N()) {
                    int iD = y1.D();
                    Iterator it3 = y1.J().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!((C0104a1) it3.next()).R()) {
                                this.f2160a.f().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", C0320g1.z(str), Integer.valueOf(iD));
                                break;
                            }
                        } else {
                            Iterator it4 = y1.K().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = y1.J().iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            it = it2;
                                            Iterator it6 = y1.K().iterator();
                                            while (it6.hasNext()) {
                                                C0172j1 c0172j1 = (C0172j1) it6.next();
                                                i();
                                                h();
                                                AbstractC0066n.e(str);
                                                AbstractC0066n.i(c0172j1);
                                                if (c0172j1.H().isEmpty()) {
                                                    this.f2160a.f().w().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", C0320g1.z(str), Integer.valueOf(iD), String.valueOf(c0172j1.M() ? Integer.valueOf(c0172j1.D()) : null));
                                                } else {
                                                    byte[] bArrJ = c0172j1.j();
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put("app_id", str);
                                                    contentValues.put("audience_id", Integer.valueOf(iD));
                                                    contentValues.put("filter_id", c0172j1.M() ? Integer.valueOf(c0172j1.D()) : null);
                                                    Iterator it7 = it6;
                                                    contentValues.put("property_name", c0172j1.H());
                                                    contentValues.put("session_scoped", c0172j1.N() ? Boolean.valueOf(c0172j1.L()) : null);
                                                    contentValues.put("data", bArrJ);
                                                    try {
                                                        if (P().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                            this.f2160a.f().r().b("Failed to insert property filter (got -1). appId", C0320g1.z(str));
                                                        } else {
                                                            it6 = it7;
                                                        }
                                                    } catch (SQLiteException e2) {
                                                        this.f2160a.f().r().c("Error storing property filter. appId", C0320g1.z(str), e2);
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        C0104a1 c0104a1 = (C0104a1) it5.next();
                                        i();
                                        h();
                                        AbstractC0066n.e(str);
                                        AbstractC0066n.i(c0104a1);
                                        if (!c0104a1.J().isEmpty()) {
                                            byte[] bArrJ2 = c0104a1.j();
                                            it = it2;
                                            ContentValues contentValues2 = new ContentValues();
                                            contentValues2.put("app_id", str);
                                            contentValues2.put("audience_id", Integer.valueOf(iD));
                                            contentValues2.put("filter_id", c0104a1.R() ? Integer.valueOf(c0104a1.E()) : null);
                                            contentValues2.put("event_name", c0104a1.J());
                                            contentValues2.put("session_scoped", c0104a1.S() ? Boolean.valueOf(c0104a1.P()) : null);
                                            contentValues2.put("data", bArrJ2);
                                            try {
                                                if (P().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                    this.f2160a.f().r().b("Failed to insert event filter (got -1). appId", C0320g1.z(str));
                                                }
                                                it2 = it;
                                            } catch (SQLiteException e3) {
                                                this.f2160a.f().r().c("Error storing event filter. appId", C0320g1.z(str), e3);
                                                i();
                                                h();
                                                AbstractC0066n.e(str);
                                                SQLiteDatabase sQLiteDatabaseP3 = P();
                                                String str7 = str6;
                                                sQLiteDatabaseP3.delete("property_filters", str7, new String[]{str, String.valueOf(iD)});
                                                sQLiteDatabaseP3.delete("event_filters", str7, new String[]{str, String.valueOf(iD)});
                                                str6 = str7;
                                                it2 = it;
                                                break;
                                            }
                                        } else {
                                            this.f2160a.f().w().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", C0320g1.z(str), Integer.valueOf(iD), String.valueOf(c0104a1.R() ? Integer.valueOf(c0104a1.E()) : null));
                                            it = it2;
                                        }
                                        i();
                                        h();
                                        AbstractC0066n.e(str);
                                        SQLiteDatabase sQLiteDatabaseP4 = P();
                                        String str8 = str6;
                                        sQLiteDatabaseP4.delete("property_filters", str8, new String[]{str, String.valueOf(iD)});
                                        sQLiteDatabaseP4.delete("event_filters", str8, new String[]{str, String.valueOf(iD)});
                                        str6 = str8;
                                        break;
                                    }
                                    it2 = it;
                                    break;
                                }
                                if (!((C0172j1) it4.next()).M()) {
                                    this.f2160a.f().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", C0320g1.z(str), Integer.valueOf(iD));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    this.f2160a.f().w().b("Audience with no ID. appId", C0320g1.z(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                com.google.android.gms.internal.measurement.Y0 y2 = (com.google.android.gms.internal.measurement.Y0) it8.next();
                arrayList.add(y2.N() ? Integer.valueOf(y2.D()) : null);
            }
            AbstractC0066n.e(str);
            i();
            h();
            SQLiteDatabase sQLiteDatabaseP5 = P();
            try {
                long jI = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int i6 = 0;
                int iMax = Math.max(0, Math.min(2000, this.f2160a.z().o(str, V0.f1932G)));
                if (jI > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            String strJoin = TextUtils.join(",", arrayList2);
                            StringBuilder sb = new StringBuilder();
                            sb.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb.append("(" + strJoin + ")");
                            sb.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseP5.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e4) {
                this.f2160a.f().r().c("Database error querying filters. appId", C0320g1.z(str), e4);
            }
            sQLiteDatabaseP.setTransactionSuccessful();
            sQLiteDatabaseP.endTransaction();
        } catch (Throwable th) {
            sQLiteDatabaseP.endTransaction();
            throw th;
        }
    }

    public final void o() {
        i();
        P().setTransactionSuccessful();
    }

    public final void p(C0356n2 c0356n2) {
        AbstractC0066n.i(c0356n2);
        h();
        i();
        String strD0 = c0356n2.d0();
        AbstractC0066n.i(strD0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD0);
        contentValues.put("app_instance_id", c0356n2.e0());
        contentValues.put("gmp_app_id", c0356n2.i0());
        contentValues.put("resettable_device_id_hash", c0356n2.a());
        contentValues.put("last_bundle_index", Long.valueOf(c0356n2.Y()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c0356n2.Z()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c0356n2.X()));
        contentValues.put("app_version", c0356n2.g0());
        contentValues.put("app_store", c0356n2.f0());
        contentValues.put("gmp_version", Long.valueOf(c0356n2.W()));
        contentValues.put("dev_cert_hash", Long.valueOf(c0356n2.T()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c0356n2.J()));
        contentValues.put("day", Long.valueOf(c0356n2.S()));
        contentValues.put("daily_public_events_count", Long.valueOf(c0356n2.Q()));
        contentValues.put("daily_events_count", Long.valueOf(c0356n2.P()));
        contentValues.put("daily_conversions_count", Long.valueOf(c0356n2.N()));
        contentValues.put("config_fetched_time", Long.valueOf(c0356n2.M()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(c0356n2.V()));
        contentValues.put("app_version_int", Long.valueOf(c0356n2.L()));
        contentValues.put("firebase_instance_id", c0356n2.h0());
        contentValues.put("daily_error_events_count", Long.valueOf(c0356n2.O()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(c0356n2.R()));
        contentValues.put("health_monitor_sample", c0356n2.j0());
        c0356n2.A();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c0356n2.I()));
        contentValues.put("admob_app_id", c0356n2.b0());
        contentValues.put("dynamite_version", Long.valueOf(c0356n2.U()));
        contentValues.put("session_stitching_token", c0356n2.b());
        List listC = c0356n2.c();
        if (listC != null) {
            if (listC.isEmpty()) {
                this.f2160a.f().w().b("Safelisted events should not be an empty list. appId", strD0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listC));
            }
        }
        C0252u5.c();
        if (this.f2160a.z().B(null, V0.f1973k0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strD0}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.f2160a.f().r().b("Failed to insert/update app (got -1). appId", C0320g1.z(strD0));
            }
        } catch (SQLiteException e2) {
            this.f2160a.f().r().c("Error storing app. appId", C0320g1.z(strD0), e2);
        }
    }

    public final void q(r rVar) {
        AbstractC0066n.i(rVar);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", rVar.f2436a);
        contentValues.put("name", rVar.f2437b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f2438c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f2439d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f2441f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f2442g));
        contentValues.put("last_bundled_day", rVar.f2443h);
        contentValues.put("last_sampled_complex_event_id", rVar.f2444i);
        contentValues.put("last_sampling_rate", rVar.f2445j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f2440e));
        Boolean bool = rVar.f2446k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.f2160a.f().r().b("Failed to insert/update event aggregates (got -1). appId", C0320g1.z(rVar.f2436a));
            }
        } catch (SQLiteException e2) {
            this.f2160a.f().r().c("Error storing event aggregates. appId", C0320g1.z(rVar.f2436a), e2);
        }
    }

    public final boolean r() {
        return I("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean s() {
        return I("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean t() {
        return I("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    protected final boolean u() {
        Context contextD = this.f2160a.d();
        this.f2160a.z();
        return contextD.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean v(String str, Long l2, long j2, com.google.android.gms.internal.measurement.K1 k1) {
        h();
        i();
        AbstractC0066n.i(k1);
        AbstractC0066n.e(str);
        AbstractC0066n.i(l2);
        byte[] bArrJ = k1.j();
        this.f2160a.f().v().c("Saving complex main event, appId, data size", this.f2160a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrJ);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.f2160a.f().r().b("Failed to insert complex main event (got -1). appId", C0320g1.z(str));
            return false;
        } catch (SQLiteException e2) {
            this.f2160a.f().r().c("Error storing complex main event. appId", C0320g1.z(str), e2);
            return false;
        }
    }

    public final boolean w(C0303d c0303d) {
        AbstractC0066n.i(c0303d);
        h();
        i();
        String str = c0303d.f2142i;
        AbstractC0066n.i(str);
        if (X(str, c0303d.f2144k.f2173j) == null) {
            long jI = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f2160a.z();
            if (jI >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", c0303d.f2143j);
        contentValues.put("name", c0303d.f2144k.f2173j);
        H(contentValues, "value", AbstractC0066n.i(c0303d.f2144k.d()));
        contentValues.put("active", Boolean.valueOf(c0303d.f2146m));
        contentValues.put("trigger_event_name", c0303d.f2147n);
        contentValues.put("trigger_timeout", Long.valueOf(c0303d.f2149p));
        contentValues.put("timed_out_event", this.f2160a.N().c0(c0303d.f2148o));
        contentValues.put("creation_timestamp", Long.valueOf(c0303d.f2145l));
        contentValues.put("triggered_event", this.f2160a.N().c0(c0303d.f2150q));
        contentValues.put("triggered_timestamp", Long.valueOf(c0303d.f2144k.f2174k));
        contentValues.put("time_to_live", Long.valueOf(c0303d.f2151r));
        contentValues.put("expired_event", this.f2160a.N().c0(c0303d.f2152s));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            this.f2160a.f().r().b("Failed to insert/update conditional user property (got -1)", C0320g1.z(str));
            return true;
        } catch (SQLiteException e2) {
            this.f2160a.f().r().c("Error storing conditional user property", C0320g1.z(str), e2);
            return true;
        }
    }

    public final boolean x(g4 g4Var) {
        AbstractC0066n.i(g4Var);
        h();
        i();
        if (X(g4Var.f2201a, g4Var.f2203c) == null) {
            if (j4.X(g4Var.f2203c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{g4Var.f2201a}) >= this.f2160a.z().p(g4Var.f2201a, V0.f1933H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(g4Var.f2203c)) {
                long jI = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{g4Var.f2201a, g4Var.f2202b});
                this.f2160a.z();
                if (jI >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", g4Var.f2201a);
        contentValues.put("origin", g4Var.f2202b);
        contentValues.put("name", g4Var.f2203c);
        contentValues.put("set_timestamp", Long.valueOf(g4Var.f2204d));
        H(contentValues, "value", g4Var.f2205e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.f2160a.f().r().b("Failed to insert/update user property (got -1). appId", C0320g1.z(g4Var.f2201a));
            return true;
        } catch (SQLiteException e2) {
            this.f2160a.f().r().c("Error storing user property. appId", C0320g1.z(g4Var.f2201a), e2);
            return true;
        }
    }
}
