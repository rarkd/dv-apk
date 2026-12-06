package com.google.android.gms.measurement.internal;

import F.AbstractC0066n;
import V.C0079b;
import V.EnumC0078a;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C0129d2;
import com.google.android.gms.internal.measurement.C0137e2;
import com.google.android.gms.internal.measurement.C0252u5;
import com.google.android.gms.internal.measurement.C0262w1;
import com.google.android.gms.internal.measurement.K5;
import com.google.android.gms.internal.measurement.Z5;
import com.google.android.gms.internal.measurement.g6;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b4 implements InterfaceC0316f2 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static volatile b4 f2103F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Map f2104A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Map f2105B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private P2 f2106C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f2107D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E1 f2109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0345l1 f2110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0343l f2111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0355n1 f2112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private P3 f2113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0293b f2114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d4 f2115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O2 f2116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0411y3 f2117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final S3 f2118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0399w1 f2119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final K1 f2120l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f2123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f2124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2126r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2128t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2129u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FileLock f2130v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FileChannel f2131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f2132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f2133y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f2134z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2121m = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final i4 f2108E = new Y3(this);

    b4(c4 c4Var, K1 k1) {
        AbstractC0066n.i(c4Var);
        this.f2120l = K1.H(c4Var.f2141a, null, null);
        this.f2134z = -1L;
        this.f2118j = new S3(this);
        d4 d4Var = new d4(this);
        d4Var.j();
        this.f2115g = d4Var;
        C0345l1 c0345l1 = new C0345l1(this);
        c0345l1.j();
        this.f2110b = c0345l1;
        E1 e1 = new E1(this);
        e1.j();
        this.f2109a = e1;
        this.f2104A = new HashMap();
        this.f2105B = new HashMap();
        c().z(new T3(this, c4Var));
    }

    static final void G(com.google.android.gms.internal.measurement.J1 j1, int i2, String str) {
        List listG = j1.G();
        for (int i3 = 0; i3 < listG.size(); i3++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.O1) listG.get(i3)).J())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
        n1H.A("_err");
        n1H.z(i2);
        com.google.android.gms.internal.measurement.O1 o1 = (com.google.android.gms.internal.measurement.O1) n1H.m();
        com.google.android.gms.internal.measurement.N1 n1H2 = com.google.android.gms.internal.measurement.O1.H();
        n1H2.A("_ev");
        n1H2.B(str);
        com.google.android.gms.internal.measurement.O1 o2 = (com.google.android.gms.internal.measurement.O1) n1H2.m();
        j1.w(o1);
        j1.w(o2);
    }

    static final void H(com.google.android.gms.internal.measurement.J1 j1, String str) {
        List listG = j1.G();
        for (int i2 = 0; i2 < listG.size(); i2++) {
            if (str.equals(((com.google.android.gms.internal.measurement.O1) listG.get(i2)).J())) {
                j1.y(i2);
                return;
            }
        }
    }

    private final o4 I(String str) {
        C0343l c0343l = this.f2111c;
        R(c0343l);
        C0356n2 c0356n2R = c0343l.R(str);
        if (c0356n2R == null || TextUtils.isEmpty(c0356n2R.g0())) {
            f().q().b("No app data available; dropping", str);
            return null;
        }
        Boolean boolJ = J(c0356n2R);
        if (boolJ != null && !boolJ.booleanValue()) {
            f().r().b("App version does not match; dropping. appId", C0320g1.z(str));
            return null;
        }
        String strI0 = c0356n2R.i0();
        String strG0 = c0356n2R.g0();
        long jL = c0356n2R.L();
        String strF0 = c0356n2R.f0();
        long jW = c0356n2R.W();
        long jT = c0356n2R.T();
        boolean zJ = c0356n2R.J();
        String strH0 = c0356n2R.h0();
        c0356n2R.A();
        return new o4(str, strI0, strG0, jL, strF0, jW, jT, (String) null, zJ, false, strH0, 0L, 0L, 0, c0356n2R.I(), false, c0356n2R.b0(), c0356n2R.a0(), c0356n2R.U(), c0356n2R.c(), (String) null, V(str).h(), "", (String) null);
    }

    private final Boolean J(C0356n2 c0356n2) {
        try {
            if (c0356n2.L() != -2147483648L) {
                if (c0356n2.L() == L.e.a(this.f2120l.d()).e(c0356n2.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = L.e.a(this.f2120l.d()).e(c0356n2.d0(), 0).versionName;
                String strG0 = c0356n2.g0();
                if (strG0 != null && strG0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void K() {
        c().h();
        if (this.f2127s || this.f2128t || this.f2129u) {
            f().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f2127s), Boolean.valueOf(this.f2128t), Boolean.valueOf(this.f2129u));
            return;
        }
        f().v().a("Stopping uploading service(s)");
        List list = this.f2124p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) AbstractC0066n.i(this.f2124p)).clear();
    }

    private final void L(com.google.android.gms.internal.measurement.U1 u1, long j2, boolean z2) {
        g4 g4Var;
        String str = true != z2 ? "_lte" : "_se";
        C0343l c0343l = this.f2111c;
        R(c0343l);
        g4 g4VarX = c0343l.X(u1.h0(), str);
        if (g4VarX == null || g4VarX.f2205e == null) {
            g4Var = new g4(u1.h0(), "auto", str, a().a(), Long.valueOf(j2));
        } else {
            g4Var = new g4(u1.h0(), "auto", str, a().a(), Long.valueOf(((Long) g4VarX.f2205e).longValue() + j2));
        }
        C0129d2 c0129d2G = C0137e2.G();
        c0129d2G.w(str);
        c0129d2G.x(a().a());
        c0129d2G.v(((Long) g4Var.f2205e).longValue());
        C0137e2 c0137e2 = (C0137e2) c0129d2G.m();
        int iW = d4.w(u1, str);
        if (iW >= 0) {
            u1.e0(iW, c0137e2);
        } else {
            u1.x0(c0137e2);
        }
        if (j2 > 0) {
            C0343l c0343l2 = this.f2111c;
            R(c0343l2);
            c0343l2.x(g4Var);
            f().v().c("Updated engagement user property. scope, value", true != z2 ? "lifetime" : "session-scoped", g4Var.f2205e);
        }
    }

    private final void M() {
        long jMax;
        long jMax2;
        c().h();
        g();
        if (this.f2123o > 0) {
            long jAbs = 3600000 - Math.abs(a().b() - this.f2123o);
            if (jAbs > 0) {
                f().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                Z().c();
                P3 p3 = this.f2113e;
                R(p3);
                p3.m();
                return;
            }
            this.f2123o = 0L;
        }
        if (!this.f2120l.r() || !O()) {
            f().v().a("Nothing to upload or uploading impossible");
            Z().c();
            P3 p4 = this.f2113e;
            R(p4);
            p4.m();
            return;
        }
        long jA = a().a();
        U();
        long jMax3 = Math.max(0L, ((Long) V0.f1927B.a(null)).longValue());
        C0343l c0343l = this.f2111c;
        R(c0343l);
        boolean z2 = true;
        if (!c0343l.t()) {
            C0343l c0343l2 = this.f2111c;
            R(c0343l2);
            if (!c0343l2.s()) {
                z2 = false;
            }
        }
        if (z2) {
            String strU = U().u();
            if (TextUtils.isEmpty(strU) || ".none.".equals(strU)) {
                U();
                jMax = Math.max(0L, ((Long) V0.f1994v.a(null)).longValue());
            } else {
                U();
                jMax = Math.max(0L, ((Long) V0.f1996w.a(null)).longValue());
            }
        } else {
            U();
            jMax = Math.max(0L, ((Long) V0.f1992u.a(null)).longValue());
        }
        long jA2 = this.f2117i.f2571g.a();
        long jA3 = this.f2117i.f2572h.a();
        C0343l c0343l3 = this.f2111c;
        R(c0343l3);
        boolean z3 = z2;
        long jM = c0343l3.M();
        C0343l c0343l4 = this.f2111c;
        R(c0343l4);
        long jMax4 = Math.max(jM, c0343l4.N());
        if (jMax4 != 0) {
            long jAbs2 = jA - Math.abs(jMax4 - jA);
            long jAbs3 = Math.abs(jA2 - jA);
            long jAbs4 = jA - Math.abs(jA3 - jA);
            long jMax5 = Math.max(jA - jAbs3, jAbs4);
            jMax2 = jAbs2 + jMax3;
            if (z3 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            d4 d4Var = this.f2115g;
            R(d4Var);
            if (!d4Var.M(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i2 = 0;
                while (true) {
                    U();
                    if (i2 >= Math.min(20, Math.max(0, ((Integer) V0.f1929D.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    U();
                    jMax2 += Math.max(0L, ((Long) V0.f1928C.a(null)).longValue()) * (1 << i2);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        } else {
            jMax2 = 0;
            break;
        }
        if (jMax2 == 0) {
            f().v().a("Next upload time is 0");
            Z().c();
            P3 p5 = this.f2113e;
            R(p5);
            p5.m();
            return;
        }
        C0345l1 c0345l1 = this.f2110b;
        R(c0345l1);
        if (!c0345l1.m()) {
            f().v().a("No network");
            Z().b();
            P3 p6 = this.f2113e;
            R(p6);
            p6.m();
            return;
        }
        long jA4 = this.f2117i.f2570f.a();
        U();
        long jMax6 = Math.max(0L, ((Long) V0.f1988s.a(null)).longValue());
        d4 d4Var2 = this.f2115g;
        R(d4Var2);
        if (!d4Var2.M(jA4, jMax6)) {
            jMax2 = Math.max(jMax2, jA4 + jMax6);
        }
        Z().c();
        long jA5 = jMax2 - a().a();
        if (jA5 <= 0) {
            U();
            jA5 = Math.max(0L, ((Long) V0.f1998x.a(null)).longValue());
            this.f2117i.f2571g.b(a().a());
        }
        f().v().b("Upload scheduled in approximately ms", Long.valueOf(jA5));
        P3 p7 = this.f2113e;
        R(p7);
        p7.n(jA5);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0378 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0390 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x03a9 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x03bf A[Catch: all -> 0x00e9, TRY_ENTER, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d1 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ea A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x041a  */
    /* JADX WARN: Code duplicated, block: B:134:0x041f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0420 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0431  */
    /* JADX WARN: Code duplicated, block: B:140:0x0438 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0442 A[Catch: all -> 0x00e9, LOOP:3: B:138:0x0432->B:142:0x0442, LOOP_END, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x046c A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x047d  */
    /* JADX WARN: Code duplicated, block: B:158:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:160:0x04c2 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x04d0 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:172:0x0513  */
    /* JADX WARN: Code duplicated, block: B:184:0x0569 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0574 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x057a A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0583  */
    /* JADX WARN: Code duplicated, block: B:291:0x08e4 A[PHI: r8
  0x08e4: PHI (r8v19 com.google.android.gms.measurement.internal.r) = (r8v18 com.google.android.gms.measurement.internal.r), (r8v31 com.google.android.gms.measurement.internal.r) binds: [B:287:0x088e, B:289:0x08a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:378:0x0b69 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x000e, B:5:0x0026, B:8:0x002e, B:9:0x0040, B:12:0x0054, B:15:0x007b, B:17:0x00b1, B:20:0x00c3, B:22:0x00cd, B:175:0x0533, B:26:0x00fa, B:28:0x0108, B:31:0x0128, B:33:0x012e, B:35:0x0140, B:37:0x014e, B:39:0x015e, B:40:0x016b, B:41:0x0170, B:44:0x0189, B:112:0x03a9, B:113:0x03b5, B:116:0x03bf, B:122:0x03e2, B:119:0x03d1, B:144:0x0460, B:146:0x046c, B:149:0x047f, B:151:0x0490, B:153:0x049c, B:174:0x051d, B:160:0x04c2, B:162:0x04d0, B:165:0x04e5, B:167:0x04f6, B:169:0x0502, B:126:0x03ea, B:128:0x03f6, B:130:0x0402, B:143:0x0448, B:135:0x0420, B:138:0x0432, B:140:0x0438, B:142:0x0442, B:69:0x01e9, B:72:0x01f3, B:74:0x0201, B:78:0x0246, B:75:0x021d, B:77:0x022d, B:82:0x0253, B:84:0x027f, B:85:0x02a9, B:87:0x02e0, B:89:0x02e6, B:92:0x02f2, B:94:0x0328, B:95:0x0343, B:97:0x0349, B:99:0x0357, B:103:0x036a, B:100:0x035f, B:106:0x0371, B:109:0x0378, B:110:0x0390, B:178:0x0547, B:180:0x0555, B:182:0x0560, B:194:0x0594, B:184:0x0569, B:186:0x0574, B:188:0x057a, B:191:0x0586, B:193:0x058e, B:195:0x0596, B:196:0x05a2, B:199:0x05aa, B:201:0x05bc, B:202:0x05c8, B:204:0x05d0, B:208:0x05f5, B:210:0x061a, B:212:0x062b, B:214:0x0631, B:216:0x063d, B:217:0x066e, B:219:0x0674, B:221:0x0682, B:222:0x0686, B:223:0x0689, B:224:0x068c, B:225:0x069a, B:227:0x06a0, B:229:0x06b0, B:230:0x06b7, B:232:0x06c3, B:233:0x06ca, B:234:0x06cd, B:236:0x070b, B:237:0x071e, B:239:0x0724, B:242:0x073e, B:244:0x0759, B:246:0x0772, B:248:0x0777, B:250:0x077b, B:252:0x077f, B:254:0x0789, B:255:0x0793, B:257:0x0797, B:259:0x079d, B:260:0x07ab, B:261:0x07b4, B:330:0x09f6, B:263:0x07c0, B:265:0x07d7, B:271:0x07f3, B:273:0x0817, B:274:0x081f, B:276:0x0825, B:278:0x0837, B:285:0x0861, B:286:0x0884, B:288:0x0890, B:290:0x08a5, B:292:0x08e6, B:298:0x0902, B:300:0x090d, B:302:0x0911, B:304:0x0915, B:306:0x0919, B:307:0x0925, B:308:0x092a, B:310:0x0930, B:312:0x0948, B:313:0x094d, B:329:0x09f3, B:314:0x0967, B:316:0x096f, B:320:0x0996, B:322:0x09be, B:324:0x09cc, B:328:0x09e6, B:317:0x097c, B:283:0x084b, B:269:0x07de, B:331:0x0a01, B:333:0x0a0e, B:334:0x0a14, B:335:0x0a1c, B:337:0x0a22, B:340:0x0a3c, B:342:0x0a4d, B:362:0x0ac1, B:364:0x0ac7, B:366:0x0adf, B:369:0x0ae6, B:374:0x0b15, B:376:0x0b57, B:379:0x0b8c, B:380:0x0b90, B:381:0x0b9b, B:383:0x0bde, B:384:0x0beb, B:386:0x0bfa, B:390:0x0c14, B:392:0x0c2d, B:378:0x0b69, B:370:0x0aee, B:372:0x0afa, B:373:0x0afe, B:393:0x0c45, B:394:0x0c5d, B:397:0x0c65, B:398:0x0c6a, B:399:0x0c7a, B:401:0x0c94, B:402:0x0caf, B:403:0x0cb8, B:408:0x0cd7, B:407:0x0cc4, B:343:0x0a65, B:345:0x0a6b, B:347:0x0a75, B:349:0x0a7c, B:355:0x0a8c, B:357:0x0a93, B:359:0x0ab2, B:361:0x0ab9, B:360:0x0ab6, B:356:0x0a90, B:348:0x0a79, B:205:0x05d5, B:207:0x05db, B:411:0x0ce9), top: B:416:0x000e, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:436:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ce  */
    private final boolean N(String str, long j2) {
        int i2;
        int i3;
        com.google.android.gms.internal.measurement.U1 u1;
        Z3 z3;
        long j3;
        int iR;
        com.google.android.gms.internal.measurement.O1 o1N;
        Long lValueOf;
        String str2;
        String str3;
        int i4;
        int i5;
        com.google.android.gms.internal.measurement.U1 u2;
        com.google.android.gms.internal.measurement.J1 j1;
        com.google.android.gms.internal.measurement.J1 j4;
        com.google.android.gms.internal.measurement.U1 u3;
        int i6;
        int i7;
        com.google.android.gms.internal.measurement.J1 j5;
        ArrayList arrayList;
        int i8;
        int i9;
        int i10;
        String strK;
        int iCharCount;
        int iCodePointAt;
        byte b2;
        String str4 = "_npa";
        String str5 = "_ai";
        C0343l c0343l = this.f2111c;
        R(c0343l);
        c0343l.e0();
        try {
            Z3 z4 = new Z3(this, null);
            C0343l c0343l2 = this.f2111c;
            R(c0343l2);
            c0343l2.G(null, j2, this.f2134z, z4);
            List list = z4.f2068c;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.U1 u4 = (com.google.android.gms.internal.measurement.U1) z4.f2066a.A();
                u4.C0();
                com.google.android.gms.internal.measurement.J1 j6 = null;
                com.google.android.gms.internal.measurement.J1 j7 = null;
                int i11 = 0;
                int i12 = 0;
                int i13 = -1;
                int i14 = -1;
                int i15 = 0;
                while (true) {
                    i2 = i15;
                    i3 = i12;
                    com.google.android.gms.internal.measurement.J1 j8 = j6;
                    if (i11 >= z4.f2068c.size()) {
                        break;
                    }
                    com.google.android.gms.internal.measurement.J1 j9 = (com.google.android.gms.internal.measurement.J1) ((com.google.android.gms.internal.measurement.K1) z4.f2068c.get(i11)).A();
                    E1 e1 = this.f2109a;
                    R(e1);
                    String str6 = str4;
                    if (e1.F(z4.f2066a.S1(), j9.F())) {
                        f().w().c("Dropping blocked raw event. appId", C0320g1.z(z4.f2066a.S1()), this.f2120l.D().d(j9.F()));
                        E1 e2 = this.f2109a;
                        R(e2);
                        if (!e2.D(z4.f2066a.S1())) {
                            E1 e3 = this.f2109a;
                            R(e3);
                            if (!e3.G(z4.f2066a.S1()) && !"_err".equals(j9.F())) {
                                h0().B(this.f2108E, z4.f2066a.S1(), 11, "_ev", j9.F(), 0);
                            }
                        }
                        str2 = str5;
                        u3 = u4;
                        i7 = i11;
                        i15 = i2;
                        i12 = i3;
                        j6 = j8;
                    } else {
                        if (j9.F().equals(V.q.a(str5))) {
                            j9.z(str5);
                            f().v().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(f().C(), 5)) {
                                int i16 = 0;
                                while (i16 < j9.r()) {
                                    String str7 = str5;
                                    if ("ad_platform".equals(j9.E(i16).J()) && !j9.E(i16).K().isEmpty() && "admob".equalsIgnoreCase(j9.E(i16).K())) {
                                        f().x().a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i16++;
                                    str5 = str7;
                                }
                            }
                        }
                        str2 = str5;
                        E1 e4 = this.f2109a;
                        R(e4);
                        boolean zE = e4.E(z4.f2066a.S1(), j9.F());
                        if (zE) {
                            str3 = "_et";
                            i4 = i11;
                            i5 = i13;
                        } else {
                            R(this.f2115g);
                            String strF = j9.F();
                            AbstractC0066n.e(strF);
                            i4 = i11;
                            int iHashCode = strF.hashCode();
                            i5 = i13;
                            str3 = "_et";
                            if (iHashCode != 94660) {
                                if (iHashCode != 95025) {
                                    if (iHashCode == 95027 && strF.equals("_ui")) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                } else if (strF.equals("_ug")) {
                                    b2 = 2;
                                } else {
                                    b2 = -1;
                                }
                            } else if (strF.equals("_in")) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                            if (b2 != 0 && b2 != 1 && b2 != 2) {
                                u2 = u4;
                                j1 = j7;
                                i14 = i14;
                                zE = false;
                            }
                            if (zE) {
                                arrayList = new ArrayList(j9.G());
                                i9 = -1;
                                i10 = -1;
                                for (i8 = 0; i8 < arrayList.size(); i8++) {
                                    if ("value".equals(((com.google.android.gms.internal.measurement.O1) arrayList.get(i8)).J())) {
                                        i9 = i8;
                                    } else if ("currency".equals(((com.google.android.gms.internal.measurement.O1) arrayList.get(i8)).J())) {
                                        i10 = i8;
                                    }
                                }
                                if (i9 != -1) {
                                    if (!((com.google.android.gms.internal.measurement.O1) arrayList.get(i9)).Y() || ((com.google.android.gms.internal.measurement.O1) arrayList.get(i9)).W()) {
                                        if (i10 == -1) {
                                            strK = ((com.google.android.gms.internal.measurement.O1) arrayList.get(i10)).K();
                                            if (strK.length() == 3) {
                                                iCharCount = 0;
                                                while (iCharCount < strK.length()) {
                                                    iCodePointAt = strK.codePointAt(iCharCount);
                                                    if (Character.isLetter(iCodePointAt)) {
                                                        iCharCount += Character.charCount(iCodePointAt);
                                                    }
                                                }
                                            }
                                        }
                                        f().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        j9.y(i9);
                                        H(j9, "_c");
                                        G(j9, 19, "currency");
                                        break;
                                    }
                                    f().x().a("Value must be specified with a numeric type.");
                                    j9.y(i9);
                                    H(j9, "_c");
                                    G(j9, 18, "value");
                                }
                            }
                            if ("_e".equals(j9.F())) {
                                R(this.f2115g);
                                if (d4.n((com.google.android.gms.internal.measurement.K1) j9.m(), "_fr") != null) {
                                    u3 = u2;
                                    i13 = i5;
                                    j7 = j1;
                                } else if (j1 != null || Math.abs(j1.t() - j9.t()) > 1000) {
                                    u3 = u2;
                                    j8 = j9;
                                    i13 = i3;
                                    j7 = j1;
                                } else {
                                    com.google.android.gms.internal.measurement.J1 j10 = (com.google.android.gms.internal.measurement.J1) j1.clone();
                                    if (P(j9, j10)) {
                                        u3 = u2;
                                        u3.J(i14, j10);
                                        i13 = i5;
                                        j5 = null;
                                        j7 = null;
                                    } else {
                                        u3 = u2;
                                        j5 = j9;
                                        i13 = i3;
                                        j7 = j1;
                                    }
                                    j8 = j5;
                                    i14 = i14;
                                }
                            } else {
                                u3 = u2;
                                if ("_vs".equals(j9.F())) {
                                    R(this.f2115g);
                                    if (d4.n((com.google.android.gms.internal.measurement.K1) j9.m(), str3) == null) {
                                        if (j8 != null || Math.abs(j8.t() - j9.t()) > 1000) {
                                            i13 = i5;
                                            j7 = j9;
                                            i14 = i3;
                                        } else {
                                            com.google.android.gms.internal.measurement.J1 j11 = (com.google.android.gms.internal.measurement.J1) j8.clone();
                                            if (P(j11, j9)) {
                                                i6 = i5;
                                                u3.J(i6, j11);
                                                i14 = i14;
                                                j7 = null;
                                                j8 = null;
                                            } else {
                                                i6 = i5;
                                                j7 = j9;
                                                i14 = i3;
                                            }
                                            i13 = i6;
                                        }
                                    }
                                }
                                i13 = i5;
                                j7 = j1;
                            }
                            i7 = i4;
                            z4.f2068c.set(i7, (com.google.android.gms.internal.measurement.K1) j9.m());
                            i12 = i3 + 1;
                            u3.v0(j9);
                            i15 = i2;
                            j6 = j8;
                        }
                        int i17 = 0;
                        boolean z2 = false;
                        boolean z5 = false;
                        while (true) {
                            u2 = u4;
                            if (i17 >= j9.r()) {
                                break;
                            }
                            if ("_c".equals(j9.E(i17).J())) {
                                com.google.android.gms.internal.measurement.N1 n1 = (com.google.android.gms.internal.measurement.N1) j9.E(i17).A();
                                j4 = j7;
                                n1.z(1L);
                                j9.B(i17, (com.google.android.gms.internal.measurement.O1) n1.m());
                                z2 = true;
                            } else {
                                j4 = j7;
                                if ("_r".equals(j9.E(i17).J())) {
                                    com.google.android.gms.internal.measurement.N1 n2 = (com.google.android.gms.internal.measurement.N1) j9.E(i17).A();
                                    n2.z(1L);
                                    j9.B(i17, (com.google.android.gms.internal.measurement.O1) n2.m());
                                    z5 = true;
                                }
                            }
                            i17++;
                            u4 = u2;
                            j7 = j4;
                        }
                        j1 = j7;
                        if (!z2 && zE) {
                            f().v().b("Marking event as conversion", this.f2120l.D().d(j9.F()));
                            com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
                            n1H.A("_c");
                            n1H.z(1L);
                            j9.v(n1H);
                        }
                        if (!z5) {
                            f().v().b("Marking event as real-time", this.f2120l.D().d(j9.F()));
                            com.google.android.gms.internal.measurement.N1 n1H2 = com.google.android.gms.internal.measurement.O1.H();
                            n1H2.A("_r");
                            n1H2.z(1L);
                            j9.v(n1H2);
                        }
                        C0343l c0343l3 = this.f2111c;
                        R(c0343l3);
                        i14 = i14;
                        if (c0343l3.T(F(), z4.f2066a.S1(), false, false, false, false, true).f2240e > U().o(z4.f2066a.S1(), V0.f1982p)) {
                            H(j9, "_r");
                        } else {
                            i2 = 1;
                        }
                        if (j4.X(j9.F()) && zE) {
                            C0343l c0343l4 = this.f2111c;
                            R(c0343l4);
                            if (c0343l4.T(F(), z4.f2066a.S1(), false, false, true, false, false).f2238c > U().o(z4.f2066a.S1(), V0.f1980o)) {
                                f().w().b("Too many conversions. Not logging as conversion. appId", C0320g1.z(z4.f2066a.S1()));
                                com.google.android.gms.internal.measurement.N1 n3 = null;
                                boolean z6 = false;
                                int i18 = -1;
                                for (int i19 = 0; i19 < j9.r(); i19++) {
                                    com.google.android.gms.internal.measurement.O1 o1E = j9.E(i19);
                                    if ("_c".equals(o1E.J())) {
                                        n3 = (com.google.android.gms.internal.measurement.N1) o1E.A();
                                        i18 = i19;
                                    } else if ("_err".equals(o1E.J())) {
                                        z6 = true;
                                    }
                                }
                                if (z6) {
                                    if (n3 != null) {
                                        j9.y(i18);
                                    } else {
                                        n3 = null;
                                        if (n3 != null) {
                                            com.google.android.gms.internal.measurement.N1 n4 = (com.google.android.gms.internal.measurement.N1) n3.clone();
                                            n4.A("_err");
                                            n4.z(10L);
                                            j9.B(i18, (com.google.android.gms.internal.measurement.O1) n4.m());
                                        } else {
                                            f().r().b("Did not find conversion parameter. appId", C0320g1.z(z4.f2066a.S1()));
                                        }
                                    }
                                } else if (n3 != null) {
                                    com.google.android.gms.internal.measurement.N1 n5 = (com.google.android.gms.internal.measurement.N1) n3.clone();
                                    n5.A("_err");
                                    n5.z(10L);
                                    j9.B(i18, (com.google.android.gms.internal.measurement.O1) n5.m());
                                } else {
                                    f().r().b("Did not find conversion parameter. appId", C0320g1.z(z4.f2066a.S1()));
                                }
                            }
                        }
                        if (zE) {
                            arrayList = new ArrayList(j9.G());
                            i9 = -1;
                            i10 = -1;
                            while (i8 < arrayList.size()) {
                                if ("value".equals(((com.google.android.gms.internal.measurement.O1) arrayList.get(i8)).J())) {
                                    i9 = i8;
                                } else if ("currency".equals(((com.google.android.gms.internal.measurement.O1) arrayList.get(i8)).J())) {
                                    i10 = i8;
                                }
                            }
                            if (i9 != -1) {
                                if (((com.google.android.gms.internal.measurement.O1) arrayList.get(i9)).Y()) {
                                }
                                if (i10 == -1) {
                                    strK = ((com.google.android.gms.internal.measurement.O1) arrayList.get(i10)).K();
                                    if (strK.length() == 3) {
                                        iCharCount = 0;
                                        while (iCharCount < strK.length()) {
                                            iCodePointAt = strK.codePointAt(iCharCount);
                                            if (Character.isLetter(iCodePointAt)) {
                                                iCharCount += Character.charCount(iCodePointAt);
                                            }
                                        }
                                    }
                                }
                                f().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                j9.y(i9);
                                H(j9, "_c");
                                G(j9, 19, "currency");
                                break;
                            }
                        }
                        if ("_e".equals(j9.F())) {
                            R(this.f2115g);
                            if (d4.n((com.google.android.gms.internal.measurement.K1) j9.m(), "_fr") != null) {
                                if (j1 != null) {
                                }
                                u3 = u2;
                                j8 = j9;
                                i13 = i3;
                                j7 = j1;
                            } else {
                                u3 = u2;
                                i13 = i5;
                                j7 = j1;
                            }
                        } else {
                            u3 = u2;
                            if ("_vs".equals(j9.F())) {
                                R(this.f2115g);
                                if (d4.n((com.google.android.gms.internal.measurement.K1) j9.m(), str3) == null) {
                                    if (j8 != null) {
                                        i13 = i5;
                                        j7 = j9;
                                        i14 = i3;
                                    } else {
                                        i13 = i5;
                                        j7 = j9;
                                        i14 = i3;
                                    }
                                }
                            }
                            i13 = i5;
                            j7 = j1;
                        }
                        i7 = i4;
                        z4.f2068c.set(i7, (com.google.android.gms.internal.measurement.K1) j9.m());
                        i12 = i3 + 1;
                        u3.v0(j9);
                        i15 = i2;
                        j6 = j8;
                    }
                    i11 = i7 + 1;
                    u4 = u3;
                    str4 = str6;
                    str5 = str2;
                }
                String str8 = str4;
                com.google.android.gms.internal.measurement.U1 u5 = u4;
                long jLongValue = 0;
                int i20 = i3;
                int i21 = 0;
                while (i21 < i20) {
                    com.google.android.gms.internal.measurement.K1 k1P0 = u5.p0(i21);
                    if ("_e".equals(k1P0.K())) {
                        R(this.f2115g);
                        if (d4.n(k1P0, "_fr") != null) {
                            u5.r(i21);
                            i20--;
                            i21--;
                        } else {
                            R(this.f2115g);
                            o1N = d4.n(k1P0, "_et");
                            if (o1N != null) {
                                if (o1N.Y()) {
                                    lValueOf = Long.valueOf(o1N.G());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf != null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        R(this.f2115g);
                        o1N = d4.n(k1P0, "_et");
                        if (o1N != null) {
                            if (o1N.Y()) {
                                lValueOf = Long.valueOf(o1N.G());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                jLongValue += lValueOf.longValue();
                            }
                        }
                    }
                    i21++;
                }
                L(u5, jLongValue, false);
                Iterator it = u5.k0().iterator();
                while (it.hasNext()) {
                    if ("_s".equals(((com.google.android.gms.internal.measurement.K1) it.next()).K())) {
                        C0343l c0343l5 = this.f2111c;
                        R(c0343l5);
                        c0343l5.m(u5.h0(), "_se");
                        break;
                    }
                }
                if (d4.w(u5, "_sid") >= 0) {
                    L(u5, jLongValue, true);
                } else {
                    int iW = d4.w(u5, "_se");
                    if (iW >= 0) {
                        u5.s(iW);
                        f().r().b("Session engagement user property is in the bundle without session ID. appId", C0320g1.z(z4.f2066a.S1()));
                    }
                }
                d4 d4Var = this.f2115g;
                R(d4Var);
                d4Var.f2160a.f().v().a("Checking account type status for ad personalization signals");
                E1 e5 = d4Var.f1885b.f2109a;
                R(e5);
                if (e5.B(u5.h0())) {
                    C0343l c0343l6 = d4Var.f1885b.f2111c;
                    R(c0343l6);
                    C0356n2 c0356n2R = c0343l6.R(u5.h0());
                    if (c0356n2R != null && c0356n2R.I() && d4Var.f2160a.A().s()) {
                        d4Var.f2160a.f().q().a("Turning off ad personalization due to account type");
                        C0129d2 c0129d2G = C0137e2.G();
                        c0129d2G.w(str8);
                        c0129d2G.x(d4Var.f2160a.A().o());
                        c0129d2G.v(1L);
                        C0137e2 c0137e2 = (C0137e2) c0129d2G.m();
                        int i22 = 0;
                        while (true) {
                            if (i22 >= u5.m0()) {
                                u5.x0(c0137e2);
                                break;
                            }
                            if (str8.equals(u5.g0(i22).I())) {
                                u5.e0(i22, c0137e2);
                                break;
                            }
                            i22++;
                        }
                    }
                }
                u5.a0(Long.MAX_VALUE);
                u5.H(Long.MIN_VALUE);
                for (int i23 = 0; i23 < u5.R(); i23++) {
                    com.google.android.gms.internal.measurement.K1 k1P1 = u5.p0(i23);
                    if (k1P1.G() < u5.o0()) {
                        u5.a0(k1P1.G());
                    }
                    if (k1P1.G() > u5.n0()) {
                        u5.H(k1P1.G());
                    }
                }
                u5.K0();
                u5.z0();
                C0293b c0293b = this.f2114f;
                R(c0293b);
                u5.q0(c0293b.m(u5.h0(), u5.k0(), u5.l0(), Long.valueOf(u5.o0()), Long.valueOf(u5.n0())));
                if (U().F(z4.f2066a.S1())) {
                    HashMap map = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom secureRandomU = h0().u();
                    int i24 = 0;
                    while (i24 < u5.R()) {
                        com.google.android.gms.internal.measurement.J1 j12 = (com.google.android.gms.internal.measurement.J1) u5.p0(i24).A();
                        if (j12.F().equals("_ep")) {
                            R(this.f2115g);
                            String str9 = (String) d4.o((com.google.android.gms.internal.measurement.K1) j12.m(), "_en");
                            r rVarV = (r) map.get(str9);
                            if (rVarV == null) {
                                C0343l c0343l7 = this.f2111c;
                                R(c0343l7);
                                rVarV = c0343l7.V(z4.f2066a.S1(), (String) AbstractC0066n.i(str9));
                                if (rVarV != null) {
                                    map.put(str9, rVarV);
                                }
                            }
                            if (rVarV != null && rVarV.f2444i == null) {
                                Long l2 = rVarV.f2445j;
                                if (l2 != null && l2.longValue() > 1) {
                                    R(this.f2115g);
                                    d4.P(j12, "_sr", rVarV.f2445j);
                                }
                                Boolean bool = rVarV.f2446k;
                                if (bool != null && bool.booleanValue()) {
                                    R(this.f2115g);
                                    d4.P(j12, "_efs", 1L);
                                }
                                arrayList2.add((com.google.android.gms.internal.measurement.K1) j12.m());
                            }
                            u5.J(i24, j12);
                        } else {
                            E1 e6 = this.f2109a;
                            R(e6);
                            String strS1 = z4.f2066a.S1();
                            String strB = e6.b(strS1, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strB)) {
                                j3 = 0;
                            } else {
                                try {
                                    j3 = Long.parseLong(strB);
                                } catch (NumberFormatException e7) {
                                    e6.f2160a.f().w().c("Unable to parse timezone offset. appId", C0320g1.z(strS1), e7);
                                    j3 = 0;
                                }
                            }
                            long jS0 = h0().s0(j12.t(), j3);
                            com.google.android.gms.internal.measurement.K1 k1 = (com.google.android.gms.internal.measurement.K1) j12.m();
                            Long l3 = 1L;
                            long j13 = j3;
                            if (!TextUtils.isEmpty("_dbg")) {
                                Iterator it2 = k1.L().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        com.google.android.gms.internal.measurement.O1 o1 = (com.google.android.gms.internal.measurement.O1) it2.next();
                                        Iterator it3 = it2;
                                        if ("_dbg".equals(o1.J())) {
                                            if (l3.equals(Long.valueOf(o1.G()))) {
                                                iR = 1;
                                                break;
                                            }
                                        } else {
                                            it2 = it3;
                                        }
                                    }
                                    E1 e8 = this.f2109a;
                                    R(e8);
                                    iR = e8.r(z4.f2066a.S1(), j12.F());
                                    break;
                                }
                            }
                            E1 e9 = this.f2109a;
                            R(e9);
                            iR = e9.r(z4.f2066a.S1(), j12.F());
                            break;
                            if (iR <= 0) {
                                f().w().c("Sample rate must be positive. event, rate", j12.F(), Integer.valueOf(iR));
                                arrayList2.add((com.google.android.gms.internal.measurement.K1) j12.m());
                                u5.J(i24, j12);
                            } else {
                                r rVarA = (r) map.get(j12.F());
                                if (rVarA == null) {
                                    C0343l c0343l8 = this.f2111c;
                                    R(c0343l8);
                                    rVarA = c0343l8.V(z4.f2066a.S1(), j12.F());
                                    if (rVarA == null) {
                                        f().w().c("Event being bundled has no eventAggregate. appId, eventName", z4.f2066a.S1(), j12.F());
                                        rVarA = new r(z4.f2066a.S1(), j12.F(), 1L, 1L, 1L, j12.t(), 0L, null, null, null, null);
                                    }
                                }
                                R(this.f2115g);
                                Long l4 = (Long) d4.o((com.google.android.gms.internal.measurement.K1) j12.m(), "_eid");
                                boolean z7 = l4 != null;
                                if (iR == 1) {
                                    arrayList2.add((com.google.android.gms.internal.measurement.K1) j12.m());
                                    if (z7 && (rVarA.f2444i != null || rVarA.f2445j != null || rVarA.f2446k != null)) {
                                        map.put(j12.F(), rVarA.a(null, null, null));
                                    }
                                    u5.J(i24, j12);
                                } else {
                                    if (secureRandomU.nextInt(iR) == 0) {
                                        R(this.f2115g);
                                        Long lValueOf2 = Long.valueOf(iR);
                                        d4.P(j12, "_sr", lValueOf2);
                                        arrayList2.add((com.google.android.gms.internal.measurement.K1) j12.m());
                                        if (z7) {
                                            rVarA = rVarA.a(null, lValueOf2, null);
                                        }
                                        map.put(j12.F(), rVarA.b(j12.t(), jS0));
                                        z4 = z4;
                                    } else {
                                        Long l5 = rVarA.f2443h;
                                        if ((l5 != null ? l5.longValue() : h0().s0(j12.s(), j13)) != jS0) {
                                            R(this.f2115g);
                                            d4.P(j12, "_efs", 1L);
                                            R(this.f2115g);
                                            Long lValueOf3 = Long.valueOf(iR);
                                            d4.P(j12, "_sr", lValueOf3);
                                            arrayList2.add((com.google.android.gms.internal.measurement.K1) j12.m());
                                            map.put(j12.F(), (z7 ? rVarA.a(null, lValueOf3, Boolean.TRUE) : rVarA).b(j12.t(), jS0));
                                        } else {
                                            r rVar = rVarA;
                                            if (z7) {
                                                map.put(j12.F(), rVar.a(l4, null, null));
                                            }
                                        }
                                        i24 = i24;
                                    }
                                    u5.J(i24, j12);
                                }
                                i24++;
                                u5 = u5;
                                secureRandomU = secureRandomU;
                                z4 = z4;
                            }
                        }
                        z4 = z4;
                        secureRandomU = secureRandomU;
                        u5 = u5;
                        i24++;
                        u5 = u5;
                        secureRandomU = secureRandomU;
                        z4 = z4;
                    }
                    u1 = u5;
                    Z3 z8 = z4;
                    if (arrayList2.size() < u1.R()) {
                        u1.C0();
                        u1.r0(arrayList2);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        C0343l c0343l9 = this.f2111c;
                        R(c0343l9);
                        c0343l9.q((r) entry.getValue());
                    }
                    z3 = z8;
                } else {
                    u1 = u5;
                    z3 = z4;
                }
                String strS2 = z3.f2066a.S1();
                C0343l c0343l10 = this.f2111c;
                R(c0343l10);
                C0356n2 c0356n2R2 = c0343l10.R(strS2);
                if (c0356n2R2 == null) {
                    f().r().b("Bundling raw events w/o app info. appId", C0320g1.z(z3.f2066a.S1()));
                } else if (u1.R() > 0) {
                    long jX = c0356n2R2.X();
                    if (jX != 0) {
                        u1.T(jX);
                    } else {
                        u1.G0();
                    }
                    long jZ = c0356n2R2.Z();
                    if (jZ != 0) {
                        jX = jZ;
                    }
                    if (jX != 0) {
                        u1.U(jX);
                    } else {
                        u1.H0();
                    }
                    c0356n2R2.e();
                    u1.z((int) c0356n2R2.Y());
                    c0356n2R2.C(u1.o0());
                    c0356n2R2.z(u1.n0());
                    String strC0 = c0356n2R2.c0();
                    if (strC0 != null) {
                        u1.N(strC0);
                    } else {
                        u1.D0();
                    }
                    C0343l c0343l11 = this.f2111c;
                    R(c0343l11);
                    c0343l11.p(c0356n2R2);
                }
                if (u1.R() > 0) {
                    this.f2120l.e();
                    E1 e10 = this.f2109a;
                    R(e10);
                    C0262w1 c0262w1T = e10.t(z3.f2066a.S1());
                    if (c0262w1T != null && c0262w1T.U()) {
                        u1.B(c0262w1T.F());
                    } else if (z3.f2066a.I().isEmpty()) {
                        u1.B(-1L);
                    } else {
                        f().w().b("Did not find measurement config or missing version info. appId", C0320g1.z(z3.f2066a.S1()));
                    }
                    C0343l c0343l12 = this.f2111c;
                    R(c0343l12);
                    com.google.android.gms.internal.measurement.V1 v1 = (com.google.android.gms.internal.measurement.V1) u1.m();
                    c0343l12.h();
                    c0343l12.i();
                    AbstractC0066n.i(v1);
                    AbstractC0066n.e(v1.S1());
                    AbstractC0066n.l(v1.l1());
                    c0343l12.h0();
                    long jA = c0343l12.f2160a.a().a();
                    long jG1 = v1.G1();
                    c0343l12.f2160a.z();
                    if (jG1 >= jA - C0323h.i()) {
                        long jG2 = v1.G1();
                        c0343l12.f2160a.z();
                        if (jG2 > C0323h.i() + jA) {
                            c0343l12.f2160a.f().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C0320g1.z(v1.S1()), Long.valueOf(jA), Long.valueOf(v1.G1()));
                        }
                    } else {
                        c0343l12.f2160a.f().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C0320g1.z(v1.S1()), Long.valueOf(jA), Long.valueOf(v1.G1()));
                    }
                    byte[] bArrJ = v1.j();
                    try {
                        d4 d4Var2 = c0343l12.f1885b.f2115g;
                        R(d4Var2);
                        byte[] bArrO = d4Var2.O(bArrJ);
                        c0343l12.f2160a.f().v().b("Saving bundle, size", Integer.valueOf(bArrO.length));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", v1.S1());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(v1.G1()));
                        contentValues.put("data", bArrO);
                        contentValues.put("has_realtime", Integer.valueOf(i2));
                        if (v1.r1()) {
                            contentValues.put("retry_count", Integer.valueOf(v1.A1()));
                        }
                        try {
                            if (c0343l12.P().insert("queue", null, contentValues) == -1) {
                                c0343l12.f2160a.f().r().b("Failed to insert bundle (got -1). appId", C0320g1.z(v1.S1()));
                            }
                        } catch (SQLiteException e11) {
                            c0343l12.f2160a.f().r().c("Error storing bundle. appId", C0320g1.z(v1.S1()), e11);
                        }
                    } catch (IOException e12) {
                        c0343l12.f2160a.f().r().c("Data loss. Failed to serialize bundle. appId", C0320g1.z(v1.S1()), e12);
                    }
                }
                C0343l c0343l13 = this.f2111c;
                R(c0343l13);
                List list2 = z3.f2067b;
                AbstractC0066n.i(list2);
                c0343l13.h();
                c0343l13.i();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i25 = 0; i25 < list2.size(); i25++) {
                    if (i25 != 0) {
                        sb.append(",");
                    }
                    sb.append(((Long) list2.get(i25)).longValue());
                }
                sb.append(")");
                int iDelete = c0343l13.P().delete("raw_events", sb.toString(), null);
                if (iDelete != list2.size()) {
                    c0343l13.f2160a.f().r().c("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
                }
                C0343l c0343l14 = this.f2111c;
                R(c0343l14);
                try {
                    c0343l14.P().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strS2, strS2});
                } catch (SQLiteException e13) {
                    c0343l14.f2160a.f().r().c("Failed to remove unused event metadata. appId", C0320g1.z(strS2), e13);
                }
                C0343l c0343l15 = this.f2111c;
                R(c0343l15);
                c0343l15.o();
                C0343l c0343l16 = this.f2111c;
                R(c0343l16);
                c0343l16.f0();
                return true;
            }
            C0343l c0343l17 = this.f2111c;
            R(c0343l17);
            c0343l17.o();
            C0343l c0343l18 = this.f2111c;
            R(c0343l18);
            c0343l18.f0();
            return false;
        } catch (Throwable th) {
            C0343l c0343l19 = this.f2111c;
            R(c0343l19);
            c0343l19.f0();
            throw th;
        }
    }

    private final boolean O() {
        c().h();
        g();
        C0343l c0343l = this.f2111c;
        R(c0343l);
        if (c0343l.r()) {
            return true;
        }
        C0343l c0343l2 = this.f2111c;
        R(c0343l2);
        return !TextUtils.isEmpty(c0343l2.Z());
    }

    private final boolean P(com.google.android.gms.internal.measurement.J1 j1, com.google.android.gms.internal.measurement.J1 j2) {
        AbstractC0066n.a("_e".equals(j1.F()));
        R(this.f2115g);
        com.google.android.gms.internal.measurement.O1 o1N = d4.n((com.google.android.gms.internal.measurement.K1) j1.m(), "_sc");
        String strK = o1N == null ? null : o1N.K();
        R(this.f2115g);
        com.google.android.gms.internal.measurement.O1 o1N2 = d4.n((com.google.android.gms.internal.measurement.K1) j2.m(), "_pc");
        String strK2 = o1N2 != null ? o1N2.K() : null;
        if (strK2 == null || !strK2.equals(strK)) {
            return false;
        }
        AbstractC0066n.a("_e".equals(j1.F()));
        R(this.f2115g);
        com.google.android.gms.internal.measurement.O1 o1N3 = d4.n((com.google.android.gms.internal.measurement.K1) j1.m(), "_et");
        if (o1N3 == null || !o1N3.Y() || o1N3.G() <= 0) {
            return true;
        }
        long jG = o1N3.G();
        R(this.f2115g);
        com.google.android.gms.internal.measurement.O1 o1N4 = d4.n((com.google.android.gms.internal.measurement.K1) j2.m(), "_et");
        if (o1N4 != null && o1N4.G() > 0) {
            jG += o1N4.G();
        }
        R(this.f2115g);
        d4.P(j2, "_et", Long.valueOf(jG));
        R(this.f2115g);
        d4.P(j1, "_fr", 1L);
        return true;
    }

    private static final boolean Q(o4 o4Var) {
        return (TextUtils.isEmpty(o4Var.f2374j) && TextUtils.isEmpty(o4Var.f2389y)) ? false : true;
    }

    private static final R3 R(R3 r3) {
        if (r3 == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (r3.k()) {
            return r3;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(r3.getClass())));
    }

    public static b4 f0(Context context) {
        AbstractC0066n.i(context);
        AbstractC0066n.i(context.getApplicationContext());
        if (f2103F == null) {
            synchronized (b4.class) {
                try {
                    if (f2103F == null) {
                        f2103F = new b4((c4) AbstractC0066n.i(new c4(context)), null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2103F;
    }

    static /* bridge */ /* synthetic */ void k0(b4 b4Var, c4 c4Var) {
        b4Var.c().h();
        b4Var.f2119k = new C0399w1(b4Var);
        C0343l c0343l = new C0343l(b4Var);
        c0343l.j();
        b4Var.f2111c = c0343l;
        b4Var.U().z((InterfaceC0318g) AbstractC0066n.i(b4Var.f2109a));
        C0411y3 c0411y3 = new C0411y3(b4Var);
        c0411y3.j();
        b4Var.f2117i = c0411y3;
        C0293b c0293b = new C0293b(b4Var);
        c0293b.j();
        b4Var.f2114f = c0293b;
        O2 o2 = new O2(b4Var);
        o2.j();
        b4Var.f2116h = o2;
        P3 p3 = new P3(b4Var);
        p3.j();
        b4Var.f2113e = p3;
        b4Var.f2112d = new C0355n1(b4Var);
        if (b4Var.f2125q != b4Var.f2126r) {
            b4Var.f().r().c("Not all upload components initialized", Integer.valueOf(b4Var.f2125q), Integer.valueOf(b4Var.f2126r));
        }
        b4Var.f2121m = true;
    }

    final void A(String str, C0079b c0079b) {
        c().h();
        g();
        this.f2104A.put(str, c0079b);
        C0343l c0343l = this.f2111c;
        R(c0343l);
        AbstractC0066n.i(str);
        AbstractC0066n.i(c0079b);
        c0343l.h();
        c0343l.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c0079b.h());
        try {
            if (c0343l.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                c0343l.f2160a.f().r().b("Failed to insert/update consent setting (got -1). appId", C0320g1.z(str));
            }
        } catch (SQLiteException e2) {
            c0343l.f2160a.f().r().c("Error storing consent setting. appId, error", C0320g1.z(str), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    final void B(e4 e4Var, o4 o4Var) {
        r rVarV;
        long jLongValue;
        c().h();
        g();
        if (Q(o4Var)) {
            if (!o4Var.f2380p) {
                S(o4Var);
                return;
            }
            int iN0 = h0().n0(e4Var.f2173j);
            if (iN0 != 0) {
                j4 j4VarH0 = h0();
                String str = e4Var.f2173j;
                U();
                String strR = j4VarH0.r(str, 24, true);
                String str2 = e4Var.f2173j;
                h0().B(this.f2108E, o4Var.f2373i, iN0, "_ev", strR, str2 != null ? str2.length() : 0);
                return;
            }
            int iJ0 = h0().j0(e4Var.f2173j, e4Var.d());
            if (iJ0 != 0) {
                j4 j4VarH1 = h0();
                String str3 = e4Var.f2173j;
                U();
                String strR2 = j4VarH1.r(str3, 24, true);
                Object objD = e4Var.d();
                h0().B(this.f2108E, o4Var.f2373i, iJ0, "_ev", strR2, (objD == null || !((objD instanceof String) || (objD instanceof CharSequence))) ? 0 : objD.toString().length());
                return;
            }
            Object objP = h0().p(e4Var.f2173j, e4Var.d());
            if (objP == null) {
                return;
            }
            if ("_sid".equals(e4Var.f2173j)) {
                long j2 = e4Var.f2174k;
                String str4 = e4Var.f2177n;
                String str5 = (String) AbstractC0066n.i(o4Var.f2373i);
                C0343l c0343l = this.f2111c;
                R(c0343l);
                g4 g4VarX = c0343l.X(str5, "_sno");
                if (g4VarX != null) {
                    Object obj = g4VarX.f2205e;
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (g4VarX != null) {
                            f().w().b("Retrieved last session number from database does not contain a valid (long) value", g4VarX.f2205e);
                        }
                        C0343l c0343l2 = this.f2111c;
                        R(c0343l2);
                        rVarV = c0343l2.V(str5, "_s");
                        if (rVarV != null) {
                            jLongValue = rVarV.f2438c;
                            f().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                        } else {
                            jLongValue = 0;
                        }
                    }
                } else {
                    if (g4VarX != null) {
                        f().w().b("Retrieved last session number from database does not contain a valid (long) value", g4VarX.f2205e);
                    }
                    C0343l c0343l3 = this.f2111c;
                    R(c0343l3);
                    rVarV = c0343l3.V(str5, "_s");
                    if (rVarV != null) {
                        jLongValue = rVarV.f2438c;
                        f().v().b("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                    } else {
                        jLongValue = 0;
                    }
                }
                B(new e4("_sno", j2, Long.valueOf(jLongValue + 1), str4), o4Var);
            }
            g4 g4Var = new g4((String) AbstractC0066n.i(o4Var.f2373i), (String) AbstractC0066n.i(e4Var.f2177n), e4Var.f2173j, e4Var.f2174k, objP);
            f().v().c("Setting user property", this.f2120l.D().f(g4Var.f2203c), objP);
            C0343l c0343l4 = this.f2111c;
            R(c0343l4);
            c0343l4.e0();
            try {
                if ("_id".equals(g4Var.f2203c)) {
                    C0343l c0343l5 = this.f2111c;
                    R(c0343l5);
                    g4 g4VarX2 = c0343l5.X(o4Var.f2373i, "_id");
                    if (g4VarX2 != null && !g4Var.f2205e.equals(g4VarX2.f2205e)) {
                        C0343l c0343l6 = this.f2111c;
                        R(c0343l6);
                        c0343l6.m(o4Var.f2373i, "_lair");
                    }
                }
                S(o4Var);
                C0343l c0343l7 = this.f2111c;
                R(c0343l7);
                boolean zX = c0343l7.x(g4Var);
                C0343l c0343l8 = this.f2111c;
                R(c0343l8);
                c0343l8.o();
                if (!zX) {
                    f().r().c("Too many unique user properties are set. Ignoring user property", this.f2120l.D().f(g4Var.f2203c), g4Var.f2205e);
                    h0().B(this.f2108E, o4Var.f2373i, 9, null, null, 0);
                }
            } finally {
                C0343l c0343l9 = this.f2111c;
                R(c0343l9);
                c0343l9.f0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0207 A[Catch: all -> 0x01a5, SQLiteException -> 0x01f3, TryCatch #4 {SQLiteException -> 0x01f3, blocks: (B:87:0x01d7, B:89:0x01dd, B:90:0x01e7, B:92:0x01ed, B:98:0x01f6, B:100:0x0201, B:102:0x0207, B:103:0x020e, B:121:0x0269, B:105:0x0223, B:110:0x023a, B:114:0x0241, B:115:0x0250, B:120:0x0256), top: B:248:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0239  */
    /* JADX WARN: Code duplicated, block: B:123:0x026f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x02ad A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02b9 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02c3 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02df  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e6 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x02fb A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0329 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0337  */
    /* JADX WARN: Code duplicated, block: B:168:0x035c A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x036a  */
    /* JADX WARN: Code duplicated, block: B:174:0x036e A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03a8 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x03ad A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03b5 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03bd A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x03cc A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x03fb A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x040c  */
    /* JADX WARN: Code duplicated, block: B:194:0x042f A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0464 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x047f A[Catch: all -> 0x0034, MalformedURLException -> 0x04ed, TryCatch #19 {MalformedURLException -> 0x04ed, blocks: (B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d), top: B:263:0x046d, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x048d A[Catch: all -> 0x0034, MalformedURLException -> 0x04ed, TryCatch #19 {MalformedURLException -> 0x04ed, blocks: (B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d), top: B:263:0x046d, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x049f A[Catch: all -> 0x0034, MalformedURLException -> 0x04ed, TryCatch #19 {MalformedURLException -> 0x04ed, blocks: (B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d), top: B:263:0x046d, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0577 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0582 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[LOOP:1: B:143:0x02bd->B:275:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0279 A[ADDED_TO_REGION, EDGE_INSN: B:285:0x0279->B:126:0x0279 BREAK  A[LOOP:4: B:83:0x01b3->B:125:0x0272], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x01dd A[EDGE_INSN: B:287:0x01dd->B:89:0x01dd BREAK  A[LOOP:5: B:248:0x01d7->B:110:0x023a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0136 A[Catch: all -> 0x0034, TryCatch #11 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:11:0x0038, B:13:0x003e, B:15:0x004e, B:17:0x0056, B:19:0x005c, B:21:0x0067, B:23:0x0077, B:25:0x0082, B:27:0x0095, B:29:0x00b4, B:31:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:43:0x010c, B:59:0x0131, B:61:0x0136, B:62:0x0139, B:63:0x013a, B:67:0x0162, B:71:0x016a, B:76:0x019e, B:138:0x02a7, B:140:0x02ad, B:142:0x02b9, B:143:0x02bd, B:145:0x02c3, B:147:0x02d7, B:151:0x02e0, B:153:0x02e6, B:159:0x030b, B:156:0x02fb, B:158:0x0305, B:160:0x030e, B:162:0x0329, B:166:0x0338, B:168:0x035c, B:174:0x036e, B:176:0x03a8, B:178:0x03ad, B:180:0x03b5, B:181:0x03b8, B:183:0x03bd, B:184:0x03c0, B:186:0x03cc, B:187:0x03e2, B:188:0x03ea, B:190:0x03fb, B:192:0x040d, B:194:0x042f, B:196:0x046d, B:198:0x047f, B:200:0x0494, B:202:0x049f, B:203:0x04a8, B:199:0x048d, B:205:0x04ed, B:195:0x0464, B:126:0x0279, B:137:0x02a4, B:207:0x0501, B:208:0x0504, B:209:0x0505, B:214:0x0544, B:234:0x0571, B:236:0x0577, B:238:0x0582, B:222:0x0552, B:242:0x058d, B:243:0x0590), top: B:256:0x0010, inners: #19 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0161  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a A[Catch: all -> 0x01a5, SQLiteException -> 0x01a8, TRY_LEAVE, TryCatch #5 {all -> 0x01a5, blocks: (B:73:0x0194, B:75:0x019a, B:82:0x01ad, B:83:0x01b3, B:84:0x01b7, B:85:0x01c2, B:87:0x01d7, B:89:0x01dd, B:90:0x01e7, B:92:0x01ed, B:98:0x01f6, B:100:0x0201, B:102:0x0207, B:103:0x020e, B:121:0x0269, B:105:0x0223, B:110:0x023a, B:135:0x028b, B:114:0x0241, B:115:0x0250, B:120:0x0256), top: B:251:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad A[Catch: all -> 0x01a5, SQLiteException -> 0x01a8, TRY_ENTER, TryCatch #5 {all -> 0x01a5, blocks: (B:73:0x0194, B:75:0x019a, B:82:0x01ad, B:83:0x01b3, B:84:0x01b7, B:85:0x01c2, B:87:0x01d7, B:89:0x01dd, B:90:0x01e7, B:92:0x01ed, B:98:0x01f6, B:100:0x0201, B:102:0x0207, B:103:0x020e, B:121:0x0269, B:105:0x0223, B:110:0x023a, B:135:0x028b, B:114:0x0241, B:115:0x0250, B:120:0x0256), top: B:251:0x0194 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:194:0x042f, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0556: MOVE (r9 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:224:0x0556 */
    final void C() {
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorRawQuery;
        String string;
        C0356n2 c0356n2R;
        int iO;
        int iMax;
        C0343l c0343l;
        boolean z2;
        boolean z3;
        Cursor cursor3;
        long j2;
        Cursor cursorQuery;
        List listEmptyList;
        com.google.android.gms.internal.measurement.S1 s1D;
        int size;
        ArrayList arrayList;
        boolean z4;
        boolean zI;
        boolean zI2;
        boolean z5;
        int i2;
        String strD;
        String strW;
        String string2;
        com.google.android.gms.internal.measurement.U1 u1;
        Iterator it;
        String strM;
        int i3;
        com.google.android.gms.internal.measurement.V1 v1;
        com.google.android.gms.internal.measurement.V1 v2;
        ArrayList arrayList2;
        int length;
        long j3;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i4;
        byte[] byteArray;
        com.google.android.gms.internal.measurement.U1 u2;
        Cursor cursorRawQuery2;
        c().h();
        g();
        int i5 = 1;
        this.f2129u = true;
        int i6 = 0;
        try {
            this.f2120l.e();
            Boolean boolJ = this.f2120l.L().J();
            if (boolJ == null) {
                f().w().a("Upload data called on the client side before use of service was decided");
                this.f2129u = false;
            } else if (boolJ.booleanValue()) {
                f().r().a("Upload called in the client side when service should be used");
                this.f2129u = false;
            } else if (this.f2123o > 0) {
                M();
                this.f2129u = false;
            } else {
                c().h();
                if (this.f2132x != null) {
                    f().v().a("Uploading requested multiple times");
                    this.f2129u = false;
                } else {
                    C0345l1 c0345l1 = this.f2110b;
                    R(c0345l1);
                    if (c0345l1.m()) {
                        long jA = a().a();
                        Cursor cursor4 = null;
                        int iO2 = U().o(null, V0.f1943R);
                        U();
                        long jI = jA - C0323h.I();
                        for (int i7 = 0; i7 < iO2 && N(null, jI); i7++) {
                        }
                        long jA2 = this.f2117i.f2571g.a();
                        if (jA2 != 0) {
                            f().q().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jA - jA2)));
                        }
                        C0343l c0343l2 = this.f2111c;
                        R(c0343l2);
                        String strZ = c0343l2.Z();
                        long j4 = -1;
                        if (TextUtils.isEmpty(strZ)) {
                            try {
                                this.f2134z = -1L;
                                C0343l c0343l3 = this.f2111c;
                                R(c0343l3);
                                U();
                                long jI2 = jA - C0323h.I();
                                c0343l3.h();
                                c0343l3.i();
                                try {
                                    cursorRawQuery = c0343l3.P().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jI2)});
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            string = cursorRawQuery.getString(0);
                                            cursorRawQuery.close();
                                        } else {
                                            c0343l3.f2160a.f().v().a("No expired configs for apps with pending events");
                                            cursorRawQuery.close();
                                            string = null;
                                        }
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        c0343l3.f2160a.f().r().b("Error selecting expired configs", e);
                                        if (cursorRawQuery != null) {
                                        }
                                        string = null;
                                        if (!TextUtils.isEmpty(string)) {
                                            C0343l c0343l4 = this.f2111c;
                                            R(c0343l4);
                                            c0356n2R = c0343l4.R(string);
                                            if (c0356n2R != null) {
                                                i(c0356n2R);
                                            }
                                        }
                                        this.f2129u = false;
                                        K();
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    cursorRawQuery = null;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor2 = null;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                                if (!TextUtils.isEmpty(string)) {
                                    C0343l c0343l5 = this.f2111c;
                                    R(c0343l5);
                                    c0356n2R = c0343l5.R(string);
                                    if (c0356n2R != null) {
                                        i(c0356n2R);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor;
                            }
                        } else {
                            if (this.f2134z == -1) {
                                C0343l c0343l6 = this.f2111c;
                                R(c0343l6);
                                try {
                                    cursorRawQuery2 = c0343l6.P().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    try {
                                        try {
                                            if (cursorRawQuery2.moveToFirst()) {
                                                j4 = cursorRawQuery2.getLong(0);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor4 = cursorRawQuery2;
                                            if (cursor4 != null) {
                                                cursor4.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e4) {
                                        e = e4;
                                        c0343l6.f2160a.f().r().b("Error querying raw events", e);
                                        if (cursorRawQuery2 != null) {
                                        }
                                        this.f2134z = j4;
                                        iO = U().o(strZ, V0.f1966h);
                                        iMax = Math.max(0, U().o(strZ, V0.f1968i));
                                        c0343l = this.f2111c;
                                        R(c0343l);
                                        c0343l.h();
                                        c0343l.i();
                                        if (iO > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        AbstractC0066n.a(z2);
                                        if (iMax > 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        AbstractC0066n.a(z3);
                                        AbstractC0066n.e(strZ);
                                        cursorQuery = c0343l.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                arrayList2 = new ArrayList();
                                                length = 0;
                                                while (true) {
                                                    j3 = cursorQuery.getLong(i6);
                                                    try {
                                                        byte[] blob = cursorQuery.getBlob(i5);
                                                        d4 d4Var = c0343l.f1885b.f2115g;
                                                        R(d4Var);
                                                        try {
                                                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                            bArr = new byte[1024];
                                                            j2 = jA;
                                                            while (true) {
                                                                try {
                                                                    try {
                                                                        i4 = gZIPInputStream.read(bArr);
                                                                        if (i4 <= 0) {
                                                                            break;
                                                                        } else {
                                                                            byteArrayOutputStream.write(bArr, 0, i4);
                                                                        }
                                                                    } catch (SQLiteException e5) {
                                                                        e = e5;
                                                                        c0343l.f2160a.f().r().c("Error querying bundles. appId", C0320g1.z(strZ), e);
                                                                        listEmptyList = Collections.emptyList();
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                    }
                                                                } catch (IOException e6) {
                                                                    e = e6;
                                                                    try {
                                                                        d4Var.f2160a.f().r().b("Failed to ungzip content", e);
                                                                        throw e;
                                                                    } catch (IOException e7) {
                                                                        e = e7;
                                                                        c0343l.f2160a.f().r().c("Failed to unzip queued bundle. appId", C0320g1.z(strZ), e);
                                                                        if (cursorQuery.moveToNext()) {
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                        cursorQuery.close();
                                                                        listEmptyList = arrayList2;
                                                                        if (!listEmptyList.isEmpty()) {
                                                                            if (V(strZ).i(EnumC0078a.AD_STORAGE)) {
                                                                                it = listEmptyList.iterator();
                                                                                while (true) {
                                                                                    if (!it.hasNext()) {
                                                                                        strM = null;
                                                                                        break;
                                                                                    }
                                                                                    v2 = (com.google.android.gms.internal.measurement.V1) ((Pair) it.next()).first;
                                                                                    if (!v2.M().isEmpty()) {
                                                                                        strM = v2.M();
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                if (strM != null) {
                                                                                    for (i3 = 0; i3 < listEmptyList.size(); i3++) {
                                                                                        v1 = (com.google.android.gms.internal.measurement.V1) ((Pair) listEmptyList.get(i3)).first;
                                                                                        if (v1.M().isEmpty()) {
                                                                                            listEmptyList = listEmptyList.subList(0, i3);
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            s1D = com.google.android.gms.internal.measurement.T1.D();
                                                                            size = listEmptyList.size();
                                                                            arrayList = new ArrayList(listEmptyList.size());
                                                                            if (U().C(strZ)) {
                                                                                z4 = false;
                                                                            } else {
                                                                                z4 = false;
                                                                            }
                                                                            zI = V(strZ).i(EnumC0078a.AD_STORAGE);
                                                                            zI2 = V(strZ).i(EnumC0078a.ANALYTICS_STORAGE);
                                                                            g6.c();
                                                                            if (U().B(null, V0.f1979n0)) {
                                                                                z5 = false;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                            i2 = 0;
                                                                            while (i2 < size) {
                                                                                u1 = (com.google.android.gms.internal.measurement.U1) ((com.google.android.gms.internal.measurement.V1) ((Pair) listEmptyList.get(i2)).first).A();
                                                                                arrayList.add((Long) ((Pair) listEmptyList.get(i2)).second);
                                                                                U().q();
                                                                                u1.d0(74029L);
                                                                                long j5 = j2;
                                                                                u1.c0(j5);
                                                                                this.f2120l.e();
                                                                                u1.Y(false);
                                                                                if (!z4) {
                                                                                    u1.B0();
                                                                                }
                                                                                if (!zI) {
                                                                                    u1.I0();
                                                                                    u1.E0();
                                                                                }
                                                                                if (!zI2) {
                                                                                    u1.y0();
                                                                                }
                                                                                h(strZ, u1);
                                                                                if (!z5) {
                                                                                    u1.J0();
                                                                                }
                                                                                if (U().B(strZ, V0.f1947V)) {
                                                                                    byte[] bArrJ = ((com.google.android.gms.internal.measurement.V1) u1.m()).j();
                                                                                    d4 d4Var2 = this.f2115g;
                                                                                    R(d4Var2);
                                                                                    u1.A(d4Var2.x(bArrJ));
                                                                                }
                                                                                s1D.r(u1);
                                                                                i2++;
                                                                                j2 = j5;
                                                                            }
                                                                            long j6 = j2;
                                                                            if (Log.isLoggable(f().C(), 2)) {
                                                                                d4 d4Var3 = this.f2115g;
                                                                                R(d4Var3);
                                                                                strD = d4Var3.D((com.google.android.gms.internal.measurement.T1) s1D.m());
                                                                            } else {
                                                                                strD = null;
                                                                            }
                                                                            R(this.f2115g);
                                                                            byte[] bArrJ2 = ((com.google.android.gms.internal.measurement.T1) s1D.m()).j();
                                                                            E1 e1 = this.f2118j.f1885b.f2109a;
                                                                            R(e1);
                                                                            strW = e1.w(strZ);
                                                                            if (TextUtils.isEmpty(strW)) {
                                                                                string2 = (String) V0.f1986r.a(null);
                                                                            } else {
                                                                                Uri uri = Uri.parse((String) V0.f1986r.a(null));
                                                                                Uri.Builder builderBuildUpon = uri.buildUpon();
                                                                                builderBuildUpon.authority(strW + "." + uri.getAuthority());
                                                                                string2 = builderBuildUpon.build().toString();
                                                                            }
                                                                            try {
                                                                                URL url = new URL(string2);
                                                                                AbstractC0066n.a(!arrayList.isEmpty());
                                                                                if (this.f2132x != null) {
                                                                                    f().r().a("Set uploading progress before finishing the previous upload");
                                                                                } else {
                                                                                    this.f2132x = new ArrayList(arrayList);
                                                                                }
                                                                                this.f2117i.f2572h.b(j6);
                                                                                f().v().d("Uploading data. app, uncompressed size, data", size > 0 ? s1D.s(0).S1() : "?", Integer.valueOf(bArrJ2.length), strD);
                                                                                this.f2128t = true;
                                                                                C0345l1 c0345l2 = this.f2110b;
                                                                                R(c0345l2);
                                                                                U3 u3 = new U3(this, strZ);
                                                                                c0345l2.h();
                                                                                c0345l2.i();
                                                                                AbstractC0066n.i(url);
                                                                                AbstractC0066n.i(bArrJ2);
                                                                                AbstractC0066n.i(u3);
                                                                                c0345l2.f2160a.c().y(new RunnableC0340k1(c0345l2, strZ, url, bArrJ2, null, u3));
                                                                            } catch (MalformedURLException unused) {
                                                                                f().r().c("Failed to parse upload URL. Not uploading. appId", C0320g1.z(strZ), string2);
                                                                            }
                                                                        }
                                                                        this.f2129u = false;
                                                                        K();
                                                                    }
                                                                }
                                                            }
                                                            gZIPInputStream.close();
                                                            byteArrayInputStream.close();
                                                            byteArray = byteArrayOutputStream.toByteArray();
                                                            if (arrayList2.isEmpty()) {
                                                            }
                                                            try {
                                                                u2 = (com.google.android.gms.internal.measurement.U1) d4.C(com.google.android.gms.internal.measurement.V1.O1(), byteArray);
                                                                if (!cursorQuery.isNull(2)) {
                                                                    u2.X(cursorQuery.getInt(2));
                                                                }
                                                                length += byteArray.length;
                                                                arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.V1) u2.m(), Long.valueOf(j3)));
                                                            } catch (IOException e8) {
                                                                c0343l.f2160a.f().r().c("Failed to merge queued bundle. appId", C0320g1.z(strZ), e8);
                                                            }
                                                        } catch (IOException e9) {
                                                            e = e9;
                                                            j2 = jA;
                                                        }
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                        j2 = jA;
                                                    }
                                                    if (cursorQuery.moveToNext()) {
                                                        break;
                                                        break;
                                                    } else {
                                                        break;
                                                        break;
                                                    }
                                                    jA = j2;
                                                    i5 = 1;
                                                    i6 = 0;
                                                }
                                                cursorQuery.close();
                                                listEmptyList = arrayList2;
                                            } else {
                                                listEmptyList = Collections.emptyList();
                                                cursorQuery.close();
                                                j2 = jA;
                                            }
                                        } catch (SQLiteException e11) {
                                            e = e11;
                                            j2 = jA;
                                        }
                                        if (!listEmptyList.isEmpty()) {
                                            if (V(strZ).i(EnumC0078a.AD_STORAGE)) {
                                                it = listEmptyList.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        strM = null;
                                                        break;
                                                    }
                                                    v2 = (com.google.android.gms.internal.measurement.V1) ((Pair) it.next()).first;
                                                    if (!v2.M().isEmpty()) {
                                                        strM = v2.M();
                                                        break;
                                                    }
                                                }
                                                if (strM != null) {
                                                    while (i3 < listEmptyList.size()) {
                                                        v1 = (com.google.android.gms.internal.measurement.V1) ((Pair) listEmptyList.get(i3)).first;
                                                        if (v1.M().isEmpty()) {
                                                            listEmptyList = listEmptyList.subList(0, i3);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            s1D = com.google.android.gms.internal.measurement.T1.D();
                                            size = listEmptyList.size();
                                            arrayList = new ArrayList(listEmptyList.size());
                                            if (U().C(strZ)) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                            }
                                            zI = V(strZ).i(EnumC0078a.AD_STORAGE);
                                            zI2 = V(strZ).i(EnumC0078a.ANALYTICS_STORAGE);
                                            g6.c();
                                            if (U().B(null, V0.f1979n0)) {
                                                z5 = false;
                                            } else {
                                                z5 = false;
                                            }
                                            i2 = 0;
                                            while (i2 < size) {
                                                u1 = (com.google.android.gms.internal.measurement.U1) ((com.google.android.gms.internal.measurement.V1) ((Pair) listEmptyList.get(i2)).first).A();
                                                arrayList.add((Long) ((Pair) listEmptyList.get(i2)).second);
                                                U().q();
                                                u1.d0(74029L);
                                                long j7 = j2;
                                                u1.c0(j7);
                                                this.f2120l.e();
                                                u1.Y(false);
                                                if (!z4) {
                                                    u1.B0();
                                                }
                                                if (!zI) {
                                                    u1.I0();
                                                    u1.E0();
                                                }
                                                if (!zI2) {
                                                    u1.y0();
                                                }
                                                h(strZ, u1);
                                                if (!z5) {
                                                    u1.J0();
                                                }
                                                if (U().B(strZ, V0.f1947V)) {
                                                    byte[] bArrJ3 = ((com.google.android.gms.internal.measurement.V1) u1.m()).j();
                                                    d4 d4Var4 = this.f2115g;
                                                    R(d4Var4);
                                                    u1.A(d4Var4.x(bArrJ3));
                                                }
                                                s1D.r(u1);
                                                i2++;
                                                j2 = j7;
                                            }
                                            long j8 = j2;
                                            if (Log.isLoggable(f().C(), 2)) {
                                                d4 d4Var5 = this.f2115g;
                                                R(d4Var5);
                                                strD = d4Var5.D((com.google.android.gms.internal.measurement.T1) s1D.m());
                                            } else {
                                                strD = null;
                                            }
                                            R(this.f2115g);
                                            byte[] bArrJ4 = ((com.google.android.gms.internal.measurement.T1) s1D.m()).j();
                                            E1 e12 = this.f2118j.f1885b.f2109a;
                                            R(e12);
                                            strW = e12.w(strZ);
                                            if (TextUtils.isEmpty(strW)) {
                                                Uri uri2 = Uri.parse((String) V0.f1986r.a(null));
                                                Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                builderBuildUpon2.authority(strW + "." + uri2.getAuthority());
                                                string2 = builderBuildUpon2.build().toString();
                                            } else {
                                                string2 = (String) V0.f1986r.a(null);
                                            }
                                            URL url2 = new URL(string2);
                                            AbstractC0066n.a(!arrayList.isEmpty());
                                            if (this.f2132x != null) {
                                                f().r().a("Set uploading progress before finishing the previous upload");
                                            } else {
                                                this.f2132x = new ArrayList(arrayList);
                                            }
                                            this.f2117i.f2572h.b(j8);
                                            f().v().d("Uploading data. app, uncompressed size, data", size > 0 ? s1D.s(0).S1() : "?", Integer.valueOf(bArrJ4.length), strD);
                                            this.f2128t = true;
                                            C0345l1 c0345l3 = this.f2110b;
                                            R(c0345l3);
                                            U3 u4 = new U3(this, strZ);
                                            c0345l3.h();
                                            c0345l3.i();
                                            AbstractC0066n.i(url2);
                                            AbstractC0066n.i(bArrJ4);
                                            AbstractC0066n.i(u4);
                                            c0345l3.f2160a.c().y(new RunnableC0340k1(c0345l3, strZ, url2, bArrJ4, null, u4));
                                        }
                                        this.f2129u = false;
                                        K();
                                    }
                                } catch (SQLiteException e13) {
                                    e = e13;
                                    cursorRawQuery2 = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (cursor4 != null) {
                                        cursor4.close();
                                    }
                                    throw th;
                                }
                                cursorRawQuery2.close();
                                this.f2134z = j4;
                            }
                            iO = U().o(strZ, V0.f1966h);
                            iMax = Math.max(0, U().o(strZ, V0.f1968i));
                            c0343l = this.f2111c;
                            R(c0343l);
                            c0343l.h();
                            c0343l.i();
                            if (iO > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            AbstractC0066n.a(z2);
                            if (iMax > 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            AbstractC0066n.a(z3);
                            AbstractC0066n.e(strZ);
                            try {
                                cursorQuery = c0343l.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZ}, null, null, "rowid", String.valueOf(iO));
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        listEmptyList = Collections.emptyList();
                                        cursorQuery.close();
                                        j2 = jA;
                                    } else {
                                        arrayList2 = new ArrayList();
                                        length = 0;
                                        while (true) {
                                            j3 = cursorQuery.getLong(i6);
                                            byte[] blob2 = cursorQuery.getBlob(i5);
                                            d4 d4Var6 = c0343l.f1885b.f2115g;
                                            R(d4Var6);
                                            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(blob2);
                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            bArr = new byte[1024];
                                            j2 = jA;
                                            while (true) {
                                                i4 = gZIPInputStream.read(bArr);
                                                if (i4 <= 0) {
                                                    break;
                                                    break;
                                                }
                                                byteArrayOutputStream.write(bArr, 0, i4);
                                            }
                                            gZIPInputStream.close();
                                            byteArrayInputStream2.close();
                                            byteArray = byteArrayOutputStream.toByteArray();
                                            if (arrayList2.isEmpty() && byteArray.length + length > iMax) {
                                                break;
                                            }
                                            u2 = (com.google.android.gms.internal.measurement.U1) d4.C(com.google.android.gms.internal.measurement.V1.O1(), byteArray);
                                            if (!cursorQuery.isNull(2)) {
                                                u2.X(cursorQuery.getInt(2));
                                            }
                                            length += byteArray.length;
                                            arrayList2.add(Pair.create((com.google.android.gms.internal.measurement.V1) u2.m(), Long.valueOf(j3)));
                                            if (cursorQuery.moveToNext() || length > iMax) {
                                                break;
                                                break;
                                            } else {
                                                jA = j2;
                                                i5 = 1;
                                                i6 = 0;
                                            }
                                        }
                                        cursorQuery.close();
                                        listEmptyList = arrayList2;
                                    }
                                    if (!listEmptyList.isEmpty()) {
                                        if (V(strZ).i(EnumC0078a.AD_STORAGE)) {
                                            it = listEmptyList.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    strM = null;
                                                    break;
                                                }
                                                v2 = (com.google.android.gms.internal.measurement.V1) ((Pair) it.next()).first;
                                                if (!v2.M().isEmpty()) {
                                                    strM = v2.M();
                                                    break;
                                                }
                                            }
                                            if (strM != null) {
                                                while (i3 < listEmptyList.size()) {
                                                    v1 = (com.google.android.gms.internal.measurement.V1) ((Pair) listEmptyList.get(i3)).first;
                                                    if (v1.M().isEmpty() && !v1.M().equals(strM)) {
                                                        listEmptyList = listEmptyList.subList(0, i3);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        s1D = com.google.android.gms.internal.measurement.T1.D();
                                        size = listEmptyList.size();
                                        arrayList = new ArrayList(listEmptyList.size());
                                        if (U().C(strZ) || !V(strZ).i(EnumC0078a.AD_STORAGE)) {
                                            z4 = false;
                                        } else {
                                            z4 = true;
                                        }
                                        zI = V(strZ).i(EnumC0078a.AD_STORAGE);
                                        zI2 = V(strZ).i(EnumC0078a.ANALYTICS_STORAGE);
                                        g6.c();
                                        if (U().B(null, V0.f1979n0) || !U().B(strZ, V0.f1983p0)) {
                                            z5 = false;
                                        } else {
                                            z5 = true;
                                        }
                                        i2 = 0;
                                        while (i2 < size) {
                                            u1 = (com.google.android.gms.internal.measurement.U1) ((com.google.android.gms.internal.measurement.V1) ((Pair) listEmptyList.get(i2)).first).A();
                                            arrayList.add((Long) ((Pair) listEmptyList.get(i2)).second);
                                            U().q();
                                            u1.d0(74029L);
                                            long j9 = j2;
                                            u1.c0(j9);
                                            this.f2120l.e();
                                            u1.Y(false);
                                            if (!z4) {
                                                u1.B0();
                                            }
                                            if (!zI) {
                                                u1.I0();
                                                u1.E0();
                                            }
                                            if (!zI2) {
                                                u1.y0();
                                            }
                                            h(strZ, u1);
                                            if (!z5) {
                                                u1.J0();
                                            }
                                            if (U().B(strZ, V0.f1947V)) {
                                                byte[] bArrJ5 = ((com.google.android.gms.internal.measurement.V1) u1.m()).j();
                                                d4 d4Var7 = this.f2115g;
                                                R(d4Var7);
                                                u1.A(d4Var7.x(bArrJ5));
                                            }
                                            s1D.r(u1);
                                            i2++;
                                            j2 = j9;
                                        }
                                        long j10 = j2;
                                        if (Log.isLoggable(f().C(), 2)) {
                                            d4 d4Var8 = this.f2115g;
                                            R(d4Var8);
                                            strD = d4Var8.D((com.google.android.gms.internal.measurement.T1) s1D.m());
                                        } else {
                                            strD = null;
                                        }
                                        R(this.f2115g);
                                        byte[] bArrJ6 = ((com.google.android.gms.internal.measurement.T1) s1D.m()).j();
                                        E1 e14 = this.f2118j.f1885b.f2109a;
                                        R(e14);
                                        strW = e14.w(strZ);
                                        if (TextUtils.isEmpty(strW)) {
                                            Uri uri3 = Uri.parse((String) V0.f1986r.a(null));
                                            Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                            builderBuildUpon3.authority(strW + "." + uri3.getAuthority());
                                            string2 = builderBuildUpon3.build().toString();
                                        } else {
                                            string2 = (String) V0.f1986r.a(null);
                                        }
                                        URL url3 = new URL(string2);
                                        AbstractC0066n.a(!arrayList.isEmpty());
                                        if (this.f2132x != null) {
                                            f().r().a("Set uploading progress before finishing the previous upload");
                                        } else {
                                            this.f2132x = new ArrayList(arrayList);
                                        }
                                        this.f2117i.f2572h.b(j10);
                                        f().v().d("Uploading data. app, uncompressed size, data", size > 0 ? s1D.s(0).S1() : "?", Integer.valueOf(bArrJ6.length), strD);
                                        this.f2128t = true;
                                        C0345l1 c0345l4 = this.f2110b;
                                        R(c0345l4);
                                        U3 u5 = new U3(this, strZ);
                                        c0345l4.h();
                                        c0345l4.i();
                                        AbstractC0066n.i(url3);
                                        AbstractC0066n.i(bArrJ6);
                                        AbstractC0066n.i(u5);
                                        c0345l4.f2160a.c().y(new RunnableC0340k1(c0345l4, strZ, url3, bArrJ6, null, u5));
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    cursor3 = cursorQuery;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e15) {
                                e = e15;
                                j2 = jA;
                                cursorQuery = null;
                            } catch (Throwable th6) {
                                th = th6;
                                cursor3 = null;
                            }
                        }
                        this.f2129u = false;
                    } else {
                        f().v().a("Network not connected, ignoring upload request");
                        M();
                        this.f2129u = false;
                    }
                }
            }
            K();
        } catch (Throwable th7) {
            this.f2129u = false;
            K();
            throw th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x016c A[Catch: all -> 0x014b, TRY_ENTER, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0183 A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0193  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e7 A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01f5 A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0206 A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x020c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0210 A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02ab A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:28:0x0124, B:31:0x0135, B:33:0x013f, B:39:0x014f, B:89:0x02de, B:98:0x0314, B:100:0x0352, B:102:0x0357, B:103:0x036e, B:107:0x0381, B:109:0x0399, B:111:0x03a0, B:112:0x03b7, B:117:0x03e1, B:121:0x0404, B:122:0x041b, B:125:0x042c, B:128:0x0449, B:129:0x045d, B:131:0x0467, B:133:0x0474, B:135:0x047a, B:136:0x0483, B:137:0x0491, B:139:0x04a6, B:149:0x04dc, B:150:0x04f1, B:152:0x0516, B:155:0x052e, B:158:0x0571, B:160:0x059d, B:162:0x05dc, B:163:0x05e1, B:165:0x05e9, B:166:0x05ee, B:168:0x05f6, B:169:0x05fb, B:171:0x060b, B:173:0x0619, B:175:0x0621, B:176:0x0626, B:178:0x062f, B:179:0x0633, B:181:0x0640, B:182:0x0645, B:184:0x066c, B:186:0x0674, B:187:0x0679, B:189:0x0681, B:190:0x0684, B:192:0x069c, B:195:0x06a5, B:196:0x06bf, B:198:0x06c5, B:200:0x06d9, B:202:0x06e5, B:204:0x06f2, B:208:0x070c, B:209:0x071c, B:213:0x0726, B:214:0x0729, B:216:0x0747, B:218:0x074b, B:220:0x075d, B:222:0x0761, B:224:0x076c, B:225:0x0775, B:227:0x07b4, B:229:0x07be, B:230:0x07c1, B:232:0x07ce, B:234:0x07ee, B:235:0x07fb, B:236:0x0831, B:238:0x0839, B:240:0x0843, B:241:0x0850, B:243:0x085a, B:244:0x0867, B:245:0x0873, B:247:0x0879, B:249:0x08a9, B:250:0x08ef, B:252:0x08f9, B:253:0x08fc, B:254:0x0908, B:256:0x090e, B:265:0x095b, B:266:0x09a9, B:268:0x09b8, B:287:0x0a27, B:273:0x09d3, B:274:0x09d6, B:259:0x091a, B:261:0x0946, B:286:0x0a12, B:284:0x09fa, B:285:0x0a11, B:159:0x058f, B:146:0x04c2, B:92:0x02f4, B:93:0x02fb, B:95:0x0301, B:97:0x030d, B:44:0x0160, B:47:0x016c, B:49:0x0183, B:55:0x01a1, B:63:0x01e1, B:65:0x01e7, B:67:0x01f5, B:69:0x0206, B:72:0x0210, B:85:0x02a0, B:87:0x02ab, B:74:0x023d, B:75:0x0257, B:77:0x0265, B:84:0x0285, B:83:0x0272, B:58:0x01af, B:62:0x01d7), top: B:301:0x0124, inners: #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02dc  */
    final void D(C0392v c0392v, o4 o4Var) throws Throwable {
        String strP;
        long jLongValue;
        String str;
        String upperCase;
        String strConcat;
        g4 g4VarX;
        String str2;
        C0343l c0343l;
        String str3;
        g4 g4Var;
        g4 g4Var2;
        C0343l c0343l2;
        Object obj;
        double dDoubleValue;
        long length;
        long jDelete;
        r rVarC;
        ArrayList arrayList;
        com.google.android.gms.internal.measurement.U1 u1;
        int i2;
        AbstractC0066n.i(o4Var);
        AbstractC0066n.e(o4Var.f2373i);
        long jNanoTime = System.nanoTime();
        c().h();
        g();
        String str4 = o4Var.f2373i;
        R(this.f2115g);
        if (!d4.m(c0392v, o4Var)) {
            return;
        }
        if (!o4Var.f2380p) {
            S(o4Var);
            return;
        }
        E1 e1 = this.f2109a;
        R(e1);
        String str5 = "_err";
        if (e1.F(str4, c0392v.f2525i)) {
            f().w().c("Dropping blocked event. appId", C0320g1.z(str4), this.f2120l.D().d(c0392v.f2525i));
            E1 e2 = this.f2109a;
            R(e2);
            if (!e2.D(str4)) {
                E1 e3 = this.f2109a;
                R(e3);
                if (!e3.G(str4)) {
                    if ("_err".equals(c0392v.f2525i)) {
                        return;
                    }
                    h0().B(this.f2108E, str4, 11, "_ev", c0392v.f2525i, 0);
                    return;
                }
            }
            C0343l c0343l3 = this.f2111c;
            R(c0343l3);
            C0356n2 c0356n2R = c0343l3.R(str4);
            if (c0356n2R != null) {
                long jAbs = Math.abs(a().a() - Math.max(c0356n2R.V(), c0356n2R.M()));
                U();
                if (jAbs > ((Long) V0.f1926A.a(null)).longValue()) {
                    f().q().a("Fetching config for blocked app");
                    i(c0356n2R);
                    return;
                }
                return;
            }
            return;
        }
        C0325h1 c0325h1B = C0325h1.b(c0392v);
        h0().A(c0325h1B, U().n(str4));
        C0392v c0392vA = c0325h1B.a();
        if (Log.isLoggable(f().C(), 2)) {
            f().v().b("Logging event", this.f2120l.D().c(c0392vA));
        }
        C0343l c0343l4 = this.f2111c;
        R(c0343l4);
        c0343l4.e0();
        try {
            S(o4Var);
            boolean z2 = "ecommerce_purchase".equals(c0392vA.f2525i) || "purchase".equals(c0392vA.f2525i) || "refund".equals(c0392vA.f2525i);
            if ("_iap".equals(c0392vA.f2525i)) {
                strP = c0392vA.f2526j.p("currency");
                if (z2) {
                    dDoubleValue = c0392vA.f2526j.j("value").doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = c0392vA.f2526j.k("value").longValue() * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                        f().w().c("Data lost. Currency value is too big. appId", C0320g1.z(str4), Double.valueOf(dDoubleValue));
                        C0343l c0343l5 = this.f2111c;
                        R(c0343l5);
                        c0343l5.o();
                        C0343l c0343l6 = this.f2111c;
                        R(c0343l6);
                        c0343l6.f0();
                        return;
                    }
                    jLongValue = Math.round(dDoubleValue);
                    if ("refund".equals(c0392vA.f2525i)) {
                        jLongValue = -jLongValue;
                    }
                } else {
                    str5 = "_err";
                    jLongValue = c0392vA.f2526j.k("value").longValue();
                }
                if (TextUtils.isEmpty(strP)) {
                    str = str5;
                } else {
                    upperCase = strP.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        C0343l c0343l7 = this.f2111c;
                        R(c0343l7);
                        g4VarX = c0343l7.X(str4, strConcat);
                        if (g4VarX != null) {
                            obj = g4VarX.f2205e;
                            if (obj instanceof Long) {
                                g4Var = new g4(str4, c0392vA.f2527k, strConcat, a().a(), Long.valueOf(((Long) obj).longValue() + jLongValue));
                                str = str5;
                            } else {
                                str2 = str5;
                                c0343l = this.f2111c;
                                R(c0343l);
                                int iO = U().o(str4, V0.f1931F) - 1;
                                AbstractC0066n.e(str4);
                                c0343l.h();
                                c0343l.i();
                                try {
                                    str3 = str2;
                                    try {
                                        c0343l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iO)});
                                    } catch (SQLiteException e4) {
                                        e = e4;
                                        c0343l.f2160a.f().r().c("Error pruning currencies. appId", C0320g1.z(str4), e);
                                    }
                                } catch (SQLiteException e5) {
                                    e = e5;
                                    str3 = str2;
                                }
                                str = str3;
                                g4Var = new g4(str4, c0392vA.f2527k, strConcat, a().a(), Long.valueOf(jLongValue));
                            }
                        } else {
                            str2 = str5;
                            c0343l = this.f2111c;
                            R(c0343l);
                            int iO2 = U().o(str4, V0.f1931F) - 1;
                            AbstractC0066n.e(str4);
                            c0343l.h();
                            c0343l.i();
                            str3 = str2;
                            c0343l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iO2)});
                            str = str3;
                            g4Var = new g4(str4, c0392vA.f2527k, strConcat, a().a(), Long.valueOf(jLongValue));
                        }
                        g4Var2 = g4Var;
                        c0343l2 = this.f2111c;
                        R(c0343l2);
                        if (!c0343l2.x(g4Var2)) {
                            f().r().d("Too many unique user properties are set. Ignoring user property. appId", C0320g1.z(str4), this.f2120l.D().f(g4Var2.f2203c), g4Var2.f2205e);
                            h0().B(this.f2108E, str4, 9, null, null, 0);
                        }
                    } else {
                        str = str5;
                    }
                }
            } else if (z2) {
                z2 = true;
                strP = c0392vA.f2526j.p("currency");
                if (z2) {
                    dDoubleValue = c0392vA.f2526j.j("value").doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = c0392vA.f2526j.k("value").longValue() * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d) {
                    }
                    f().w().c("Data lost. Currency value is too big. appId", C0320g1.z(str4), Double.valueOf(dDoubleValue));
                    C0343l c0343l8 = this.f2111c;
                    R(c0343l8);
                    c0343l8.o();
                    C0343l c0343l9 = this.f2111c;
                    R(c0343l9);
                    c0343l9.f0();
                    return;
                }
                str5 = "_err";
                jLongValue = c0392vA.f2526j.k("value").longValue();
                if (TextUtils.isEmpty(strP)) {
                    upperCase = strP.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        C0343l c0343l10 = this.f2111c;
                        R(c0343l10);
                        g4VarX = c0343l10.X(str4, strConcat);
                        if (g4VarX != null) {
                            obj = g4VarX.f2205e;
                            if (obj instanceof Long) {
                                str2 = str5;
                                c0343l = this.f2111c;
                                R(c0343l);
                                int iO3 = U().o(str4, V0.f1931F) - 1;
                                AbstractC0066n.e(str4);
                                c0343l.h();
                                c0343l.i();
                                str3 = str2;
                                c0343l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iO3)});
                                str = str3;
                                g4Var = new g4(str4, c0392vA.f2527k, strConcat, a().a(), Long.valueOf(jLongValue));
                            } else {
                                g4Var = new g4(str4, c0392vA.f2527k, strConcat, a().a(), Long.valueOf(((Long) obj).longValue() + jLongValue));
                                str = str5;
                            }
                        } else {
                            str2 = str5;
                            c0343l = this.f2111c;
                            R(c0343l);
                            int iO4 = U().o(str4, V0.f1931F) - 1;
                            AbstractC0066n.e(str4);
                            c0343l.h();
                            c0343l.i();
                            str3 = str2;
                            c0343l.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iO4)});
                            str = str3;
                            g4Var = new g4(str4, c0392vA.f2527k, strConcat, a().a(), Long.valueOf(jLongValue));
                        }
                        g4Var2 = g4Var;
                        c0343l2 = this.f2111c;
                        R(c0343l2);
                        if (!c0343l2.x(g4Var2)) {
                            f().r().d("Too many unique user properties are set. Ignoring user property. appId", C0320g1.z(str4), this.f2120l.D().f(g4Var2.f2203c), g4Var2.f2205e);
                            h0().B(this.f2108E, str4, 9, null, null, 0);
                        }
                    } else {
                        str = str5;
                    }
                } else {
                    str = str5;
                }
            } else {
                str = "_err";
            }
            boolean zX = j4.X(c0392vA.f2525i);
            boolean zEquals = str.equals(c0392vA.f2525i);
            h0();
            C0382t c0382t = c0392vA.f2526j;
            if (c0382t == null) {
                length = 0;
            } else {
                C0377s c0377s = new C0377s(c0382t);
                length = 0;
                while (c0377s.hasNext()) {
                    Object objL = c0382t.l(c0377s.next());
                    if (objL instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objL).length;
                    }
                }
            }
            C0343l c0343l11 = this.f2111c;
            R(c0343l11);
            C0333j c0333jU = c0343l11.U(F(), str4, length + 1, true, zX, false, zEquals, false);
            long j2 = c0333jU.f2237b;
            U();
            long jIntValue = j2 - ((long) ((Integer) V0.f1974l.a(null)).intValue());
            if (jIntValue > 0) {
                if (jIntValue % 1000 == 1) {
                    f().r().c("Data loss. Too many events logged. appId, count", C0320g1.z(str4), Long.valueOf(c0333jU.f2237b));
                }
                C0343l c0343l12 = this.f2111c;
                R(c0343l12);
                c0343l12.o();
                C0343l c0343l13 = this.f2111c;
                R(c0343l13);
                c0343l13.f0();
                return;
            }
            if (zX) {
                long j3 = c0333jU.f2236a;
                U();
                long jIntValue2 = j3 - ((long) ((Integer) V0.f1978n.a(null)).intValue());
                if (jIntValue2 > 0) {
                    if (jIntValue2 % 1000 == 1) {
                        f().r().c("Data loss. Too many public events logged. appId, count", C0320g1.z(str4), Long.valueOf(c0333jU.f2236a));
                    }
                    h0().B(this.f2108E, str4, 16, "_ev", c0392vA.f2525i, 0);
                    C0343l c0343l14 = this.f2111c;
                    R(c0343l14);
                    c0343l14.o();
                    C0343l c0343l15 = this.f2111c;
                    R(c0343l15);
                    c0343l15.f0();
                    return;
                }
            }
            if (zEquals) {
                long jMax = c0333jU.f2239d - ((long) Math.max(0, Math.min(1000000, U().o(o4Var.f2373i, V0.f1976m))));
                if (jMax > 0) {
                    if (jMax == 1) {
                        f().r().c("Too many error events logged. appId, count", C0320g1.z(str4), Long.valueOf(c0333jU.f2239d));
                    }
                    C0343l c0343l16 = this.f2111c;
                    R(c0343l16);
                    c0343l16.o();
                    C0343l c0343l17 = this.f2111c;
                    R(c0343l17);
                    c0343l17.f0();
                    return;
                }
            }
            Bundle bundleH = c0392vA.f2526j.h();
            h0().C(bundleH, "_o", c0392vA.f2527k);
            if (h0().T(str4)) {
                h0().C(bundleH, "_dbg", 1L);
                h0().C(bundleH, "_r", 1L);
            }
            if ("_s".equals(c0392vA.f2525i)) {
                C0343l c0343l18 = this.f2111c;
                R(c0343l18);
                g4 g4VarX2 = c0343l18.X(o4Var.f2373i, "_sno");
                if (g4VarX2 != null && (g4VarX2.f2205e instanceof Long)) {
                    h0().C(bundleH, "_sno", g4VarX2.f2205e);
                }
            }
            C0343l c0343l19 = this.f2111c;
            R(c0343l19);
            AbstractC0066n.e(str4);
            c0343l19.h();
            c0343l19.i();
            try {
                try {
                    jDelete = c0343l19.P().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, c0343l19.f2160a.z().o(str4, V0.f1984q))))});
                } catch (SQLiteException e6) {
                    e = e6;
                    c0343l19.f2160a.f().r().c("Error deleting over the limit events. appId", C0320g1.z(str4), e);
                    jDelete = 0;
                }
            } catch (SQLiteException e7) {
                e = e7;
            }
            if (jDelete > 0) {
                f().w().c("Data lost. Too many events stored on disk, deleted. appId", C0320g1.z(str4), Long.valueOf(jDelete));
            }
            C0368q c0368q = new C0368q(this.f2120l, c0392vA.f2527k, str4, c0392vA.f2525i, c0392vA.f2528l, 0L, bundleH);
            C0343l c0343l20 = this.f2111c;
            R(c0343l20);
            r rVarV = c0343l20.V(str4, c0368q.f2417b);
            if (rVarV == null) {
                C0343l c0343l21 = this.f2111c;
                R(c0343l21);
                if (c0343l21.O(str4) >= U().l(str4) && zX) {
                    f().r().d("Too many event names used, ignoring event. appId, name, supported count", C0320g1.z(str4), this.f2120l.D().d(c0368q.f2417b), Integer.valueOf(U().l(str4)));
                    h0().B(this.f2108E, str4, 8, null, null, 0);
                    C0343l c0343l22 = this.f2111c;
                    R(c0343l22);
                    c0343l22.f0();
                    return;
                }
                rVarC = new r(str4, c0368q.f2417b, 0L, 0L, 0L, c0368q.f2419d, 0L, null, null, null, null);
            } else {
                c0368q = c0368q.a(this.f2120l, rVarV.f2441f);
                rVarC = rVarV.c(c0368q.f2419d);
            }
            C0343l c0343l23 = this.f2111c;
            R(c0343l23);
            c0343l23.q(rVarC);
            c().h();
            g();
            AbstractC0066n.i(c0368q);
            AbstractC0066n.i(o4Var);
            AbstractC0066n.e(c0368q.f2416a);
            AbstractC0066n.a(c0368q.f2416a.equals(o4Var.f2373i));
            com.google.android.gms.internal.measurement.U1 u1O1 = com.google.android.gms.internal.measurement.V1.O1();
            u1O1.V(1);
            u1O1.Q("android");
            if (!TextUtils.isEmpty(o4Var.f2373i)) {
                u1O1.u(o4Var.f2373i);
            }
            if (!TextUtils.isEmpty(o4Var.f2376l)) {
                u1O1.w(o4Var.f2376l);
            }
            if (!TextUtils.isEmpty(o4Var.f2375k)) {
                u1O1.x(o4Var.f2375k);
            }
            g6.c();
            if (U().B(null, V0.f1979n0) && U().B(o4Var.f2373i, V0.f1983p0) && !TextUtils.isEmpty(o4Var.f2372F)) {
                u1O1.Z(o4Var.f2372F);
            }
            long j4 = o4Var.f2382r;
            if (j4 != -2147483648L) {
                u1O1.y((int) j4);
            }
            u1O1.M(o4Var.f2377m);
            if (!TextUtils.isEmpty(o4Var.f2374j)) {
                u1O1.L(o4Var.f2374j);
            }
            u1O1.C(V((String) AbstractC0066n.i(o4Var.f2373i)).c(C0079b.b(o4Var.f2370D)).h());
            if (u1O1.i0().isEmpty() && !TextUtils.isEmpty(o4Var.f2389y)) {
                u1O1.t(o4Var.f2389y);
            }
            long j5 = o4Var.f2378n;
            if (j5 != 0) {
                u1O1.D(j5);
            }
            u1O1.G(o4Var.f2367A);
            d4 d4Var = this.f2115g;
            R(d4Var);
            Map mapC = V0.c(d4Var.f1885b.f2120l.d());
            if (mapC != null && !mapC.isEmpty()) {
                arrayList = new ArrayList();
                int iIntValue = ((Integer) V0.f1942Q.a(null)).intValue();
                for (Map.Entry entry : mapC.entrySet()) {
                    if (((String) entry.getKey()).startsWith("measurement.id.")) {
                        try {
                            int i3 = Integer.parseInt((String) entry.getValue());
                            if (i3 != 0) {
                                arrayList.add(Integer.valueOf(i3));
                                if (arrayList.size() >= iIntValue) {
                                    d4Var.f2160a.f().w().b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                    break;
                                }
                                continue;
                            } else {
                                continue;
                            }
                        } catch (NumberFormatException e8) {
                            d4Var.f2160a.f().w().b("Experiment ID NumberFormatException", e8);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                C0343l c0343l24 = this.f2111c;
                R(c0343l24);
                c0343l24.f0();
                throw th;
            }
            arrayList = null;
            if (arrayList != null) {
                u1O1.s0(arrayList);
            }
            C0079b c0079bC = V((String) AbstractC0066n.i(o4Var.f2373i)).c(C0079b.b(o4Var.f2370D));
            EnumC0078a enumC0078a = EnumC0078a.AD_STORAGE;
            if (c0079bC.i(enumC0078a) && o4Var.f2387w) {
                Pair pairN = this.f2117i.n(o4Var.f2373i, c0079bC);
                if (!TextUtils.isEmpty((CharSequence) pairN.first) && o4Var.f2387w) {
                    u1O1.W((String) pairN.first);
                    Object obj2 = pairN.second;
                    if (obj2 != null) {
                        u1O1.O(((Boolean) obj2).booleanValue());
                    }
                }
            }
            this.f2120l.A().k();
            u1O1.E(Build.MODEL);
            this.f2120l.A().k();
            u1O1.P(Build.VERSION.RELEASE);
            u1O1.b0((int) this.f2120l.A().p());
            u1O1.f0(this.f2120l.A().q());
            if (this.f2120l.o()) {
                u1O1.h0();
                if (!TextUtils.isEmpty(null)) {
                    u1O1.F(null);
                }
            }
            C0343l c0343l25 = this.f2111c;
            R(c0343l25);
            C0356n2 c0356n2R2 = c0343l25.R(o4Var.f2373i);
            if (c0356n2R2 == null) {
                c0356n2R2 = new C0356n2(this.f2120l, o4Var.f2373i);
                c0356n2R2.h(i0(c0079bC));
                c0356n2R2.v(o4Var.f2383s);
                c0356n2R2.w(o4Var.f2374j);
                if (c0079bC.i(enumC0078a)) {
                    c0356n2R2.F(this.f2117i.o(o4Var.f2373i, o4Var.f2387w));
                }
                c0356n2R2.B(0L);
                c0356n2R2.C(0L);
                c0356n2R2.z(0L);
                c0356n2R2.j(o4Var.f2375k);
                c0356n2R2.k(o4Var.f2382r);
                c0356n2R2.i(o4Var.f2376l);
                c0356n2R2.x(o4Var.f2377m);
                c0356n2R2.s(o4Var.f2378n);
                c0356n2R2.D(o4Var.f2380p);
                c0356n2R2.t(o4Var.f2367A);
                C0343l c0343l26 = this.f2111c;
                R(c0343l26);
                c0343l26.p(c0356n2R2);
            }
            if (c0079bC.i(EnumC0078a.ANALYTICS_STORAGE) && !TextUtils.isEmpty(c0356n2R2.e0())) {
                u1O1.v((String) AbstractC0066n.i(c0356n2R2.e0()));
            }
            if (!TextUtils.isEmpty(c0356n2R2.h0())) {
                u1O1.K((String) AbstractC0066n.i(c0356n2R2.h0()));
            }
            C0343l c0343l27 = this.f2111c;
            R(c0343l27);
            List listC0 = c0343l27.c0(o4Var.f2373i);
            for (int i4 = 0; i4 < listC0.size(); i4++) {
                C0129d2 c0129d2G = C0137e2.G();
                c0129d2G.w(((g4) listC0.get(i4)).f2203c);
                c0129d2G.x(((g4) listC0.get(i4)).f2204d);
                d4 d4Var2 = this.f2115g;
                R(d4Var2);
                d4Var2.K(c0129d2G, ((g4) listC0.get(i4)).f2205e);
                u1O1.w0(c0129d2G);
            }
            try {
                C0343l c0343l28 = this.f2111c;
                R(c0343l28);
                com.google.android.gms.internal.measurement.V1 v1 = (com.google.android.gms.internal.measurement.V1) u1O1.m();
                c0343l28.h();
                c0343l28.i();
                AbstractC0066n.i(v1);
                AbstractC0066n.e(v1.S1());
                byte[] bArrJ = v1.j();
                d4 d4Var3 = c0343l28.f1885b.f2115g;
                R(d4Var3);
                long jX = d4Var3.x(bArrJ);
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", v1.S1());
                contentValues.put("metadata_fingerprint", Long.valueOf(jX));
                contentValues.put("metadata", bArrJ);
                try {
                    u1 = u1O1;
                    try {
                        try {
                            c0343l28.P().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                            C0343l c0343l29 = this.f2111c;
                            R(c0343l29);
                            C0377s c0377s2 = new C0377s(c0368q.f2421f);
                            while (true) {
                                if (!c0377s2.hasNext()) {
                                    E1 e9 = this.f2109a;
                                    R(e9);
                                    boolean zE = e9.E(c0368q.f2416a, c0368q.f2417b);
                                    C0343l c0343l30 = this.f2111c;
                                    R(c0343l30);
                                    C0333j c0333jT = c0343l30.T(F(), c0368q.f2416a, false, false, false, false, false);
                                    if (!zE || c0333jT.f2240e >= U().o(c0368q.f2416a, V0.f1982p)) {
                                        i2 = 0;
                                        break;
                                    }
                                } else if ("_r".equals(c0377s2.next())) {
                                }
                                i2 = 1;
                                break;
                            }
                            c0343l29.h();
                            c0343l29.i();
                            AbstractC0066n.i(c0368q);
                            AbstractC0066n.e(c0368q.f2416a);
                            d4 d4Var4 = c0343l29.f1885b.f2115g;
                            R(d4Var4);
                            byte[] bArrJ2 = d4Var4.B(c0368q).j();
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("app_id", c0368q.f2416a);
                            contentValues2.put("name", c0368q.f2417b);
                            contentValues2.put("timestamp", Long.valueOf(c0368q.f2419d));
                            contentValues2.put("metadata_fingerprint", Long.valueOf(jX));
                            contentValues2.put("data", bArrJ2);
                            contentValues2.put("realtime", Integer.valueOf(i2));
                            try {
                                if (c0343l29.P().insert("raw_events", null, contentValues2) == -1) {
                                    c0343l29.f2160a.f().r().b("Failed to insert raw event (got -1). appId", C0320g1.z(c0368q.f2416a));
                                } else {
                                    this.f2123o = 0L;
                                }
                            } catch (SQLiteException e10) {
                                c0343l29.f2160a.f().r().c("Error storing raw event. appId", C0320g1.z(c0368q.f2416a), e10);
                            }
                        } catch (IOException e11) {
                            e = e11;
                            f().r().c("Data loss. Failed to insert raw event metadata. appId", C0320g1.z(u1.h0()), e);
                        }
                        C0343l c0343l31 = this.f2111c;
                        R(c0343l31);
                        c0343l31.o();
                        C0343l c0343l32 = this.f2111c;
                        R(c0343l32);
                        c0343l32.f0();
                        M();
                        f().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                    } catch (SQLiteException e12) {
                        e = e12;
                        SQLiteException sQLiteException = e;
                        c0343l28.f2160a.f().r().c("Error storing raw event metadata. appId", C0320g1.z(v1.S1()), sQLiteException);
                        throw sQLiteException;
                    }
                } catch (SQLiteException e13) {
                    e = e13;
                    u1 = u1O1;
                }
            } catch (IOException e14) {
                e = e14;
                u1 = u1O1;
            }
        } catch (Throwable th) {
            C0343l c0343l210 = this.f2111c;
            R(c0343l210);
            c0343l210.f0();
            throw th;
        }
    }

    final boolean E() {
        c().h();
        FileLock fileLock = this.f2130v;
        if (fileLock != null && fileLock.isValid()) {
            f().v().a("Storage concurrent access okay");
            return true;
        }
        this.f2111c.f2160a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.f2120l.d().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.f2131w = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.f2130v = fileLockTryLock;
            if (fileLockTryLock != null) {
                f().v().a("Storage concurrent access okay");
                return true;
            }
            f().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e2) {
            f().r().b("Failed to acquire storage lock", e2);
            return false;
        } catch (IOException e3) {
            f().r().b("Failed to access storage lock file", e3);
            return false;
        } catch (OverlappingFileLockException e4) {
            f().w().b("Storage lock already acquired", e4);
            return false;
        }
    }

    final long F() {
        long jA = a().a();
        C0411y3 c0411y3 = this.f2117i;
        c0411y3.i();
        c0411y3.h();
        long jA2 = c0411y3.f2573i.a();
        if (jA2 == 0) {
            jA2 = ((long) c0411y3.f2160a.N().u().nextInt(86400000)) + 1;
            c0411y3.f2573i.b(jA2);
        }
        return ((((jA + jA2) / 1000) / 60) / 60) / 24;
    }

    final C0356n2 S(o4 o4Var) {
        c().h();
        g();
        AbstractC0066n.i(o4Var);
        AbstractC0066n.e(o4Var.f2373i);
        if (!o4Var.f2371E.isEmpty()) {
            this.f2105B.put(o4Var.f2373i, new a4(this, o4Var.f2371E));
        }
        C0343l c0343l = this.f2111c;
        R(c0343l);
        C0356n2 c0356n2R = c0343l.R(o4Var.f2373i);
        C0079b c0079bC = V(o4Var.f2373i).c(C0079b.b(o4Var.f2370D));
        EnumC0078a enumC0078a = EnumC0078a.AD_STORAGE;
        String strO = c0079bC.i(enumC0078a) ? this.f2117i.o(o4Var.f2373i, o4Var.f2387w) : "";
        if (c0356n2R == null) {
            c0356n2R = new C0356n2(this.f2120l, o4Var.f2373i);
            if (c0079bC.i(EnumC0078a.ANALYTICS_STORAGE)) {
                c0356n2R.h(i0(c0079bC));
            }
            if (c0079bC.i(enumC0078a)) {
                c0356n2R.F(strO);
            }
        } else if (c0079bC.i(enumC0078a) && strO != null && !strO.equals(c0356n2R.a())) {
            c0356n2R.F(strO);
            if (o4Var.f2387w && !"00000000-0000-0000-0000-000000000000".equals(this.f2117i.n(o4Var.f2373i, c0079bC).first)) {
                c0356n2R.h(i0(c0079bC));
                C0343l c0343l2 = this.f2111c;
                R(c0343l2);
                if (c0343l2.X(o4Var.f2373i, "_id") != null) {
                    C0343l c0343l3 = this.f2111c;
                    R(c0343l3);
                    if (c0343l3.X(o4Var.f2373i, "_lair") == null) {
                        g4 g4Var = new g4(o4Var.f2373i, "auto", "_lair", a().a(), 1L);
                        C0343l c0343l4 = this.f2111c;
                        R(c0343l4);
                        c0343l4.x(g4Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(c0356n2R.e0()) && c0079bC.i(EnumC0078a.ANALYTICS_STORAGE)) {
            c0356n2R.h(i0(c0079bC));
        }
        c0356n2R.w(o4Var.f2374j);
        c0356n2R.f(o4Var.f2389y);
        if (!TextUtils.isEmpty(o4Var.f2383s)) {
            c0356n2R.v(o4Var.f2383s);
        }
        long j2 = o4Var.f2377m;
        if (j2 != 0) {
            c0356n2R.x(j2);
        }
        if (!TextUtils.isEmpty(o4Var.f2375k)) {
            c0356n2R.j(o4Var.f2375k);
        }
        c0356n2R.k(o4Var.f2382r);
        String str = o4Var.f2376l;
        if (str != null) {
            c0356n2R.i(str);
        }
        c0356n2R.s(o4Var.f2378n);
        c0356n2R.D(o4Var.f2380p);
        if (!TextUtils.isEmpty(o4Var.f2379o)) {
            c0356n2R.y(o4Var.f2379o);
        }
        c0356n2R.g(o4Var.f2387w);
        c0356n2R.E(o4Var.f2390z);
        c0356n2R.t(o4Var.f2367A);
        g6.c();
        if (U().B(null, V0.f1979n0) && U().B(o4Var.f2373i, V0.f1983p0)) {
            c0356n2R.H(o4Var.f2372F);
        }
        C0252u5.c();
        if (U().B(null, V0.f1975l0)) {
            c0356n2R.G(o4Var.f2368B);
        } else {
            C0252u5.c();
            if (U().B(null, V0.f1973k0)) {
                c0356n2R.G(null);
            }
        }
        if (c0356n2R.K()) {
            C0343l c0343l5 = this.f2111c;
            R(c0343l5);
            c0343l5.p(c0356n2R);
        }
        return c0356n2R;
    }

    public final C0293b T() {
        C0293b c0293b = this.f2114f;
        R(c0293b);
        return c0293b;
    }

    public final C0323h U() {
        return ((K1) AbstractC0066n.i(this.f2120l)).z();
    }

    final C0079b V(String str) {
        String string;
        C0079b c0079b = C0079b.f431b;
        c().h();
        g();
        C0079b c0079b2 = (C0079b) this.f2104A.get(str);
        if (c0079b2 != null) {
            return c0079b2;
        }
        C0343l c0343l = this.f2111c;
        R(c0343l);
        AbstractC0066n.i(str);
        c0343l.h();
        c0343l.i();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = c0343l.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                    string = "G1";
                }
                C0079b c0079bB = C0079b.b(string);
                A(str, c0079bB);
                return c0079bB;
            } catch (SQLiteException e2) {
                c0343l.f2160a.f().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final C0343l W() {
        C0343l c0343l = this.f2111c;
        R(c0343l);
        return c0343l;
    }

    public final C0295b1 X() {
        return this.f2120l.D();
    }

    public final C0345l1 Y() {
        C0345l1 c0345l1 = this.f2110b;
        R(c0345l1);
        return c0345l1;
    }

    public final C0355n1 Z() {
        C0355n1 c0355n1 = this.f2112d;
        if (c0355n1 != null) {
            return c0355n1;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final J.d a() {
        return ((K1) AbstractC0066n.i(this.f2120l)).a();
    }

    public final E1 a0() {
        E1 e1 = this.f2109a;
        R(e1);
        return e1;
    }

    final void b() {
        c().h();
        g();
        if (this.f2122n) {
            return;
        }
        this.f2122n = true;
        if (E()) {
            FileChannel fileChannel = this.f2131w;
            c().h();
            int i2 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                f().r().a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i3 = fileChannel.read(byteBufferAllocate);
                    if (i3 == 4) {
                        byteBufferAllocate.flip();
                        i2 = byteBufferAllocate.getInt();
                    } else if (i3 != -1) {
                        f().w().b("Unexpected data length. Bytes read", Integer.valueOf(i3));
                    }
                } catch (IOException e2) {
                    f().r().b("Failed to read from channel", e2);
                }
            }
            int iP = this.f2120l.B().p();
            c().h();
            if (i2 > iP) {
                f().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i2), Integer.valueOf(iP));
                return;
            }
            if (i2 < iP) {
                FileChannel fileChannel2 = this.f2131w;
                c().h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    f().r().a("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iP);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            f().r().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        f().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i2), Integer.valueOf(iP));
                        return;
                    } catch (IOException e3) {
                        f().r().b("Failed to write to channel", e3);
                    }
                }
                f().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i2), Integer.valueOf(iP));
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final I1 c() {
        return ((K1) AbstractC0066n.i(this.f2120l)).c();
    }

    final K1 c0() {
        return this.f2120l;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final Context d() {
        return this.f2120l.d();
    }

    public final O2 d0() {
        O2 o2 = this.f2116h;
        R(o2);
        return o2;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final C0298c e() {
        throw null;
    }

    public final C0411y3 e0() {
        return this.f2117i;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0316f2
    public final C0320g1 f() {
        return ((K1) AbstractC0066n.i(this.f2120l)).f();
    }

    final void g() {
        if (!this.f2121m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final d4 g0() {
        d4 d4Var = this.f2115g;
        R(d4Var);
        return d4Var;
    }

    final void h(String str, com.google.android.gms.internal.measurement.U1 u1) throws Throwable {
        int iW;
        int iIndexOf;
        E1 e1 = this.f2109a;
        R(e1);
        Set setY = e1.y(str);
        if (setY != null) {
            u1.t0(setY);
        }
        E1 e2 = this.f2109a;
        R(e2);
        if (e2.J(str)) {
            u1.A0();
        }
        E1 e3 = this.f2109a;
        R(e3);
        if (e3.M(str)) {
            if (U().B(str, V0.f1989s0)) {
                String strJ0 = u1.j0();
                if (!TextUtils.isEmpty(strJ0) && (iIndexOf = strJ0.indexOf(".")) != -1) {
                    u1.P(strJ0.substring(0, iIndexOf));
                }
            } else {
                u1.F0();
            }
        }
        E1 e4 = this.f2109a;
        R(e4);
        if (e4.N(str) && (iW = d4.w(u1, "_id")) != -1) {
            u1.s(iW);
        }
        E1 e5 = this.f2109a;
        R(e5);
        if (e5.L(str)) {
            u1.B0();
        }
        E1 e6 = this.f2109a;
        R(e6);
        if (e6.I(str)) {
            u1.y0();
            a4 a4Var = (a4) this.f2105B.get(str);
            if (a4Var == null || a4Var.f2084b + U().r(str, V0.f1945T) < a().b()) {
                a4Var = new a4(this);
                this.f2105B.put(str, a4Var);
            }
            u1.I(a4Var.f2083a);
        }
        E1 e7 = this.f2109a;
        R(e7);
        if (e7.K(str)) {
            u1.J0();
        }
    }

    public final j4 h0() {
        return ((K1) AbstractC0066n.i(this.f2120l)).N();
    }

    final void i(C0356n2 c0356n2) throws Throwable {
        p000a.a aVar;
        p000a.a aVar2;
        c().h();
        if (TextUtils.isEmpty(c0356n2.i0()) && TextUtils.isEmpty(c0356n2.b0())) {
            n((String) AbstractC0066n.i(c0356n2.d0()), 204, null, null, null);
            return;
        }
        S3 s3 = this.f2118j;
        Uri.Builder builder = new Uri.Builder();
        String strI0 = c0356n2.i0();
        if (TextUtils.isEmpty(strI0)) {
            strI0 = c0356n2.b0();
        }
        p000a.a aVar3 = null;
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) V0.f1962f.a(null)).encodedAuthority((String) V0.f1964g.a(null)).path("config/app/".concat(String.valueOf(strI0))).appendQueryParameter("platform", "android");
        s3.f2160a.z().q();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(74029L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            String str = (String) AbstractC0066n.i(c0356n2.d0());
            URL url = new URL(string);
            f().v().b("Fetching remote configuration", str);
            E1 e1 = this.f2109a;
            R(e1);
            C0262w1 c0262w1T = e1.t(str);
            E1 e2 = this.f2109a;
            R(e2);
            String strV = e2.v(str);
            if (c0262w1T == null) {
                aVar = aVar3;
            } else {
                if (TextUtils.isEmpty(strV)) {
                    aVar2 = null;
                } else {
                    aVar2 = new p000a.a();
                    aVar2.put("If-Modified-Since", strV);
                }
                Z5.c();
                if (U().B(null, V0.f1985q0)) {
                    E1 e3 = this.f2109a;
                    R(e3);
                    String strU = e3.u(str);
                    if (!TextUtils.isEmpty(strU)) {
                        if (aVar2 == null) {
                            aVar2 = new p000a.a();
                        }
                        aVar3 = aVar2;
                        aVar3.put("If-None-Match", strU);
                        aVar = aVar3;
                    }
                }
                aVar = aVar2;
            }
            this.f2127s = true;
            C0345l1 c0345l1 = this.f2110b;
            R(c0345l1);
            V3 v3 = new V3(this);
            c0345l1.h();
            c0345l1.i();
            AbstractC0066n.i(url);
            AbstractC0066n.i(v3);
            c0345l1.f2160a.c().y(new RunnableC0340k1(c0345l1, str, url, null, aVar, v3));
        } catch (MalformedURLException unused) {
            f().r().c("Failed to parse config URL. Not fetching. appId", C0320g1.z(c0356n2.d0()), string);
        }
    }

    final String i0(C0079b c0079b) {
        if (!c0079b.i(EnumC0078a.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        h0().u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void j(C0392v c0392v, o4 o4Var) {
        C0392v c0392v2;
        List<C0303d> listB0;
        List<C0303d> listB1;
        List<C0303d> listB2;
        String str;
        AbstractC0066n.i(o4Var);
        AbstractC0066n.e(o4Var.f2373i);
        c().h();
        g();
        String str2 = o4Var.f2373i;
        long j2 = c0392v.f2528l;
        C0325h1 c0325h1B = C0325h1.b(c0392v);
        c().h();
        P2 p2 = null;
        if (this.f2106C != null && (str = this.f2107D) != null && str.equals(str2)) {
            p2 = this.f2106C;
        }
        j4.y(p2, c0325h1B.f2213d, false);
        C0392v c0392vA = c0325h1B.a();
        R(this.f2115g);
        if (d4.m(c0392vA, o4Var)) {
            if (!o4Var.f2380p) {
                S(o4Var);
                return;
            }
            List list = o4Var.f2368B;
            if (list == null) {
                c0392v2 = c0392vA;
            } else if (!list.contains(c0392vA.f2525i)) {
                f().q().d("Dropping non-safelisted event. appId, event name, origin", str2, c0392vA.f2525i, c0392vA.f2527k);
                return;
            } else {
                Bundle bundleH = c0392vA.f2526j.h();
                bundleH.putLong("ga_safelisted", 1L);
                c0392v2 = new C0392v(c0392vA.f2525i, new C0382t(bundleH), c0392vA.f2527k, c0392vA.f2528l);
            }
            C0343l c0343l = this.f2111c;
            R(c0343l);
            c0343l.e0();
            try {
                C0343l c0343l2 = this.f2111c;
                R(c0343l2);
                AbstractC0066n.e(str2);
                c0343l2.h();
                c0343l2.i();
                if (j2 < 0) {
                    c0343l2.f2160a.f().w().c("Invalid time querying timed out conditional properties", C0320g1.z(str2), Long.valueOf(j2));
                    listB0 = Collections.emptyList();
                } else {
                    listB0 = c0343l2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j2)});
                }
                for (C0303d c0303d : listB0) {
                    if (c0303d != null) {
                        f().v().d("User property timed out", c0303d.f2142i, this.f2120l.D().f(c0303d.f2144k.f2173j), c0303d.f2144k.d());
                        C0392v c0392v3 = c0303d.f2148o;
                        if (c0392v3 != null) {
                            D(new C0392v(c0392v3, j2), o4Var);
                        }
                        C0343l c0343l3 = this.f2111c;
                        R(c0343l3);
                        c0343l3.J(str2, c0303d.f2144k.f2173j);
                    }
                }
                C0343l c0343l4 = this.f2111c;
                R(c0343l4);
                AbstractC0066n.e(str2);
                c0343l4.h();
                c0343l4.i();
                if (j2 < 0) {
                    c0343l4.f2160a.f().w().c("Invalid time querying expired conditional properties", C0320g1.z(str2), Long.valueOf(j2));
                    listB1 = Collections.emptyList();
                } else {
                    listB1 = c0343l4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j2)});
                }
                ArrayList arrayList = new ArrayList(listB1.size());
                for (C0303d c0303d2 : listB1) {
                    if (c0303d2 != null) {
                        f().v().d("User property expired", c0303d2.f2142i, this.f2120l.D().f(c0303d2.f2144k.f2173j), c0303d2.f2144k.d());
                        C0343l c0343l5 = this.f2111c;
                        R(c0343l5);
                        c0343l5.m(str2, c0303d2.f2144k.f2173j);
                        C0392v c0392v4 = c0303d2.f2152s;
                        if (c0392v4 != null) {
                            arrayList.add(c0392v4);
                        }
                        C0343l c0343l6 = this.f2111c;
                        R(c0343l6);
                        c0343l6.J(str2, c0303d2.f2144k.f2173j);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    D(new C0392v((C0392v) it.next(), j2), o4Var);
                }
                C0343l c0343l7 = this.f2111c;
                R(c0343l7);
                String str3 = c0392v2.f2525i;
                AbstractC0066n.e(str2);
                AbstractC0066n.e(str3);
                c0343l7.h();
                c0343l7.i();
                if (j2 < 0) {
                    c0343l7.f2160a.f().w().d("Invalid time querying triggered conditional properties", C0320g1.z(str2), c0343l7.f2160a.D().d(str3), Long.valueOf(j2));
                    listB2 = Collections.emptyList();
                } else {
                    listB2 = c0343l7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j2)});
                }
                ArrayList arrayList2 = new ArrayList(listB2.size());
                for (C0303d c0303d3 : listB2) {
                    if (c0303d3 != null) {
                        e4 e4Var = c0303d3.f2144k;
                        g4 g4Var = new g4((String) AbstractC0066n.i(c0303d3.f2142i), c0303d3.f2143j, e4Var.f2173j, j2, AbstractC0066n.i(e4Var.d()));
                        C0343l c0343l8 = this.f2111c;
                        R(c0343l8);
                        if (c0343l8.x(g4Var)) {
                            f().v().d("User property triggered", c0303d3.f2142i, this.f2120l.D().f(g4Var.f2203c), g4Var.f2205e);
                        } else {
                            f().r().d("Too many active user properties, ignoring", C0320g1.z(c0303d3.f2142i), this.f2120l.D().f(g4Var.f2203c), g4Var.f2205e);
                        }
                        C0392v c0392v5 = c0303d3.f2150q;
                        if (c0392v5 != null) {
                            arrayList2.add(c0392v5);
                        }
                        c0303d3.f2144k = new e4(g4Var);
                        c0303d3.f2146m = true;
                        C0343l c0343l9 = this.f2111c;
                        R(c0343l9);
                        c0343l9.w(c0303d3);
                    }
                }
                D(c0392v2, o4Var);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    D(new C0392v((C0392v) it2.next(), j2), o4Var);
                }
                C0343l c0343l10 = this.f2111c;
                R(c0343l10);
                c0343l10.o();
            } finally {
                C0343l c0343l11 = this.f2111c;
                R(c0343l11);
                c0343l11.f0();
            }
        }
    }

    final String j0(o4 o4Var) {
        try {
            return (String) c().s(new W3(this, o4Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            f().r().c("Failed to get app instance id. appId", C0320g1.z(o4Var.f2373i), e2);
            return null;
        }
    }

    final void k(C0392v c0392v, String str) {
        C0343l c0343l = this.f2111c;
        R(c0343l);
        C0356n2 c0356n2R = c0343l.R(str);
        if (c0356n2R == null || TextUtils.isEmpty(c0356n2R.g0())) {
            f().q().b("No app data available; dropping event", str);
            return;
        }
        Boolean boolJ = J(c0356n2R);
        if (boolJ == null) {
            if (!"_ui".equals(c0392v.f2525i)) {
                f().w().b("Could not find package. appId", C0320g1.z(str));
            }
        } else if (!boolJ.booleanValue()) {
            f().r().b("App version does not match; dropping event. appId", C0320g1.z(str));
            return;
        }
        String strI0 = c0356n2R.i0();
        String strG0 = c0356n2R.g0();
        long jL = c0356n2R.L();
        String strF0 = c0356n2R.f0();
        long jW = c0356n2R.W();
        long jT = c0356n2R.T();
        boolean zJ = c0356n2R.J();
        String strH0 = c0356n2R.h0();
        c0356n2R.A();
        l(c0392v, new o4(str, strI0, strG0, jL, strF0, jW, jT, (String) null, zJ, false, strH0, 0L, 0L, 0, c0356n2R.I(), false, c0356n2R.b0(), c0356n2R.a0(), c0356n2R.U(), c0356n2R.c(), (String) null, V(str).h(), "", (String) null));
    }

    final void l(C0392v c0392v, o4 o4Var) {
        AbstractC0066n.e(o4Var.f2373i);
        C0325h1 c0325h1B = C0325h1.b(c0392v);
        j4 j4VarH0 = h0();
        Bundle bundle = c0325h1B.f2213d;
        C0343l c0343l = this.f2111c;
        R(c0343l);
        j4VarH0.z(bundle, c0343l.Q(o4Var.f2373i));
        h0().A(c0325h1B, U().n(o4Var.f2373i));
        C0392v c0392vA = c0325h1B.a();
        if ("_cmp".equals(c0392vA.f2525i) && "referrer API v2".equals(c0392vA.f2526j.p("_cis"))) {
            String strP = c0392vA.f2526j.p("gclid");
            if (!TextUtils.isEmpty(strP)) {
                B(new e4("_lgclid", c0392vA.f2528l, strP, "auto"), o4Var);
            }
        }
        j(c0392vA, o4Var);
    }

    final void l0(Runnable runnable) {
        c().h();
        if (this.f2124p == null) {
            this.f2124p = new ArrayList();
        }
        this.f2124p.add(runnable);
    }

    final void m() {
        this.f2126r++;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[PHI: r10
  0x0048: PHI (r10v11 int) = (r10v2 int), (r10v0 int) binds: [B:15:0x004a, B:12:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    final void n(String str, int i2, Throwable th, byte[] bArr, Map map) {
        boolean z2;
        String str2;
        c().h();
        g();
        AbstractC0066n.e(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f2127s = false;
                K();
                throw th2;
            }
        }
        C0310e1 c0310e1V = f().v();
        Integer numValueOf = Integer.valueOf(bArr.length);
        c0310e1V.b("onConfigFetched. Response size", numValueOf);
        C0343l c0343l = this.f2111c;
        R(c0343l);
        c0343l.e0();
        try {
            C0343l c0343l2 = this.f2111c;
            R(c0343l2);
            C0356n2 c0356n2R = c0343l2.R(str);
            if (i2 == 200 || i2 == 204) {
                if (th == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else if (i2 == 304) {
                i2 = 304;
                if (th == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (c0356n2R == null) {
                f().w().b("App does not exist in onConfigFetched. appId", C0320g1.z(str));
            } else if (z2 || i2 == 404) {
                List list = map != null ? (List) map.get("Last-Modified") : null;
                String str3 = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                Z5.c();
                if (U().B(null, V0.f1985q0)) {
                    List list2 = map != null ? (List) map.get("ETag") : null;
                    if (list2 == null || list2.isEmpty()) {
                        str2 = null;
                    } else {
                        str2 = (String) list2.get(0);
                    }
                } else {
                    str2 = null;
                }
                if (i2 == 404 || i2 == 304) {
                    E1 e1 = this.f2109a;
                    R(e1);
                    if (e1.t(str) == null) {
                        E1 e2 = this.f2109a;
                        R(e2);
                        e2.H(str, null, null, null);
                    }
                } else {
                    E1 e3 = this.f2109a;
                    R(e3);
                    e3.H(str, bArr, str3, str2);
                }
                c0356n2R.l(a().a());
                C0343l c0343l3 = this.f2111c;
                R(c0343l3);
                c0343l3.p(c0356n2R);
                if (i2 == 404) {
                    f().x().b("Config not found. Using empty config. appId", str);
                } else {
                    f().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i2), numValueOf);
                }
                C0345l1 c0345l1 = this.f2110b;
                R(c0345l1);
                if (c0345l1.m() && O()) {
                    C();
                } else {
                    M();
                }
            } else {
                c0356n2R.u(a().a());
                C0343l c0343l4 = this.f2111c;
                R(c0343l4);
                c0343l4.p(c0356n2R);
                f().v().c("Fetching config failed. code, error", Integer.valueOf(i2), th);
                E1 e4 = this.f2109a;
                R(e4);
                e4.z(str);
                this.f2117i.f2572h.b(a().a());
                if (i2 == 503 || i2 == 429) {
                    this.f2117i.f2570f.b(a().a());
                }
                M();
            }
            C0343l c0343l5 = this.f2111c;
            R(c0343l5);
            c0343l5.o();
            C0343l c0343l6 = this.f2111c;
            R(c0343l6);
            c0343l6.f0();
            this.f2127s = false;
            K();
        } catch (Throwable th3) {
            C0343l c0343l7 = this.f2111c;
            R(c0343l7);
            c0343l7.f0();
            throw th3;
        }
    }

    final void o(boolean z2) {
        M();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0063, B:16:0x0067, B:18:0x006d, B:19:0x0073, B:20:0x008e, B:23:0x009a, B:24:0x00a1, B:28:0x00a5, B:29:0x00b4, B:31:0x00b6, B:33:0x00ba, B:36:0x00c1, B:37:0x00c2), top: B:61:0x0063, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb A[Catch: all -> 0x0010, SQLiteException -> 0x00e9, TryCatch #2 {SQLiteException -> 0x00e9, blocks: (B:14:0x002a, B:38:0x00ca, B:40:0x00df, B:42:0x00e5, B:46:0x00f2, B:45:0x00eb, B:47:0x00f5, B:48:0x00fd), top: B:62:0x002a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0129 A[Catch: all -> 0x0010, PHI: r8
  0x0129: PHI (r8v18 int) = (r8v2 int), (r8v0 int) binds: [B:13:0x0028, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000d, B:7:0x0013, B:50:0x0129, B:55:0x0160, B:54:0x0151, B:14:0x002a, B:38:0x00ca, B:40:0x00df, B:42:0x00e5, B:46:0x00f2, B:45:0x00eb, B:47:0x00f5, B:48:0x00fd, B:49:0x00fe), top: B:60:0x000d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0151 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000d, B:7:0x0013, B:50:0x0129, B:55:0x0160, B:54:0x0151, B:14:0x002a, B:38:0x00ca, B:40:0x00df, B:42:0x00e5, B:46:0x00f2, B:45:0x00eb, B:47:0x00f5, B:48:0x00fd, B:49:0x00fe), top: B:60:0x000d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0099 A[SYNTHETIC] */
    final void p(int i2, Throwable th, byte[] bArr, String str) {
        C0345l1 c0345l1;
        C0343l c0343l;
        long jLongValue;
        c().h();
        g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f2128t = false;
                K();
                throw th2;
            }
        }
        List<Long> list = (List) AbstractC0066n.i(this.f2132x);
        this.f2132x = null;
        if (i2 == 200) {
            if (th == null) {
                try {
                    this.f2117i.f2571g.b(a().a());
                    this.f2117i.f2572h.b(0L);
                    M();
                    f().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i2), Integer.valueOf(bArr.length));
                    C0343l c0343l2 = this.f2111c;
                    R(c0343l2);
                    c0343l2.e0();
                    try {
                        for (Long l2 : list) {
                            try {
                                c0343l = this.f2111c;
                                R(c0343l);
                                jLongValue = l2.longValue();
                                c0343l.h();
                                c0343l.i();
                                try {
                                    if (c0343l.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e2) {
                                    c0343l.f2160a.f().r().b("Failed to delete a bundle in a queue table", e2);
                                    throw e2;
                                }
                            } catch (SQLiteException e3) {
                                List list2 = this.f2133y;
                                if (list2 == null || !list2.contains(l2)) {
                                    throw e3;
                                }
                            }
                        }
                        C0343l c0343l3 = this.f2111c;
                        R(c0343l3);
                        c0343l3.o();
                        C0343l c0343l4 = this.f2111c;
                        R(c0343l4);
                        c0343l4.f0();
                        this.f2133y = null;
                        c0345l1 = this.f2110b;
                        R(c0345l1);
                        if (c0345l1.m() || !O()) {
                            this.f2134z = -1L;
                            M();
                        } else {
                            C();
                        }
                        this.f2123o = 0L;
                    } catch (Throwable th3) {
                        C0343l c0343l5 = this.f2111c;
                        R(c0343l5);
                        c0343l5.f0();
                        throw th3;
                    }
                } catch (SQLiteException e4) {
                    f().r().b("Database error while trying to delete uploaded bundles", e4);
                    this.f2123o = a().b();
                    f().v().b("Disable upload, time", Long.valueOf(this.f2123o));
                }
            } else {
                f().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i2), th);
                this.f2117i.f2572h.b(a().a());
                if (i2 != 503 || i2 == 429) {
                    this.f2117i.f2570f.b(a().a());
                }
                C0343l c0343l6 = this.f2111c;
                R(c0343l6);
                c0343l6.g0(list);
                M();
            }
        } else if (i2 == 204) {
            i2 = 204;
            if (th == null) {
                this.f2117i.f2571g.b(a().a());
                this.f2117i.f2572h.b(0L);
                M();
                f().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i2), Integer.valueOf(bArr.length));
                C0343l c0343l7 = this.f2111c;
                R(c0343l7);
                c0343l7.e0();
                while (r8.hasNext()) {
                    c0343l = this.f2111c;
                    R(c0343l);
                    jLongValue = l2.longValue();
                    c0343l.h();
                    c0343l.i();
                    if (c0343l.P().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                    }
                }
                C0343l c0343l8 = this.f2111c;
                R(c0343l8);
                c0343l8.o();
                C0343l c0343l9 = this.f2111c;
                R(c0343l9);
                c0343l9.f0();
                this.f2133y = null;
                c0345l1 = this.f2110b;
                R(c0345l1);
                if (c0345l1.m()) {
                    this.f2134z = -1L;
                    M();
                } else {
                    this.f2134z = -1L;
                    M();
                }
                this.f2123o = 0L;
            } else {
                f().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i2), th);
                this.f2117i.f2572h.b(a().a());
                if (i2 != 503) {
                    this.f2117i.f2570f.b(a().a());
                } else {
                    this.f2117i.f2570f.b(a().a());
                }
                C0343l c0343l10 = this.f2111c;
                R(c0343l10);
                c0343l10.g0(list);
                M();
            }
        } else {
            f().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i2), th);
            this.f2117i.f2572h.b(a().a());
            if (i2 != 503) {
                this.f2117i.f2570f.b(a().a());
            } else {
                this.f2117i.f2570f.b(a().a());
            }
            C0343l c0343l11 = this.f2111c;
            R(c0343l11);
            c0343l11.g0(list);
            M();
        }
        this.f2128t = false;
        K();
    }

    /* JADX WARN: Code duplicated, block: B:163:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0241 A[Catch: all -> 0x00c5, TryCatch #2 {all -> 0x00c5, blocks: (B:23:0x00a4, B:25:0x00b3, B:45:0x011a, B:47:0x012e, B:49:0x0144, B:50:0x016b, B:52:0x01c3, B:54:0x01cb, B:58:0x01d7, B:65:0x0207, B:67:0x0212, B:72:0x0225, B:75:0x0233, B:79:0x023e, B:81:0x0241, B:83:0x0262, B:85:0x0267, B:88:0x0286, B:91:0x029a, B:93:0x02c1, B:96:0x02cb, B:98:0x02da, B:133:0x03c7, B:135:0x03f9, B:136:0x03fc, B:138:0x0425, B:178:0x04f1, B:179:0x04f4, B:187:0x056f, B:140:0x043a, B:145:0x045e, B:147:0x0466, B:149:0x046c, B:153:0x047f, B:157:0x0490, B:161:0x049c, B:164:0x04b2, B:169:0x04d5, B:171:0x04da, B:173:0x04e2, B:175:0x04e8, B:167:0x04c2, B:155:0x0488, B:143:0x044a, B:100:0x02ed, B:102:0x0318, B:103:0x0328, B:105:0x032f, B:107:0x0335, B:109:0x033f, B:111:0x0345, B:113:0x034b, B:115:0x0351, B:116:0x0356, B:118:0x0361, B:122:0x0378, B:128:0x0380, B:129:0x0394, B:131:0x03a7, B:132:0x03b8, B:180:0x0509, B:182:0x053a, B:183:0x053d, B:184:0x0552, B:186:0x0556, B:86:0x0276, B:62:0x01ef, B:31:0x00c8, B:33:0x00cc, B:37:0x00dd, B:39:0x00f4, B:41:0x00fe, B:44:0x010a), top: B:197:0x00a4, inners: #0, #4 }] */
    final void q(o4 o4Var) {
        String str;
        String str2;
        String str3;
        long j2;
        r rVarV;
        boolean z2;
        int i2;
        PackageInfo packageInfoE;
        int i3;
        ApplicationInfo applicationInfoC;
        int i4;
        long j3;
        boolean z3;
        boolean z4;
        String strG0;
        boolean z5;
        c().h();
        g();
        AbstractC0066n.i(o4Var);
        AbstractC0066n.e(o4Var.f2373i);
        if (Q(o4Var)) {
            C0343l c0343l = this.f2111c;
            R(c0343l);
            C0356n2 c0356n2R = c0343l.R(o4Var.f2373i);
            if (c0356n2R != null && TextUtils.isEmpty(c0356n2R.i0()) && !TextUtils.isEmpty(o4Var.f2374j)) {
                c0356n2R.l(0L);
                C0343l c0343l2 = this.f2111c;
                R(c0343l2);
                c0343l2.p(c0356n2R);
                E1 e1 = this.f2109a;
                R(e1);
                e1.A(o4Var.f2373i);
            }
            if (!o4Var.f2380p) {
                S(o4Var);
                return;
            }
            long jA = o4Var.f2385u;
            if (jA == 0) {
                jA = a().a();
            }
            this.f2120l.A().r();
            int i5 = o4Var.f2386v;
            if (i5 != 0 && i5 != 1) {
                f().w().c("Incorrect app type, assuming installed app. appId, appType", C0320g1.z(o4Var.f2373i), Integer.valueOf(i5));
                i5 = 0;
            }
            C0343l c0343l3 = this.f2111c;
            R(c0343l3);
            c0343l3.e0();
            try {
                C0343l c0343l4 = this.f2111c;
                R(c0343l4);
                g4 g4VarX = c0343l4.X(o4Var.f2373i, "_npa");
                if (g4VarX != null && !"auto".equals(g4VarX.f2202b)) {
                    str = "_sysu";
                    str2 = "_sys";
                } else if (o4Var.f2390z != null) {
                    str = "_sysu";
                    str2 = "_sys";
                    e4 e4Var = new e4("_npa", jA, Long.valueOf(true != o4Var.f2390z.booleanValue() ? 0L : 1L), "auto");
                    if (g4VarX == null || !g4VarX.f2205e.equals(e4Var.f2175l)) {
                        B(e4Var, o4Var);
                    }
                } else {
                    str = "_sysu";
                    str2 = "_sys";
                    if (g4VarX != null) {
                        u(new e4("_npa", jA, null, "auto"), o4Var);
                    }
                }
                C0343l c0343l5 = this.f2111c;
                R(c0343l5);
                C0356n2 c0356n2R2 = c0343l5.R((String) AbstractC0066n.i(o4Var.f2373i));
                if (c0356n2R2 == null || !h0().b0(o4Var.f2374j, c0356n2R2.i0(), o4Var.f2389y, c0356n2R2.b0())) {
                    str3 = "_pfo";
                } else {
                    f().w().b("New GMP App Id passed in. Removing cached database data. appId", C0320g1.z(c0356n2R2.d0()));
                    C0343l c0343l6 = this.f2111c;
                    R(c0343l6);
                    String strD0 = c0356n2R2.d0();
                    c0343l6.i();
                    c0343l6.h();
                    AbstractC0066n.e(strD0);
                    try {
                        SQLiteDatabase sQLiteDatabaseP = c0343l6.P();
                        String[] strArr = {strD0};
                        int iDelete = sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("consent_settings", "app_id=?", strArr);
                        K5.c();
                        str3 = "_pfo";
                        try {
                            if (c0343l6.f2160a.z().B(null, V0.f1995v0)) {
                                iDelete += sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr);
                            }
                            if (iDelete > 0) {
                                c0343l6.f2160a.f().v().c("Deleted application data. app, records", strD0, Integer.valueOf(iDelete));
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            c0343l6.f2160a.f().r().c("Error deleting application data. appId, error", C0320g1.z(strD0), e);
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        str3 = "_pfo";
                    }
                    c0356n2R2 = null;
                }
                if (c0356n2R2 != null) {
                    if (c0356n2R2.L() != -2147483648L) {
                        j2 = jA;
                        z4 = c0356n2R2.L() != o4Var.f2382r;
                        strG0 = c0356n2R2.g0();
                        if (c0356n2R2.L() == -2147483648L || strG0 == null || strG0.equals(o4Var.f2375k)) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5 | z4) {
                            Bundle bundle = new Bundle();
                            bundle.putString("_pv", strG0);
                            j(new C0392v("_au", new C0382t(bundle), "auto", j2), o4Var);
                        }
                    } else {
                        j2 = jA;
                    }
                    strG0 = c0356n2R2.g0();
                    if (c0356n2R2.L() == -2147483648L) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5 | z4) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("_pv", strG0);
                        j(new C0392v("_au", new C0382t(bundle2), "auto", j2), o4Var);
                    }
                } else {
                    j2 = jA;
                }
                S(o4Var);
                if (i5 == 0) {
                    C0343l c0343l7 = this.f2111c;
                    R(c0343l7);
                    rVarV = c0343l7.V(o4Var.f2373i, "_f");
                    z2 = false;
                } else {
                    C0343l c0343l8 = this.f2111c;
                    R(c0343l8);
                    rVarV = c0343l8.V(o4Var.f2373i, "_v");
                    z2 = true;
                }
                if (rVarV == null) {
                    long j4 = ((j2 / 3600000) + 1) * 3600000;
                    if (z2) {
                        B(new e4("_fvt", j2, Long.valueOf(j4), "auto"), o4Var);
                        c().h();
                        g();
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("_c", 1L);
                        bundle3.putLong("_r", 1L);
                        bundle3.putLong("_et", 1L);
                        if (o4Var.f2388x) {
                            bundle3.putLong("_dac", 1L);
                        }
                        l(new C0392v("_v", new C0382t(bundle3), "auto", j2), o4Var);
                    } else {
                        B(new e4("_fot", j2, Long.valueOf(j4), "auto"), o4Var);
                        c().h();
                        C0399w1 c0399w1 = (C0399w1) AbstractC0066n.i(this.f2119k);
                        String str4 = o4Var.f2373i;
                        if (str4 == null || str4.isEmpty()) {
                            i2 = 0;
                            c0399w1.f2540a.f().y().a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            c0399w1.f2540a.c().h();
                            if (c0399w1.a()) {
                                ServiceConnectionC0394v1 serviceConnectionC0394v1 = new ServiceConnectionC0394v1(c0399w1, str4);
                                c0399w1.f2540a.c().h();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = c0399w1.f2540a.d().getPackageManager();
                                if (packageManager == null) {
                                    c0399w1.f2540a.f().y().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    i2 = 0;
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        c0399w1.f2540a.f().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str5 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str5) && c0399w1.a()) {
                                                try {
                                                    try {
                                                        c0399w1.f2540a.f().v().b("Install Referrer Service is", true != I.b.b().a(c0399w1.f2540a.d(), new Intent(intent), serviceConnectionC0394v1, 1) ? "not available" : "available");
                                                    } catch (RuntimeException e4) {
                                                        e = e4;
                                                        c0399w1.f2540a.f().r().b("Exception occurred while binding to Install Referrer Service", e.getMessage());
                                                    }
                                                } catch (RuntimeException e5) {
                                                    e = e5;
                                                }
                                            } else {
                                                c0399w1.f2540a.f().w().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                c0399w1.f2540a.f().u().a("Install Referrer Reporter is not available");
                            }
                            i2 = 0;
                        }
                        c().h();
                        g();
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("_c", 1L);
                        bundle4.putLong("_r", 1L);
                        bundle4.putLong("_uwa", 0L);
                        String str6 = str3;
                        bundle4.putLong(str6, 0L);
                        String str7 = str2;
                        bundle4.putLong(str7, 0L);
                        String str8 = str;
                        bundle4.putLong(str8, 0L);
                        bundle4.putLong("_et", 1L);
                        if (o4Var.f2388x) {
                            bundle4.putLong("_dac", 1L);
                        }
                        String str9 = (String) AbstractC0066n.i(o4Var.f2373i);
                        C0343l c0343l9 = this.f2111c;
                        R(c0343l9);
                        AbstractC0066n.e(str9);
                        c0343l9.h();
                        c0343l9.i();
                        long jL = c0343l9.L(str9, "first_open_count");
                        if (this.f2120l.d().getPackageManager() == null) {
                            f().r().b("PackageManager is null, first open report might be inaccurate. appId", C0320g1.z(str9));
                        } else {
                            try {
                                packageInfoE = L.e.a(this.f2120l.d()).e(str9, i2);
                            } catch (PackageManager.NameNotFoundException e6) {
                                f().r().c("Package info is null, first open report might be inaccurate. appId", C0320g1.z(str9), e6);
                                packageInfoE = null;
                            }
                            if (packageInfoE != null) {
                                long j5 = packageInfoE.firstInstallTime;
                                if (j5 != 0) {
                                    if (j5 != packageInfoE.lastUpdateTime) {
                                        applicationInfoC = null;
                                        if (!U().B(null, V0.f1959d0)) {
                                            bundle4.putLong("_uwa", 1L);
                                        } else if (jL == 0) {
                                            bundle4.putLong("_uwa", 1L);
                                            jL = 0;
                                        }
                                        z3 = false;
                                    } else {
                                        applicationInfoC = null;
                                        z3 = true;
                                    }
                                    i3 = 1;
                                    i4 = 0;
                                    B(new e4("_fi", j2, Long.valueOf(true != z3 ? 0L : 1L), "auto"), o4Var);
                                } else {
                                    i3 = 1;
                                    applicationInfoC = null;
                                    i4 = 0;
                                }
                            } else {
                                i3 = 1;
                                applicationInfoC = null;
                                i4 = 0;
                            }
                            try {
                                applicationInfoC = L.e.a(this.f2120l.d()).c(str9, i4);
                            } catch (PackageManager.NameNotFoundException e7) {
                                f().r().c("Application info is null, first open report might be inaccurate. appId", C0320g1.z(str9), e7);
                            }
                            if (applicationInfoC != null) {
                                if ((applicationInfoC.flags & i3) != 0) {
                                    j3 = 1;
                                    bundle4.putLong(str7, 1L);
                                } else {
                                    j3 = 1;
                                }
                                if ((applicationInfoC.flags & 128) != 0) {
                                    bundle4.putLong(str8, j3);
                                }
                            }
                        }
                        if (jL >= 0) {
                            bundle4.putLong(str6, jL);
                        }
                        l(new C0392v("_f", new C0382t(bundle4), "auto", j2), o4Var);
                    }
                } else if (o4Var.f2381q) {
                    l(new C0392v("_cd", new C0382t(new Bundle()), "auto", j2), o4Var);
                }
                C0343l c0343l10 = this.f2111c;
                R(c0343l10);
                c0343l10.o();
                C0343l c0343l11 = this.f2111c;
                R(c0343l11);
                c0343l11.f0();
            } catch (Throwable th) {
                C0343l c0343l12 = this.f2111c;
                R(c0343l12);
                c0343l12.f0();
                throw th;
            }
        }
    }

    final void r() {
        this.f2125q++;
    }

    final void s(C0303d c0303d) {
        o4 o4VarI = I((String) AbstractC0066n.i(c0303d.f2142i));
        if (o4VarI != null) {
            t(c0303d, o4VarI);
        }
    }

    final void t(C0303d c0303d, o4 o4Var) {
        AbstractC0066n.i(c0303d);
        AbstractC0066n.e(c0303d.f2142i);
        AbstractC0066n.i(c0303d.f2144k);
        AbstractC0066n.e(c0303d.f2144k.f2173j);
        c().h();
        g();
        if (Q(o4Var)) {
            if (!o4Var.f2380p) {
                S(o4Var);
                return;
            }
            C0343l c0343l = this.f2111c;
            R(c0343l);
            c0343l.e0();
            try {
                S(o4Var);
                String str = (String) AbstractC0066n.i(c0303d.f2142i);
                C0343l c0343l2 = this.f2111c;
                R(c0343l2);
                C0303d c0303dS = c0343l2.S(str, c0303d.f2144k.f2173j);
                if (c0303dS != null) {
                    f().q().c("Removing conditional user property", c0303d.f2142i, this.f2120l.D().f(c0303d.f2144k.f2173j));
                    C0343l c0343l3 = this.f2111c;
                    R(c0343l3);
                    c0343l3.J(str, c0303d.f2144k.f2173j);
                    if (c0303dS.f2146m) {
                        C0343l c0343l4 = this.f2111c;
                        R(c0343l4);
                        c0343l4.m(str, c0303d.f2144k.f2173j);
                    }
                    C0392v c0392v = c0303d.f2152s;
                    if (c0392v != null) {
                        C0382t c0382t = c0392v.f2526j;
                        D((C0392v) AbstractC0066n.i(h0().w0(str, ((C0392v) AbstractC0066n.i(c0303d.f2152s)).f2525i, c0382t != null ? c0382t.h() : null, c0303dS.f2143j, c0303d.f2152s.f2528l, true, true)), o4Var);
                    }
                } else {
                    f().w().c("Conditional user property doesn't exist", C0320g1.z(c0303d.f2142i), this.f2120l.D().f(c0303d.f2144k.f2173j));
                }
                C0343l c0343l5 = this.f2111c;
                R(c0343l5);
                c0343l5.o();
            } finally {
                C0343l c0343l6 = this.f2111c;
                R(c0343l6);
                c0343l6.f0();
            }
        }
    }

    final void u(e4 e4Var, o4 o4Var) {
        c().h();
        g();
        if (Q(o4Var)) {
            if (!o4Var.f2380p) {
                S(o4Var);
                return;
            }
            if ("_npa".equals(e4Var.f2173j) && o4Var.f2390z != null) {
                f().q().a("Falling back to manifest metadata value for ad personalization");
                B(new e4("_npa", a().a(), Long.valueOf(true != o4Var.f2390z.booleanValue() ? 0L : 1L), "auto"), o4Var);
                return;
            }
            f().q().b("Removing user property", this.f2120l.D().f(e4Var.f2173j));
            C0343l c0343l = this.f2111c;
            R(c0343l);
            c0343l.e0();
            try {
                S(o4Var);
                if ("_id".equals(e4Var.f2173j)) {
                    C0343l c0343l2 = this.f2111c;
                    R(c0343l2);
                    c0343l2.m((String) AbstractC0066n.i(o4Var.f2373i), "_lair");
                }
                C0343l c0343l3 = this.f2111c;
                R(c0343l3);
                c0343l3.m((String) AbstractC0066n.i(o4Var.f2373i), e4Var.f2173j);
                C0343l c0343l4 = this.f2111c;
                R(c0343l4);
                c0343l4.o();
                f().q().b("User property removed", this.f2120l.D().f(e4Var.f2173j));
            } finally {
                C0343l c0343l5 = this.f2111c;
                R(c0343l5);
                c0343l5.f0();
            }
        }
    }

    final void v(o4 o4Var) {
        if (this.f2132x != null) {
            ArrayList arrayList = new ArrayList();
            this.f2133y = arrayList;
            arrayList.addAll(this.f2132x);
        }
        C0343l c0343l = this.f2111c;
        R(c0343l);
        String str = (String) AbstractC0066n.i(o4Var.f2373i);
        AbstractC0066n.e(str);
        c0343l.h();
        c0343l.i();
        try {
            SQLiteDatabase sQLiteDatabaseP = c0343l.P();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("queue", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                c0343l.f2160a.f().v().c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e2) {
            c0343l.f2160a.f().r().c("Error resetting analytics data. appId, error", C0320g1.z(str), e2);
        }
        if (o4Var.f2380p) {
            q(o4Var);
        }
    }

    public final void w(String str, P2 p2) {
        c().h();
        String str2 = this.f2107D;
        if (str2 == null || str2.equals(str) || p2 != null) {
            this.f2107D = str;
            this.f2106C = p2;
        }
    }

    protected final void x() {
        c().h();
        C0343l c0343l = this.f2111c;
        R(c0343l);
        c0343l.h0();
        if (this.f2117i.f2571g.a() == 0) {
            this.f2117i.f2571g.b(a().a());
        }
        M();
    }

    final void y(C0303d c0303d) {
        o4 o4VarI = I((String) AbstractC0066n.i(c0303d.f2142i));
        if (o4VarI != null) {
            z(c0303d, o4VarI);
        }
    }

    final void z(C0303d c0303d, o4 o4Var) {
        AbstractC0066n.i(c0303d);
        AbstractC0066n.e(c0303d.f2142i);
        AbstractC0066n.i(c0303d.f2143j);
        AbstractC0066n.i(c0303d.f2144k);
        AbstractC0066n.e(c0303d.f2144k.f2173j);
        c().h();
        g();
        if (Q(o4Var)) {
            if (!o4Var.f2380p) {
                S(o4Var);
                return;
            }
            C0303d c0303d2 = new C0303d(c0303d);
            boolean z2 = false;
            c0303d2.f2146m = false;
            C0343l c0343l = this.f2111c;
            R(c0343l);
            c0343l.e0();
            try {
                C0343l c0343l2 = this.f2111c;
                R(c0343l2);
                C0303d c0303dS = c0343l2.S((String) AbstractC0066n.i(c0303d2.f2142i), c0303d2.f2144k.f2173j);
                if (c0303dS != null && !c0303dS.f2143j.equals(c0303d2.f2143j)) {
                    f().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f2120l.D().f(c0303d2.f2144k.f2173j), c0303d2.f2143j, c0303dS.f2143j);
                }
                if (c0303dS != null && c0303dS.f2146m) {
                    c0303d2.f2143j = c0303dS.f2143j;
                    c0303d2.f2145l = c0303dS.f2145l;
                    c0303d2.f2149p = c0303dS.f2149p;
                    c0303d2.f2147n = c0303dS.f2147n;
                    c0303d2.f2150q = c0303dS.f2150q;
                    c0303d2.f2146m = true;
                    e4 e4Var = c0303d2.f2144k;
                    c0303d2.f2144k = new e4(e4Var.f2173j, c0303dS.f2144k.f2174k, e4Var.d(), c0303dS.f2144k.f2177n);
                } else if (TextUtils.isEmpty(c0303d2.f2147n)) {
                    e4 e4Var2 = c0303d2.f2144k;
                    c0303d2.f2144k = new e4(e4Var2.f2173j, c0303d2.f2145l, e4Var2.d(), c0303d2.f2144k.f2177n);
                    c0303d2.f2146m = true;
                    z2 = true;
                }
                if (c0303d2.f2146m) {
                    e4 e4Var3 = c0303d2.f2144k;
                    g4 g4Var = new g4((String) AbstractC0066n.i(c0303d2.f2142i), c0303d2.f2143j, e4Var3.f2173j, e4Var3.f2174k, AbstractC0066n.i(e4Var3.d()));
                    C0343l c0343l3 = this.f2111c;
                    R(c0343l3);
                    if (c0343l3.x(g4Var)) {
                        f().q().d("User property updated immediately", c0303d2.f2142i, this.f2120l.D().f(g4Var.f2203c), g4Var.f2205e);
                    } else {
                        f().r().d("(2)Too many active user properties, ignoring", C0320g1.z(c0303d2.f2142i), this.f2120l.D().f(g4Var.f2203c), g4Var.f2205e);
                    }
                    if (z2 && c0303d2.f2150q != null) {
                        D(new C0392v(c0303d2.f2150q, c0303d2.f2145l), o4Var);
                    }
                }
                C0343l c0343l4 = this.f2111c;
                R(c0343l4);
                if (c0343l4.w(c0303d2)) {
                    f().q().d("Conditional property added", c0303d2.f2142i, this.f2120l.D().f(c0303d2.f2144k.f2173j), c0303d2.f2144k.d());
                } else {
                    f().r().d("Too many conditional properties, ignoring", C0320g1.z(c0303d2.f2142i), this.f2120l.D().f(c0303d2.f2144k.f2173j), c0303d2.f2144k.d());
                }
                C0343l c0343l5 = this.f2111c;
                R(c0343l5);
                c0343l5.o();
            } finally {
                C0343l c0343l6 = this.f2111c;
                R(c0343l6);
                c0343l6.f0();
            }
        }
    }
}
