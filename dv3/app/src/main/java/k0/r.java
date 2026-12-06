package k0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f2947a;

    public r(Context context, String str) {
        this.f2947a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    private synchronized void a() {
        try {
            long j2 = this.f2947a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f2947a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f2947a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f2947a.edit().putStringSet(key, hashSet).putLong("fire-count", j2 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized String d(long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j2).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j2));
    }

    private synchronized String e(String str) {
        for (Map.Entry<String, ?> entry : this.f2947a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    private synchronized void h(String str) {
        try {
            String strE = e(str);
            if (strE == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f2947a.getStringSet(strE, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f2947a.edit().remove(strE).commit();
            } else {
                this.f2947a.edit().putStringSet(strE, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void b() {
        try {
            SharedPreferences.Editor editorEdit = this.f2947a.edit();
            for (Map.Entry<String, ?> entry : this.f2947a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    editorEdit.remove(entry.getKey());
                }
            }
            editorEdit.remove("fire-count");
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized List c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f2947a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    arrayList.add(s.a(entry.getKey(), new ArrayList((Set) entry.getValue())));
                }
            }
            l(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    synchronized boolean f(long j2, long j3) {
        return d(j2).equals(d(j3));
    }

    synchronized void g() {
        String strD = d(System.currentTimeMillis());
        this.f2947a.edit().putString("last-used-date", strD).commit();
        h(strD);
    }

    synchronized boolean i(long j2) {
        return j("fire-global", j2);
    }

    synchronized boolean j(String str, long j2) {
        if (!this.f2947a.contains(str)) {
            this.f2947a.edit().putLong(str, j2).commit();
            return true;
        }
        if (f(this.f2947a.getLong(str, -1L), j2)) {
            return false;
        }
        this.f2947a.edit().putLong(str, j2).commit();
        return true;
    }

    synchronized void k(long j2, String str) {
        try {
            String strD = d(j2);
            if (this.f2947a.getString("last-used-date", "").equals(strD)) {
                return;
            }
            long j3 = this.f2947a.getLong("fire-count", 0L);
            if (j3 + 1 == 30) {
                a();
                j3 = this.f2947a.getLong("fire-count", 0L);
            }
            HashSet hashSet = new HashSet(this.f2947a.getStringSet(str, new HashSet()));
            hashSet.add(strD);
            this.f2947a.edit().putStringSet(str, hashSet).putLong("fire-count", j3 + 1).putString("last-used-date", strD).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void l(long j2) {
        this.f2947a.edit().putLong("fire-global", j2).commit();
    }
}
