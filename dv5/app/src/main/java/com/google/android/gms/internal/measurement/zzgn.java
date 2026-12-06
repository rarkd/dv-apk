package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgn implements zzgp {
    @Override // com.google.android.gms.internal.measurement.zzgp
    public final String zza(ContentResolver contentResolver, String str) throws zzgo {
        Cursor cursorQuery = contentResolver.query(zzgh.zza, null, null, new String[]{str}, null);
        try {
            if (cursorQuery == null) {
                throw new zzgo("Failed to connect to GservicesProvider");
            }
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(1);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return string;
            }
            if (cursorQuery == null) {
                return null;
            }
            cursorQuery.close();
            return null;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgp
    public final <T extends Map<String, String>> T zza(ContentResolver contentResolver, String[] strArr, zzgm<T> zzgmVar) throws zzgo {
        Cursor cursorQuery = contentResolver.query(zzgh.zzb, null, null, strArr, null);
        try {
            if (cursorQuery == null) {
                throw new zzgo("Failed to connect to GservicesProvider");
            }
            T t = (T) zzgmVar.zza(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                t.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return t;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
