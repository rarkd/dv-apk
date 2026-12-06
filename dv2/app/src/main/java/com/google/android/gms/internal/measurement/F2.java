package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class F2 implements C2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static F2 f1039c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f1041b;

    private F2() {
        this.f1040a = null;
        this.f1041b = null;
    }

    static F2 b(Context context) {
        F2 f2;
        synchronized (F2.class) {
            try {
                if (f1039c == null) {
                    f1039c = p003d.e.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new F2(context) : new F2();
                }
                f2 = f1039c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2;
    }

    static synchronized void e() {
        Context context;
        try {
            F2 f2 = f1039c;
            if (f2 != null && (context = f2.f1040a) != null && f2.f1041b != null) {
                context.getContentResolver().unregisterContentObserver(f1039c.f1041b);
            }
            f1039c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f1040a;
        if (context != null && !AbstractC0249u2.a(context)) {
            try {
                return (String) A2.a(new B2() { // from class: com.google.android.gms.internal.measurement.D2
                    @Override // com.google.android.gms.internal.measurement.B2
                    public final Object a() {
                        return this.f1015a.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e2) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e2);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return AbstractC0242t2.a(this.f1040a.getContentResolver(), str, null);
    }

    private F2(Context context) {
        this.f1040a = context;
        E2 e2 = new E2(this, null);
        this.f1041b = e2;
        context.getContentResolver().registerContentObserver(AbstractC0242t2.f1564a, true, e2);
    }
}
