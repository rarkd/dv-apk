package org.cocos2dx.okhttp3.internal.http2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Okio;
import org.cocos2dx.okio.Source;

/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Header[] f3633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Map f3634b;

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.internal.http2.a$a, reason: collision with other inner class name */
    static final class C0022a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BufferedSource f3636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3638d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Header[] f3639e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3640f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f3641g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f3642h;

        C0022a(int i2, Source source) {
            this(i2, i2, source);
        }

        private void a() {
            int i2 = this.f3638d;
            int i3 = this.f3642h;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    d(i3 - i2);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f3639e, (Object) null);
            this.f3640f = this.f3639e.length - 1;
            this.f3641g = 0;
            this.f3642h = 0;
        }

        private int c(int i2) {
            return this.f3640f + 1 + i2;
        }

        private int d(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.f3639e.length;
                while (true) {
                    length--;
                    i3 = this.f3640f;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    int i5 = this.f3639e[length].hpackSize;
                    i2 -= i5;
                    this.f3642h -= i5;
                    this.f3641g--;
                    i4++;
                }
                Header[] headerArr = this.f3639e;
                System.arraycopy(headerArr, i3 + 1, headerArr, i3 + 1 + i4, this.f3641g);
                this.f3640f += i4;
            }
            return i4;
        }

        private ByteString f(int i2) throws IOException {
            if (h(i2)) {
                return a.f3633a[i2].name;
            }
            int iC = c(i2 - a.f3633a.length);
            if (iC >= 0) {
                Header[] headerArr = this.f3639e;
                if (iC < headerArr.length) {
                    return headerArr[iC].name;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        private void g(int i2, Header header) {
            this.f3635a.add(header);
            int i3 = header.hpackSize;
            if (i2 != -1) {
                i3 -= this.f3639e[c(i2)].hpackSize;
            }
            int i4 = this.f3638d;
            if (i3 > i4) {
                b();
                return;
            }
            int iD = d((this.f3642h + i3) - i4);
            if (i2 == -1) {
                int i5 = this.f3641g + 1;
                Header[] headerArr = this.f3639e;
                if (i5 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.f3640f = this.f3639e.length - 1;
                    this.f3639e = headerArr2;
                }
                int i6 = this.f3640f;
                this.f3640f = i6 - 1;
                this.f3639e[i6] = header;
                this.f3641g++;
            } else {
                this.f3639e[i2 + c(i2) + iD] = header;
            }
            this.f3642h += i3;
        }

        private boolean h(int i2) {
            return i2 >= 0 && i2 <= a.f3633a.length - 1;
        }

        private int i() {
            return this.f3636b.readByte() & 255;
        }

        private void l(int i2) throws IOException {
            if (h(i2)) {
                this.f3635a.add(a.f3633a[i2]);
                return;
            }
            int iC = c(i2 - a.f3633a.length);
            if (iC >= 0) {
                Header[] headerArr = this.f3639e;
                if (iC < headerArr.length) {
                    this.f3635a.add(headerArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        private void n(int i2) {
            g(-1, new Header(f(i2), j()));
        }

        private void o() {
            g(-1, new Header(a.a(j()), j()));
        }

        private void p(int i2) throws IOException {
            this.f3635a.add(new Header(f(i2), j()));
        }

        private void q() throws IOException {
            this.f3635a.add(new Header(a.a(j()), j()));
        }

        public List e() {
            ArrayList arrayList = new ArrayList(this.f3635a);
            this.f3635a.clear();
            return arrayList;
        }

        ByteString j() {
            int i2 = i();
            boolean z2 = (i2 & 128) == 128;
            int iM = m(i2, 127);
            return z2 ? ByteString.of(d.f().c(this.f3636b.readByteArray(iM))) : this.f3636b.readByteString(iM);
        }

        void k() throws IOException {
            while (!this.f3636b.exhausted()) {
                byte b2 = this.f3636b.readByte();
                int i2 = b2 & 255;
                if (i2 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b2 & 128) == 128) {
                    l(m(i2, 127) - 1);
                } else if (i2 == 64) {
                    o();
                } else if ((b2 & 64) == 64) {
                    n(m(i2, 63) - 1);
                } else if ((b2 & 32) == 32) {
                    int iM = m(i2, 31);
                    this.f3638d = iM;
                    if (iM < 0 || iM > this.f3637c) {
                        throw new IOException("Invalid dynamic table size update " + this.f3638d);
                    }
                    a();
                } else if (i2 == 16 || i2 == 0) {
                    q();
                } else {
                    p(m(i2, 15) - 1);
                }
            }
        }

        int m(int i2, int i3) {
            int i4 = i2 & i3;
            if (i4 < i3) {
                return i4;
            }
            int i5 = 0;
            while (true) {
                int i6 = i();
                if ((i6 & 128) == 0) {
                    return i3 + (i6 << i5);
                }
                i3 += (i6 & 127) << i5;
                i5 += 7;
            }
        }

        C0022a(int i2, int i3, Source source) {
            this.f3635a = new ArrayList();
            Header[] headerArr = new Header[8];
            this.f3639e = headerArr;
            this.f3640f = headerArr.length - 1;
            this.f3641g = 0;
            this.f3642h = 0;
            this.f3637c = i2;
            this.f3638d = i3;
            this.f3636b = Okio.buffer(source);
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Buffer f3643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3648f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Header[] f3649g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f3650h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3651i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3652j;

        b(Buffer buffer) {
            this(4096, true, buffer);
        }

        private void a() {
            int i2 = this.f3648f;
            int i3 = this.f3652j;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    c(i3 - i2);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f3649g, (Object) null);
            this.f3650h = this.f3649g.length - 1;
            this.f3651i = 0;
            this.f3652j = 0;
        }

        private int c(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.f3649g.length;
                while (true) {
                    length--;
                    i3 = this.f3650h;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    int i5 = this.f3649g[length].hpackSize;
                    i2 -= i5;
                    this.f3652j -= i5;
                    this.f3651i--;
                    i4++;
                }
                Header[] headerArr = this.f3649g;
                System.arraycopy(headerArr, i3 + 1, headerArr, i3 + 1 + i4, this.f3651i);
                Header[] headerArr2 = this.f3649g;
                int i6 = this.f3650h;
                Arrays.fill(headerArr2, i6 + 1, i6 + 1 + i4, (Object) null);
                this.f3650h += i4;
            }
            return i4;
        }

        private void d(Header header) {
            int i2 = header.hpackSize;
            int i3 = this.f3648f;
            if (i2 > i3) {
                b();
                return;
            }
            c((this.f3652j + i2) - i3);
            int i4 = this.f3651i + 1;
            Header[] headerArr = this.f3649g;
            if (i4 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f3650h = this.f3649g.length - 1;
                this.f3649g = headerArr2;
            }
            int i5 = this.f3650h;
            this.f3650h = i5 - 1;
            this.f3649g[i5] = header;
            this.f3651i++;
            this.f3652j += i2;
        }

        void e(int i2) {
            this.f3647e = i2;
            int iMin = Math.min(i2, 16384);
            int i3 = this.f3648f;
            if (i3 == iMin) {
                return;
            }
            if (iMin < i3) {
                this.f3645c = Math.min(this.f3645c, iMin);
            }
            this.f3646d = true;
            this.f3648f = iMin;
            a();
        }

        void f(ByteString byteString) {
            if (!this.f3644b || d.f().e(byteString) >= byteString.size()) {
                h(byteString.size(), 127, 0);
                this.f3643a.write(byteString);
                return;
            }
            Buffer buffer = new Buffer();
            d.f().d(byteString, buffer);
            ByteString byteString2 = buffer.readByteString();
            h(byteString2.size(), 127, 128);
            this.f3643a.write(byteString2);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x0078  */
        /* JADX WARN: Code duplicated, block: B:30:0x0084  */
        /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:55:0x0090 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00a3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a3 A[SYNTHETIC] */
        void g(List list) {
            int length;
            int length2;
            int i2;
            int length3;
            if (this.f3646d) {
                int i3 = this.f3645c;
                if (i3 < this.f3648f) {
                    h(i3, 31, 32);
                }
                this.f3646d = false;
                this.f3645c = Integer.MAX_VALUE;
                h(this.f3648f, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header header = (Header) list.get(i4);
                ByteString asciiLowercase = header.name.toAsciiLowercase();
                ByteString byteString = header.value;
                Integer num = (Integer) a.f3634b.get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 > 1 && length2 < 8) {
                        Header[] headerArr = a.f3633a;
                        if (Util.equal(headerArr[iIntValue].value, byteString)) {
                            length = length2;
                        } else if (Util.equal(headerArr[length2].value, byteString)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.f3649g.length;
                            for (i2 = this.f3650h + 1; i2 < length3; i2++) {
                                if (!Util.equal(this.f3649g[i2].name, asciiLowercase)) {
                                    if (Util.equal(this.f3649g[i2].value, byteString)) {
                                        length2 = (i2 - this.f3650h) + a.f3633a.length;
                                        break;
                                    } else if (length == -1) {
                                        length = (i2 - this.f3650h) + a.f3633a.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            h(length2, 127, 128);
                        } else if (length == -1) {
                            this.f3643a.writeByte(64);
                            f(asciiLowercase);
                            f(byteString);
                            d(header);
                        } else if (asciiLowercase.startsWith(Header.PSEUDO_PREFIX) || Header.TARGET_AUTHORITY.equals(asciiLowercase)) {
                            h(length, 63, 64);
                            f(byteString);
                            d(header);
                        } else {
                            h(length, 15, 0);
                            f(byteString);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.f3649g.length;
                    while (i2 < length3) {
                        if (!Util.equal(this.f3649g[i2].name, asciiLowercase)) {
                            if (Util.equal(this.f3649g[i2].value, byteString)) {
                                length2 = (i2 - this.f3650h) + a.f3633a.length;
                                break;
                            } else if (length == -1) {
                                length = (i2 - this.f3650h) + a.f3633a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.f3643a.writeByte(64);
                    f(asciiLowercase);
                    f(byteString);
                    d(header);
                } else if (asciiLowercase.startsWith(Header.PSEUDO_PREFIX)) {
                    h(length, 63, 64);
                    f(byteString);
                    d(header);
                } else {
                    h(length, 63, 64);
                    f(byteString);
                    d(header);
                }
            }
        }

        void h(int i2, int i3, int i4) {
            if (i2 < i3) {
                this.f3643a.writeByte(i2 | i4);
                return;
            }
            this.f3643a.writeByte(i4 | i3);
            int i5 = i2 - i3;
            while (i5 >= 128) {
                this.f3643a.writeByte(128 | (i5 & 127));
                i5 >>>= 7;
            }
            this.f3643a.writeByte(i5);
        }

        b(int i2, boolean z2, Buffer buffer) {
            this.f3645c = Integer.MAX_VALUE;
            Header[] headerArr = new Header[8];
            this.f3649g = headerArr;
            this.f3650h = headerArr.length - 1;
            this.f3651i = 0;
            this.f3652j = 0;
            this.f3647e = i2;
            this.f3648f = i2;
            this.f3644b = z2;
            this.f3643a = buffer;
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        ByteString byteString = Header.TARGET_METHOD;
        Header header2 = new Header(byteString, "GET");
        Header header3 = new Header(byteString, "POST");
        ByteString byteString2 = Header.TARGET_PATH;
        Header header4 = new Header(byteString2, "/");
        Header header5 = new Header(byteString2, "/index.html");
        ByteString byteString3 = Header.TARGET_SCHEME;
        Header header6 = new Header(byteString3, "http");
        Header header7 = new Header(byteString3, "https");
        ByteString byteString4 = Header.RESPONSE_STATUS;
        f3633a = new Header[]{header, header2, header3, header4, header5, header6, header7, new Header(byteString4, "200"), new Header(byteString4, "204"), new Header(byteString4, "206"), new Header(byteString4, "304"), new Header(byteString4, "400"), new Header(byteString4, "404"), new Header(byteString4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f3634b = b();
    }

    static ByteString a(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i2 = 0; i2 < size; i2++) {
            byte b2 = byteString.getByte(i2);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    private static Map b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f3633a.length);
        int i2 = 0;
        while (true) {
            Header[] headerArr = f3633a;
            if (i2 >= headerArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(headerArr[i2].name)) {
                linkedHashMap.put(headerArr[i2].name, Integer.valueOf(i2));
            }
            i2++;
        }
    }
}
