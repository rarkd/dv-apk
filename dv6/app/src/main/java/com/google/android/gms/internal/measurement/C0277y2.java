package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0277y2 implements C2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f1625h = new p000a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f1626i = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f1627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f1628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f1629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentObserver f1630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f1631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Map f1632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f1633g;

    private C0277y2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C0270x2 c0270x2 = new C0270x2(this, null);
        this.f1630d = c0270x2;
        this.f1631e = new Object();
        this.f1633g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f1627a = contentResolver;
        this.f1628b = uri;
        this.f1629c = runnable;
        contentResolver.registerContentObserver(uri, false, c0270x2);
    }

    public static C0277y2 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C0277y2 c0277y2;
        synchronized (C0277y2.class) {
            Map map = f1625h;
            c0277y2 = (C0277y2) map.get(uri);
            if (c0277y2 == null) {
                try {
                    C0277y2 c0277y3 = new C0277y2(contentResolver, uri, runnable);
                    try {
                        map.put(uri, c0277y3);
                    } catch (SecurityException unused) {
                    }
                    c0277y2 = c0277y3;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c0277y2;
    }

    static synchronized void e() {
        try {
            for (C0277y2 c0277y2 : f1625h.values()) {
                c0277y2.f1627a.unregisterContentObserver(c0277y2.f1630d);
            }
            f1625h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) c().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map c() {
        ?? r1;
        Map map;
        Map map2 = this.f1632f;
        ?? r2 = map2;
        if (map2 == null) {
            synchronized (this.f1631e) {
                Map map3 = this.f1632f;
                r1 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) A2.a(new B2() { // from class: com.google.android.gms.internal.measurement.w2
                                @Override // com.google.android.gms.internal.measurement.B2
                                public final Object a() {
                                    return this.f1610a.d();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.f1632f = map;
                        AllowThreadDiskReads = map;
                        r1 = AllowThreadDiskReads;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            r2 = r1;
        }
        return r2 != 0 ? r2 : Collections.emptyMap();
    }

    final /* synthetic */ Map d() {
        Cursor cursorQuery = this.f1627a.query(this.f1628b, f1626i, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new p000a.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void f() {
        synchronized (this.f1631e) {
            this.f1632f = null;
            this.f1629c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f1633g.iterator();
                if (it.hasNext()) {
                    p012m.b.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
