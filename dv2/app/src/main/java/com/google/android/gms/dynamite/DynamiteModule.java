package com.google.android.gms.dynamite;

import C.C0047k;
import F.AbstractC0065m;
import F.AbstractC0066n;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f958h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f959i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f960j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f961k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Boolean f962l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static m f967q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static n f968r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f969a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ThreadLocal f963m = new ThreadLocal();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadLocal f964n = new com.google.android.gms.dynamite.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final b.a f965o = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f952b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f953c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f954d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f955e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f956f = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f957g = new i();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f966p = new j();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    public static class a extends Exception {
        /* synthetic */ a(String str, N.f fVar) {
            super(str);
        }

        /* synthetic */ a(String str, Throwable th, N.f fVar) {
            super(str, th);
        }
    }

    public interface b {

        public interface a {
            int a(Context context, String str);

            int b(Context context, String str, boolean z2);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        public static class C0008b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f970a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f971b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f972c = 0;
        }

        C0008b a(Context context, String str, a aVar);
    }

    private DynamiteModule(Context context) {
        AbstractC0066n.i(context);
        this.f969a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC0065m.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int b(Context context, String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f3 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TRY_ENTER, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01fc A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0205 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0210 A[Catch: all -> 0x020e, TRY_ENTER, TryCatch #6 {, blocks: (B:31:0x00a4, B:33:0x00aa, B:34:0x00ac, B:112:0x0210, B:113:0x0218), top: B:156:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x028d A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0023, B:7:0x006d, B:14:0x007b, B:17:0x0081, B:28:0x009f, B:116:0x021b, B:117:0x0226, B:120:0x0229, B:121:0x022a, B:122:0x0232, B:139:0x028d, B:140:0x02a4, B:123:0x0233, B:125:0x0251, B:127:0x0262, B:137:0x0284, B:138:0x028c, B:141:0x02a5, B:142:0x02d5), top: B:152:0x0023, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0081 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0023, B:7:0x006d, B:14:0x007b, B:17:0x0081, B:28:0x009f, B:116:0x021b, B:117:0x0226, B:120:0x0229, B:121:0x022a, B:122:0x0232, B:139:0x028d, B:140:0x02a4, B:123:0x0233, B:125:0x0251, B:127:0x0262, B:137:0x0284, B:138:0x028c, B:141:0x02a5, B:142:0x02d5), top: B:152:0x0023, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa A[Catch: all -> 0x020e, TryCatch #6 {, blocks: (B:31:0x00a4, B:33:0x00aa, B:34:0x00ac, B:112:0x0210, B:113:0x0218), top: B:156:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00af A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TRY_ENTER, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TRY_ENTER, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0156 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0162 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0186 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x018d A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0195 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a4 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01af A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01bf A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4 A[Catch: all -> 0x0114, a -> 0x0117, RemoteException -> 0x011a, TRY_LEAVE, TryCatch #7 {RemoteException -> 0x011a, a -> 0x0117, all -> 0x0114, blocks: (B:30:0x00a3, B:36:0x00af, B:38:0x00b6, B:39:0x00d6, B:43:0x00dc, B:45:0x00e4, B:47:0x00e8, B:48:0x00f5, B:55:0x0100, B:63:0x0130, B:65:0x0138, B:67:0x0141, B:68:0x0149, B:62:0x011d, B:71:0x014c, B:72:0x014d, B:73:0x0155, B:74:0x0156, B:75:0x015e, B:78:0x0161, B:79:0x0162, B:81:0x0186, B:83:0x018d, B:85:0x0195, B:91:0x01ce, B:93:0x01d4, B:104:0x01f3, B:105:0x01fb, B:86:0x01a4, B:87:0x01ac, B:89:0x01af, B:90:0x01bf, B:106:0x01fc, B:107:0x0204, B:108:0x0205, B:109:0x020d, B:115:0x021a), top: B:159:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x028d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00b6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0162, please report this as an issue */
    public static DynamiteModule d(Context context, b bVar, String str) {
        int i2;
        Boolean bool;
        m mVarK;
        int iF;
        M.a aVarN;
        Object objF;
        DynamiteModule dynamiteModule;
        k kVar;
        Cursor cursor;
        n nVar;
        k kVar2;
        boolean z2;
        M.a aVarF;
        Cursor cursor2;
        ThreadLocal threadLocal = f963m;
        k kVar3 = (k) threadLocal.get();
        k kVar4 = new k(null);
        threadLocal.set(kVar4);
        ThreadLocal threadLocal2 = f964n;
        Long l2 = (Long) threadLocal2.get();
        long jLongValue = l2.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            b.C0008b c0008bA = bVar.a(context, str, f965o);
            Log.i("DynamiteModule", "Considering local module " + str + ":" + c0008bA.f970a + " and remote module " + str + ":" + c0008bA.f971b);
            int i3 = c0008bA.f972c;
            if (i3 != 0) {
                if (i3 != -1) {
                    if (i3 == 1 || c0008bA.f971b != 0) {
                        if (i3 == -1) {
                            DynamiteModule dynamiteModuleG = g(context, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l2);
                            }
                            cursor2 = kVar4.f973a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(kVar3);
                            return dynamiteModuleG;
                        }
                        if (i3 == 1) {
                            throw new a("VersionPolicy returned invalid code:" + i3, null);
                        }
                        try {
                            i2 = c0008bA.f971b;
                            try {
                                synchronized (DynamiteModule.class) {
                                    if (j(context)) {
                                        throw new a("Remote loading disabled", null);
                                    }
                                    bool = f958h;
                                }
                                if (bool != null) {
                                    throw new a("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                    synchronized (DynamiteModule.class) {
                                        nVar = f968r;
                                    }
                                    if (nVar != null) {
                                        throw new a("DynamiteLoaderV2 was not cached.", null);
                                    }
                                    kVar2 = (k) threadLocal.get();
                                    if (kVar2 != null || kVar2.f973a == null) {
                                        throw new a("No result cursor", null);
                                    }
                                    Context applicationContext = context.getApplicationContext();
                                    Cursor cursor3 = kVar2.f973a;
                                    M.b.L(null);
                                    synchronized (DynamiteModule.class) {
                                        z2 = f961k >= 2;
                                    }
                                    if (z2) {
                                        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                        aVarF = nVar.L(M.b.L(applicationContext), str, i2, M.b.L(cursor3));
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                        aVarF = nVar.f(M.b.L(applicationContext), str, i2, M.b.L(cursor3));
                                    }
                                    Context context2 = (Context) M.b.f(aVarF);
                                    if (context2 == null) {
                                        throw new a("Failed to get module context", null);
                                    }
                                    dynamiteModule = new DynamiteModule(context2);
                                } else {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                    mVarK = k(context);
                                    if (mVarK != null) {
                                        throw new a("Failed to create IDynamiteLoader.", null);
                                    }
                                    iF = mVarK.f();
                                    if (iF >= 3) {
                                        kVar = (k) threadLocal.get();
                                        if (kVar != null) {
                                            throw new a("No cached result cursor holder", null);
                                        }
                                        aVarN = mVarK.O(M.b.L(context), str, i2, M.b.L(kVar.f973a));
                                    } else if (iF == 2) {
                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                        aVarN = mVarK.P(M.b.L(context), str, i2);
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                        aVarN = mVarK.N(M.b.L(context), str, i2);
                                    }
                                    objF = M.b.f(aVarN);
                                    if (objF != null) {
                                        throw new a("Failed to load remote module.", null);
                                    }
                                    dynamiteModule = new DynamiteModule((Context) objF);
                                }
                                if (jLongValue == 0) {
                                    threadLocal2.remove();
                                } else {
                                    threadLocal2.set(l2);
                                }
                                cursor = kVar4.f973a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                threadLocal.set(kVar3);
                                return dynamiteModule;
                            } catch (RemoteException e2) {
                                throw new a("Failed to load remote module.", e2, null);
                            } catch (a e3) {
                                throw e3;
                            } catch (Throwable th) {
                                J.f.a(context, th);
                                throw new a("Failed to load remote module.", th, null);
                            }
                        } catch (a e4) {
                            Log.w("DynamiteModule", "Failed to load remote module: " + e4.getMessage());
                            int i4 = c0008bA.f970a;
                            if (i4 == 0 || bVar.a(context, str, new l(i4, 0)).f972c != -1) {
                                throw new a("Remote load failed. No local fallback found.", e4, null);
                            }
                            DynamiteModule dynamiteModuleG2 = g(context, str);
                            if (jLongValue == 0) {
                                f964n.remove();
                            } else {
                                f964n.set(l2);
                            }
                            Cursor cursor4 = kVar4.f973a;
                            if (cursor4 != null) {
                                cursor4.close();
                            }
                            f963m.set(kVar3);
                            return dynamiteModuleG2;
                        }
                    }
                } else if (c0008bA.f970a != 0) {
                    i3 = -1;
                    if (i3 == 1) {
                    }
                    if (i3 == -1) {
                        DynamiteModule dynamiteModuleG3 = g(context, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(l2);
                        }
                        cursor2 = kVar4.f973a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(kVar3);
                        return dynamiteModuleG3;
                    }
                    if (i3 == 1) {
                        throw new a("VersionPolicy returned invalid code:" + i3, null);
                    }
                    i2 = c0008bA.f971b;
                    synchronized (DynamiteModule.class) {
                        if (j(context)) {
                            throw new a("Remote loading disabled", null);
                        }
                        bool = f958h;
                        if (bool != null) {
                            throw new a("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                            synchronized (DynamiteModule.class) {
                                nVar = f968r;
                                if (nVar != null) {
                                    throw new a("DynamiteLoaderV2 was not cached.", null);
                                }
                                kVar2 = (k) threadLocal.get();
                                if (kVar2 != null) {
                                }
                                throw new a("No result cursor", null);
                            }
                        }
                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                        mVarK = k(context);
                        if (mVarK != null) {
                            throw new a("Failed to create IDynamiteLoader.", null);
                        }
                        iF = mVarK.f();
                        if (iF >= 3) {
                            kVar = (k) threadLocal.get();
                            if (kVar != null) {
                                throw new a("No cached result cursor holder", null);
                            }
                            aVarN = mVarK.O(M.b.L(context), str, i2, M.b.L(kVar.f973a));
                        } else if (iF == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            aVarN = mVarK.P(M.b.L(context), str, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            aVarN = mVarK.N(M.b.L(context), str, i2);
                        }
                        objF = M.b.f(aVarN);
                        if (objF != null) {
                            throw new a("Failed to load remote module.", null);
                        }
                        dynamiteModule = new DynamiteModule((Context) objF);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(l2);
                        }
                        cursor = kVar4.f973a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(kVar3);
                        return dynamiteModule;
                    }
                }
            }
            throw new a("No acceptable module " + str + " found. Local version is " + c0008bA.f970a + " and remote version is " + c0008bA.f971b + ".", null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                f964n.remove();
            } else {
                f964n.set(l2);
            }
            Cursor cursor5 = kVar4.f973a;
            if (cursor5 != null) {
                cursor5.close();
            }
            f963m.set(kVar3);
            throw th2;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:139:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:105:0x0177 A[Catch: all -> 0x00eb, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00eb, blocks: (B:3:0x0002, B:64:0x00e0, B:66:0x00e6, B:73:0x010a, B:101:0x0169, B:105:0x0177, B:123:0x01c9, B:124:0x01cc, B:118:0x01c1, B:71:0x00ef, B:126:0x01ce, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00dd, B:21:0x0049, B:45:0x00a0, B:48:0x00a3, B:55:0x00bb, B:63:0x00df, B:61:0x00c1), top: B:136:0x0002, inners: #5, #12 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00af A[Catch: all -> 0x0036, TryCatch #10 {, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b8, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:43:0x0097, B:44:0x009f, B:39:0x0072, B:41:0x0078, B:42:0x0089, B:47:0x00a2, B:50:0x00a5, B:51:0x00af, B:17:0x003e), top: B:142:0x0026, inners: #2 }] */
    public static int e(Context context, String str, boolean z2) {
        Throwable th;
        RemoteException e2;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f958h;
                Cursor cursor2 = null;
                int iL = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    h(classLoader);
                                } catch (a unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!j(context)) {
                                    return 0;
                                }
                                if (f960j) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (bool2.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iF = f(context, str, z2, true);
                                            String str2 = f959i;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader classLoaderA = N.d.a();
                                                if (classLoaderA == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        N.b.a();
                                                        String str3 = f959i;
                                                        AbstractC0066n.i(str3);
                                                        classLoaderA = N.a.a(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = f959i;
                                                        AbstractC0066n.i(str4);
                                                        classLoaderA = new com.google.android.gms.dynamite.a(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                h(classLoaderA);
                                                declaredField.set(null, classLoaderA);
                                                f958h = bool2;
                                                return iF;
                                            }
                                            return iF;
                                        } catch (a unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                            }
                            f958h = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e3.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z2, false);
                    } catch (a e4) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e4.getMessage());
                        return 0;
                    }
                }
                m mVarK = k(context);
                try {
                    if (mVarK != null) {
                        try {
                            int iF2 = mVarK.f();
                            if (iF2 >= 3) {
                                k kVar = (k) f963m.get();
                                if (kVar == null || (cursor = kVar.f973a) == null) {
                                    Cursor cursor3 = (Cursor) M.b.f(mVarK.Q(M.b.L(context), str, z2, ((Long) f964n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                cursor2 = (i2 <= 0 || !i(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iL = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e5) {
                                            e2 = e5;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e2.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iL = cursor.getInt(0);
                                }
                            } else if (iF2 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iL = mVarK.M(M.b.L(context), str, z2);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iL = mVarK.L(M.b.L(context), str, z2);
                            }
                        } catch (RemoteException e6) {
                            e2 = e6;
                        }
                    }
                    return iL;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            J.f.a(context, th4);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private static int f(Context context, String str, boolean z2, boolean z3) throws Throwable {
        Throwable th;
        Exception e2;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        ?? r4 = 0;
        try {
            try {
                boolean z4 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z2 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f964n.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z5 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f959i = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f961k = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z4 = false;
                                            }
                                            f960j = z4;
                                            z5 = z4;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (i(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z3 && z5) {
                                throw new a("forcing fallback to container DynamiteLoader impl", r3 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i2;
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        if (e2 instanceof a) {
                            throw e2;
                        }
                        throw new a("V2 version check failed", e2, r2 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.", r4 == true ? 1 : 0);
            } catch (Exception e4) {
                e2 = e4;
            } catch (Throwable th3) {
                th = th3;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r1 = context;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    private static DynamiteModule g(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context.getApplicationContext());
    }

    private static void h(ClassLoader classLoader) throws a {
        n nVar;
        N.f fVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                nVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                nVar = iInterfaceQueryLocalInterface instanceof n ? (n) iInterfaceQueryLocalInterface : new n(iBinder);
            }
            f968r = nVar;
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (InstantiationException e4) {
            e = e4;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        }
    }

    private static boolean i(Cursor cursor) {
        k kVar = (k) f963m.get();
        if (kVar == null || kVar.f973a != null) {
            return false;
        }
        kVar.f973a = cursor;
        return true;
    }

    private static boolean j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f962l)) {
            return true;
        }
        boolean z2 = false;
        if (f962l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (C0047k.f().h(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z2 = true;
            }
            f962l = Boolean.valueOf(z2);
            if (z2 && providerInfoResolveContentProvider != null && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f960j = true;
            }
        }
        if (!z2) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z2;
    }

    private static m k(Context context) {
        m mVar;
        synchronized (DynamiteModule.class) {
            m mVar2 = f967q;
            if (mVar2 != null) {
                return mVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    mVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder);
                }
                if (mVar != null) {
                    f967q = mVar;
                    return mVar;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public IBinder c(String str) throws a {
        try {
            return (IBinder) this.f969a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new a("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }
}
