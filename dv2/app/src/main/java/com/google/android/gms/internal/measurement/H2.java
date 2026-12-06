package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class H2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile AbstractC0106a3 f1056a;

    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[Catch: all -> 0x001e, TryCatch #6 {all -> 0x001e, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0015, B:18:0x0032, B:73:0x0177, B:13:0x0021, B:15:0x0029, B:20:0x0039, B:22:0x003f, B:24:0x0045, B:25:0x0049, B:72:0x0172, B:74:0x017a, B:75:0x017d, B:76:0x017e, B:26:0x004d, B:27:0x0050, B:28:0x005d, B:30:0x0063, B:36:0x007c, B:38:0x0082, B:39:0x0088, B:59:0x0143, B:60:0x0146, B:68:0x0167, B:67:0x0152, B:69:0x0168, B:70:0x016d, B:71:0x016e, B:33:0x006b, B:35:0x0071), top: B:91:0x0005, inners: #2 }] */
    public static AbstractC0106a3 a(Context context) {
        AbstractC0106a3 abstractC0106a3;
        AbstractC0106a3 abstractC0106a3C;
        AbstractC0106a3 abstractC0106a3C2;
        synchronized (H2.class) {
            try {
                abstractC0106a3 = f1056a;
                if (abstractC0106a3 == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    if (!str.equals("eng") && !str.equals("userdebug")) {
                        abstractC0106a3C2 = AbstractC0106a3.c();
                    } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                        if (AbstractC0249u2.b() && !context.isDeviceProtectedStorage()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                                abstractC0106a3C = file.exists() ? AbstractC0106a3.d(file) : AbstractC0106a3.c();
                            } catch (RuntimeException e2) {
                                Log.e("HermeticFileOverrides", "no data dir", e2);
                                abstractC0106a3C = AbstractC0106a3.c();
                            }
                            if (abstractC0106a3C.b()) {
                                File file2 = (File) abstractC0106a3C.a();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                    try {
                                        p000a.f fVar = new p000a.f();
                                        HashMap map = new HashMap();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            String[] strArrSplit = line.split(" ", 3);
                                            if (strArrSplit.length != 3) {
                                                Log.e("HermeticFileOverrides", "Invalid: " + line);
                                            } else {
                                                String str3 = new String(strArrSplit[0]);
                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                String strDecode2 = (String) map.get(strArrSplit[2]);
                                                if (strDecode2 == null) {
                                                    String str4 = new String(strArrSplit[2]);
                                                    strDecode2 = Uri.decode(str4);
                                                    if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                        map.put(str4, strDecode2);
                                                    }
                                                }
                                                if (!fVar.containsKey(str3)) {
                                                    fVar.put(str3, new p000a.f());
                                                }
                                                ((p000a.f) fVar.get(str3)).put(strDecode, strDecode2);
                                            }
                                        }
                                        Log.w("HermeticFileOverrides", "Parsed " + file2.toString() + " for Android package " + context.getPackageName());
                                        C0284z2 c0284z2 = new C0284z2(fVar);
                                        bufferedReader.close();
                                        abstractC0106a3C2 = AbstractC0106a3.d(c0284z2);
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th2) {
                                            try {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                            } catch (Exception unused) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e3) {
                                    throw new RuntimeException(e3);
                                }
                            } else {
                                abstractC0106a3C2 = AbstractC0106a3.c();
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    } else {
                        abstractC0106a3C2 = AbstractC0106a3.c();
                    }
                    abstractC0106a3 = abstractC0106a3C2;
                    f1056a = abstractC0106a3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return abstractC0106a3;
    }
}
