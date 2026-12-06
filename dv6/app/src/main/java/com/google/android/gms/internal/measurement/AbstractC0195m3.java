package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0195m3 {
    static int a(byte[] bArr, int i2, C0188l3 c0188l3) {
        int iJ = j(bArr, i2, c0188l3);
        int i3 = c0188l3.f1453a;
        if (i3 < 0) {
            throw C0139e4.d();
        }
        if (i3 > bArr.length - iJ) {
            throw C0139e4.f();
        }
        if (i3 == 0) {
            c0188l3.f1455c = AbstractC0278y3.f1634j;
            return iJ;
        }
        c0188l3.f1455c = AbstractC0278y3.u(bArr, iJ, i3);
        return iJ + i3;
    }

    static int b(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    static int c(K4 k4, byte[] bArr, int i2, int i3, int i4, C0188l3 c0188l3) {
        Object objE = k4.e();
        int iN = n(objE, k4, bArr, i2, i3, i4, c0188l3);
        k4.a(objE);
        c0188l3.f1455c = objE;
        return iN;
    }

    static int d(K4 k4, byte[] bArr, int i2, int i3, C0188l3 c0188l3) {
        Object objE = k4.e();
        int iO = o(objE, k4, bArr, i2, i3, c0188l3);
        k4.a(objE);
        c0188l3.f1455c = objE;
        return iO;
    }

    static int e(K4 k4, int i2, byte[] bArr, int i3, int i4, InterfaceC0115b4 interfaceC0115b4, C0188l3 c0188l3) {
        int iD = d(k4, bArr, i3, i4, c0188l3);
        interfaceC0115b4.add(c0188l3.f1455c);
        while (iD < i4) {
            int iJ = j(bArr, iD, c0188l3);
            if (i2 != c0188l3.f1453a) {
                break;
            }
            iD = d(k4, bArr, iJ, i4, c0188l3);
            interfaceC0115b4.add(c0188l3.f1455c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i2, InterfaceC0115b4 interfaceC0115b4, C0188l3 c0188l3) {
        W3 w3 = (W3) interfaceC0115b4;
        int iJ = j(bArr, i2, c0188l3);
        int i3 = c0188l3.f1453a + iJ;
        while (iJ < i3) {
            iJ = j(bArr, iJ, c0188l3);
            w3.j(c0188l3.f1453a);
        }
        if (iJ == i3) {
            return iJ;
        }
        throw C0139e4.f();
    }

    static int g(byte[] bArr, int i2, C0188l3 c0188l3) {
        int iJ = j(bArr, i2, c0188l3);
        int i3 = c0188l3.f1453a;
        if (i3 < 0) {
            throw C0139e4.d();
        }
        if (i3 == 0) {
            c0188l3.f1455c = "";
            return iJ;
        }
        c0188l3.f1455c = new String(bArr, iJ, i3, AbstractC0123c4.f1384b);
        return iJ + i3;
    }

    static int h(byte[] bArr, int i2, C0188l3 c0188l3) {
        int iJ = j(bArr, i2, c0188l3);
        int i3 = c0188l3.f1453a;
        if (i3 < 0) {
            throw C0139e4.d();
        }
        if (i3 == 0) {
            c0188l3.f1455c = "";
            return iJ;
        }
        c0188l3.f1455c = AbstractC0155g5.d(bArr, iJ, i3);
        return iJ + i3;
    }

    static int i(int i2, byte[] bArr, int i3, int i4, R4 r4, C0188l3 c0188l3) {
        if ((i2 >>> 3) == 0) {
            throw C0139e4.b();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iM = m(bArr, i3, c0188l3);
            r4.j(i2, Long.valueOf(c0188l3.f1454b));
            return iM;
        }
        if (i5 == 1) {
            r4.j(i2, Long.valueOf(p(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iJ = j(bArr, i3, c0188l3);
            int i6 = c0188l3.f1453a;
            if (i6 < 0) {
                throw C0139e4.d();
            }
            if (i6 > bArr.length - iJ) {
                throw C0139e4.f();
            }
            if (i6 == 0) {
                r4.j(i2, AbstractC0278y3.f1634j);
            } else {
                r4.j(i2, AbstractC0278y3.u(bArr, iJ, i6));
            }
            return iJ + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw C0139e4.b();
            }
            r4.j(i2, Integer.valueOf(b(bArr, i3)));
            return i3 + 4;
        }
        int i7 = (i2 & (-8)) | 4;
        R4 r4F = R4.f();
        int i8 = 0;
        while (i3 < i4) {
            int iJ2 = j(bArr, i3, c0188l3);
            int i9 = c0188l3.f1453a;
            if (i9 == i7) {
                i8 = i9;
                i3 = iJ2;
                break;
            }
            i8 = i9;
            i3 = i(i9, bArr, iJ2, i4, r4F, c0188l3);
        }
        if (i3 > i4 || i8 != i7) {
            throw C0139e4.e();
        }
        r4.j(i2, r4F);
        return i3;
    }

    static int j(byte[] bArr, int i2, C0188l3 c0188l3) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return k(b2, bArr, i3, c0188l3);
        }
        c0188l3.f1453a = b2;
        return i3;
    }

    static int k(int i2, byte[] bArr, int i3, C0188l3 c0188l3) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            c0188l3.f1453a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            c0188l3.f1453a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            c0188l3.f1453a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            c0188l3.f1453a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                c0188l3.f1453a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    static int l(int i2, byte[] bArr, int i3, int i4, InterfaceC0115b4 interfaceC0115b4, C0188l3 c0188l3) {
        W3 w3 = (W3) interfaceC0115b4;
        int iJ = j(bArr, i3, c0188l3);
        w3.j(c0188l3.f1453a);
        while (iJ < i4) {
            int iJ2 = j(bArr, iJ, c0188l3);
            if (i2 != c0188l3.f1453a) {
                break;
            }
            iJ = j(bArr, iJ2, c0188l3);
            w3.j(c0188l3.f1453a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i2, C0188l3 c0188l3) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            c0188l3.f1454b = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        c0188l3.f1454b = j3;
        return i4;
    }

    static int n(Object obj, K4 k4, byte[] bArr, int i2, int i3, int i4, C0188l3 c0188l3) {
        int iJ = ((C4) k4).J(obj, bArr, i2, i3, i4, c0188l3);
        c0188l3.f1455c = obj;
        return iJ;
    }

    static int o(Object obj, K4 k4, byte[] bArr, int i2, int i3, C0188l3 c0188l3) {
        int iK = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iK = k(i4, bArr, iK, c0188l3);
            i4 = c0188l3.f1453a;
        }
        int i5 = iK;
        if (i4 < 0 || i4 > i3 - i5) {
            throw C0139e4.f();
        }
        int i6 = i4 + i5;
        k4.h(obj, bArr, i5, i6, c0188l3);
        c0188l3.f1455c = obj;
        return i6;
    }

    static long p(byte[] bArr, int i2) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }
}
