package com.vuplex.org.apache.http.message;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class d implements com.vuplex.org.apache.http.a, Cloneable {
    private final String a;
    private final com.vuplex.org.apache.http.util.a b;
    private final int c;

    public d(com.vuplex.org.apache.http.util.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        int iD = aVar.d(58);
        if (iD == -1) {
            throw new com.vuplex.org.apache.http.e("Invalid header: " + aVar.toString());
        }
        String strB = aVar.b(0, iD);
        if (strB.length() == 0) {
            throw new com.vuplex.org.apache.http.e("Invalid header: " + aVar.toString());
        }
        this.b = aVar;
        this.a = strB;
        this.c = iD + 1;
    }

    @Override // com.vuplex.org.apache.http.a
    public String a() {
        return this.a;
    }

    @Override // com.vuplex.org.apache.http.a
    public String b() {
        com.vuplex.org.apache.http.util.a aVar = this.b;
        return aVar.b(this.c, aVar.b());
    }

    public String toString() {
        return this.b.toString();
    }

    public Object clone() {
        return super.clone();
    }
}
