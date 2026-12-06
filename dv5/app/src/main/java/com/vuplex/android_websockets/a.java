package com.vuplex.android_websockets;

import com.adjust.sdk.Constants;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final List<Integer> n = Arrays.asList(0, 1, 2, 8, 9, 10);
    private static final List<Integer> o = Arrays.asList(0, 1, 2);
    private c a;
    private int c;
    private boolean d;
    private boolean e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean b = true;
    private byte[] j = new byte[0];
    private byte[] k = new byte[0];
    private boolean l = false;
    private ByteArrayOutputStream m = new ByteArrayOutputStream();

    public a(c cVar) {
        this.a = cVar;
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length == 0) {
            return bArr;
        }
        for (int i2 = 0; i2 < bArr.length - i; i2++) {
            int i3 = i + i2;
            bArr[i3] = (byte) (bArr[i3] ^ bArr2[i2 % 4]);
        }
        return bArr;
    }

    public void a(C0036a c0036a) {
        while (c0036a.available() != -1) {
            int i = this.c;
            if (i == 0) {
                b(c0036a.readByte());
            } else if (i == 1) {
                a(c0036a.readByte());
            } else if (i == 2) {
                c(c0036a.a(this.g));
            } else if (i == 3) {
                this.j = c0036a.a(4);
                this.c = 4;
            } else if (i == 4) {
                this.k = c0036a.a(this.h);
                a();
                this.c = 0;
            }
        }
        this.a.d().a(0, "EOF");
    }

    private void b(byte b2) throws b {
        boolean z = (b2 & SignedBytes.MAX_POWER_OF_TWO) == 64;
        boolean z2 = (b2 & 32) == 32;
        boolean z3 = (b2 & Ascii.DLE) == 16;
        if (z || z2 || z3) {
            throw new b("RSV not zero");
        }
        this.d = (b2 & 128) == 128;
        int i = b2 & Ascii.SI;
        this.f = i;
        this.j = new byte[0];
        this.k = new byte[0];
        if (!n.contains(Integer.valueOf(i))) {
            throw new b("Bad opcode");
        }
        if (!o.contains(Integer.valueOf(this.f)) && !this.d) {
            throw new b("Expected non-final packet");
        }
        this.c = 1;
    }

    private void a(byte b2) {
        boolean z = (b2 & 128) == 128;
        this.e = z;
        int i = b2 & 127;
        this.h = i;
        if (i >= 0 && i <= 125) {
            this.c = z ? 3 : 4;
        } else {
            this.g = i == 126 ? 2 : 8;
            this.c = 2;
        }
    }

    private void c(byte[] bArr) {
        this.h = b(bArr);
        this.c = this.e ? 3 : 4;
    }

    public byte[] b(String str) {
        return a(str, 1, -1);
    }

    private byte[] b(byte[] bArr, int i, int i2) {
        return a((Object) bArr, i, i2);
    }

    private byte[] a(String str, int i, int i2) {
        return a((Object) str, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0107  */
    /* JADX WARN: Code duplicated, block: B:39:0x0126  */
    private byte[] a(Object obj, int i, int i2) {
        int i3;
        if (this.l) {
            return null;
        }
        byte[] bArrA = obj instanceof String ? a((String) obj) : (byte[]) obj;
        int i4 = i2 > 0 ? 2 : 0;
        int length = bArrA.length + i4;
        if (length <= 125) {
            i3 = 2;
        } else {
            i3 = length <= 65535 ? 4 : 10;
        }
        boolean z = this.b;
        int i5 = (z ? 4 : 0) + i3;
        int i6 = z ? 128 : 0;
        byte[] bArr = new byte[length + i5];
        bArr[0] = (byte) (((byte) i) | (-128));
        if (length <= 125) {
            bArr[1] = (byte) (length | i6);
        } else {
            if (length <= 65535) {
                bArr[1] = (byte) (i6 | 126);
                bArr[2] = (byte) Math.floor(length / 256);
                bArr[3] = (byte) (length & 255);
            } else {
                bArr[1] = (byte) (i6 | WorkQueueKt.MASK);
                double d = length;
                bArr[2] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 56.0d))) & 255);
                bArr[3] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 48.0d))) & 255);
                bArr[4] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 40.0d))) & 255);
                bArr[5] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 32.0d))) & 255);
                bArr[6] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 24.0d))) & 255);
                bArr[7] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 16.0d))) & 255);
                bArr[8] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 8.0d))) & 255);
                bArr[9] = (byte) (length & 255);
            }
            if (i2 > 0) {
                bArr[i5] = (byte) (((int) Math.floor(i2 / 256)) & 255);
                bArr[i5 + 1] = (byte) (i2 & 255);
            }
            System.arraycopy(bArrA, 0, bArr, i5 + i4, bArrA.length);
            if (this.b) {
                byte[] bArr2 = {(byte) Math.floor(Math.random() * 256.0d), (byte) Math.floor(Math.random() * 256.0d), (byte) Math.floor(Math.random() * 256.0d), (byte) Math.floor(Math.random() * 256.0d)};
                System.arraycopy(bArr2, 0, bArr, i3, 4);
                a(bArr, bArr2, i5);
            }
            return bArr;
        }
        if (i2 > 0) {
            bArr[i5] = (byte) (((int) Math.floor(i2 / 256)) & 255);
            bArr[i5 + 1] = (byte) (i2 & 255);
        }
        System.arraycopy(bArrA, 0, bArr, i5 + i4, bArrA.length);
        if (this.b) {
            byte[] bArr3 = {(byte) Math.floor(Math.random() * 256.0d), (byte) Math.floor(Math.random() * 256.0d), (byte) Math.floor(Math.random() * 256.0d), (byte) Math.floor(Math.random() * 256.0d)};
            System.arraycopy(bArr3, 0, bArr, i3, 4);
            a(bArr, bArr3, i5);
        }
        return bArr;
    }

    private void a() throws b {
        int i = 0;
        byte[] bArrA = a(this.k, this.j, 0);
        int i2 = this.f;
        if (i2 == 0) {
            if (this.i == 0) {
                throw new b("Mode was not set.");
            }
            this.m.write(bArrA);
            if (this.d) {
                byte[] byteArray = this.m.toByteArray();
                if (this.i == 1) {
                    this.a.d().a(a(byteArray));
                } else {
                    this.a.d().a(byteArray);
                }
                b();
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (this.d) {
                this.a.d().a(a(bArrA));
                return;
            } else {
                this.i = 1;
                this.m.write(bArrA);
                return;
            }
        }
        if (i2 == 2) {
            if (this.d) {
                this.a.d().a(bArrA);
                return;
            } else {
                this.i = 2;
                this.m.write(bArrA);
                return;
            }
        }
        if (i2 == 8) {
            if (bArrA.length >= 2) {
                i = bArrA[1] + (bArrA[0] * 256);
            }
            this.a.d().a(i, bArrA.length > 2 ? a(a(bArrA, 2)) : null);
        } else if (i2 == 9) {
            if (bArrA.length > 125) {
                throw new b("Ping payload too large");
            }
            this.a.a(b(bArrA, 10, -1));
        } else if (i2 == 10) {
            a(bArrA);
        }
    }

    private void b() {
        this.i = 0;
        this.m.reset();
    }

    private String a(byte[] bArr) {
        try {
            return new String(bArr, Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private byte[] a(String str) {
        try {
            return str.getBytes(Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private int b(byte[] bArr) throws b {
        long jA = a(bArr, 0, bArr.length);
        if (jA >= 0 && jA <= 2147483647L) {
            return (int) jA;
        }
        throw new b("Bad integer: " + jA);
    }

    private byte[] a(byte[] bArr, int i) {
        return Arrays.copyOfRange(bArr, i, bArr.length);
    }

    public static class b extends IOException {
        public b(String str) {
            super(str);
        }
    }

    private static long a(byte[] bArr, int i, int i2) {
        if (bArr.length < i2) {
            throw new IllegalArgumentException("length must be less than or equal to b.length");
        }
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += (long) ((bArr[i3 + i] & 255) << (((i2 - 1) - i3) * 8));
        }
        return j;
    }

    /* JADX INFO: renamed from: com.vuplex.android_websockets.a$a, reason: collision with other inner class name */
    public static class C0036a extends DataInputStream {
        public C0036a(InputStream inputStream) {
            super(inputStream);
        }

        public byte[] a(int i) throws IOException {
            byte[] bArr = new byte[i];
            readFully(bArr);
            return bArr;
        }
    }
}
