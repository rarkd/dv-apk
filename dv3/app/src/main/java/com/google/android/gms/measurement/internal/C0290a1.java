package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0290a1 extends AbstractC0404x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y0 f2076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2077d;

    C0290a1(K1 k1) {
        super(k1);
        Context contextD = this.f2160a.d();
        this.f2160a.z();
        this.f2076c = new Y0(this, contextD, "google_app_measurement_local.db");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f4 A[PHI: r8
  0x00f4: PHI (r8v3 android.database.sqlite.SQLiteDatabase) = (r8v2 android.database.sqlite.SQLiteDatabase), (r8v4 android.database.sqlite.SQLiteDatabase) binds: [B:60:0x00f2, B:76:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v9 */
    private final boolean x(int i2, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseO;
        ?? RawQuery;
        ?? r10;
        h();
        ?? r2 = 0;
        if (this.f2077d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i2));
        contentValues.put("entry", bArr);
        this.f2160a.z();
        int i3 = 0;
        int i4 = 5;
        for (int i5 = 5; i3 < i5; i5 = 5) {
            ?? r8 = 0;
             = 0;
            ?? r9 = 0;
            sQLiteDatabase = null;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseO = o();
                try {
                    if (sQLiteDatabaseO == null) {
                        this.f2077d = true;
                        return r2;
                    }
                    sQLiteDatabaseO.beginTransaction();
                    RawQuery = sQLiteDatabaseO.rawQuery("select count(1) from messages", null);
                    long j2 = 0;
                    if (RawQuery != 0) {
                        try {
                            if (RawQuery.moveToFirst()) {
                                j2 = RawQuery.getLong(r2);
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            r9 = RawQuery;
                            try {
                                SystemClock.sleep(i4);
                                i4 += 20;
                                if (r9 != 0) {
                                    r9.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                i3++;
                                r2 = 0;
                            } catch (Throwable th) {
                                th = th;
                                r8 = r9;
                                if (r8 != 0) {
                                    r8.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteFullException e2) {
                            e = e2;
                            sQLiteDatabase = sQLiteDatabaseO;
                            r10 = RawQuery;
                            this.f2160a.f().r().b("Error writing entry; local database full", e);
                            this.f2077d = true;
                            if (r10 != 0) {
                                r10.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i3++;
                            r2 = 0;
                        } catch (SQLiteException e3) {
                            e = e3;
                            sQLiteDatabase = sQLiteDatabaseO;
                            RawQuery = RawQuery;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabaseO = sQLiteDatabase;
                                    r8 = RawQuery;
                                    if (r8 != 0) {
                                        r8.close();
                                    }
                                    if (sQLiteDatabaseO != null) {
                                        sQLiteDatabaseO.close();
                                    }
                                    throw th;
                                }
                            }
                            this.f2160a.f().r().b("Error writing entry to local database", e);
                            this.f2077d = true;
                            if (RawQuery != 0) {
                                RawQuery.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i3++;
                            r2 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            r8 = RawQuery;
                            if (r8 != 0) {
                                r8.close();
                            }
                            if (sQLiteDatabaseO != null) {
                                sQLiteDatabaseO.close();
                            }
                            throw th;
                        }
                    }
                    if (j2 >= 100000) {
                        this.f2160a.f().r().a("Data loss, local db full");
                        long j3 = 100001 - j2;
                        long jDelete = sQLiteDatabaseO.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j3)});
                        if (jDelete != j3) {
                            this.f2160a.f().r().d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j3), Long.valueOf(jDelete), Long.valueOf(j3 - jDelete));
                        }
                    }
                    sQLiteDatabaseO.insertOrThrow("messages", null, contentValues);
                    sQLiteDatabaseO.setTransactionSuccessful();
                    sQLiteDatabaseO.endTransaction();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    sQLiteDatabaseO.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                } catch (SQLiteFullException e4) {
                    e = e4;
                    RawQuery = 0;
                } catch (SQLiteException e5) {
                    e = e5;
                    RawQuery = 0;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                sQLiteDatabaseO = null;
            } catch (SQLiteFullException e6) {
                e = e6;
                r10 = 0;
            } catch (SQLiteException e7) {
                e = e7;
                RawQuery = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseO = null;
                if (r8 != 0) {
                    r8.close();
                }
                if (sQLiteDatabaseO != null) {
                    sQLiteDatabaseO.close();
                }
                throw th;
            }
        }
        this.f2160a.f().v().a("Failed to write entry to local database");
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0404x1
    protected final boolean n() {
        return false;
    }

    final SQLiteDatabase o() {
        if (this.f2077d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f2076c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f2077d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x021a A[Catch: all -> 0x021e, TryCatch #31 {all -> 0x021e, blocks: (B:138:0x0214, B:140:0x021a, B:143:0x0220, B:159:0x024f, B:151:0x023c), top: B:187:0x0214 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0231  */
    /* JADX WARN: Code duplicated, block: B:154:0x0243  */
    /* JADX WARN: Code duplicated, block: B:156:0x0248 A[PHI: r9 r15
  0x0248: PHI (r9v3 int) = (r9v1 int), (r9v1 int), (r9v4 int) binds: [B:146:0x0234, B:162:0x0263, B:155:0x0246] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r15v7 android.database.sqlite.SQLiteDatabase) = 
  (r15v5 android.database.sqlite.SQLiteDatabase)
  (r15v6 android.database.sqlite.SQLiteDatabase)
  (r15v8 android.database.sqlite.SQLiteDatabase)
 binds: [B:146:0x0234, B:162:0x0263, B:155:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x0260  */
    /* JADX WARN: Code duplicated, block: B:166:0x026c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0271  */
    /* JADX WARN: Code duplicated, block: B:187:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0266 A[SYNTHETIC] */
    public final List p(int i2) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursorQuery2;
        long j2;
        String str;
        String[] strArr;
        e4 e4VarCreateFromParcel;
        C0303d c0303dCreateFromParcel;
        h();
        Cursor cursor = null;
        if (this.f2077d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!s()) {
            return arrayList;
        }
        int i3 = 5;
        for (int i4 = 0; i4 < 5; i4++) {
            try {
                SQLiteDatabase sQLiteDatabaseO = o();
                if (sQLiteDatabaseO == null) {
                    this.f2077d = true;
                    return null;
                }
                try {
                    sQLiteDatabaseO.beginTransaction();
                    try {
                        try {
                            cursorQuery2 = sQLiteDatabaseO.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                            try {
                                long j3 = -1;
                                if (cursorQuery2.moveToFirst()) {
                                    j2 = cursorQuery2.getLong(0);
                                    try {
                                        cursorQuery2.close();
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteFullException e2) {
                                        e = e2;
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        this.f2160a.f().r().b("Error reading entries from local database", e);
                                        this.f2077d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (sQLiteDatabase != null) {
                                            try {
                                                if (sQLiteDatabase.inTransaction()) {
                                                    sQLiteDatabase.endTransaction();
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        this.f2160a.f().r().b("Error reading entries from local database", e);
                                        this.f2077d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    cursorQuery2.close();
                                    j2 = -1;
                                }
                                if (j2 != -1) {
                                    str = "rowid<?";
                                    strArr = new String[]{String.valueOf(j2)};
                                } else {
                                    str = null;
                                    strArr = null;
                                }
                                cursorQuery = sQLiteDatabaseO.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        j3 = cursorQuery.getLong(0);
                                        int i5 = cursorQuery.getInt(1);
                                        byte[] blob = cursorQuery.getBlob(2);
                                        if (i5 == 0) {
                                            Parcel parcelObtain = Parcel.obtain();
                                            try {
                                                try {
                                                    parcelObtain.unmarshall(blob, 0, blob.length);
                                                    parcelObtain.setDataPosition(0);
                                                    C0392v c0392vCreateFromParcel = C0392v.CREATOR.createFromParcel(parcelObtain);
                                                    parcelObtain.recycle();
                                                    if (c0392vCreateFromParcel != null) {
                                                        arrayList.add(c0392vCreateFromParcel);
                                                    }
                                                } catch (G.b.a unused2) {
                                                    this.f2160a.f().r().a("Failed to load event from local database");
                                                    parcelObtain.recycle();
                                                }
                                            } catch (Throwable th3) {
                                                parcelObtain.recycle();
                                                throw th3;
                                            }
                                        } else if (i5 == 1) {
                                            Parcel parcelObtain2 = Parcel.obtain();
                                            try {
                                                try {
                                                    parcelObtain2.unmarshall(blob, 0, blob.length);
                                                    parcelObtain2.setDataPosition(0);
                                                    e4VarCreateFromParcel = e4.CREATOR.createFromParcel(parcelObtain2);
                                                    parcelObtain2.recycle();
                                                } catch (G.b.a unused3) {
                                                    this.f2160a.f().r().a("Failed to load user property from local database");
                                                    parcelObtain2.recycle();
                                                    e4VarCreateFromParcel = null;
                                                }
                                                if (e4VarCreateFromParcel != null) {
                                                    arrayList.add(e4VarCreateFromParcel);
                                                }
                                            } catch (Throwable th4) {
                                                parcelObtain2.recycle();
                                                throw th4;
                                            }
                                        } else if (i5 == 2) {
                                            Parcel parcelObtain3 = Parcel.obtain();
                                            try {
                                                try {
                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                    parcelObtain3.setDataPosition(0);
                                                    c0303dCreateFromParcel = C0303d.CREATOR.createFromParcel(parcelObtain3);
                                                    parcelObtain3.recycle();
                                                } catch (G.b.a unused4) {
                                                    this.f2160a.f().r().a("Failed to load conditional user property from local database");
                                                    parcelObtain3.recycle();
                                                    c0303dCreateFromParcel = null;
                                                }
                                                if (c0303dCreateFromParcel != null) {
                                                    arrayList.add(c0303dCreateFromParcel);
                                                }
                                            } catch (Throwable th5) {
                                                parcelObtain3.recycle();
                                                throw th5;
                                            }
                                        } else if (i5 == 3) {
                                            this.f2160a.f().w().a("Skipping app launch break");
                                        } else {
                                            this.f2160a.f().r().a("Unknown record type in local database");
                                        }
                                    } catch (SQLiteDatabaseLockedException unused5) {
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteFullException e4) {
                                        e = e4;
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        this.f2160a.f().r().b("Error reading entries from local database", e);
                                        this.f2077d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteException e5) {
                                        e = e5;
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (sQLiteDatabase != null) {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                        this.f2160a.f().r().b("Error reading entries from local database", e);
                                        this.f2077d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLiteDatabase2 = sQLiteDatabaseO;
                                        cursor = cursorQuery;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                }
                                sQLiteDatabase2 = sQLiteDatabaseO;
                                try {
                                    if (sQLiteDatabase2.delete("messages", "rowid <= ?", new String[]{Long.toString(j3)}) < arrayList.size()) {
                                        this.f2160a.f().r().a("Fewer entries removed from local database than expected");
                                    }
                                    sQLiteDatabase2.setTransactionSuccessful();
                                    sQLiteDatabase2.endTransaction();
                                    cursorQuery.close();
                                    sQLiteDatabase2.close();
                                    return arrayList;
                                } catch (SQLiteDatabaseLockedException unused6) {
                                    sQLiteDatabase = sQLiteDatabase2;
                                    SystemClock.sleep(i3);
                                    i3 += 20;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                } catch (SQLiteFullException e6) {
                                    e = e6;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    this.f2160a.f().r().b("Error reading entries from local database", e);
                                    this.f2077d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    this.f2160a.f().r().b("Error reading entries from local database", e);
                                    this.f2077d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    cursor = cursorQuery;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                sQLiteDatabase2 = sQLiteDatabaseO;
                                if (cursorQuery2 != null) {
                                    try {
                                        cursorQuery2.close();
                                    } catch (SQLiteDatabaseLockedException unused7) {
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteFullException e8) {
                                        e = e8;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        this.f2160a.f().r().b("Error reading entries from local database", e);
                                        this.f2077d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteException e9) {
                                        e = e9;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (sQLiteDatabase != null) {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                        this.f2160a.f().r().b("Error reading entries from local database", e);
                                        this.f2077d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            sQLiteDatabase2 = sQLiteDatabaseO;
                            cursorQuery2 = null;
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        sQLiteDatabase2 = sQLiteDatabaseO;
                    }
                } catch (SQLiteDatabaseLockedException unused8) {
                    sQLiteDatabase2 = sQLiteDatabaseO;
                } catch (SQLiteFullException e10) {
                    e = e10;
                    sQLiteDatabase2 = sQLiteDatabaseO;
                } catch (SQLiteException e11) {
                    e = e11;
                    sQLiteDatabase2 = sQLiteDatabaseO;
                } catch (Throwable th12) {
                    th = th12;
                    sQLiteDatabase2 = sQLiteDatabaseO;
                }
            } catch (SQLiteDatabaseLockedException unused9) {
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (SQLiteFullException e12) {
                e = e12;
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (SQLiteException e13) {
                e = e13;
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (Throwable th13) {
                th = th13;
                sQLiteDatabase = null;
            }
        }
        this.f2160a.f().w().a("Failed to read events from database in reasonable time");
        return null;
    }

    public final void q() {
        int iDelete;
        h();
        try {
            SQLiteDatabase sQLiteDatabaseO = o();
            if (sQLiteDatabaseO == null || (iDelete = sQLiteDatabaseO.delete("messages", null, null)) <= 0) {
                return;
            }
            this.f2160a.f().v().b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e2) {
            this.f2160a.f().r().b("Error resetting local analytics data. error", e2);
        }
    }

    public final boolean r() {
        return x(3, new byte[0]);
    }

    final boolean s() {
        Context contextD = this.f2160a.d();
        this.f2160a.z();
        return contextD.getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[PHI: r4
  0x0069: PHI (r4v4 int) = (r4v1 int), (r4v2 int), (r4v1 int) binds: [B:35:0x007c, B:32:0x0067, B:29:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean t() {
        h();
        if (!this.f2077d && s()) {
            int i2 = 5;
            for (int i3 = 0; i3 < 5; i3++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseO = o();
                            if (sQLiteDatabaseO == null) {
                                this.f2077d = true;
                                return false;
                            }
                            sQLiteDatabaseO.beginTransaction();
                            sQLiteDatabaseO.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                            sQLiteDatabaseO.setTransactionSuccessful();
                            sQLiteDatabaseO.endTransaction();
                            sQLiteDatabaseO.close();
                            return true;
                        } catch (SQLiteFullException e2) {
                            this.f2160a.f().r().b("Error deleting app launch break from local database", e2);
                            this.f2077d = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i2);
                        i2 += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteException e3) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    }
                    this.f2160a.f().r().b("Error deleting app launch break from local database", e3);
                    this.f2077d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.f2160a.f().w().a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final boolean u(C0303d c0303d) {
        byte[] bArrC0 = this.f2160a.N().c0(c0303d);
        if (bArrC0.length <= 131072) {
            return x(2, bArrC0);
        }
        this.f2160a.f().t().a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    public final boolean v(C0392v c0392v) {
        Parcel parcelObtain = Parcel.obtain();
        C0397w.a(c0392v, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return x(0, bArrMarshall);
        }
        this.f2160a.f().t().a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public final boolean w(e4 e4Var) {
        Parcel parcelObtain = Parcel.obtain();
        f4.a(e4Var, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return x(1, bArrMarshall);
        }
        this.f2160a.f().t().a("User property too long for local database. Sending directly to service");
        return false;
    }
}
