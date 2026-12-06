package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0123c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f1383a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f1384b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f1385c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f1386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f1387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3 f1388f;

    static {
        byte[] bArr = new byte[0];
        f1386d = bArr;
        f1387e = ByteBuffer.wrap(bArr);
        int i2 = C3.f993a;
        A3 a3 = new A3(bArr, 0, 0, false, null);
        try {
            a3.c(0);
            f1388f = a3;
        } catch (C0139e4 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int a(boolean z2) {
        return z2 ? 1231 : 1237;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iD = d(length, bArr, 0, length);
        if (iD == 0) {
            return 1;
        }
        return iD;
    }

    public static int c(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    static int d(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    static Object f(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static String g(byte[] bArr) {
        return new String(bArr, f1384b);
    }

    public static boolean h(byte[] bArr) {
        return AbstractC0155g5.e(bArr);
    }
}
