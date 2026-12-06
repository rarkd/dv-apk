package V;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: renamed from: V.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0079b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0079b f431b = new C0079b(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f432a;

    public C0079b(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(EnumC0078a.class);
        this.f432a = enumMap;
        enumMap.put(EnumC0078a.AD_STORAGE, bool);
        enumMap.put(EnumC0078a.ANALYTICS_STORAGE, bool2);
    }

    public static C0079b a(Bundle bundle) {
        if (bundle == null) {
            return f431b;
        }
        EnumMap enumMap = new EnumMap(EnumC0078a.class);
        for (EnumC0078a enumC0078a : EnumC0078a.values()) {
            enumMap.put(enumC0078a, n(bundle.getString(enumC0078a.f430i)));
        }
        return new C0079b(enumMap);
    }

    public static C0079b b(String str) {
        EnumMap enumMap = new EnumMap(EnumC0078a.class);
        if (str != null) {
            int i2 = 0;
            while (true) {
                EnumC0078a[] enumC0078aArr = EnumC0078a.f428l;
                int length = enumC0078aArr.length;
                if (i2 >= 2) {
                    break;
                }
                EnumC0078a enumC0078a = enumC0078aArr[i2];
                int i3 = i2 + 2;
                if (i3 < str.length()) {
                    char cCharAt = str.charAt(i3);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(enumC0078a, bool);
                }
                i2++;
            }
        }
        return new C0079b(enumMap);
    }

    public static String g(Bundle bundle) {
        String string;
        for (EnumC0078a enumC0078a : EnumC0078a.values()) {
            if (bundle.containsKey(enumC0078a.f430i) && (string = bundle.getString(enumC0078a.f430i)) != null && n(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean j(int i2, int i3) {
        return i2 <= i3;
    }

    static final int m(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    private static Boolean n(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final C0079b c(C0079b c0079b) {
        EnumMap enumMap = new EnumMap(EnumC0078a.class);
        for (EnumC0078a enumC0078a : EnumC0078a.values()) {
            Boolean boolValueOf = (Boolean) this.f432a.get(enumC0078a);
            Boolean bool = (Boolean) c0079b.f432a.get(enumC0078a);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(enumC0078a, boolValueOf);
        }
        return new C0079b(enumMap);
    }

    public final C0079b d(C0079b c0079b) {
        EnumMap enumMap = new EnumMap(EnumC0078a.class);
        for (EnumC0078a enumC0078a : EnumC0078a.values()) {
            Boolean bool = (Boolean) this.f432a.get(enumC0078a);
            if (bool == null) {
                bool = (Boolean) c0079b.f432a.get(enumC0078a);
            }
            enumMap.put(enumC0078a, bool);
        }
        return new C0079b(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.f432a.get(EnumC0078a.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0079b)) {
            return false;
        }
        C0079b c0079b = (C0079b) obj;
        for (EnumC0078a enumC0078a : EnumC0078a.values()) {
            if (m((Boolean) this.f432a.get(enumC0078a)) != m((Boolean) c0079b.f432a.get(enumC0078a))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.f432a.get(EnumC0078a.ANALYTICS_STORAGE);
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("G1");
        EnumC0078a[] enumC0078aArr = EnumC0078a.f428l;
        int length = enumC0078aArr.length;
        for (int i2 = 0; i2 < 2; i2++) {
            Boolean bool = (Boolean) this.f432a.get(enumC0078aArr[i2]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.f432a.values().iterator();
        int iM = 17;
        while (it.hasNext()) {
            iM = (iM * 31) + m((Boolean) it.next());
        }
        return iM;
    }

    public final boolean i(EnumC0078a enumC0078a) {
        Boolean bool = (Boolean) this.f432a.get(enumC0078a);
        return bool == null || bool.booleanValue();
    }

    public final boolean k(C0079b c0079b) {
        return l(c0079b, (EnumC0078a[]) this.f432a.keySet().toArray(new EnumC0078a[0]));
    }

    public final boolean l(C0079b c0079b, EnumC0078a... enumC0078aArr) {
        for (EnumC0078a enumC0078a : enumC0078aArr) {
            Boolean bool = (Boolean) this.f432a.get(enumC0078a);
            Boolean bool2 = (Boolean) c0079b.f432a.get(enumC0078a);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: ");
        EnumC0078a[] enumC0078aArrValues = EnumC0078a.values();
        int length = enumC0078aArrValues.length;
        for (int i2 = 0; i2 < length; i2++) {
            EnumC0078a enumC0078a = enumC0078aArrValues[i2];
            if (i2 != 0) {
                sb.append(", ");
            }
            sb.append(enumC0078a.name());
            sb.append("=");
            Boolean bool = (Boolean) this.f432a.get(enumC0078a);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public C0079b(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(EnumC0078a.class);
        this.f432a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
