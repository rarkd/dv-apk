package p020u;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p012m.i;
import p012m.j;
import p012m.p;
import p015p.e;
import p015p.f;

/* JADX INFO: loaded from: classes.dex */
public class M implements InterfaceC0445d, p021v.b, InterfaceC0444c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final p010k.b f4021n = p010k.b.b("proto");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final U f4022i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p022w.a f4023j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p022w.a f4024k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AbstractC0446e f4025l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y0.a f4026m;

    interface b {
        Object a(Object obj);
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f4027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f4028b;

        private c(String str, String str2) {
            this.f4027a = str;
            this.f4028b = str2;
        }
    }

    interface d {
        Object a();
    }

    M(p022w.a aVar, p022w.a aVar2, AbstractC0446e abstractC0446e, U u2, y0.a aVar3) {
        this.f4022i = u2;
        this.f4023j = aVar;
        this.f4024k = aVar2;
        this.f4025l = abstractC0446e;
        this.f4026m = aVar3;
    }

    private static byte[] A0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void B0(p015p.a.C0026a c0026a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0026a.a(p015p.d.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    private byte[] C0(long j2) {
        return (byte[]) G0(Q().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j2)}, null, null, "sequence_num"), new b() { // from class: u.B
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.r0((Cursor) obj);
            }
        });
    }

    private Object D0(d dVar, b bVar) {
        long jA = this.f4024k.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.f4024k.a() >= ((long) this.f4025l.b()) + jA) {
                    return bVar.a(e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static p010k.b E0(String str) {
        return str == null ? f4021n : p010k.b.b(str);
    }

    private static String F0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((AbstractC0452k) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object G0(Cursor cursor, b bVar) {
        try {
            return bVar.a(cursor);
        } finally {
            cursor.close();
        }
    }

    private p.c.b M(int i2) {
        p.c.b bVar = p.c.b.REASON_UNKNOWN;
        if (i2 == bVar.a()) {
            return bVar;
        }
        p.c.b bVar2 = p.c.b.MESSAGE_TOO_OLD;
        if (i2 == bVar2.a()) {
            return bVar2;
        }
        p.c.b bVar3 = p.c.b.CACHE_FULL;
        if (i2 == bVar3.a()) {
            return bVar3;
        }
        p.c.b bVar4 = p.c.b.PAYLOAD_TOO_BIG;
        if (i2 == bVar4.a()) {
            return bVar4;
        }
        p.c.b bVar5 = p.c.b.MAX_RETRIES_REACHED;
        if (i2 == bVar5.a()) {
            return bVar5;
        }
        p.c.b bVar6 = p.c.b.INVALID_PAYLOD;
        if (i2 == bVar6.a()) {
            return bVar6;
        }
        p.c.b bVar7 = p.c.b.SERVER_ERROR;
        if (i2 == bVar7.a()) {
            return bVar7;
        }
        p016q.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i2));
        return bVar;
    }

    private void N(final SQLiteDatabase sQLiteDatabase) {
        D0(new d() { // from class: u.l
            @Override // u.M.d
            public final Object a() {
                return M.b0(sQLiteDatabase);
            }
        }, new b() { // from class: u.w
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.c0((Throwable) obj);
            }
        });
    }

    private long O(SQLiteDatabase sQLiteDatabase, p pVar) {
        Long lV = V(sQLiteDatabase, pVar);
        if (lV != null) {
            return lV.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(p023x.a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private p015p.b R() {
        return p015p.b.b().b(e.c().b(P()).c(AbstractC0446e.f4060a.f()).a()).a();
    }

    private long S() {
        return Q().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long T() {
        return Q().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private f U() {
        final long jA = this.f4023j.a();
        return (f) W(new b() { // from class: u.C
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.g0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long V(SQLiteDatabase sQLiteDatabase, p pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(p023x.a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) G0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: u.x
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.h0((Cursor) obj);
            }
        });
    }

    private boolean X() {
        return S() * T() >= this.f4025l.f();
    }

    private List Y(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC0452k abstractC0452k = (AbstractC0452k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC0452k.c()))) {
                j.a aVarL = abstractC0452k.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC0452k.c()))) {
                    aVarL.c(cVar.f4027a, cVar.f4028b);
                }
                listIterator.set(AbstractC0452k.a(abstractC0452k.c(), abstractC0452k.d(), aVarL.d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Z(Cursor cursor) {
        while (cursor.moveToNext()) {
            f(cursor.getInt(0), p.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a0(long j2, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j2)};
        G0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: u.r
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4077a.Z((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c0(Throwable th) {
        throw new p021v.a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase d0(Throwable th) {
        throw new p021v.a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long e0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f f0(long j2, Cursor cursor) {
        cursor.moveToNext();
        return f.c().c(cursor.getLong(0)).b(j2).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f g0(final long j2, SQLiteDatabase sQLiteDatabase) {
        return (f) G0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: u.D
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.f0(j2, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long h0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean i0(p pVar, SQLiteDatabase sQLiteDatabase) {
        Long lV = V(sQLiteDatabase, pVar);
        return lV == null ? Boolean.FALSE : (Boolean) G0(Q().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lV.toString()}), new b() { // from class: u.t
            @Override // u.M.b
            public final Object a(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List j0(SQLiteDatabase sQLiteDatabase) {
        return (List) G0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: u.J
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.k0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List k0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(p.a().b(cursor.getString(1)).d(p023x.a.b(cursor.getInt(2))).c(A0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List l0(p pVar, SQLiteDatabase sQLiteDatabase) {
        List listY0 = y0(sQLiteDatabase, pVar, this.f4025l.d());
        for (p010k.d dVar : p010k.d.values()) {
            if (dVar != pVar.d()) {
                int iD = this.f4025l.d() - listY0.size();
                if (iD <= 0) {
                    break;
                }
                listY0.addAll(y0(sQLiteDatabase, pVar.f(dVar), iD));
            }
        }
        return Y(listY0, z0(sQLiteDatabase, listY0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p015p.a m0(Map map, p015p.a.C0026a c0026a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            p.c.b bVarM = M(cursor.getInt(1));
            long j2 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p015p.c.c().c(bVarM).b(j2).a());
        }
        B0(c0026a, map);
        c0026a.e(U());
        c0026a.d(R());
        c0026a.c((String) this.f4026m.get());
        return c0026a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p015p.a n0(String str, final Map map, final p015p.a.C0026a c0026a, SQLiteDatabase sQLiteDatabase) {
        return (p015p.a) G0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: u.A
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4008a.m0(map, c0026a, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o0(List list, p pVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j2 = cursor.getLong(0);
            boolean z2 = cursor.getInt(7) != 0;
            j.a aVarK = j.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z2) {
                aVarK.h(new i(E0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new i(E0(cursor.getString(4)), C0(j2)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC0452k.a(j2, pVar, aVarK.d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j2 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j2));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j2), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long q0(j jVar, p pVar, SQLiteDatabase sQLiteDatabase) {
        if (X()) {
            f(1L, p.c.b.CACHE_FULL, jVar.j());
            return -1L;
        }
        long jO = O(sQLiteDatabase, pVar);
        int iE = this.f4025l.e();
        byte[] bArrA = jVar.e().a();
        boolean z2 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jO));
        contentValues.put("transport_name", jVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(jVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(jVar.k()));
        contentValues.put("payload_encoding", jVar.e().b().a());
        contentValues.put("code", jVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z2));
        contentValues.put("payload", z2 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z2) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i2 = 1; i2 <= iCeil; i2++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i2 - 1) * iE, Math.min(i2 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i2));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : jVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] r0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            byte[] bArr2 = (byte[]) arrayList.get(i2);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s0(Cursor cursor) {
        while (cursor.moveToNext()) {
            f(cursor.getInt(0), p.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object t0(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        G0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: u.u
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4082a.s0((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean u0(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v0(String str, p.c.b bVar, long j2, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) G0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())}), new b() { // from class: u.y
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.u0((Cursor) obj);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j2 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.a()));
            contentValues.put("events_dropped_count", Long.valueOf(j2));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object w0(long j2, p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j2));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(p023x.a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(p023x.a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object x0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f4023j.a()).execute();
        return null;
    }

    private List y0(SQLiteDatabase sQLiteDatabase, final p pVar, int i2) {
        final ArrayList arrayList = new ArrayList();
        Long lV = V(sQLiteDatabase, pVar);
        if (lV == null) {
            return arrayList;
        }
        G0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lV.toString()}, null, null, null, String.valueOf(i2)), new b() { // from class: u.v
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4083a.o0(arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map z0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((AbstractC0452k) list.get(i2)).c());
            if (i2 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        G0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: u.z
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.p0(map, (Cursor) obj);
            }
        });
        return map;
    }

    long P() {
        return S() * T();
    }

    SQLiteDatabase Q() {
        final U u2 = this.f4022i;
        Objects.requireNonNull(u2);
        return (SQLiteDatabase) D0(new d() { // from class: u.E
            @Override // u.M.d
            public final Object a() {
                return u2.getWritableDatabase();
            }
        }, new b() { // from class: u.F
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.d0((Throwable) obj);
            }
        });
    }

    Object W(b bVar) {
        SQLiteDatabase sQLiteDatabaseQ = Q();
        sQLiteDatabaseQ.beginTransaction();
        try {
            Object objA = bVar.a(sQLiteDatabaseQ);
            sQLiteDatabaseQ.setTransactionSuccessful();
            return objA;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }

    @Override // p021v.b
    public Object a(v.b.a aVar) {
        SQLiteDatabase sQLiteDatabaseQ = Q();
        N(sQLiteDatabaseQ);
        try {
            Object objExecute = aVar.execute();
            sQLiteDatabaseQ.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }

    @Override // p020u.InterfaceC0445d
    public int b() {
        final long jA = this.f4023j.a() - this.f4025l.c();
        return ((Integer) W(new b() { // from class: u.I
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4014a.a0(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p020u.InterfaceC0445d
    public boolean c(final p pVar) {
        return ((Boolean) W(new b() { // from class: u.n
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4069a.i0(pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4022i.close();
    }

    @Override // p020u.InterfaceC0445d
    public void d(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            Q().compileStatement("DELETE FROM events WHERE _id in " + F0(iterable)).execute();
        }
    }

    @Override // p020u.InterfaceC0444c
    public void e() {
        W(new b() { // from class: u.p
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4073a.x0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p020u.InterfaceC0444c
    public void f(final long j2, final p.c.b bVar, final String str) {
        W(new b() { // from class: u.q
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.v0(str, bVar, j2, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p020u.InterfaceC0445d
    public void g(final p pVar, final long j2) {
        W(new b() { // from class: u.o
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.w0(j2, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p020u.InterfaceC0444c
    public p015p.a h() {
        final p015p.a.C0026a c0026aE = p015p.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p015p.a) W(new b() { // from class: u.s
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4078a.n0(str, map, c0026aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p020u.InterfaceC0445d
    public void i(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + F0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            W(new b() { // from class: u.K
                @Override // u.M.b
                public final Object a(Object obj) {
                    return this.f4016a.t0(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p020u.InterfaceC0445d
    public AbstractC0452k j(final p pVar, final j jVar) {
        p016q.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), jVar.j(), pVar.b());
        long jLongValue = ((Long) W(new b() { // from class: u.m
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4066a.q0(jVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC0452k.a(jLongValue, pVar, jVar);
    }

    @Override // p020u.InterfaceC0445d
    public long k(p pVar) {
        return ((Long) G0(Q().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(p023x.a.a(pVar.d()))}), new b() { // from class: u.H
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.e0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p020u.InterfaceC0445d
    public Iterable l(final p pVar) {
        return (Iterable) W(new b() { // from class: u.L
            @Override // u.M.b
            public final Object a(Object obj) {
                return this.f4019a.l0(pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p020u.InterfaceC0445d
    public Iterable m() {
        return (Iterable) W(new b() { // from class: u.G
            @Override // u.M.b
            public final Object a(Object obj) {
                return M.j0((SQLiteDatabase) obj);
            }
        });
    }
}
