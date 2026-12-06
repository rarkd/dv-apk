package com.vuplex.org.apache.http.message;

import com.vuplex.org.apache.http.g;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a {
    public static final a a = new a();

    protected com.vuplex.org.apache.http.util.a a(com.vuplex.org.apache.http.util.a aVar) {
        if (aVar != null) {
            aVar.a();
            return aVar;
        }
        return new com.vuplex.org.apache.http.util.a(64);
    }

    public com.vuplex.org.apache.http.util.a a(com.vuplex.org.apache.http.util.a aVar, com.vuplex.org.apache.http.f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("Protocol version may not be null");
        }
        int iA = a(fVar);
        if (aVar == null) {
            aVar = new com.vuplex.org.apache.http.util.a(iA);
        } else {
            aVar.b(iA);
        }
        aVar.a(fVar.c());
        aVar.a('/');
        aVar.a(Integer.toString(fVar.a()));
        aVar.a('.');
        aVar.a(Integer.toString(fVar.b()));
        return aVar;
    }

    protected int a(com.vuplex.org.apache.http.f fVar) {
        return fVar.c().length() + 4;
    }

    public com.vuplex.org.apache.http.util.a b(com.vuplex.org.apache.http.util.a aVar, g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Status line may not be null");
        }
        com.vuplex.org.apache.http.util.a aVarA = a(aVar);
        a(aVarA, gVar);
        return aVarA;
    }

    protected void a(com.vuplex.org.apache.http.util.a aVar, g gVar) {
        int iA = a(gVar.c()) + 1 + 3 + 1;
        String strB = gVar.b();
        if (strB != null) {
            iA += strB.length();
        }
        aVar.b(iA);
        a(aVar, gVar.c());
        aVar.a(' ');
        aVar.a(Integer.toString(gVar.a()));
        aVar.a(' ');
        if (strB != null) {
            aVar.a(strB);
        }
    }
}
