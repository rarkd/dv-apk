package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
abstract class B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f986a;

    static {
        char[] cArr = new char[80];
        f986a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(InterfaceC0286z4 interfaceC0286z4, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(interfaceC0286z4, sb, 0);
        return sb.toString();
    }

    static void b(StringBuilder sb, int i2, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i2, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i2, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i2, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(O4.a(AbstractC0278y3.v((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0278y3) {
            sb.append(": \"");
            sb.append(O4.a((AbstractC0278y3) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof V3) {
            sb.append(" {");
            d((V3) obj, sb, i2 + 2);
            sb.append("\n");
            c(i2, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i2 + 2;
        b(sb, i4, "key", entry.getKey());
        b(sb, i4, "value", entry.getValue());
        sb.append("\n");
        c(i2, sb);
        sb.append("}");
    }

    private static void c(int i2, StringBuilder sb) {
        while (i2 > 0) {
            int i3 = 80;
            if (i2 <= 80) {
                i3 = i2;
            }
            sb.append(f986a, 0, i3);
            i2 -= i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    private static void d(InterfaceC0286z4 interfaceC0286z4, StringBuilder sb, int i2) {
        int i3;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC0286z4.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i3 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i3);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                b(sb, i2, strSubstring.substring(0, strSubstring.length() - 4), V3.r(method2, interfaceC0286z4, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb, i2, strSubstring.substring(0, strSubstring.length() - 3), V3.r(method, interfaceC0286z4, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objR = V3.r(method4, interfaceC0286z4, new Object[0]);
                    if (method5 == null) {
                        if (objR instanceof Boolean) {
                            if (((Boolean) objR).booleanValue()) {
                                b(sb, i2, strSubstring, objR);
                            }
                        } else if (objR instanceof Integer) {
                            if (((Integer) objR).intValue() != 0) {
                                b(sb, i2, strSubstring, objR);
                            }
                        } else if (objR instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objR).floatValue()) != 0) {
                                b(sb, i2, strSubstring, objR);
                            }
                        } else if (!(objR instanceof Double)) {
                            if (objR instanceof String) {
                                zEquals = objR.equals("");
                            } else if (objR instanceof AbstractC0278y3) {
                                zEquals = objR.equals(AbstractC0278y3.f1634j);
                            } else if (objR instanceof InterfaceC0286z4) {
                                if (objR != ((InterfaceC0286z4) objR).b()) {
                                    b(sb, i2, strSubstring, objR);
                                }
                            } else if (!(objR instanceof Enum) || ((Enum) objR).ordinal() != 0) {
                                b(sb, i2, strSubstring, objR);
                            }
                            if (!zEquals) {
                                b(sb, i2, strSubstring, objR);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objR).doubleValue()) != 0) {
                            b(sb, i2, strSubstring, objR);
                        }
                    } else if (((Boolean) V3.r(method5, interfaceC0286z4, new Object[0])).booleanValue()) {
                        b(sb, i2, strSubstring, objR);
                    }
                }
            }
            i3 = 3;
        }
        R4 r4 = ((V3) interfaceC0286z4).zzc;
        if (r4 != null) {
            r4.i(sb, i2);
        }
    }
}
