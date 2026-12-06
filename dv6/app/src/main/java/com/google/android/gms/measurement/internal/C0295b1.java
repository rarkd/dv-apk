package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0295b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final AtomicReference f2091b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final AtomicReference f2092c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final AtomicReference f2093d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V.g f2094a;

    public C0295b1(V.g gVar) {
        this.f2094a = gVar;
    }

    private static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        AbstractC0066n.i(strArr);
        AbstractC0066n.i(strArr2);
        AbstractC0066n.i(atomicReference);
        AbstractC0066n.a(strArr.length == strArr2.length);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            Object obj = strArr[i2];
            if (str == obj || str.equals(obj)) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i2];
                        if (str2 == null) {
                            str2 = strArr2[i2] + "(" + strArr[i2] + ")";
                            strArr3[i2] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String strB = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (strB != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strB);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected final String b(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        if (!this.f2094a.a()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(e(str));
            sb.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strA = a(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strA = a((Object[]) obj);
            } else {
                strA = obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb.append(strA);
        }
        sb.append("}]");
        return sb.toString();
    }

    protected final String c(C0392v c0392v) {
        String string;
        if (!this.f2094a.a()) {
            return c0392v.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(c0392v.f2527k);
        sb.append(",name=");
        sb.append(d(c0392v.f2525i));
        sb.append(",params=");
        C0382t c0382t = c0392v.f2526j;
        if (c0382t == null) {
            string = null;
        } else {
            string = !this.f2094a.a() ? c0382t.toString() : b(c0382t.h());
        }
        sb.append(string);
        return sb.toString();
    }

    protected final String d(String str) {
        if (str == null) {
            return null;
        }
        return !this.f2094a.a() ? str : g(str, V.q.f440c, V.q.f438a, f2091b);
    }

    protected final String e(String str) {
        if (str == null) {
            return null;
        }
        return !this.f2094a.a() ? str : g(str, V.r.f443b, V.r.f442a, f2092c);
    }

    protected final String f(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f2094a.a()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, V.s.f447b, V.s.f446a, f2093d);
        }
        return "experiment_id(" + str + ")";
    }
}
