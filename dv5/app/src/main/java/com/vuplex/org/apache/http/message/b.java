package com.vuplex.org.apache.http.message;

import com.vuplex.org.apache.http.g;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class b implements e {
    public static final b b = new b();
    protected final com.vuplex.org.apache.http.f a;

    public b(com.vuplex.org.apache.http.f fVar) {
        this.a = fVar == null ? com.vuplex.org.apache.http.c.f : fVar;
    }

    public b() {
        this(null);
    }

    public com.vuplex.org.apache.http.f b(com.vuplex.org.apache.http.util.a aVar, f fVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        if (fVar == null) {
            throw new IllegalArgumentException("Parser cursor may not be null");
        }
        String strC = this.a.c();
        int length = strC.length();
        int iA = fVar.a();
        int iB = fVar.b();
        c(aVar, fVar);
        int iA2 = fVar.a();
        int i = iA2 + length;
        if (i + 4 > iB) {
            throw new com.vuplex.org.apache.http.e("Not a valid protocol version: " + aVar.a(iA, iB));
        }
        boolean z = true;
        for (int i2 = 0; z && i2 < length; i2++) {
            z = aVar.a(iA2 + i2) == strC.charAt(i2);
        }
        if (z) {
            z = aVar.a(i) == '/';
        }
        if (!z) {
            throw new com.vuplex.org.apache.http.e("Not a valid protocol version: " + aVar.a(iA, iB));
        }
        int i3 = iA2 + length + 1;
        int iA3 = aVar.a(46, i3, iB);
        if (iA3 == -1) {
            throw new com.vuplex.org.apache.http.e("Invalid protocol version number: " + aVar.a(iA, iB));
        }
        try {
            int i4 = Integer.parseInt(aVar.b(i3, iA3));
            int i5 = iA3 + 1;
            int iA4 = aVar.a(32, i5, iB);
            if (iA4 == -1) {
                iA4 = iB;
            }
            try {
                int i6 = Integer.parseInt(aVar.b(i5, iA4));
                fVar.a(iA4);
                return a(i4, i6);
            } catch (NumberFormatException unused) {
                throw new com.vuplex.org.apache.http.e("Invalid protocol minor version number: " + aVar.a(iA, iB));
            }
        } catch (NumberFormatException unused2) {
            throw new com.vuplex.org.apache.http.e("Invalid protocol major version number: " + aVar.a(iA, iB));
        }
    }

    protected com.vuplex.org.apache.http.f a(int i, int i2) {
        return this.a.a(i, i2);
    }

    public static final g b(String str, e eVar) {
        if (str == null) {
            throw new IllegalArgumentException("Value to parse may not be null.");
        }
        if (eVar == null) {
            eVar = b;
        }
        com.vuplex.org.apache.http.util.a aVar = new com.vuplex.org.apache.http.util.a(str.length());
        aVar.a(str);
        return eVar.a(aVar, new f(0, str.length()));
    }

    @Override // com.vuplex.org.apache.http.message.e
    public g a(com.vuplex.org.apache.http.util.a aVar, f fVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        if (fVar == null) {
            throw new IllegalArgumentException("Parser cursor may not be null");
        }
        int iA = fVar.a();
        int iB = fVar.b();
        try {
            com.vuplex.org.apache.http.f fVarB = b(aVar, fVar);
            c(aVar, fVar);
            int iA2 = fVar.a();
            int iA3 = aVar.a(32, iA2, iB);
            if (iA3 < 0) {
                iA3 = iB;
            }
            try {
                return a(fVarB, Integer.parseInt(aVar.b(iA2, iA3)), iA3 < iB ? aVar.b(iA3, iB) : "");
            } catch (NumberFormatException unused) {
                throw new com.vuplex.org.apache.http.e("Unable to parse status code from status line: " + aVar.a(iA, iB));
            }
        } catch (IndexOutOfBoundsException unused2) {
            throw new com.vuplex.org.apache.http.e("Invalid status line: " + aVar.a(iA, iB));
        }
    }

    protected g a(com.vuplex.org.apache.http.f fVar, int i, String str) {
        return new c(fVar, i, str);
    }

    public static final com.vuplex.org.apache.http.a a(String str, e eVar) {
        if (str == null) {
            throw new IllegalArgumentException("Value to parse may not be null");
        }
        if (eVar == null) {
            eVar = b;
        }
        com.vuplex.org.apache.http.util.a aVar = new com.vuplex.org.apache.http.util.a(str.length());
        aVar.a(str);
        return eVar.a(aVar);
    }

    @Override // com.vuplex.org.apache.http.message.e
    public com.vuplex.org.apache.http.a a(com.vuplex.org.apache.http.util.a aVar) {
        return new d(aVar);
    }

    protected void c(com.vuplex.org.apache.http.util.a aVar, f fVar) {
        int iA = fVar.a();
        int iB = fVar.b();
        while (iA < iB && com.vuplex.org.apache.http.protocol.a.a(aVar.a(iA))) {
            iA++;
        }
        fVar.a(iA);
    }
}
