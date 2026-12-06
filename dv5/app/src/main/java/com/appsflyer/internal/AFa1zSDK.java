package com.appsflyer.internal;

import androidx.core.view.PointerIconCompat;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AFa1zSDK {
    public static final byte[] $$a = null;
    public static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static byte[] AFLogger$LogLevel;
    private static final Map<String, Object> AFVersionDeclaration;
    private static int AppsFlyer2dXConversionCallback;
    public static final Map<Integer, Object> afDebugLog;
    private static Object afErrorLogForExcManagerOnly;
    private static Object afLogForce;
    private static byte[] getLevel;
    private static int onInstallConversionFailureNative;

    /* JADX WARN: Code duplicated, block: B:12:0x0062  */
    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0068 -> B:15:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r7, short r8, int r9) {
        /*
            int r0 = com.appsflyer.internal.AFa1zSDK.$11
            r1 = r0 ^ 103(0x67, float:1.44E-43)
            r2 = r0 & 103(0x67, float:1.44E-43)
            int r2 = r2 << 1
            int r1 = r1 + r2
            int r2 = r1 % 128
            com.appsflyer.internal.AFa1zSDK.$10 = r2
            int r1 = r1 % 2
            int r7 = -r7
            r1 = r7 ^ 119(0x77, float:1.67E-43)
            r7 = r7 & 119(0x77, float:1.67E-43)
            int r7 = r7 << 1
            int r1 = r1 + r7
            r7 = r8 & (-70)
            r8 = r8 | (-70)
            int r7 = r7 + r8
            r8 = r7 ^ 74
            r7 = r7 & 74
            int r7 = r7 << 1
            int r8 = r8 + r7
            byte[] r7 = com.appsflyer.internal.AFa1zSDK.$$a
            int r9 = -r9
            r2 = r9 ^ 36
            r9 = r9 & 36
            int r9 = r9 << 1
            int r2 = r2 + r9
            byte[] r9 = new byte[r2]
            r3 = r2 & (-1)
            r2 = r2 | (-1)
            int r3 = r3 + r2
            r2 = 98
            if (r7 != 0) goto L3b
            r4 = 17
            goto L3d
        L3b:
            r4 = 98
        L3d:
            r5 = 0
            if (r4 == r2) goto L55
            int r0 = r0 + 86
            int r0 = r0 + (-1)
            int r2 = r0 % 128
            com.appsflyer.internal.AFa1zSDK.$10 = r2
            int r0 = r0 % 2
            int r2 = r2 + 1
            int r0 = r2 % 128
            com.appsflyer.internal.AFa1zSDK.$11 = r0
            int r2 = r2 % 2
            r2 = r3
            r0 = 0
            goto L7a
        L55:
            r0 = 0
        L56:
            byte r2 = (byte) r1
            r9[r0] = r2
            r2 = r8 ^ 1
            r8 = r8 & 1
            int r8 = r8 << 1
            int r2 = r2 + r8
            if (r0 != r3) goto L68
            java.lang.String r7 = new java.lang.String
            r7.<init>(r9, r5)
            return r7
        L68:
            r8 = r0 ^ 7
            r0 = r0 & 7
            int r0 = r0 << 1
            int r8 = r8 + r0
            r0 = r8 & (-6)
            r8 = r8 | (-6)
            int r0 = r0 + r8
            r8 = r7[r2]
            r6 = r3
            r3 = r8
            r8 = r2
            r2 = r6
        L7a:
            r4 = r1 & r3
            r1 = r1 | r3
            int r1 = r1 + r4
            int r3 = com.appsflyer.internal.AFa1zSDK.$10
            r4 = r3 ^ 51
            r3 = r3 & 51
            int r3 = r3 << 1
            int r4 = r4 + r3
            int r3 = r4 % 128
            com.appsflyer.internal.AFa1zSDK.$11 = r3
            int r4 = r4 % 2
            r3 = r2
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1zSDK.$$c(short, short, int):java.lang.String");
    }

    public static int AFInAppEventType(int i) throws Throwable {
        int i2 = $10;
        int i3 = (i2 & 63) + (i2 | 63);
        int i4 = i3 % 128;
        $11 = i4;
        int i5 = i3 % 2;
        Object obj = afLogForce;
        int i6 = i4 + 121;
        $10 = i6 % 128;
        int i7 = i6 % 2;
        int i8 = ((i4 | 101) << 1) - (i4 ^ 101);
        $10 = i8 % 128;
        int i9 = i8 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i)};
            byte[] bArr = $$a;
            byte b = bArr[11];
            int iIntValue = ((Integer) Class.forName($$c(b, (short) ((b ^ 808) | (b & 808)), bArr[93]), true, (ClassLoader) afErrorLogForExcManagerOnly).getMethod($$c((byte) (-bArr[86]), (short) 329, bArr[131]), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i10 = $11;
            int i11 = (i10 ^ 89) + ((i10 & 89) << 1);
            $10 = i11 % 128;
            int i12 = i11 % 2;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int AFInAppEventType(Object obj) throws Throwable {
        int i = $10;
        int i2 = ((i | ModuleDescriptor.MODULE_VERSION) << 1) - (i ^ ModuleDescriptor.MODULE_VERSION);
        int i3 = i2 % 128;
        $11 = i3;
        int i4 = i2 % 2;
        Object obj2 = afLogForce;
        int i5 = (i3 ^ 125) + ((i3 & 125) << 1);
        int i6 = i5 % 128;
        $10 = i6;
        int i7 = i5 % 2;
        int i8 = ((i6 | 95) << 1) - (i6 ^ 95);
        $11 = i8 % 128;
        int i9 = i8 % 2;
        try {
            Object[] objArr = {obj};
            byte[] bArr = $$a;
            byte b = bArr[11];
            return ((Integer) Class.forName($$c(b, (short) ((b ^ 808) | (b & 808)), bArr[93]), true, (ClassLoader) afErrorLogForExcManagerOnly).getMethod($$c(bArr[42], (short) 698, bArr[442]), Object.class).invoke(obj2, objArr)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void init$0() {
        int i;
        int i2 = $10;
        int i3 = (i2 ^ 11) + ((i2 & 11) << 1);
        $11 = i3 % 128;
        if (i3 % 2 == 0) {
            byte[] bArr = new byte[PointerIconCompat.TYPE_TEXT];
            System.arraycopy("\u000fäùN÷\u0015ëÍ;\u0006¿\u00143ñ\u0000ÿ\róÿå%\u0002\u0005ÿß!þóü\f÷\u0015ëÍ>õ\rùÇ%&ú\u0001ñ\b\u0012ý\u0000ó\t\u0006Í/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ@û\u0006¿\u00147ûñÝ3ñ\u0000ÿ\r\rö\u000eýúûÊA\u0004»\u00143ô\u0003øÀ2ï\r\u0001ö\u0006ÿ÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ð%\u0002\u0005ÿß!þóü\fý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u001b%ß\u0018\b\u0002\u0003\u0007Ë!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\róü\u0003â/÷\u0000\r\u0001\u0003ûô\u000bý\u0011ëè\u0018\u000fíò!í\u0013ñþ\u000fÒ#\u0003ù\u000eÑ%\t\u0005ö\u0001\u0013×\u0017û÷\u000bñþ\u000fÏ\u001e\u0002\u0005ýß%\tóü\u0003ý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0016!\u0013Î#\u0003ù\fõ\u0001ú\u0004þ\u0002\u0005ýý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0014\u001f\u0012òß!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\rþ\u000fÏ,õ\u0001Þ\u001e\u0002\u0005ýß%\t\u0006õõë\u0007é\bF\u0001±Fû\u000b\u0000öÿ\u0002\b\b\u00adLù\u0001\u000eµë\u0006ê\bë\u0004ì\bë\bè\b\u0005\u0003%Ó/\u0000Õ1ï\t\u0006Ü\u0011\u0011ï\fø\u000fñ\rÜ\u0013\fø÷\u0015ëÍ>õ\rùÇ\u0015)õ\u0012\u0000Ù#ò\u0003\u0001\r\rö\u000eýúûÊ3\u000f\u0000¾\u0013/\u0000×%\u0003óÿ\u000b\u0007ò\u000fÞ\u0013ü\u0003ë\u001fþ\r4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ3Ë÷\u0015ëÍ;\u0006¿\u0016\u001d\u0013íè%\u0002\u0005ÿß!þóü\f\u0003ò\u0003à!\u0013\rö\u000eýúûÊHóü\u0012·\u001d\u001a\u0014Ì1ï\t\u0006÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ö&ÿü\u0005ÿß!þóü\fë\u000b\tð\u000eøþ\u0007þ\u000fÏ)õ\u0012\u0000Ù#ò\u0003\u0001\r5ý\u0013íÎ5ý\u0013íÎ\u0001\u0007ù\u000fñþ\u000fÒþñ\u0007\u0014ê\u0005\u0006ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007×\u0011\u0013ôÝ'ù\bø\t\u0006ÿ\t\u0003\u0004ò\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐIÙñ\u0007ÙS4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ2Ì÷\u0015ëÍ;\u0006¿Fù\u0003ô\u0005\tþ\u000fÜ\"ý\u0001õ\r\u0002\u0005þ\u000fÍ!\u0011üý\tÿñë\u0011\u0013ô\rö\u000eýúûÊ3\u000f\u0000¾\u0013\"\u0011õ\ró\u000b\u0005Û\u0014\nóü\u0003ë\u000b\tðê\u0017÷\u0015ëÍ;\u0006¿\u0018#\u0003ùê&ÿü\u0005ÿß!þóü\fþ\ré\u001b÷\u000bñ÷\u0015ëÍ;\u0006¿\u001b\u0006ö3ë\u0002\u000b\u0004õ\u0006ÿ\rö\u000eýúûÊFñ\u0013üº&\u0011\u0013üá\u001fõ\u0003\u0007þ\u000fÛ\u0017\u0000\rò\u000fÍ%\u000eñ\rñ\u0013ôä\u001d\n\u0001þ\u000fÕ%û\u000bõø\u000bÕ/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ;\u0006¿\u0018#\u0003ùë\u0003í\b\fþÁ3\u000f\u0000\u0003ó\u0006\rì\r¼;\u0005\u0006ñ\rüó\u000bÂ\u0013\u0005\u001bÐEÝñ\u0007Ù\u0000\u0012ý\u0000ó\t\u0006à\u0015\u0004øè\u001c\u0003\u0000ý\n÷\u0015ëÍ;\u0006¿\u0018#\u0003ùß!\u000eð\u000f÷\u0007\u0004û\u0003ûÓ7ûñÜ1\u0000ï\u0018\u0003ò\u0003ß)õ\u0012\u0000\fþÁ3\u000f\u0000\u0003ó\u0006\rì\rûï\u000f\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐEÝñ\u0007Ù\u0000ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007Ë%\tóþ\u0011û\u0003÷ü\u000e÷\u0015ëÍ;\u0006¿\u001b%\u0002\u0005ÿß!þóü\f".getBytes("ISO-8859-1"), 0, bArr, 0, PointerIconCompat.TYPE_TEXT);
            $$a = bArr;
            i = 43;
        } else {
            byte[] bArr2 = new byte[PointerIconCompat.TYPE_TEXT];
            System.arraycopy("\u000fäùN÷\u0015ëÍ;\u0006¿\u00143ñ\u0000ÿ\róÿå%\u0002\u0005ÿß!þóü\f÷\u0015ëÍ>õ\rùÇ%&ú\u0001ñ\b\u0012ý\u0000ó\t\u0006Í/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ@û\u0006¿\u00147ûñÝ3ñ\u0000ÿ\r\rö\u000eýúûÊA\u0004»\u00143ô\u0003øÀ2ï\r\u0001ö\u0006ÿ÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ð%\u0002\u0005ÿß!þóü\fý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u001b%ß\u0018\b\u0002\u0003\u0007Ë!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\róü\u0003â/÷\u0000\r\u0001\u0003ûô\u000bý\u0011ëè\u0018\u000fíò!í\u0013ñþ\u000fÒ#\u0003ù\u000eÑ%\t\u0005ö\u0001\u0013×\u0017û÷\u000bñþ\u000fÏ\u001e\u0002\u0005ýß%\tóü\u0003ý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0016!\u0013Î#\u0003ù\fõ\u0001ú\u0004þ\u0002\u0005ýý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0014\u001f\u0012òß!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\rþ\u000fÏ,õ\u0001Þ\u001e\u0002\u0005ýß%\t\u0006õõë\u0007é\bF\u0001±Fû\u000b\u0000öÿ\u0002\b\b\u00adLù\u0001\u000eµë\u0006ê\bë\u0004ì\bë\bè\b\u0005\u0003%Ó/\u0000Õ1ï\t\u0006Ü\u0011\u0011ï\fø\u000fñ\rÜ\u0013\fø÷\u0015ëÍ>õ\rùÇ\u0015)õ\u0012\u0000Ù#ò\u0003\u0001\r\rö\u000eýúûÊ3\u000f\u0000¾\u0013/\u0000×%\u0003óÿ\u000b\u0007ò\u000fÞ\u0013ü\u0003ë\u001fþ\r4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ3Ë÷\u0015ëÍ;\u0006¿\u0016\u001d\u0013íè%\u0002\u0005ÿß!þóü\f\u0003ò\u0003à!\u0013\rö\u000eýúûÊHóü\u0012·\u001d\u001a\u0014Ì1ï\t\u0006÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ö&ÿü\u0005ÿß!þóü\fë\u000b\tð\u000eøþ\u0007þ\u000fÏ)õ\u0012\u0000Ù#ò\u0003\u0001\r5ý\u0013íÎ5ý\u0013íÎ\u0001\u0007ù\u000fñþ\u000fÒþñ\u0007\u0014ê\u0005\u0006ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007×\u0011\u0013ôÝ'ù\bø\t\u0006ÿ\t\u0003\u0004ò\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐIÙñ\u0007ÙS4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ2Ì÷\u0015ëÍ;\u0006¿Fù\u0003ô\u0005\tþ\u000fÜ\"ý\u0001õ\r\u0002\u0005þ\u000fÍ!\u0011üý\tÿñë\u0011\u0013ô\rö\u000eýúûÊ3\u000f\u0000¾\u0013\"\u0011õ\ró\u000b\u0005Û\u0014\nóü\u0003ë\u000b\tðê\u0017÷\u0015ëÍ;\u0006¿\u0018#\u0003ùê&ÿü\u0005ÿß!þóü\fþ\ré\u001b÷\u000bñ÷\u0015ëÍ;\u0006¿\u001b\u0006ö3ë\u0002\u000b\u0004õ\u0006ÿ\rö\u000eýúûÊFñ\u0013üº&\u0011\u0013üá\u001fõ\u0003\u0007þ\u000fÛ\u0017\u0000\rò\u000fÍ%\u000eñ\rñ\u0013ôä\u001d\n\u0001þ\u000fÕ%û\u000bõø\u000bÕ/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ;\u0006¿\u0018#\u0003ùë\u0003í\b\fþÁ3\u000f\u0000\u0003ó\u0006\rì\r¼;\u0005\u0006ñ\rüó\u000bÂ\u0013\u0005\u001bÐEÝñ\u0007Ù\u0000\u0012ý\u0000ó\t\u0006à\u0015\u0004øè\u001c\u0003\u0000ý\n÷\u0015ëÍ;\u0006¿\u0018#\u0003ùß!\u000eð\u000f÷\u0007\u0004û\u0003ûÓ7ûñÜ1\u0000ï\u0018\u0003ò\u0003ß)õ\u0012\u0000\fþÁ3\u000f\u0000\u0003ó\u0006\rì\rûï\u000f\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐEÝñ\u0007Ù\u0000ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007Ë%\tóþ\u0011û\u0003÷ü\u000e÷\u0015ëÍ;\u0006¿\u001b%\u0002\u0005ÿß!þóü\f".getBytes("ISO-8859-1"), 0, bArr2, 0, PointerIconCompat.TYPE_TEXT);
            $$a = bArr2;
            i = 36;
        }
        $$b = i;
    }

    public static Object valueOf(int i, char c, int i2) throws Throwable {
        Object obj;
        int i3 = $11;
        int i4 = (i3 & 47) + (i3 | 47);
        $10 = i4 % 128;
        if ((i4 % 2 != 0 ? '\f' : (char) 29) != '\f') {
            obj = afLogForce;
        } else {
            obj = afLogForce;
            int i5 = 21 / 0;
        }
        int i6 = (i3 + 84) - 1;
        int i7 = i6 % 128;
        $10 = i7;
        int i8 = i6 % 2;
        int i9 = (i7 ^ 71) + ((i7 & 71) << 1);
        $11 = i9 % 128;
        int i10 = i9 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i), Character.valueOf(c), Integer.valueOf(i2)};
            byte[] bArr = $$a;
            byte b = bArr[11];
            Class<?> cls = Class.forName($$c(b, (short) ((b ^ 808) | (b & 808)), bArr[93]), true, (ClassLoader) afErrorLogForExcManagerOnly);
            byte b2 = bArr[42];
            Object objInvoke = cls.getMethod($$c(b2, (short) ((b2 ^ 504) | (b2 & 504)), bArr[213]), Integer.TYPE, Character.TYPE, Integer.TYPE).invoke(obj, objArr);
            int i11 = $11 + 29;
            $10 = i11 % 128;
            if (i11 % 2 == 0) {
                return objInvoke;
            }
            int i12 = 99 / 0;
            return objInvoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private AFa1zSDK() {
    }

    /* JADX WARN: Code duplicated, block: B:108:0x038f  */
    /* JADX WARN: Code duplicated, block: B:1102:0x1a9d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1108:0x1a86 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1109:0x1a78 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0584 A[Catch: all -> 0x0565, TryCatch #32 {all -> 0x0565, blocks: (B:190:0x0561, B:200:0x0578, B:202:0x0584, B:204:0x0597, B:203:0x0590, B:205:0x059d), top: B:953:0x0561 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0590 A[Catch: all -> 0x0565, TryCatch #32 {all -> 0x0565, blocks: (B:190:0x0561, B:200:0x0578, B:202:0x0584, B:204:0x0597, B:203:0x0590, B:205:0x059d), top: B:953:0x0561 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x059d A[Catch: all -> 0x0565, TRY_LEAVE, TryCatch #32 {all -> 0x0565, blocks: (B:190:0x0561, B:200:0x0578, B:202:0x0584, B:204:0x0597, B:203:0x0590, B:205:0x059d), top: B:953:0x0561 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0897 A[Catch: all -> 0x0899, TryCatch #54 {all -> 0x0899, blocks: (B:220:0x062d, B:222:0x0633, B:223:0x0634, B:236:0x0699, B:238:0x069f, B:239:0x06a0, B:247:0x06f7, B:249:0x06fd, B:250:0x06fe, B:261:0x07db, B:263:0x07e1, B:264:0x07e2, B:272:0x07ef, B:278:0x085a, B:280:0x0860, B:281:0x0861, B:266:0x07e4, B:268:0x07eb, B:269:0x07ec, B:283:0x0863, B:285:0x086a, B:286:0x086b, B:342:0x0b14, B:344:0x0b28, B:346:0x0b2f, B:347:0x0b30, B:349:0x0b32, B:351:0x0b39, B:352:0x0b3a, B:354:0x0b3c, B:356:0x0b43, B:357:0x0b44, B:301:0x088a, B:303:0x0897, B:304:0x0898, B:340:0x0ac5, B:338:0x0a60, B:334:0x09fd, B:274:0x0823, B:275:0x0857, B:252:0x0700, B:231:0x0640, B:256:0x07a1, B:243:0x06a6), top: B:997:0x07ef, inners: #2, #6, #10, #15, #25, #29, #51, #84, #97 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0898 A[Catch: all -> 0x0899, TRY_LEAVE, TryCatch #54 {all -> 0x0899, blocks: (B:220:0x062d, B:222:0x0633, B:223:0x0634, B:236:0x0699, B:238:0x069f, B:239:0x06a0, B:247:0x06f7, B:249:0x06fd, B:250:0x06fe, B:261:0x07db, B:263:0x07e1, B:264:0x07e2, B:272:0x07ef, B:278:0x085a, B:280:0x0860, B:281:0x0861, B:266:0x07e4, B:268:0x07eb, B:269:0x07ec, B:283:0x0863, B:285:0x086a, B:286:0x086b, B:342:0x0b14, B:344:0x0b28, B:346:0x0b2f, B:347:0x0b30, B:349:0x0b32, B:351:0x0b39, B:352:0x0b3a, B:354:0x0b3c, B:356:0x0b43, B:357:0x0b44, B:301:0x088a, B:303:0x0897, B:304:0x0898, B:340:0x0ac5, B:338:0x0a60, B:334:0x09fd, B:274:0x0823, B:275:0x0857, B:252:0x0700, B:231:0x0640, B:256:0x07a1, B:243:0x06a6), top: B:997:0x07ef, inners: #2, #6, #10, #15, #25, #29, #51, #84, #97 }] */
    /* JADX WARN: Code duplicated, block: B:852:0x1a66  */
    /* JADX WARN: Code duplicated, block: B:856:0x1a7a A[Catch: Exception -> 0x1b56, LOOP:3: B:850:0x1a63->B:856:0x1a7a, LOOP_END, TryCatch #102 {Exception -> 0x1b56, blocks: (B:3:0x001d, B:9:0x0048, B:57:0x017d, B:889:0x1b4d, B:891:0x1b54, B:892:0x1b55, B:66:0x01dd, B:879:0x1b39, B:881:0x1b40, B:882:0x1b41, B:884:0x1b43, B:886:0x1b4a, B:887:0x1b4b, B:75:0x0267, B:81:0x02c4, B:83:0x02ca, B:84:0x02cb, B:85:0x02cc, B:87:0x033b, B:109:0x0392, B:116:0x03a0, B:120:0x03a9, B:132:0x03cd, B:853:0x1a74, B:863:0x1a92, B:876:0x1b17, B:864:0x1a9d, B:870:0x1aed, B:872:0x1af3, B:873:0x1af4, B:856:0x1a7a, B:10:0x0058, B:69:0x0239, B:67:0x01f3, B:59:0x01a8, B:77:0x0280, B:866:0x1ab6, B:867:0x1aea), top: B:1080:0x001d, inners: #13, #20, #22, #77, #95 }] */
    /* JADX WARN: Code duplicated, block: B:859:0x1a89  */
    /* JADX WARN: Code duplicated, block: B:860:0x1a8c  */
    /* JADX WARN: Code duplicated, block: B:863:0x1a92 A[Catch: Exception -> 0x1b56, TryCatch #102 {Exception -> 0x1b56, blocks: (B:3:0x001d, B:9:0x0048, B:57:0x017d, B:889:0x1b4d, B:891:0x1b54, B:892:0x1b55, B:66:0x01dd, B:879:0x1b39, B:881:0x1b40, B:882:0x1b41, B:884:0x1b43, B:886:0x1b4a, B:887:0x1b4b, B:75:0x0267, B:81:0x02c4, B:83:0x02ca, B:84:0x02cb, B:85:0x02cc, B:87:0x033b, B:109:0x0392, B:116:0x03a0, B:120:0x03a9, B:132:0x03cd, B:853:0x1a74, B:863:0x1a92, B:876:0x1b17, B:864:0x1a9d, B:870:0x1aed, B:872:0x1af3, B:873:0x1af4, B:856:0x1a7a, B:10:0x0058, B:69:0x0239, B:67:0x01f3, B:59:0x01a8, B:77:0x0280, B:866:0x1ab6, B:867:0x1aea), top: B:1080:0x001d, inners: #13, #20, #22, #77, #95 }] */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0422, code lost:
    
        if (((java.lang.Boolean) r8.getMethod($$c(r11, (short) ((r11 & 707) | (r11 ^ 707)), r23[876(0x36c, float:1.228E-42)]), null).invoke(r14, null)).booleanValue() == false) goto L148;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v31, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v11 */
    /* JADX WARN: Type inference failed for: r38v15 */
    /* JADX WARN: Type inference failed for: r38v18, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v22 */
    /* JADX WARN: Type inference failed for: r38v24 */
    /* JADX WARN: Type inference failed for: r38v25 */
    /* JADX WARN: Type inference failed for: r38v26 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r4v92, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r9v115 */
    /* JADX WARN: Type inference failed for: r9v117 */
    /* JADX WARN: Type inference failed for: r9v118 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        /*
            Method dump skipped, instruction units count: 7006
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1zSDK.<clinit>():void");
    }
}
