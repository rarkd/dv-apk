package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class C4 implements K4 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f994p = new int[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Unsafe f995q = AbstractC0108a5.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0286z4 f1000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f1002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f1003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f1004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f1005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AbstractC0210o4 f1006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Q4 f1007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final L3 f1008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final E4 f1009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C0251u4 f1010o;

    private C4(int[] iArr, Object[] objArr, int i2, int i3, InterfaceC0286z4 interfaceC0286z4, boolean z2, boolean z3, int[] iArr2, int i4, int i5, E4 e4, AbstractC0210o4 abstractC0210o4, Q4 q4, L3 l3, C0251u4 c0251u4, byte[] bArr) {
        this.f996a = iArr;
        this.f997b = objArr;
        this.f998c = i2;
        this.f999d = i3;
        this.f1002g = z2;
        boolean z4 = false;
        if (l3 != null && l3.c(interfaceC0286z4)) {
            z4 = true;
        }
        this.f1001f = z4;
        this.f1003h = iArr2;
        this.f1004i = i4;
        this.f1005j = i5;
        this.f1009n = e4;
        this.f1006k = abstractC0210o4;
        this.f1007l = q4;
        this.f1008m = l3;
        this.f1000e = interfaceC0286z4;
        this.f1010o = c0251u4;
    }

    private final void A(InterfaceC0162h5 interfaceC0162h5, int i2, Object obj, int i3) {
        if (obj == null) {
            return;
        }
        p012m.b.a(o(i3));
        throw null;
    }

    private final boolean B(Object obj, Object obj2, int i2) {
        return C(obj, i2) == C(obj2, i2);
    }

    private final boolean C(Object obj, int i2) {
        int iY = Y(i2);
        long j2 = iY & 1048575;
        if (j2 != 1048575) {
            return (AbstractC0108a5.h(obj, j2) & (1 << (iY >>> 20))) != 0;
        }
        int iK = k(i2);
        long j3 = iK & 1048575;
        switch (j(iK)) {
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                return Double.doubleToRawLongBits(AbstractC0108a5.f(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC0108a5.g(obj, j3)) != 0;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                return AbstractC0108a5.i(obj, j3) != 0;
            case 3:
                return AbstractC0108a5.i(obj, j3) != 0;
            case Platform.INFO /* 4 */:
                return AbstractC0108a5.h(obj, j3) != 0;
            case Platform.WARN /* 5 */:
                return AbstractC0108a5.i(obj, j3) != 0;
            case 6:
                return AbstractC0108a5.h(obj, j3) != 0;
            case 7:
                return AbstractC0108a5.B(obj, j3);
            case 8:
                Object objK = AbstractC0108a5.k(obj, j3);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof AbstractC0278y3) {
                    return !AbstractC0278y3.f1634j.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC0108a5.k(obj, j3) != null;
            case 10:
                return !AbstractC0278y3.f1634j.equals(AbstractC0108a5.k(obj, j3));
            case 11:
                return AbstractC0108a5.h(obj, j3) != 0;
            case 12:
                return AbstractC0108a5.h(obj, j3) != 0;
            case 13:
                return AbstractC0108a5.h(obj, j3) != 0;
            case 14:
                return AbstractC0108a5.i(obj, j3) != 0;
            case 15:
                return AbstractC0108a5.h(obj, j3) != 0;
            case 16:
                return AbstractC0108a5.i(obj, j3) != 0;
            case 17:
                return AbstractC0108a5.k(obj, j3) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean D(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return C(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private static boolean E(Object obj, int i2, K4 k4) {
        return k4.g(AbstractC0108a5.k(obj, i2 & 1048575));
    }

    private static boolean F(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof V3) {
            return ((V3) obj).x();
        }
        return true;
    }

    private final boolean G(Object obj, int i2, int i3) {
        return AbstractC0108a5.h(obj, (long) (Y(i3) & 1048575)) == i2;
    }

    private static boolean H(Object obj, long j2) {
        return ((Boolean) AbstractC0108a5.k(obj, j2)).booleanValue();
    }

    private static final void I(int i2, Object obj, InterfaceC0162h5 interfaceC0162h5) {
        if (obj instanceof String) {
            interfaceC0162h5.F(i2, (String) obj);
        } else {
            interfaceC0162h5.s(i2, (AbstractC0278y3) obj);
        }
    }

    static R4 K(Object obj) {
        V3 v3 = (V3) obj;
        R4 r4 = v3.zzc;
        if (r4 != R4.c()) {
            return r4;
        }
        R4 r4F = R4.f();
        v3.zzc = r4F;
        return r4F;
    }

    static C4 L(Class cls, InterfaceC0265w4 interfaceC0265w4, E4 e4, AbstractC0210o4 abstractC0210o4, Q4 q4, L3 l3, C0251u4 c0251u4) {
        if (interfaceC0265w4 instanceof J4) {
            return M((J4) interfaceC0265w4, e4, abstractC0210o4, q4, l3, c0251u4);
        }
        p012m.b.a(interfaceC0265w4);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0264  */
    /* JADX WARN: Code duplicated, block: B:128:0x027a  */
    /* JADX WARN: Code duplicated, block: B:130:0x027e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0334  */
    /* JADX WARN: Code duplicated, block: B:180:0x0384  */
    /* JADX WARN: Code duplicated, block: B:183:0x038e  */
    static C4 M(J4 j4, E4 e4, AbstractC0210o4 abstractC0210o4, Q4 q4, L3 l3, C0251u4 c0251u4) {
        int i2;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int[] iArr2;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        Object[] objArr;
        int i21;
        int i22;
        Field fieldR;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldR2;
        int i27;
        Object obj2;
        Field fieldR3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        boolean z2 = j4.c() == 2;
        String strD = j4.d();
        int length = strD.length();
        char c2 = 55296;
        if (strD.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i2 = i32 + 1;
                if (strD.charAt(i32) < 55296) {
                    break;
                }
                i32 = i2;
            }
        } else {
            i2 = 1;
        }
        int i33 = i2 + 1;
        int iCharAt4 = strD.charAt(i2);
        if (iCharAt4 >= 55296) {
            int i34 = iCharAt4 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = strD.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt4 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt4 == 0) {
            iArr = f994p;
            i4 = 0;
            iCharAt = 0;
            i6 = 0;
            iCharAt2 = 0;
            i5 = 0;
            iCharAt3 = 0;
            i3 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt5 = strD.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & 8191;
                int i38 = 13;
                while (true) {
                    i14 = i36 + 1;
                    cCharAt8 = strD.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i14;
                }
                iCharAt5 = i37 | (cCharAt8 << i38);
                i36 = i14;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strD.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i13 = i39 + 1;
                    cCharAt7 = strD.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i13;
                }
                iCharAt6 = i40 | (cCharAt7 << i41);
                i39 = i13;
            }
            int i42 = i39 + 1;
            iCharAt = strD.charAt(i39);
            if (iCharAt >= 55296) {
                int i43 = iCharAt & 8191;
                int i44 = 13;
                while (true) {
                    i12 = i42 + 1;
                    cCharAt6 = strD.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i12;
                }
                iCharAt = i43 | (cCharAt6 << i44);
                i42 = i12;
            }
            int i45 = i42 + 1;
            int iCharAt7 = strD.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i11 = i45 + 1;
                    cCharAt5 = strD.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i11;
                }
                iCharAt7 = i46 | (cCharAt5 << i47);
                i45 = i11;
            }
            int i48 = i45 + 1;
            iCharAt2 = strD.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i10 = i48 + 1;
                    cCharAt4 = strD.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i10;
                }
                iCharAt2 = i49 | (cCharAt4 << i50);
                i48 = i10;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strD.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & 8191;
                int i53 = 13;
                while (true) {
                    i9 = i51 + 1;
                    cCharAt3 = strD.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i9;
                }
                iCharAt8 = i52 | (cCharAt3 << i53);
                i51 = i9;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strD.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i8 = i54 + 1;
                    cCharAt2 = strD.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i8;
                }
                iCharAt9 = i55 | (cCharAt2 << i56);
                i54 = i8;
            }
            int i57 = i54 + 1;
            iCharAt3 = strD.charAt(i54);
            if (iCharAt3 >= 55296) {
                int i58 = iCharAt3 & 8191;
                int i59 = 13;
                while (true) {
                    i7 = i57 + 1;
                    cCharAt = strD.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i7;
                }
                iCharAt3 = i58 | (cCharAt << i59);
                i57 = i7;
            }
            iArr = new int[iCharAt3 + iCharAt8 + iCharAt9];
            i3 = iCharAt5 + iCharAt5 + iCharAt6;
            i4 = iCharAt5;
            i33 = i57;
            int i60 = iCharAt8;
            i5 = iCharAt7;
            i6 = i60;
        }
        Unsafe unsafe = f995q;
        Object[] objArrE = j4.e();
        Class<?> cls = j4.a().getClass();
        int[] iArr3 = new int[iCharAt2 * 3];
        Object[] objArr2 = new Object[iCharAt2 + iCharAt2];
        int i61 = iCharAt3 + i6;
        int i62 = iCharAt3;
        int i63 = i61;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int iCharAt10 = strD.charAt(i33);
            if (iCharAt10 >= c2) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i30 = i68 + 1;
                    cCharAt12 = strD.charAt(i68);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i30;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i15 = i30;
            } else {
                i15 = i66;
            }
            int i70 = i15 + 1;
            int iCharAt11 = strD.charAt(i15);
            if (iCharAt11 >= c2) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt11 = strD.charAt(i72);
                    i16 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i72 = i29;
                    length = i16;
                }
                iCharAt11 = i71 | (cCharAt11 << i73);
                i17 = i29;
            } else {
                i16 = length;
                i17 = i70;
            }
            int i74 = iCharAt11 & 255;
            int i75 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            if (i74 >= 51) {
                int i76 = i17 + 1;
                int iCharAt12 = strD.charAt(i17);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i28 = i78 + 1;
                        cCharAt10 = strD.charAt(i78);
                        i19 = i5;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i78 = i28;
                        i5 = i19;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i79);
                    i24 = i28;
                } else {
                    i19 = i5;
                    i24 = i76;
                }
                int i80 = i74 - 51;
                int i81 = i24;
                if (i80 == 9 || i80 == 17) {
                    int i82 = i64 / 3;
                    i25 = i3 + 1;
                    objArr2[i82 + i82 + 1] = objArrE[i3];
                } else {
                    if (i80 == 12 && !z2) {
                        int i83 = i64 / 3;
                        i25 = i3 + 1;
                        objArr2[i83 + i83 + 1] = objArrE[i3];
                    }
                    i26 = iCharAt12 + iCharAt12;
                    obj = objArrE[i26];
                    if (obj instanceof Field) {
                        fieldR2 = (Field) obj;
                    } else {
                        fieldR2 = r(cls, (String) obj);
                        objArrE[i26] = fieldR2;
                    }
                    iArr2 = iArr3;
                    i18 = iCharAt;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldR2);
                    i27 = i26 + 1;
                    obj2 = objArrE[i27];
                    if (obj2 instanceof Field) {
                        fieldR3 = (Field) obj2;
                    } else {
                        fieldR3 = r(cls, (String) obj2);
                        objArrE[i27] = fieldR3;
                    }
                    strD = strD;
                    i4 = i4;
                    objArr = objArr2;
                    i20 = i3;
                    i21 = i81;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldR3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i22 = 0;
                }
                i3 = i25;
                i26 = iCharAt12 + iCharAt12;
                obj = objArrE[i26];
                if (obj instanceof Field) {
                    fieldR2 = (Field) obj;
                } else {
                    fieldR2 = r(cls, (String) obj);
                    objArrE[i26] = fieldR2;
                }
                iArr2 = iArr3;
                i18 = iCharAt;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldR2);
                i27 = i26 + 1;
                obj2 = objArrE[i27];
                if (obj2 instanceof Field) {
                    fieldR3 = (Field) obj2;
                } else {
                    fieldR3 = r(cls, (String) obj2);
                    objArrE[i27] = fieldR3;
                }
                strD = strD;
                i4 = i4;
                objArr = objArr2;
                i20 = i3;
                i21 = i81;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldR3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i22 = 0;
            } else {
                iArr2 = iArr3;
                i18 = iCharAt;
                i19 = i5;
                int i84 = i3 + 1;
                Field fieldR4 = r(cls, (String) objArrE[i3]);
                if (i74 == 9 || i74 == 17) {
                    int i85 = i64 / 3;
                    objArr2[i85 + i85 + 1] = fieldR4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        int i86 = i64 / 3;
                        i23 = i3 + 2;
                        objArr2[i86 + i86 + 1] = objArrE[i84];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        if (!z2) {
                            int i87 = i64 / 3;
                            i23 = i3 + 2;
                            objArr2[i87 + i87 + 1] = objArrE[i84];
                        }
                    } else if (i74 == 50) {
                        int i88 = i62 + 1;
                        iArr[i62] = i64;
                        int i89 = i64 / 3;
                        int i90 = i89 + i89;
                        int i91 = i3 + 2;
                        objArr2[i90] = objArrE[i84];
                        if ((iCharAt11 & 2048) != 0) {
                            i84 = i3 + 3;
                            objArr2[i90 + 1] = objArrE[i91];
                            i62 = i88;
                        } else {
                            i62 = i88;
                            i20 = i91;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldR4);
                        iObjectFieldOffset2 = 1048575;
                        objArr = objArr2;
                        if ((iCharAt11 & 4096) == 4096 || i74 > 17) {
                            i21 = i17;
                            i22 = 0;
                        } else {
                            int i92 = i17 + 1;
                            int iCharAt13 = strD.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i93 = iCharAt13 & 8191;
                                int i94 = 13;
                                while (true) {
                                    i21 = i92 + 1;
                                    cCharAt9 = strD.charAt(i92);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i93 |= (cCharAt9 & 8191) << i94;
                                    i94 += 13;
                                    i92 = i21;
                                }
                                iCharAt13 = i93 | (cCharAt9 << i94);
                            } else {
                                i21 = i92;
                            }
                            int i95 = i4 + i4 + (iCharAt13 / 32);
                            Object obj3 = objArrE[i95];
                            if (obj3 instanceof Field) {
                                fieldR = (Field) obj3;
                            } else {
                                fieldR = r(cls, (String) obj3);
                                objArrE[i95] = fieldR;
                            }
                            i22 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldR);
                        }
                        if (i74 >= 18 && i74 <= 49) {
                            iArr[i63] = iObjectFieldOffset;
                            i63++;
                        }
                    }
                    i20 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldR4);
                    iObjectFieldOffset2 = 1048575;
                    objArr = objArr2;
                    if ((iCharAt11 & 4096) == 4096) {
                        i21 = i17;
                        i22 = 0;
                    } else {
                        i21 = i17;
                        i22 = 0;
                    }
                    if (i74 >= 18) {
                        iArr[i63] = iObjectFieldOffset;
                        i63++;
                    }
                }
                i20 = i84;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldR4);
                iObjectFieldOffset2 = 1048575;
                objArr = objArr2;
                if ((iCharAt11 & 4096) == 4096) {
                    i21 = i17;
                    i22 = 0;
                } else {
                    i21 = i17;
                    i22 = 0;
                }
                if (i74 >= 18) {
                    iArr[i63] = iObjectFieldOffset;
                    i63++;
                }
            }
            int i96 = i64 + 1;
            iArr2[i64] = iCharAt10;
            int i97 = i64 + 2;
            iArr2[i96] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i74 << 20) | iObjectFieldOffset;
            i64 += 3;
            iArr2[i97] = (i22 << 20) | iObjectFieldOffset2;
            i4 = i4;
            i3 = i20;
            iCharAt = i18;
            iCharAt3 = i75;
            i33 = i21;
            length = i16;
            objArr2 = objArr;
            strD = strD;
            iArr3 = iArr2;
            i5 = i19;
            c2 = 55296;
        }
        return new C4(iArr3, objArr2, iCharAt, i5, j4.a(), z2, false, iArr, iCharAt3, i61, e4, abstractC0210o4, q4, l3, c0251u4, null);
    }

    private static double N(Object obj, long j2) {
        return ((Double) AbstractC0108a5.k(obj, j2)).doubleValue();
    }

    private static float O(Object obj, long j2) {
        return ((Float) AbstractC0108a5.k(obj, j2)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int P(Object obj) {
        int i2;
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iH;
        int iA7;
        int i3;
        int iW;
        int iK;
        int iC;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iB2;
        int iA13;
        int iH2;
        int iA14;
        int i4;
        Unsafe unsafe = f995q;
        int i5 = 1048575;
        int i6 = 0;
        int iA15 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i6 < this.f996a.length) {
            int iK2 = k(i6);
            int[] iArr = this.f996a;
            int i9 = iArr[i6];
            int iJ = j(iK2);
            if (iJ <= 17) {
                int i10 = iArr[i6 + 2];
                int i11 = i10 & i5;
                i2 = 1 << (i10 >>> 20);
                if (i11 != i8) {
                    i7 = unsafe.getInt(obj, i11);
                    i8 = i11;
                }
            } else {
                i2 = 0;
            }
            long j2 = iK2 & i5;
            switch (iJ) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    if ((i7 & i2) != 0) {
                        iA = G3.a(i9 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 1:
                    if ((i7 & i2) != 0) {
                        iA2 = G3.a(i9 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    if ((i7 & i2) != 0) {
                        long j3 = unsafe.getLong(obj, j2);
                        iA3 = G3.a(i9 << 3);
                        iB = G3.b(j3);
                        iA15 += iA3 + iB;
                    }
                    break;
                case 3:
                    if ((i7 & i2) != 0) {
                        long j4 = unsafe.getLong(obj, j2);
                        iA3 = G3.a(i9 << 3);
                        iB = G3.b(j4);
                        iA15 += iA3 + iB;
                    }
                    break;
                case Platform.INFO /* 4 */:
                    if ((i7 & i2) != 0) {
                        int i12 = unsafe.getInt(obj, j2);
                        iA4 = G3.a(i9 << 3);
                        iZ = G3.z(i12);
                        i3 = iA4 + iZ;
                        iA15 += i3;
                    }
                    break;
                case Platform.WARN /* 5 */:
                    if ((i7 & i2) != 0) {
                        iA = G3.a(i9 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 6:
                    if ((i7 & i2) != 0) {
                        iA2 = G3.a(i9 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 7:
                    if ((i7 & i2) != 0) {
                        iA5 = G3.a(i9 << 3) + 1;
                        iA15 += iA5;
                    }
                    break;
                case 8:
                    if ((i7 & i2) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (!(object instanceof AbstractC0278y3)) {
                            iA4 = G3.a(i9 << 3);
                            iZ = G3.B((String) object);
                            i3 = iA4 + iZ;
                            iA15 += i3;
                        } else {
                            iA6 = G3.a(i9 << 3);
                            iH = ((AbstractC0278y3) object).h();
                            iA7 = G3.a(iH);
                            i3 = iA6 + iA7 + iH;
                            iA15 += i3;
                        }
                    }
                    break;
                case 9:
                    if ((i7 & i2) != 0) {
                        iA5 = M4.Q(i9, unsafe.getObject(obj, j2), n(i6));
                        iA15 += iA5;
                    }
                    break;
                case 10:
                    if ((i7 & i2) != 0) {
                        AbstractC0278y3 abstractC0278y3 = (AbstractC0278y3) unsafe.getObject(obj, j2);
                        iA6 = G3.a(i9 << 3);
                        iH = abstractC0278y3.h();
                        iA7 = G3.a(iH);
                        i3 = iA6 + iA7 + iH;
                        iA15 += i3;
                    }
                    break;
                case 11:
                    if ((i7 & i2) != 0) {
                        int i13 = unsafe.getInt(obj, j2);
                        iA4 = G3.a(i9 << 3);
                        iZ = G3.a(i13);
                        i3 = iA4 + iZ;
                        iA15 += i3;
                    }
                    break;
                case 12:
                    if ((i7 & i2) != 0) {
                        int i14 = unsafe.getInt(obj, j2);
                        iA4 = G3.a(i9 << 3);
                        iZ = G3.z(i14);
                        i3 = iA4 + iZ;
                        iA15 += i3;
                    }
                    break;
                case 13:
                    if ((i7 & i2) != 0) {
                        iA2 = G3.a(i9 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 14:
                    if ((i7 & i2) != 0) {
                        iA = G3.a(i9 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 15:
                    if ((i7 & i2) != 0) {
                        int i15 = unsafe.getInt(obj, j2);
                        iA4 = G3.a(i9 << 3);
                        iZ = G3.a((i15 >> 31) ^ (i15 + i15));
                        i3 = iA4 + iZ;
                        iA15 += i3;
                    }
                    break;
                case 16:
                    if ((i2 & i7) != 0) {
                        long j5 = unsafe.getLong(obj, j2);
                        iA15 += G3.a(i9 << 3) + G3.b((j5 >> 63) ^ (j5 + j5));
                    }
                    break;
                case 17:
                    if ((i7 & i2) != 0) {
                        iA5 = G3.y(i9, (InterfaceC0286z4) unsafe.getObject(obj, j2), n(i6));
                        iA15 += iA5;
                    }
                    break;
                case 18:
                    iA5 = M4.J(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 19:
                    iA5 = M4.H(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 20:
                    iA5 = M4.O(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 21:
                    iA5 = M4.Z(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 22:
                    iA5 = M4.M(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 23:
                    iA5 = M4.J(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 24:
                    iA5 = M4.H(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 25:
                    iA5 = M4.A(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iA5;
                    break;
                case 26:
                    iW = M4.W(i9, (List) unsafe.getObject(obj, j2));
                    iA15 += iW;
                    break;
                case 27:
                    iW = M4.R(i9, (List) unsafe.getObject(obj, j2), n(i6));
                    iA15 += iW;
                    break;
                case 28:
                    iW = M4.E(i9, (List) unsafe.getObject(obj, j2));
                    iA15 += iW;
                    break;
                case 29:
                    iW = M4.X(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iW;
                    break;
                case 30:
                    iW = M4.F(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iW;
                    break;
                case 31:
                    iW = M4.H(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iW;
                    break;
                case 32:
                    iW = M4.J(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iW;
                    break;
                case 33:
                    iW = M4.S(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iW;
                    break;
                case 34:
                    iW = M4.U(i9, (List) unsafe.getObject(obj, j2), false);
                    iA15 += iW;
                    break;
                case 35:
                    iK = M4.K((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 36:
                    iK = M4.I((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 37:
                    iK = M4.P((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 38:
                    iK = M4.a0((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 39:
                    iK = M4.N((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 40:
                    iK = M4.K((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 41:
                    iK = M4.I((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 42:
                    iK = M4.D((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 43:
                    iK = M4.Y((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 44:
                    iK = M4.G((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 45:
                    iK = M4.I((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 46:
                    iK = M4.K((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 47:
                    iK = M4.T((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 48:
                    iK = M4.V((List) unsafe.getObject(obj, j2));
                    if (iK > 0) {
                        iC = G3.C(i9);
                        iA8 = G3.a(iK);
                        iA9 = iC + iA8;
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 49:
                    iW = M4.L(i9, (List) unsafe.getObject(obj, j2), n(i6));
                    iA15 += iW;
                    break;
                case 50:
                    C0251u4.a(i9, unsafe.getObject(obj, j2), o(i6));
                    break;
                case 51:
                    if (G(obj, i9, i6)) {
                        iA10 = G3.a(i9 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 52:
                    if (G(obj, i9, i6)) {
                        iA11 = G3.a(i9 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 53:
                    if (G(obj, i9, i6)) {
                        long jL = l(obj, j2);
                        iA12 = G3.a(i9 << 3);
                        iB2 = G3.b(jL);
                        iA15 += iA12 + iB2;
                    }
                    break;
                case 54:
                    if (G(obj, i9, i6)) {
                        long jL2 = l(obj, j2);
                        iA12 = G3.a(i9 << 3);
                        iB2 = G3.b(jL2);
                        iA15 += iA12 + iB2;
                    }
                    break;
                case 55:
                    if (G(obj, i9, i6)) {
                        int iR = R(obj, j2);
                        iA9 = G3.a(i9 << 3);
                        iK = G3.z(iR);
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 56:
                    if (G(obj, i9, i6)) {
                        iA10 = G3.a(i9 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 57:
                    if (G(obj, i9, i6)) {
                        iA11 = G3.a(i9 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 58:
                    if (G(obj, i9, i6)) {
                        iW = G3.a(i9 << 3) + 1;
                        iA15 += iW;
                    }
                    break;
                case 59:
                    if (G(obj, i9, i6)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof AbstractC0278y3) {
                            iA13 = G3.a(i9 << 3);
                            iH2 = ((AbstractC0278y3) object2).h();
                            iA14 = G3.a(iH2);
                            i4 = iA13 + iA14 + iH2;
                            iA15 += i4;
                        } else {
                            iA9 = G3.a(i9 << 3);
                            iK = G3.B((String) object2);
                            i4 = iA9 + iK;
                            iA15 += i4;
                        }
                    }
                    break;
                case 60:
                    if (G(obj, i9, i6)) {
                        iW = M4.Q(i9, unsafe.getObject(obj, j2), n(i6));
                        iA15 += iW;
                    }
                    break;
                case 61:
                    if (G(obj, i9, i6)) {
                        AbstractC0278y3 abstractC0278y4 = (AbstractC0278y3) unsafe.getObject(obj, j2);
                        iA13 = G3.a(i9 << 3);
                        iH2 = abstractC0278y4.h();
                        iA14 = G3.a(iH2);
                        i4 = iA13 + iA14 + iH2;
                        iA15 += i4;
                    }
                    break;
                case 62:
                    if (G(obj, i9, i6)) {
                        int iR2 = R(obj, j2);
                        iA9 = G3.a(i9 << 3);
                        iK = G3.a(iR2);
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 63:
                    if (G(obj, i9, i6)) {
                        int iR3 = R(obj, j2);
                        iA9 = G3.a(i9 << 3);
                        iK = G3.z(iR3);
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 64:
                    if (G(obj, i9, i6)) {
                        iA11 = G3.a(i9 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 65:
                    if (G(obj, i9, i6)) {
                        iA10 = G3.a(i9 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 66:
                    if (G(obj, i9, i6)) {
                        int iR4 = R(obj, j2);
                        iA9 = G3.a(i9 << 3);
                        iK = G3.a((iR4 >> 31) ^ (iR4 + iR4));
                        i4 = iA9 + iK;
                        iA15 += i4;
                    }
                    break;
                case 67:
                    if (G(obj, i9, i6)) {
                        long jL3 = l(obj, j2);
                        iA15 += G3.a(i9 << 3) + G3.b((jL3 >> 63) ^ (jL3 + jL3));
                    }
                    break;
                case 68:
                    if (G(obj, i9, i6)) {
                        iW = G3.y(i9, (InterfaceC0286z4) unsafe.getObject(obj, j2), n(i6));
                        iA15 += iW;
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i5 = 1048575;
        }
        Q4 q4 = this.f1007l;
        int iA16 = iA15 + q4.a(q4.d(obj));
        if (!this.f1001f) {
            return iA16;
        }
        this.f1008m.a(obj);
        throw null;
    }

    private final int Q(Object obj) {
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iH;
        int iA7;
        int iQ;
        int iC;
        int iA8;
        int i2;
        Unsafe unsafe = f995q;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f996a.length; i4 += 3) {
            int iK = k(i4);
            int iJ = j(iK);
            int i5 = this.f996a[i4];
            long j2 = iK & 1048575;
            if (iJ >= P3.f1220U.a() && iJ <= P3.f1233h0.a()) {
                int i6 = this.f996a[i4 + 2];
            }
            switch (iJ) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    if (C(obj, i4)) {
                        iA = G3.a(i5 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 1:
                    if (C(obj, i4)) {
                        iA2 = G3.a(i5 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    if (C(obj, i4)) {
                        long jI = AbstractC0108a5.i(obj, j2);
                        iA3 = G3.a(i5 << 3);
                        iB = G3.b(jI);
                        i3 += iA3 + iB;
                    }
                    break;
                case 3:
                    if (C(obj, i4)) {
                        long jI2 = AbstractC0108a5.i(obj, j2);
                        iA3 = G3.a(i5 << 3);
                        iB = G3.b(jI2);
                        i3 += iA3 + iB;
                    }
                    break;
                case Platform.INFO /* 4 */:
                    if (C(obj, i4)) {
                        int iH2 = AbstractC0108a5.h(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.z(iH2);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case Platform.WARN /* 5 */:
                    if (C(obj, i4)) {
                        iA = G3.a(i5 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 6:
                    if (C(obj, i4)) {
                        iA2 = G3.a(i5 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 7:
                    if (C(obj, i4)) {
                        iA5 = G3.a(i5 << 3);
                        iQ = iA5 + 1;
                        i3 += iQ;
                    }
                    break;
                case 8:
                    if (C(obj, i4)) {
                        Object objK = AbstractC0108a5.k(obj, j2);
                        if (objK instanceof AbstractC0278y3) {
                            iA6 = G3.a(i5 << 3);
                            iH = ((AbstractC0278y3) objK).h();
                            iA7 = G3.a(iH);
                            i2 = iA6 + iA7 + iH;
                            i3 += i2;
                        } else {
                            iA4 = G3.a(i5 << 3);
                            iZ = G3.B((String) objK);
                            i2 = iA4 + iZ;
                            i3 += i2;
                        }
                    }
                    break;
                case 9:
                    if (C(obj, i4)) {
                        iQ = M4.Q(i5, AbstractC0108a5.k(obj, j2), n(i4));
                        i3 += iQ;
                    }
                    break;
                case 10:
                    if (C(obj, i4)) {
                        AbstractC0278y3 abstractC0278y3 = (AbstractC0278y3) AbstractC0108a5.k(obj, j2);
                        iA6 = G3.a(i5 << 3);
                        iH = abstractC0278y3.h();
                        iA7 = G3.a(iH);
                        i2 = iA6 + iA7 + iH;
                        i3 += i2;
                    }
                    break;
                case 11:
                    if (C(obj, i4)) {
                        int iH3 = AbstractC0108a5.h(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.a(iH3);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 12:
                    if (C(obj, i4)) {
                        int iH4 = AbstractC0108a5.h(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.z(iH4);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 13:
                    if (C(obj, i4)) {
                        iA2 = G3.a(i5 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 14:
                    if (C(obj, i4)) {
                        iA = G3.a(i5 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 15:
                    if (C(obj, i4)) {
                        int iH5 = AbstractC0108a5.h(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.a((iH5 >> 31) ^ (iH5 + iH5));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 16:
                    if (C(obj, i4)) {
                        long jI3 = AbstractC0108a5.i(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.b((jI3 >> 63) ^ (jI3 + jI3));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 17:
                    if (C(obj, i4)) {
                        iQ = G3.y(i5, (InterfaceC0286z4) AbstractC0108a5.k(obj, j2), n(i4));
                        i3 += iQ;
                    }
                    break;
                case 18:
                    iQ = M4.J(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 19:
                    iQ = M4.H(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 20:
                    iQ = M4.O(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 21:
                    iQ = M4.Z(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 22:
                    iQ = M4.M(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 23:
                    iQ = M4.J(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 24:
                    iQ = M4.H(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 25:
                    iQ = M4.A(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 26:
                    iQ = M4.W(i5, (List) AbstractC0108a5.k(obj, j2));
                    i3 += iQ;
                    break;
                case 27:
                    iQ = M4.R(i5, (List) AbstractC0108a5.k(obj, j2), n(i4));
                    i3 += iQ;
                    break;
                case 28:
                    iQ = M4.E(i5, (List) AbstractC0108a5.k(obj, j2));
                    i3 += iQ;
                    break;
                case 29:
                    iQ = M4.X(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 30:
                    iQ = M4.F(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 31:
                    iQ = M4.H(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 32:
                    iQ = M4.J(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 33:
                    iQ = M4.S(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 34:
                    iQ = M4.U(i5, (List) AbstractC0108a5.k(obj, j2), false);
                    i3 += iQ;
                    break;
                case 35:
                    iZ = M4.K((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 36:
                    iZ = M4.I((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 37:
                    iZ = M4.P((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 38:
                    iZ = M4.a0((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 39:
                    iZ = M4.N((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 40:
                    iZ = M4.K((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 41:
                    iZ = M4.I((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 42:
                    iZ = M4.D((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 43:
                    iZ = M4.Y((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 44:
                    iZ = M4.G((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 45:
                    iZ = M4.I((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 46:
                    iZ = M4.K((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 47:
                    iZ = M4.T((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 48:
                    iZ = M4.V((List) unsafe.getObject(obj, j2));
                    if (iZ > 0) {
                        iC = G3.C(i5);
                        iA8 = G3.a(iZ);
                        iA4 = iC + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 49:
                    iQ = M4.L(i5, (List) AbstractC0108a5.k(obj, j2), n(i4));
                    i3 += iQ;
                    break;
                case 50:
                    C0251u4.a(i5, AbstractC0108a5.k(obj, j2), o(i4));
                    break;
                case 51:
                    if (G(obj, i5, i4)) {
                        iA = G3.a(i5 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 52:
                    if (G(obj, i5, i4)) {
                        iA2 = G3.a(i5 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 53:
                    if (G(obj, i5, i4)) {
                        long jL = l(obj, j2);
                        iA3 = G3.a(i5 << 3);
                        iB = G3.b(jL);
                        i3 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (G(obj, i5, i4)) {
                        long jL2 = l(obj, j2);
                        iA3 = G3.a(i5 << 3);
                        iB = G3.b(jL2);
                        i3 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (G(obj, i5, i4)) {
                        int iR = R(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.z(iR);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 56:
                    if (G(obj, i5, i4)) {
                        iA = G3.a(i5 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 57:
                    if (G(obj, i5, i4)) {
                        iA2 = G3.a(i5 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 58:
                    if (G(obj, i5, i4)) {
                        iA5 = G3.a(i5 << 3);
                        iQ = iA5 + 1;
                        i3 += iQ;
                    }
                    break;
                case 59:
                    if (G(obj, i5, i4)) {
                        Object objK2 = AbstractC0108a5.k(obj, j2);
                        if (objK2 instanceof AbstractC0278y3) {
                            iA6 = G3.a(i5 << 3);
                            iH = ((AbstractC0278y3) objK2).h();
                            iA7 = G3.a(iH);
                            i2 = iA6 + iA7 + iH;
                            i3 += i2;
                        } else {
                            iA4 = G3.a(i5 << 3);
                            iZ = G3.B((String) objK2);
                            i2 = iA4 + iZ;
                            i3 += i2;
                        }
                    }
                    break;
                case 60:
                    if (G(obj, i5, i4)) {
                        iQ = M4.Q(i5, AbstractC0108a5.k(obj, j2), n(i4));
                        i3 += iQ;
                    }
                    break;
                case 61:
                    if (G(obj, i5, i4)) {
                        AbstractC0278y3 abstractC0278y4 = (AbstractC0278y3) AbstractC0108a5.k(obj, j2);
                        iA6 = G3.a(i5 << 3);
                        iH = abstractC0278y4.h();
                        iA7 = G3.a(iH);
                        i2 = iA6 + iA7 + iH;
                        i3 += i2;
                    }
                    break;
                case 62:
                    if (G(obj, i5, i4)) {
                        int iR2 = R(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.a(iR2);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 63:
                    if (G(obj, i5, i4)) {
                        int iR3 = R(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.z(iR3);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 64:
                    if (G(obj, i5, i4)) {
                        iA2 = G3.a(i5 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 65:
                    if (G(obj, i5, i4)) {
                        iA = G3.a(i5 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 66:
                    if (G(obj, i5, i4)) {
                        int iR4 = R(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.a((iR4 >> 31) ^ (iR4 + iR4));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 67:
                    if (G(obj, i5, i4)) {
                        long jL3 = l(obj, j2);
                        iA4 = G3.a(i5 << 3);
                        iZ = G3.b((jL3 >> 63) ^ (jL3 + jL3));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 68:
                    if (G(obj, i5, i4)) {
                        iQ = G3.y(i5, (InterfaceC0286z4) AbstractC0108a5.k(obj, j2), n(i4));
                        i3 += iQ;
                    }
                    break;
            }
        }
        Q4 q4 = this.f1007l;
        return i3 + q4.a(q4.d(obj));
    }

    private static int R(Object obj, long j2) {
        return ((Integer) AbstractC0108a5.k(obj, j2)).intValue();
    }

    private final int S(Object obj, byte[] bArr, int i2, int i3, int i4, long j2, C0188l3 c0188l3) {
        Unsafe unsafe = f995q;
        Object objO = o(i4);
        Object object = unsafe.getObject(obj, j2);
        if (!((C0244t4) object).g()) {
            C0244t4 c0244t4B = C0244t4.a().b();
            C0251u4.b(c0244t4B, object);
            unsafe.putObject(obj, j2, c0244t4B);
        }
        p012m.b.a(objO);
        throw null;
    }

    private final int T(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, C0188l3 c0188l3) throws C0139e4 {
        Unsafe unsafe = f995q;
        long j3 = this.f996a[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j2, Double.valueOf(Double.longBitsToDouble(AbstractC0195m3.p(bArr, i2))));
                unsafe.putInt(obj, j3, i5);
                return i2 + 8;
            case 52:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j2, Float.valueOf(Float.intBitsToFloat(AbstractC0195m3.b(bArr, i2))));
                unsafe.putInt(obj, j3, i5);
                return i2 + 4;
            case 53:
            case 54:
                if (i6 != 0) {
                    return i2;
                }
                int iM = AbstractC0195m3.m(bArr, i2, c0188l3);
                unsafe.putObject(obj, j2, Long.valueOf(c0188l3.f1454b));
                unsafe.putInt(obj, j3, i5);
                return iM;
            case 55:
            case 62:
                if (i6 != 0) {
                    return i2;
                }
                int iJ = AbstractC0195m3.j(bArr, i2, c0188l3);
                unsafe.putObject(obj, j2, Integer.valueOf(c0188l3.f1453a));
                unsafe.putInt(obj, j3, i5);
                return iJ;
            case 56:
            case 65:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j2, Long.valueOf(AbstractC0195m3.p(bArr, i2)));
                unsafe.putInt(obj, j3, i5);
                return i2 + 8;
            case 57:
            case 64:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j2, Integer.valueOf(AbstractC0195m3.b(bArr, i2)));
                unsafe.putInt(obj, j3, i5);
                return i2 + 4;
            case 58:
                if (i6 != 0) {
                    return i2;
                }
                int iM2 = AbstractC0195m3.m(bArr, i2, c0188l3);
                unsafe.putObject(obj, j2, Boolean.valueOf(c0188l3.f1454b != 0));
                unsafe.putInt(obj, j3, i5);
                return iM2;
            case 59:
                if (i6 != 2) {
                    return i2;
                }
                int iJ2 = AbstractC0195m3.j(bArr, i2, c0188l3);
                int i10 = c0188l3.f1453a;
                if (i10 == 0) {
                    unsafe.putObject(obj, j2, "");
                } else {
                    if ((i7 & 536870912) != 0 && !AbstractC0155g5.f(bArr, iJ2, iJ2 + i10)) {
                        throw C0139e4.c();
                    }
                    unsafe.putObject(obj, j2, new String(bArr, iJ2, i10, AbstractC0123c4.f1384b));
                    iJ2 += i10;
                }
                unsafe.putInt(obj, j3, i5);
                return iJ2;
            case 60:
                if (i6 != 2) {
                    return i2;
                }
                Object objQ = q(obj, i5, i9);
                int iO = AbstractC0195m3.o(objQ, n(i9), bArr, i2, i3, c0188l3);
                y(obj, i5, i9, objQ);
                return iO;
            case 61:
                if (i6 != 2) {
                    return i2;
                }
                int iA = AbstractC0195m3.a(bArr, i2, c0188l3);
                unsafe.putObject(obj, j2, c0188l3.f1455c);
                unsafe.putInt(obj, j3, i5);
                return iA;
            case 63:
                if (i6 != 0) {
                    return i2;
                }
                int iJ3 = AbstractC0195m3.j(bArr, i2, c0188l3);
                int i11 = c0188l3.f1453a;
                Y3 y3M = m(i9);
                if (y3M == null || y3M.a(i11)) {
                    unsafe.putObject(obj, j2, Integer.valueOf(i11));
                    unsafe.putInt(obj, j3, i5);
                } else {
                    K(obj).j(i4, Long.valueOf(i11));
                }
                return iJ3;
            case 66:
                if (i6 != 0) {
                    return i2;
                }
                int iJ4 = AbstractC0195m3.j(bArr, i2, c0188l3);
                unsafe.putObject(obj, j2, Integer.valueOf(C3.a(c0188l3.f1453a)));
                unsafe.putInt(obj, j3, i5);
                return iJ4;
            case 67:
                if (i6 != 0) {
                    return i2;
                }
                int iM3 = AbstractC0195m3.m(bArr, i2, c0188l3);
                unsafe.putObject(obj, j2, Long.valueOf(C3.b(c0188l3.f1454b)));
                unsafe.putInt(obj, j3, i5);
                return iM3;
            case 68:
                if (i6 != 3) {
                    return i2;
                }
                Object objQ2 = q(obj, i5, i9);
                int iN = AbstractC0195m3.n(objQ2, n(i9), bArr, i2, i3, (i4 & (-8)) | 4, c0188l3);
                y(obj, i5, i9, objQ2);
                return iN;
            default:
                return i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x029d A[PHI: r0 r19 r26 r27 r28
  0x029d: PHI (r0v21 int) = (r0v16 int), (r0v19 int), (r0v23 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x029d: PHI (r19v4 int) = (r19v2 int), (r19v2 int), (r19v5 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x029d: PHI (r26v2 int) = (r26v0 int), (r26v0 int), (r26v3 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x029d: PHI (r27v3 int) = (r27v1 int), (r27v1 int), (r27v4 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x029d: PHI (r28v6 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x02b3 A[PHI: r0 r19 r26 r27 r28
  0x02b3: PHI (r0v20 int) = (r0v16 int), (r0v19 int), (r0v23 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r19v3 int) = (r19v2 int), (r19v2 int), (r19v5 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r26v1 int) = (r26v0 int), (r26v0 int), (r26v3 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r27v2 int) = (r27v1 int), (r27v1 int), (r27v4 int) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r28v5 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:114:0x0304, B:110:0x02e4, B:100:0x029b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0088. Please report as an issue. */
    private final int U(Object obj, byte[] bArr, int i2, int i3, C0188l3 c0188l3) throws C0139e4 {
        int i4;
        int iK;
        int i5;
        int i6;
        Unsafe unsafe;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iA;
        int iM;
        this = this;
        obj = obj;
        bArr = bArr;
        i3 = i3;
        c0188l3 = c0188l3;
        s(obj);
        Unsafe unsafe2 = f995q;
        int i14 = 1048575;
        int i15 = -1;
        int i16 = i2;
        int i17 = -1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 1048575;
        while (i16 < i3) {
            int i21 = i16 + 1;
            byte b2 = bArr[i16];
            if (b2 < 0) {
                iK = AbstractC0195m3.k(b2, bArr, i21, c0188l3);
                i4 = c0188l3.f1453a;
            } else {
                i4 = b2;
                iK = i21;
            }
            int i22 = i4 >>> 3;
            int i23 = i4 & 7;
            int iX = i22 > i17 ? this.X(i22, i18 / 3) : this.W(i22);
            if (iX == i15) {
                i5 = iK;
                i6 = i22;
                unsafe = unsafe2;
                i7 = 0;
            } else {
                int[] iArr = this.f996a;
                int i24 = iArr[iX + 1];
                int iJ = j(i24);
                long j2 = i24 & i14;
                if (iJ <= 17) {
                    int i25 = iArr[iX + 2];
                    int i26 = 1 << (i25 >>> 20);
                    int i27 = 1048575;
                    int i28 = i25 & 1048575;
                    if (i28 != i20) {
                        if (i20 != 1048575) {
                            unsafe2.putInt(obj, i20, i19);
                            i27 = 1048575;
                        }
                        if (i28 != i27) {
                            i19 = unsafe2.getInt(obj, i28);
                        }
                        i20 = i28;
                    }
                    switch (iJ) {
                        case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                            i6 = i22;
                            i8 = iX;
                            i12 = iK;
                            i13 = i19;
                            if (i23 == 1) {
                                AbstractC0108a5.t(obj, j2, Double.longBitsToDouble(AbstractC0195m3.p(bArr, i12)));
                                i16 = i12 + 8;
                                i19 = i13 | i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 1:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            i12 = iK;
                            i13 = i19;
                            if (i23 == 5) {
                                AbstractC0108a5.u(obj, j2, Float.intBitsToFloat(AbstractC0195m3.b(bArr, i12)));
                                i16 = i12 + 4;
                                i19 = i13 | i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                        case 3:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            i12 = iK;
                            i13 = i19;
                            if (i23 != 0) {
                                i19 = i13;
                                unsafe = unsafe2;
                                i7 = i8;
                                i5 = i12;
                            } else {
                                iM = AbstractC0195m3.m(bArr, i12, c0188l3);
                                unsafe2.putLong(obj, j2, c0188l3.f1454b);
                                i19 = i13 | i26;
                                i18 = i8;
                                i16 = iM;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                                i3 = i3;
                            }
                            break;
                        case Platform.INFO /* 4 */:
                        case 11:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            i12 = iK;
                            i13 = i19;
                            if (i23 == 0) {
                                i16 = AbstractC0195m3.j(bArr, i12, c0188l3);
                                unsafe2.putInt(obj, j2, c0188l3.f1453a);
                                i19 = i13 | i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case Platform.WARN /* 5 */:
                        case 14:
                            i6 = i22;
                            i8 = iX;
                            i13 = i19;
                            if (i23 == 1) {
                                i12 = iK;
                                unsafe2.putLong(obj, j2, AbstractC0195m3.p(bArr, iK));
                                i16 = i12 + 8;
                                i19 = i13 | i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 6:
                        case 13:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            i13 = i19;
                            if (i23 == 5) {
                                unsafe2.putInt(obj, j2, AbstractC0195m3.b(bArr, iK));
                                i16 = iK + 4;
                                i19 = i13 | i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 7:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            i13 = i19;
                            if (i23 == 0) {
                                int iM2 = AbstractC0195m3.m(bArr, iK, c0188l3);
                                AbstractC0108a5.r(obj, j2, c0188l3.f1454b != 0);
                                i19 = i13 | i26;
                                i16 = iM2;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 8:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            i13 = i19;
                            if (i23 == 2) {
                                i16 = (536870912 & i24) == 0 ? AbstractC0195m3.g(bArr, iK, c0188l3) : AbstractC0195m3.h(bArr, iK, c0188l3);
                                unsafe2.putObject(obj, j2, c0188l3.f1455c);
                                i19 = i13 | i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 9:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            if (i23 == 2) {
                                Object objP = this.p(obj, i8);
                                i16 = AbstractC0195m3.o(objP, this.n(i8), bArr, iK, i3, c0188l3);
                                this.x(obj, i8, objP);
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i13 = i19;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 10:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            if (i23 == 2) {
                                iA = AbstractC0195m3.a(bArr, iK, c0188l3);
                                unsafe2.putObject(obj, j2, c0188l3.f1455c);
                                i19 |= i26;
                                i16 = iA;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i13 = i19;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 12:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            if (i23 == 0) {
                                iA = AbstractC0195m3.j(bArr, iK, c0188l3);
                                unsafe2.putInt(obj, j2, c0188l3.f1453a);
                                i19 |= i26;
                                i16 = iA;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i13 = i19;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 15:
                            i6 = i22;
                            c0188l3 = c0188l3;
                            i8 = iX;
                            if (i23 == 0) {
                                i16 = AbstractC0195m3.j(bArr, iK, c0188l3);
                                unsafe2.putInt(obj, j2, C3.a(c0188l3.f1453a));
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                            }
                            i12 = iK;
                            i13 = i19;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                        case 16:
                            if (i23 != 0) {
                                i6 = i22;
                                i8 = iX;
                                i12 = iK;
                                i13 = i19;
                                i19 = i13;
                                unsafe = unsafe2;
                                i7 = i8;
                                i5 = i12;
                            } else {
                                c0188l3 = c0188l3;
                                iM = AbstractC0195m3.m(bArr, iK, c0188l3);
                                i8 = iX;
                                i6 = i22;
                                unsafe2.putLong(obj, j2, C3.b(c0188l3.f1454b));
                                i19 |= i26;
                                i18 = i8;
                                i16 = iM;
                                i17 = i6;
                                i15 = -1;
                                i14 = 1048575;
                                i3 = i3;
                            }
                            break;
                        default:
                            i6 = i22;
                            i8 = iX;
                            i12 = iK;
                            i13 = i19;
                            i19 = i13;
                            unsafe = unsafe2;
                            i7 = i8;
                            i5 = i12;
                            break;
                    }
                } else {
                    i6 = i22;
                    int i29 = i19;
                    c0188l3 = c0188l3;
                    i8 = iX;
                    if (iJ != 27) {
                        if (iJ <= 49) {
                            int i30 = iK;
                            i10 = i20;
                            i11 = i29;
                            unsafe = unsafe2;
                            i7 = i8;
                            i16 = V(obj, bArr, iK, i3, i4, i6, i23, i8, i24, iJ, j2, c0188l3);
                            if (i16 != i30) {
                                i18 = i7;
                                i17 = i6;
                                i20 = i10;
                                i19 = i11;
                            } else {
                                i5 = i16;
                                i20 = i10;
                                i19 = i11;
                            }
                            unsafe2 = unsafe;
                        } else {
                            i9 = iK;
                            i10 = i20;
                            i11 = i29;
                            unsafe = unsafe2;
                            i7 = i8;
                            if (iJ == 50) {
                                if (i23 == 2) {
                                    i16 = S(obj, bArr, i9, i3, i7, j2, c0188l3);
                                    if (i16 != i9) {
                                        i18 = i7;
                                        i17 = i6;
                                        i20 = i10;
                                        i19 = i11;
                                    } else {
                                        i5 = i16;
                                    }
                                    unsafe2 = unsafe;
                                }
                                i20 = i10;
                                i19 = i11;
                            } else {
                                i16 = T(obj, bArr, i9, i3, i4, i6, i23, i24, iJ, j2, i7, c0188l3);
                                if (i16 != i9) {
                                    i18 = i7;
                                    i17 = i6;
                                    i20 = i10;
                                    i19 = i11;
                                } else {
                                    i5 = i16;
                                    i20 = i10;
                                    i19 = i11;
                                }
                                unsafe2 = unsafe;
                            }
                        }
                        i15 = -1;
                        i14 = 1048575;
                    } else if (i23 == 2) {
                        InterfaceC0115b4 interfaceC0115b4I = (InterfaceC0115b4) unsafe2.getObject(obj, j2);
                        if (!interfaceC0115b4I.c()) {
                            int size = interfaceC0115b4I.size();
                            interfaceC0115b4I = interfaceC0115b4I.i(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj, j2, interfaceC0115b4I);
                        }
                        i16 = AbstractC0195m3.e(this.n(i8), i4, bArr, iK, i3, interfaceC0115b4I, c0188l3);
                        i19 = i29;
                        i18 = i8;
                        i17 = i6;
                        i15 = -1;
                        i14 = 1048575;
                    } else {
                        i9 = iK;
                        i10 = i20;
                        i11 = i29;
                        unsafe = unsafe2;
                        i7 = i8;
                    }
                    i5 = i9;
                    i20 = i10;
                    i19 = i11;
                }
            }
            i16 = AbstractC0195m3.i(i4, bArr, i5, i3, K(obj), c0188l3);
            i18 = i7;
            i17 = i6;
            unsafe2 = unsafe;
            i15 = -1;
            i14 = 1048575;
        }
        int i31 = i19;
        Unsafe unsafe3 = unsafe2;
        if (i20 != 1048575) {
            unsafe3.putInt(obj, i20, i31);
        }
        if (i16 == i3) {
            return i16;
        }
        throw C0139e4.e();
    }

    private final int V(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j2, int i8, long j3, C0188l3 c0188l3) throws C0139e4 {
        int i9;
        int i10;
        int iL;
        int iJ = i2;
        Unsafe unsafe = f995q;
        InterfaceC0115b4 interfaceC0115b4I = (InterfaceC0115b4) unsafe.getObject(obj, j3);
        if (!interfaceC0115b4I.c()) {
            int size = interfaceC0115b4I.size();
            interfaceC0115b4I = interfaceC0115b4I.i(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j3, interfaceC0115b4I);
        }
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    p012m.b.a(interfaceC0115b4I);
                    int iJ2 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i11 = c0188l3.f1453a + iJ2;
                    if (iJ2 < i11) {
                        Double.longBitsToDouble(AbstractC0195m3.p(bArr, iJ2));
                        throw null;
                    }
                    if (iJ2 == i11) {
                        return iJ2;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 1) {
                    p012m.b.a(interfaceC0115b4I);
                    Double.longBitsToDouble(AbstractC0195m3.p(bArr, i2));
                    throw null;
                }
                break;
            case 19:
            case 36:
                if (i6 == 2) {
                    p012m.b.a(interfaceC0115b4I);
                    int iJ3 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i12 = c0188l3.f1453a + iJ3;
                    if (iJ3 < i12) {
                        Float.intBitsToFloat(AbstractC0195m3.b(bArr, iJ3));
                        throw null;
                    }
                    if (iJ3 == i12) {
                        return iJ3;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 5) {
                    p012m.b.a(interfaceC0115b4I);
                    Float.intBitsToFloat(AbstractC0195m3.b(bArr, i2));
                    throw null;
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    C0217p4 c0217p4 = (C0217p4) interfaceC0115b4I;
                    int iJ4 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i13 = c0188l3.f1453a + iJ4;
                    while (iJ4 < i13) {
                        iJ4 = AbstractC0195m3.m(bArr, iJ4, c0188l3);
                        c0217p4.h(c0188l3.f1454b);
                    }
                    if (iJ4 == i13) {
                        return iJ4;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 0) {
                    C0217p4 c0217p5 = (C0217p4) interfaceC0115b4I;
                    int iM = AbstractC0195m3.m(bArr, iJ, c0188l3);
                    c0217p5.h(c0188l3.f1454b);
                    while (iM < i3) {
                        int iJ5 = AbstractC0195m3.j(bArr, iM, c0188l3);
                        if (i4 != c0188l3.f1453a) {
                            return iM;
                        }
                        iM = AbstractC0195m3.m(bArr, iJ5, c0188l3);
                        c0217p5.h(c0188l3.f1454b);
                    }
                    return iM;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return AbstractC0195m3.f(bArr, iJ, interfaceC0115b4I, c0188l3);
                }
                if (i6 == 0) {
                    return AbstractC0195m3.l(i4, bArr, i2, i3, interfaceC0115b4I, c0188l3);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    C0217p4 c0217p6 = (C0217p4) interfaceC0115b4I;
                    int iJ6 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i14 = c0188l3.f1453a + iJ6;
                    while (iJ6 < i14) {
                        c0217p6.h(AbstractC0195m3.p(bArr, iJ6));
                        iJ6 += 8;
                    }
                    if (iJ6 == i14) {
                        return iJ6;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 1) {
                    C0217p4 c0217p7 = (C0217p4) interfaceC0115b4I;
                    c0217p7.h(AbstractC0195m3.p(bArr, i2));
                    while (true) {
                        i9 = iJ + 8;
                        if (i9 < i3) {
                            iJ = AbstractC0195m3.j(bArr, i9, c0188l3);
                            if (i4 == c0188l3.f1453a) {
                                c0217p7.h(AbstractC0195m3.p(bArr, iJ));
                            }
                        }
                    }
                    return i9;
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    W3 w3 = (W3) interfaceC0115b4I;
                    int iJ7 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i15 = c0188l3.f1453a + iJ7;
                    while (iJ7 < i15) {
                        w3.j(AbstractC0195m3.b(bArr, iJ7));
                        iJ7 += 4;
                    }
                    if (iJ7 == i15) {
                        return iJ7;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 5) {
                    W3 w4 = (W3) interfaceC0115b4I;
                    w4.j(AbstractC0195m3.b(bArr, i2));
                    while (true) {
                        i10 = iJ + 4;
                        if (i10 < i3) {
                            iJ = AbstractC0195m3.j(bArr, i10, c0188l3);
                            if (i4 == c0188l3.f1453a) {
                                w4.j(AbstractC0195m3.b(bArr, iJ));
                            }
                        }
                    }
                    return i10;
                }
                break;
            case 25:
            case 42:
                if (i6 == 2) {
                    p012m.b.a(interfaceC0115b4I);
                    int iJ8 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i16 = c0188l3.f1453a + iJ8;
                    if (iJ8 < i16) {
                        AbstractC0195m3.m(bArr, iJ8, c0188l3);
                        throw null;
                    }
                    if (iJ8 == i16) {
                        return iJ8;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 0) {
                    p012m.b.a(interfaceC0115b4I);
                    AbstractC0195m3.m(bArr, iJ, c0188l3);
                    long j4 = c0188l3.f1454b;
                    throw null;
                }
                break;
            case 26:
                if (i6 == 2) {
                    if ((j2 & 536870912) == 0) {
                        iJ = AbstractC0195m3.j(bArr, iJ, c0188l3);
                        int i17 = c0188l3.f1453a;
                        if (i17 < 0) {
                            throw C0139e4.d();
                        }
                        if (i17 == 0) {
                            interfaceC0115b4I.add("");
                        } else {
                            interfaceC0115b4I.add(new String(bArr, iJ, i17, AbstractC0123c4.f1384b));
                            iJ += i17;
                        }
                        while (iJ < i3) {
                            int iJ9 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                            if (i4 != c0188l3.f1453a) {
                                break;
                            } else {
                                iJ = AbstractC0195m3.j(bArr, iJ9, c0188l3);
                                int i18 = c0188l3.f1453a;
                                if (i18 < 0) {
                                    throw C0139e4.d();
                                }
                                if (i18 == 0) {
                                    interfaceC0115b4I.add("");
                                } else {
                                    interfaceC0115b4I.add(new String(bArr, iJ, i18, AbstractC0123c4.f1384b));
                                    iJ += i18;
                                }
                            }
                        }
                    } else {
                        iJ = AbstractC0195m3.j(bArr, iJ, c0188l3);
                        int i19 = c0188l3.f1453a;
                        if (i19 < 0) {
                            throw C0139e4.d();
                        }
                        if (i19 == 0) {
                            interfaceC0115b4I.add("");
                        } else {
                            int i20 = iJ + i19;
                            if (!AbstractC0155g5.f(bArr, iJ, i20)) {
                                throw C0139e4.c();
                            }
                            interfaceC0115b4I.add(new String(bArr, iJ, i19, AbstractC0123c4.f1384b));
                            iJ = i20;
                        }
                        while (iJ < i3) {
                            int iJ10 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                            if (i4 != c0188l3.f1453a) {
                                break;
                            } else {
                                iJ = AbstractC0195m3.j(bArr, iJ10, c0188l3);
                                int i21 = c0188l3.f1453a;
                                if (i21 < 0) {
                                    throw C0139e4.d();
                                }
                                if (i21 == 0) {
                                    interfaceC0115b4I.add("");
                                } else {
                                    int i22 = iJ + i21;
                                    if (!AbstractC0155g5.f(bArr, iJ, i22)) {
                                        throw C0139e4.c();
                                    }
                                    interfaceC0115b4I.add(new String(bArr, iJ, i21, AbstractC0123c4.f1384b));
                                    iJ = i22;
                                }
                            }
                        }
                    }
                }
                break;
            case 27:
                if (i6 == 2) {
                    return AbstractC0195m3.e(n(i7), i4, bArr, i2, i3, interfaceC0115b4I, c0188l3);
                }
                break;
            case 28:
                if (i6 == 2) {
                    int iJ11 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i23 = c0188l3.f1453a;
                    if (i23 < 0) {
                        throw C0139e4.d();
                    }
                    if (i23 > bArr.length - iJ11) {
                        throw C0139e4.f();
                    }
                    if (i23 == 0) {
                        interfaceC0115b4I.add(AbstractC0278y3.f1634j);
                    } else {
                        interfaceC0115b4I.add(AbstractC0278y3.u(bArr, iJ11, i23));
                        iJ11 += i23;
                    }
                    while (iJ11 < i3) {
                        int iJ12 = AbstractC0195m3.j(bArr, iJ11, c0188l3);
                        if (i4 != c0188l3.f1453a) {
                            return iJ11;
                        }
                        iJ11 = AbstractC0195m3.j(bArr, iJ12, c0188l3);
                        int i24 = c0188l3.f1453a;
                        if (i24 < 0) {
                            throw C0139e4.d();
                        }
                        if (i24 > bArr.length - iJ11) {
                            throw C0139e4.f();
                        }
                        if (i24 == 0) {
                            interfaceC0115b4I.add(AbstractC0278y3.f1634j);
                        } else {
                            interfaceC0115b4I.add(AbstractC0278y3.u(bArr, iJ11, i24));
                            iJ11 += i24;
                        }
                    }
                    return iJ11;
                }
                break;
            case 30:
            case 44:
                if (i6 == 2) {
                    iL = AbstractC0195m3.f(bArr, iJ, interfaceC0115b4I, c0188l3);
                } else if (i6 == 0) {
                    iL = AbstractC0195m3.l(i4, bArr, i2, i3, interfaceC0115b4I, c0188l3);
                }
                M4.c(obj, i5, interfaceC0115b4I, m(i7), null, this.f1007l);
                return iL;
            case 33:
            case 47:
                if (i6 == 2) {
                    W3 w5 = (W3) interfaceC0115b4I;
                    int iJ13 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i25 = c0188l3.f1453a + iJ13;
                    while (iJ13 < i25) {
                        iJ13 = AbstractC0195m3.j(bArr, iJ13, c0188l3);
                        w5.j(C3.a(c0188l3.f1453a));
                    }
                    if (iJ13 == i25) {
                        return iJ13;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 0) {
                    W3 w6 = (W3) interfaceC0115b4I;
                    int iJ14 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    w6.j(C3.a(c0188l3.f1453a));
                    while (iJ14 < i3) {
                        int iJ15 = AbstractC0195m3.j(bArr, iJ14, c0188l3);
                        if (i4 != c0188l3.f1453a) {
                            return iJ14;
                        }
                        iJ14 = AbstractC0195m3.j(bArr, iJ15, c0188l3);
                        w6.j(C3.a(c0188l3.f1453a));
                    }
                    return iJ14;
                }
                break;
            case 34:
            case 48:
                if (i6 == 2) {
                    C0217p4 c0217p8 = (C0217p4) interfaceC0115b4I;
                    int iJ16 = AbstractC0195m3.j(bArr, iJ, c0188l3);
                    int i26 = c0188l3.f1453a + iJ16;
                    while (iJ16 < i26) {
                        iJ16 = AbstractC0195m3.m(bArr, iJ16, c0188l3);
                        c0217p8.h(C3.b(c0188l3.f1454b));
                    }
                    if (iJ16 == i26) {
                        return iJ16;
                    }
                    throw C0139e4.f();
                }
                if (i6 == 0) {
                    C0217p4 c0217p9 = (C0217p4) interfaceC0115b4I;
                    int iM2 = AbstractC0195m3.m(bArr, iJ, c0188l3);
                    c0217p9.h(C3.b(c0188l3.f1454b));
                    while (iM2 < i3) {
                        int iJ17 = AbstractC0195m3.j(bArr, iM2, c0188l3);
                        if (i4 != c0188l3.f1453a) {
                            return iM2;
                        }
                        iM2 = AbstractC0195m3.m(bArr, iJ17, c0188l3);
                        c0217p9.h(C3.b(c0188l3.f1454b));
                    }
                    return iM2;
                }
                break;
            default:
                if (i6 == 3) {
                    K4 k4N = n(i7);
                    int i27 = (i4 & (-8)) | 4;
                    int iC = AbstractC0195m3.c(k4N, bArr, i2, i3, i27, c0188l3);
                    interfaceC0115b4I.add(c0188l3.f1455c);
                    while (iC < i3) {
                        int iJ18 = AbstractC0195m3.j(bArr, iC, c0188l3);
                        if (i4 != c0188l3.f1453a) {
                            return iC;
                        }
                        iC = AbstractC0195m3.c(k4N, bArr, iJ18, i3, i27, c0188l3);
                        interfaceC0115b4I.add(c0188l3.f1455c);
                    }
                    return iC;
                }
                break;
        }
        return iJ;
    }

    private final int W(int i2) {
        if (i2 < this.f998c || i2 > this.f999d) {
            return -1;
        }
        return Z(i2, 0);
    }

    private final int X(int i2, int i3) {
        if (i2 < this.f998c || i2 > this.f999d) {
            return -1;
        }
        return Z(i2, i3);
    }

    private final int Y(int i2) {
        return this.f996a[i2 + 2];
    }

    private final int Z(int i2, int i3) {
        int length = (this.f996a.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.f996a[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private static int j(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int k(int i2) {
        return this.f996a[i2 + 1];
    }

    private static long l(Object obj, long j2) {
        return ((Long) AbstractC0108a5.k(obj, j2)).longValue();
    }

    private final Y3 m(int i2) {
        int i3 = i2 / 3;
        return (Y3) this.f997b[i3 + i3 + 1];
    }

    private final K4 n(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        K4 k4 = (K4) this.f997b[i4];
        if (k4 != null) {
            return k4;
        }
        K4 k4B = H4.a().b((Class) this.f997b[i4 + 1]);
        this.f997b[i4] = k4B;
        return k4B;
    }

    private final Object o(int i2) {
        int i3 = i2 / 3;
        return this.f997b[i3 + i3];
    }

    private final Object p(Object obj, int i2) {
        K4 k4N = n(i2);
        long jK = k(i2) & 1048575;
        if (!C(obj, i2)) {
            return k4N.e();
        }
        Object object = f995q.getObject(obj, jK);
        if (F(object)) {
            return object;
        }
        Object objE = k4N.e();
        if (object != null) {
            k4N.c(objE, object);
        }
        return objE;
    }

    private final Object q(Object obj, int i2, int i3) {
        K4 k4N = n(i3);
        if (!G(obj, i2, i3)) {
            return k4N.e();
        }
        Object object = f995q.getObject(obj, k(i3) & 1048575);
        if (F(object)) {
            return object;
        }
        Object objE = k4N.e();
        if (object != null) {
            k4N.c(objE, object);
        }
        return objE;
    }

    private static Field r(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void s(Object obj) {
        if (!F(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void t(Object obj, Object obj2, int i2) {
        if (C(obj2, i2)) {
            long jK = k(i2) & 1048575;
            Unsafe unsafe = f995q;
            Object object = unsafe.getObject(obj2, jK);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f996a[i2] + " is present but null: " + obj2.toString());
            }
            K4 k4N = n(i2);
            if (!C(obj, i2)) {
                if (F(object)) {
                    Object objE = k4N.e();
                    k4N.c(objE, object);
                    unsafe.putObject(obj, jK, objE);
                } else {
                    unsafe.putObject(obj, jK, object);
                }
                v(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, jK);
            if (!F(object2)) {
                Object objE2 = k4N.e();
                k4N.c(objE2, object2);
                unsafe.putObject(obj, jK, objE2);
                object2 = objE2;
            }
            k4N.c(object2, object);
        }
    }

    private final void u(Object obj, Object obj2, int i2) {
        int i3 = this.f996a[i2];
        if (G(obj2, i3, i2)) {
            long jK = k(i2) & 1048575;
            Unsafe unsafe = f995q;
            Object object = unsafe.getObject(obj2, jK);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f996a[i2] + " is present but null: " + obj2.toString());
            }
            K4 k4N = n(i2);
            if (!G(obj, i3, i2)) {
                if (F(object)) {
                    Object objE = k4N.e();
                    k4N.c(objE, object);
                    unsafe.putObject(obj, jK, objE);
                } else {
                    unsafe.putObject(obj, jK, object);
                }
                w(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, jK);
            if (!F(object2)) {
                Object objE2 = k4N.e();
                k4N.c(objE2, object2);
                unsafe.putObject(obj, jK, objE2);
                object2 = objE2;
            }
            k4N.c(object2, object);
        }
    }

    private final void v(Object obj, int i2) {
        int iY = Y(i2);
        long j2 = 1048575 & iY;
        if (j2 == 1048575) {
            return;
        }
        AbstractC0108a5.v(obj, j2, (1 << (iY >>> 20)) | AbstractC0108a5.h(obj, j2));
    }

    private final void w(Object obj, int i2, int i3) {
        AbstractC0108a5.v(obj, Y(i3) & 1048575, i2);
    }

    private final void x(Object obj, int i2, Object obj2) {
        f995q.putObject(obj, k(i2) & 1048575, obj2);
        v(obj, i2);
    }

    private final void y(Object obj, int i2, int i3, Object obj2) {
        f995q.putObject(obj, k(i3) & 1048575, obj2);
        w(obj, i2, i3);
    }

    private final void z(Object obj, InterfaceC0162h5 interfaceC0162h5) {
        int i2;
        if (this.f1001f) {
            this.f1008m.a(obj);
            throw null;
        }
        int length = this.f996a.length;
        Unsafe unsafe = f995q;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < length) {
            int iK = k(i4);
            int[] iArr = this.f996a;
            int i7 = iArr[i4];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iK & i3;
            switch (iJ) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.f(i7, AbstractC0108a5.f(obj, j2));
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.r(i7, AbstractC0108a5.g(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.I(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.i(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case Platform.INFO /* 4 */:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.J(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case Platform.WARN /* 5 */:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.v(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.A(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.C(i7, AbstractC0108a5.B(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if ((i5 & i2) != 0) {
                        I(i7, unsafe.getObject(obj, j2), interfaceC0162h5);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.x(i7, unsafe.getObject(obj, j2), n(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.s(i7, (AbstractC0278y3) unsafe.getObject(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.g(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.z(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.o(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.c(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.E(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.G(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if ((i5 & i2) != 0) {
                        interfaceC0162h5.l(i7, unsafe.getObject(obj, j2), n(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    M4.j(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 19:
                    M4.n(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    M4.q(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    M4.y(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    M4.p(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    M4.m(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    M4.l(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    M4.h(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 26:
                    M4.w(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5);
                    break;
                case 27:
                    M4.r(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, n(i4));
                    break;
                case 28:
                    M4.i(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5);
                    break;
                case 29:
                    M4.x(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    break;
                case 30:
                    M4.k(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    break;
                case 31:
                    M4.s(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    break;
                case 32:
                    M4.t(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    break;
                case 33:
                    M4.u(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    break;
                case 34:
                    M4.v(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, false);
                    break;
                case 35:
                    M4.j(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 36:
                    M4.n(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 37:
                    M4.q(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 38:
                    M4.y(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 39:
                    M4.p(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 40:
                    M4.m(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 41:
                    M4.l(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 42:
                    M4.h(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 43:
                    M4.x(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 44:
                    M4.k(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 45:
                    M4.s(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 46:
                    M4.t(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 47:
                    M4.u(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 48:
                    M4.v(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, true);
                    break;
                case 49:
                    M4.o(this.f996a[i4], (List) unsafe.getObject(obj, j2), interfaceC0162h5, n(i4));
                    break;
                case 50:
                    A(interfaceC0162h5, i7, unsafe.getObject(obj, j2), i4);
                    break;
                case 51:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.f(i7, N(obj, j2));
                    }
                    break;
                case 52:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.r(i7, O(obj, j2));
                    }
                    break;
                case 53:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.I(i7, l(obj, j2));
                    }
                    break;
                case 54:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.i(i7, l(obj, j2));
                    }
                    break;
                case 55:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.J(i7, R(obj, j2));
                    }
                    break;
                case 56:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.v(i7, l(obj, j2));
                    }
                    break;
                case 57:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.A(i7, R(obj, j2));
                    }
                    break;
                case 58:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.C(i7, H(obj, j2));
                    }
                    break;
                case 59:
                    if (G(obj, i7, i4)) {
                        I(i7, unsafe.getObject(obj, j2), interfaceC0162h5);
                    }
                    break;
                case 60:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.x(i7, unsafe.getObject(obj, j2), n(i4));
                    }
                    break;
                case 61:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.s(i7, (AbstractC0278y3) unsafe.getObject(obj, j2));
                    }
                    break;
                case 62:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.g(i7, R(obj, j2));
                    }
                    break;
                case 63:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.z(i7, R(obj, j2));
                    }
                    break;
                case 64:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.o(i7, R(obj, j2));
                    }
                    break;
                case 65:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.c(i7, l(obj, j2));
                    }
                    break;
                case 66:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.E(i7, R(obj, j2));
                    }
                    break;
                case 67:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.G(i7, l(obj, j2));
                    }
                    break;
                case 68:
                    if (G(obj, i7, i4)) {
                        interfaceC0162h5.l(i7, unsafe.getObject(obj, j2), n(i4));
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        Q4 q4 = this.f1007l;
        q4.i(q4.d(obj), interfaceC0162h5);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12021. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int J(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.android.gms.internal.measurement.C0188l3 r36) throws com.google.android.gms.internal.measurement.C0139e4 {
        /*
            Method dump skipped, instruction units count: 1202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C4.J(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.l3):int");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.K4
    public final void a(Object obj) {
        if (F(obj)) {
            if (obj instanceof V3) {
                V3 v3 = (V3) obj;
                v3.w(Integer.MAX_VALUE);
                v3.zzb = 0;
                v3.u();
            }
            int length = this.f996a.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iK = k(i2);
                long j2 = 1048575 & iK;
                int iJ = j(iK);
                if (iJ != 9) {
                    switch (iJ) {
                        case 17:
                            if (C(obj, i2)) {
                                n(i2).a(f995q.getObject(obj, j2));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.f1006k.a(obj, j2);
                            break;
                        case 50:
                            Unsafe unsafe = f995q;
                            Object object = unsafe.getObject(obj, j2);
                            if (object != null) {
                                ((C0244t4) object).c();
                                unsafe.putObject(obj, j2, object);
                            }
                            break;
                    }
                } else if (C(obj, i2)) {
                    n(i2).a(f995q.getObject(obj, j2));
                }
            }
            this.f1007l.g(obj);
            if (this.f1001f) {
                this.f1008m.b(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final int b(Object obj) {
        return this.f1002g ? Q(obj) : P(obj);
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void c(Object obj, Object obj2) {
        s(obj);
        obj2.getClass();
        for (int i2 = 0; i2 < this.f996a.length; i2 += 3) {
            int iK = k(i2);
            long j2 = 1048575 & iK;
            int i3 = this.f996a[i2];
            switch (j(iK)) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.t(obj, j2, AbstractC0108a5.f(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 1:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.u(obj, j2, AbstractC0108a5.g(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.w(obj, j2, AbstractC0108a5.i(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 3:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.w(obj, j2, AbstractC0108a5.i(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case Platform.INFO /* 4 */:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.v(obj, j2, AbstractC0108a5.h(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case Platform.WARN /* 5 */:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.w(obj, j2, AbstractC0108a5.i(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 6:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.v(obj, j2, AbstractC0108a5.h(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 7:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.r(obj, j2, AbstractC0108a5.B(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 8:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.x(obj, j2, AbstractC0108a5.k(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 9:
                    t(obj, obj2, i2);
                    break;
                case 10:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.x(obj, j2, AbstractC0108a5.k(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 11:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.v(obj, j2, AbstractC0108a5.h(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 12:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.v(obj, j2, AbstractC0108a5.h(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 13:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.v(obj, j2, AbstractC0108a5.h(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 14:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.w(obj, j2, AbstractC0108a5.i(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 15:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.v(obj, j2, AbstractC0108a5.h(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 16:
                    if (C(obj2, i2)) {
                        AbstractC0108a5.w(obj, j2, AbstractC0108a5.i(obj2, j2));
                        v(obj, i2);
                    }
                    break;
                case 17:
                    t(obj, obj2, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f1006k.b(obj, obj2, j2);
                    break;
                case 50:
                    M4.B(this.f1010o, obj, obj2, j2);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (G(obj2, i3, i2)) {
                        AbstractC0108a5.x(obj, j2, AbstractC0108a5.k(obj2, j2));
                        w(obj, i3, i2);
                    }
                    break;
                case 60:
                    u(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (G(obj2, i3, i2)) {
                        AbstractC0108a5.x(obj, j2, AbstractC0108a5.k(obj2, j2));
                        w(obj, i3, i2);
                    }
                    break;
                case 68:
                    u(obj, obj2, i2);
                    break;
            }
        }
        M4.f(this.f1007l, obj, obj2);
        if (this.f1001f) {
            M4.e(this.f1008m, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final boolean d(Object obj, Object obj2) {
        boolean z2;
        int length = this.f996a.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iK = k(i2);
            long j2 = iK & 1048575;
            switch (j(iK)) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    if (!B(obj, obj2, i2) || Double.doubleToLongBits(AbstractC0108a5.f(obj, j2)) != Double.doubleToLongBits(AbstractC0108a5.f(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!B(obj, obj2, i2) || Float.floatToIntBits(AbstractC0108a5.g(obj, j2)) != Float.floatToIntBits(AbstractC0108a5.g(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.i(obj, j2) != AbstractC0108a5.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.i(obj, j2) != AbstractC0108a5.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Platform.INFO /* 4 */:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.h(obj, j2) != AbstractC0108a5.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Platform.WARN /* 5 */:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.i(obj, j2) != AbstractC0108a5.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.h(obj, j2) != AbstractC0108a5.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.B(obj, j2) != AbstractC0108a5.B(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!B(obj, obj2, i2) || !M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!B(obj, obj2, i2) || !M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!B(obj, obj2, i2) || !M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.h(obj, j2) != AbstractC0108a5.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.h(obj, j2) != AbstractC0108a5.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.h(obj, j2) != AbstractC0108a5.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.i(obj, j2) != AbstractC0108a5.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.h(obj, j2) != AbstractC0108a5.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!B(obj, obj2, i2) || AbstractC0108a5.i(obj, j2) != AbstractC0108a5.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!B(obj, obj2, i2) || !M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    z2 = M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2));
                    break;
                case 50:
                    z2 = M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jY = Y(i2) & 1048575;
                    if (AbstractC0108a5.h(obj, jY) != AbstractC0108a5.h(obj2, jY) || !M4.z(AbstractC0108a5.k(obj, j2), AbstractC0108a5.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!z2) {
                return false;
            }
        }
        if (!this.f1007l.d(obj).equals(this.f1007l.d(obj2))) {
            return false;
        }
        if (!this.f1001f) {
            return true;
        }
        this.f1008m.a(obj);
        this.f1008m.a(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final Object e() {
        return ((V3) this.f1000e).l();
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void f(Object obj, InterfaceC0162h5 interfaceC0162h5) {
        if (!this.f1002g) {
            z(obj, interfaceC0162h5);
            return;
        }
        if (this.f1001f) {
            this.f1008m.a(obj);
            throw null;
        }
        int length = this.f996a.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iK = k(i2);
            int i3 = this.f996a[i2];
            switch (j(iK)) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    if (C(obj, i2)) {
                        interfaceC0162h5.f(i3, AbstractC0108a5.f(obj, iK & 1048575));
                    }
                    break;
                case 1:
                    if (C(obj, i2)) {
                        interfaceC0162h5.r(i3, AbstractC0108a5.g(obj, iK & 1048575));
                    }
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    if (C(obj, i2)) {
                        interfaceC0162h5.I(i3, AbstractC0108a5.i(obj, iK & 1048575));
                    }
                    break;
                case 3:
                    if (C(obj, i2)) {
                        interfaceC0162h5.i(i3, AbstractC0108a5.i(obj, iK & 1048575));
                    }
                    break;
                case Platform.INFO /* 4 */:
                    if (C(obj, i2)) {
                        interfaceC0162h5.J(i3, AbstractC0108a5.h(obj, iK & 1048575));
                    }
                    break;
                case Platform.WARN /* 5 */:
                    if (C(obj, i2)) {
                        interfaceC0162h5.v(i3, AbstractC0108a5.i(obj, iK & 1048575));
                    }
                    break;
                case 6:
                    if (C(obj, i2)) {
                        interfaceC0162h5.A(i3, AbstractC0108a5.h(obj, iK & 1048575));
                    }
                    break;
                case 7:
                    if (C(obj, i2)) {
                        interfaceC0162h5.C(i3, AbstractC0108a5.B(obj, iK & 1048575));
                    }
                    break;
                case 8:
                    if (C(obj, i2)) {
                        I(i3, AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5);
                    }
                    break;
                case 9:
                    if (C(obj, i2)) {
                        interfaceC0162h5.x(i3, AbstractC0108a5.k(obj, iK & 1048575), n(i2));
                    }
                    break;
                case 10:
                    if (C(obj, i2)) {
                        interfaceC0162h5.s(i3, (AbstractC0278y3) AbstractC0108a5.k(obj, iK & 1048575));
                    }
                    break;
                case 11:
                    if (C(obj, i2)) {
                        interfaceC0162h5.g(i3, AbstractC0108a5.h(obj, iK & 1048575));
                    }
                    break;
                case 12:
                    if (C(obj, i2)) {
                        interfaceC0162h5.z(i3, AbstractC0108a5.h(obj, iK & 1048575));
                    }
                    break;
                case 13:
                    if (C(obj, i2)) {
                        interfaceC0162h5.o(i3, AbstractC0108a5.h(obj, iK & 1048575));
                    }
                    break;
                case 14:
                    if (C(obj, i2)) {
                        interfaceC0162h5.c(i3, AbstractC0108a5.i(obj, iK & 1048575));
                    }
                    break;
                case 15:
                    if (C(obj, i2)) {
                        interfaceC0162h5.E(i3, AbstractC0108a5.h(obj, iK & 1048575));
                    }
                    break;
                case 16:
                    if (C(obj, i2)) {
                        interfaceC0162h5.G(i3, AbstractC0108a5.i(obj, iK & 1048575));
                    }
                    break;
                case 17:
                    if (C(obj, i2)) {
                        interfaceC0162h5.l(i3, AbstractC0108a5.k(obj, iK & 1048575), n(i2));
                    }
                    break;
                case 18:
                    M4.j(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 19:
                    M4.n(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 20:
                    M4.q(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 21:
                    M4.y(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 22:
                    M4.p(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 23:
                    M4.m(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 24:
                    M4.l(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 25:
                    M4.h(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 26:
                    M4.w(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5);
                    break;
                case 27:
                    M4.r(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, n(i2));
                    break;
                case 28:
                    M4.i(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5);
                    break;
                case 29:
                    M4.x(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 30:
                    M4.k(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 31:
                    M4.s(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 32:
                    M4.t(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 33:
                    M4.u(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 34:
                    M4.v(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, false);
                    break;
                case 35:
                    M4.j(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 36:
                    M4.n(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 37:
                    M4.q(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 38:
                    M4.y(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 39:
                    M4.p(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 40:
                    M4.m(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 41:
                    M4.l(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 42:
                    M4.h(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 43:
                    M4.x(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 44:
                    M4.k(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 45:
                    M4.s(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 46:
                    M4.t(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 47:
                    M4.u(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 48:
                    M4.v(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, true);
                    break;
                case 49:
                    M4.o(i3, (List) AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5, n(i2));
                    break;
                case 50:
                    A(interfaceC0162h5, i3, AbstractC0108a5.k(obj, iK & 1048575), i2);
                    break;
                case 51:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.f(i3, N(obj, iK & 1048575));
                    }
                    break;
                case 52:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.r(i3, O(obj, iK & 1048575));
                    }
                    break;
                case 53:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.I(i3, l(obj, iK & 1048575));
                    }
                    break;
                case 54:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.i(i3, l(obj, iK & 1048575));
                    }
                    break;
                case 55:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.J(i3, R(obj, iK & 1048575));
                    }
                    break;
                case 56:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.v(i3, l(obj, iK & 1048575));
                    }
                    break;
                case 57:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.A(i3, R(obj, iK & 1048575));
                    }
                    break;
                case 58:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.C(i3, H(obj, iK & 1048575));
                    }
                    break;
                case 59:
                    if (G(obj, i3, i2)) {
                        I(i3, AbstractC0108a5.k(obj, iK & 1048575), interfaceC0162h5);
                    }
                    break;
                case 60:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.x(i3, AbstractC0108a5.k(obj, iK & 1048575), n(i2));
                    }
                    break;
                case 61:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.s(i3, (AbstractC0278y3) AbstractC0108a5.k(obj, iK & 1048575));
                    }
                    break;
                case 62:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.g(i3, R(obj, iK & 1048575));
                    }
                    break;
                case 63:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.z(i3, R(obj, iK & 1048575));
                    }
                    break;
                case 64:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.o(i3, R(obj, iK & 1048575));
                    }
                    break;
                case 65:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.c(i3, l(obj, iK & 1048575));
                    }
                    break;
                case 66:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.E(i3, R(obj, iK & 1048575));
                    }
                    break;
                case 67:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.G(i3, l(obj, iK & 1048575));
                    }
                    break;
                case 68:
                    if (G(obj, i3, i2)) {
                        interfaceC0162h5.l(i3, AbstractC0108a5.k(obj, iK & 1048575), n(i2));
                    }
                    break;
            }
        }
        Q4 q4 = this.f1007l;
        q4.i(q4.d(obj), interfaceC0162h5);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6 A[LOOP:1: B:45:0x00b5->B:50:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.K4
    public final boolean g(Object obj) {
        int i2;
        int i3;
        List list;
        K4 k4N;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.f1004i) {
            int i8 = this.f1003h[i7];
            int i9 = this.f996a[i8];
            int iK = k(i8);
            int i10 = this.f996a[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = f995q.getInt(obj, i11);
                }
                i3 = i6;
                i2 = i11;
            } else {
                i2 = i5;
                i3 = i6;
            }
            if ((268435456 & iK) != 0 && !D(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iJ = j(iK);
            if (iJ == 9 || iJ == 17) {
                if (D(obj, i8, i2, i3, i12) && !E(obj, iK, n(i8))) {
                    return false;
                }
            } else if (iJ == 27) {
                list = (List) AbstractC0108a5.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    k4N = n(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!k4N.g(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iJ == 60 || iJ == 68) {
                if (G(obj, i9, i8) && !E(obj, iK, n(i8))) {
                    return false;
                }
            } else if (iJ == 49) {
                list = (List) AbstractC0108a5.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    k4N = n(i8);
                    while (i4 < list.size()) {
                        if (!k4N.g(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iJ == 50 && !((C0244t4) AbstractC0108a5.k(obj, iK & 1048575)).isEmpty()) {
                p012m.b.a(o(i8));
                throw null;
            }
            i7++;
            i5 = i2;
            i6 = i3;
        }
        if (!this.f1001f) {
            return true;
        }
        this.f1008m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void h(Object obj, byte[] bArr, int i2, int i3, C0188l3 c0188l3) throws C0139e4 {
        if (this.f1002g) {
            U(obj, bArr, i2, i3, c0188l3);
        } else {
            J(obj, bArr, i2, i3, 0, c0188l3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final int i(Object obj) {
        int i2;
        int iC;
        int length = this.f996a.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iK = k(i4);
            int i5 = this.f996a[i4];
            long j2 = 1048575 & iK;
            int iHashCode = 37;
            switch (j(iK)) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.c(Double.doubleToLongBits(AbstractC0108a5.f(obj, j2)));
                    i3 = i2 + iC;
                    break;
                case 1:
                    i2 = i3 * 53;
                    iC = Float.floatToIntBits(AbstractC0108a5.g(obj, j2));
                    i3 = i2 + iC;
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.c(AbstractC0108a5.i(obj, j2));
                    i3 = i2 + iC;
                    break;
                case 3:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.c(AbstractC0108a5.i(obj, j2));
                    i3 = i2 + iC;
                    break;
                case Platform.INFO /* 4 */:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.h(obj, j2);
                    i3 = i2 + iC;
                    break;
                case Platform.WARN /* 5 */:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.c(AbstractC0108a5.i(obj, j2));
                    i3 = i2 + iC;
                    break;
                case 6:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.h(obj, j2);
                    i3 = i2 + iC;
                    break;
                case 7:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.a(AbstractC0108a5.B(obj, j2));
                    i3 = i2 + iC;
                    break;
                case 8:
                    i2 = i3 * 53;
                    iC = ((String) AbstractC0108a5.k(obj, j2)).hashCode();
                    i3 = i2 + iC;
                    break;
                case 9:
                    Object objK = AbstractC0108a5.k(obj, j2);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.k(obj, j2).hashCode();
                    i3 = i2 + iC;
                    break;
                case 11:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.h(obj, j2);
                    i3 = i2 + iC;
                    break;
                case 12:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.h(obj, j2);
                    i3 = i2 + iC;
                    break;
                case 13:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.h(obj, j2);
                    i3 = i2 + iC;
                    break;
                case 14:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.c(AbstractC0108a5.i(obj, j2));
                    i3 = i2 + iC;
                    break;
                case 15:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.h(obj, j2);
                    i3 = i2 + iC;
                    break;
                case 16:
                    i2 = i3 * 53;
                    iC = AbstractC0123c4.c(AbstractC0108a5.i(obj, j2));
                    i3 = i2 + iC;
                    break;
                case 17:
                    Object objK2 = AbstractC0108a5.k(obj, j2);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.k(obj, j2).hashCode();
                    i3 = i2 + iC;
                    break;
                case 50:
                    i2 = i3 * 53;
                    iC = AbstractC0108a5.k(obj, j2).hashCode();
                    i3 = i2 + iC;
                    break;
                case 51:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.c(Double.doubleToLongBits(N(obj, j2)));
                        i3 = i2 + iC;
                    }
                    break;
                case 52:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = Float.floatToIntBits(O(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 53:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.c(l(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 54:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.c(l(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 55:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = R(obj, j2);
                        i3 = i2 + iC;
                    }
                    break;
                case 56:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.c(l(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 57:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = R(obj, j2);
                        i3 = i2 + iC;
                    }
                    break;
                case 58:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.a(H(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 59:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = ((String) AbstractC0108a5.k(obj, j2)).hashCode();
                        i3 = i2 + iC;
                    }
                    break;
                case 60:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0108a5.k(obj, j2).hashCode();
                        i3 = i2 + iC;
                    }
                    break;
                case 61:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0108a5.k(obj, j2).hashCode();
                        i3 = i2 + iC;
                    }
                    break;
                case 62:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = R(obj, j2);
                        i3 = i2 + iC;
                    }
                    break;
                case 63:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = R(obj, j2);
                        i3 = i2 + iC;
                    }
                    break;
                case 64:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = R(obj, j2);
                        i3 = i2 + iC;
                    }
                    break;
                case 65:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.c(l(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 66:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = R(obj, j2);
                        i3 = i2 + iC;
                    }
                    break;
                case 67:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0123c4.c(l(obj, j2));
                        i3 = i2 + iC;
                    }
                    break;
                case 68:
                    if (G(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iC = AbstractC0108a5.k(obj, j2).hashCode();
                        i3 = i2 + iC;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + this.f1007l.d(obj).hashCode();
        if (!this.f1001f) {
            return iHashCode2;
        }
        this.f1008m.a(obj);
        throw null;
    }
}
