package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0242t2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static HashMap f1569f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f1574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f1575l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f1564a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f1565b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f1566c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f1567d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f1568e = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HashMap f1570g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final HashMap f1571h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final HashMap f1572i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashMap f1573j = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String[] f1576m = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (AbstractC0242t2.class) {
            try {
                String str3 = null;
                if (f1569f == null) {
                    f1568e.set(false);
                    f1569f = new HashMap();
                    f1574k = new Object();
                    f1575l = false;
                    contentResolver.registerContentObserver(f1564a, true, new C0228r2(null));
                } else if (f1568e.getAndSet(false)) {
                    f1569f.clear();
                    f1570g.clear();
                    f1571h.clear();
                    f1572i.clear();
                    f1573j.clear();
                    f1574k = new Object();
                    f1575l = false;
                }
                Object obj = f1574k;
                if (f1569f.containsKey(str)) {
                    String str4 = (String) f1569f.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                int length = f1576m.length;
                Cursor cursorQuery = contentResolver.query(f1564a, null, null, new String[]{str}, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst()) {
                        c(obj, str, null);
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    c(obj, str, string);
                    return string != null ? string : null;
                } finally {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(Object obj, String str, String str2) {
        synchronized (AbstractC0242t2.class) {
            try {
                if (obj == f1574k) {
                    f1569f.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
